
package fxlibrary;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class FXLibrary extends Application {
    private static Stage mainStage;
    private static Library lib;
    private static double width;
    private static double height;
    
    @Override 
    public void start(Stage stage) throws IOException, FileNotFoundException, ClassNotFoundException{      
        lib = Library.getLibrary();
        mainStage = stage;
        mainStage.setOnCloseRequest(msCloseReq -> {
            try {
                Library.save();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        });
        setHomeScene();
        mainStage.show();
    }
    
    public static void main(String[] args) {
        launch(args);   
    }
    
    public static void setHomeScene() {
        //Home
        Button homeBtn = new Button("Home");
        homeBtn.setOnAction(homeBtnOn -> {
            setHomeScene();
        });
        HBox homeBox = new HBox();
        homeBox.setPadding(new Insets(20));
        homeBox.setAlignment(Pos.CENTER);
        homeBox.getChildren().add(homeBtn);
        //Table
        ObservableList<Book> obsBooksList = FXCollections.observableArrayList(lib.getBooksList());
        TableView booksTable = new TableView<Book>(obsBooksList);
        booksTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);
        TableColumn<Book, String> titleCol = new TableColumn<>("Title");   
        titleCol.setCellValueFactory(new PropertyValueFactory<>("title"));
        TableColumn<Book, String> authorCol = new TableColumn<>("Author");   
        authorCol.setCellValueFactory(new PropertyValueFactory<>("author"));
        TableColumn<Book, String> genreCol = new TableColumn<>("Genre");   
        genreCol.setCellValueFactory(new PropertyValueFactory<>("genre"));
        booksTable.getColumns().addAll(titleCol, authorCol, genreCol);
        
        //Buttons
        Button addBtn = new Button("Add");
        addBtn.setOnAction(addBtnOn -> {
            addBookScene();
        });
        Button removeBtn = new Button("Remove");
        removeBtn.setDisable(true);    
        removeBtn.setOnAction(removeBtnOn -> {
            Book selected = (Book) booksTable.getSelectionModel().getSelectedItem();
            lib.removeBook(selected);
            setHomeScene();
        });
        Button statsBtn = new Button("Word Stats");
        statsBtn.setDisable(true);
        booksTable.setOnMouseClicked(btMouseClicked -> {
            removeBtn.setDisable(booksTable.getSelectionModel().getSelectedItem() == null);
            statsBtn.setDisable(booksTable.getSelectionModel().getSelectedItem() == null);
        });
        statsBtn.setOnAction(statsBtnOn -> {
            bookStatsScene((Book) booksTable.getSelectionModel().getSelectedItem());
        });
        VBox buttonsBox = new VBox();
        buttonsBox.setAlignment(Pos.CENTER);
        buttonsBox.setPadding(new Insets(10));
        buttonsBox.setSpacing(10);
        buttonsBox.getChildren().addAll(addBtn, removeBtn, statsBtn);
        
        //search
        TextField searchField = new TextField();
        searchField.setMinWidth(200);
        ObservableList<String> options = FXCollections.observableArrayList("Title", "Author", "Genre");
        ComboBox searchOptsBox = new ComboBox(options);
        Button searchBtn = new Button("Search");
        searchBtn.setDisable(true);
        searchField.setOnKeyTyped(searchFieldKeyTyped -> {
            searchBtn.setDisable(searchField.getText().isBlank() || searchOptsBox.getValue() == null);
        });
        searchOptsBox.setOnAction(searchOptsBoxOn -> {
            searchBtn.setDisable(searchField.getText().isBlank() || searchOptsBox.getValue() == null);
        });
        searchBtn.setOnAction(searchBtnOn -> {
            Object optionChoseObj = searchOptsBox.getValue();
            String optChose = (String) optionChoseObj;
            ObservableList<Book> booksFound = FXCollections.observableArrayList();
            if (optChose.equals("Title")){
                for (Book b : obsBooksList) if (b.getTitle().contains(searchField.getText())) {
                    booksFound.add(b);
                };
            }
            else if (optChose.equals("Author")){
                 for (Book b : obsBooksList) if (b.getAuthor().contains(searchField.getText())) {
                    booksFound.add(b);
                };
            }
            else {
                 for (Book b : obsBooksList) if (b.getGenre().contains(searchField.getText())) {
                    booksFound.add(b);
                };
            }
            booksTable.setItems(booksFound);
        });
        HBox searchBox = new HBox();
        searchBox.setAlignment(Pos.CENTER);
        searchBox.setPadding(new Insets(10));
        searchBox.getChildren().addAll(searchField, searchOptsBox, searchBtn);
        
        //set Scene
        BorderPane homePane = new BorderPane();
        homePane.setLeft(homeBox);
        homePane.setTop(searchBox);
        homePane.setCenter(booksTable);
        homePane.setRight(buttonsBox);
        Scene homeScene = new Scene(homePane);
        mainStage.setScene(homeScene);
        height = mainStage.getHeight();
        width = mainStage.getWidth();
        mainStage.setHeight(height);
        mainStage.setWidth(width);
    }
    
    public static void addBookScene() {
        VBox addBookBox = new VBox();
        Label addBookLbl = new Label("Enter Book Informaiton");
        addBookBox.setAlignment(Pos.CENTER);
        addBookBox.setSpacing(10);
        TextField pf = new TextField();
        Button uploadBtn = new Button("Upload");
        uploadBtn.setOnAction(uploadBtnOn -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("txt", "*.*"));
            File file = fileChooser.showOpenDialog(mainStage);
            pf.setText(file.getAbsolutePath());
        });
        HBox pathBox = new HBox();
        pathBox.setAlignment(Pos.CENTER);
        pathBox.getChildren().addAll(pf, uploadBtn); 
        TextField tf = new TextField();
        tf.setMaxWidth(200);
        TextField af = new TextField();
        af.setMaxWidth(200);
        TextField gf = new TextField();
        gf.setMaxWidth(200);
        Button addBtn = new Button("Add");
        addBtn.setDisable(true);
        pf.setOnKeyTyped(pfKeyTyped -> {
            addBtn.setDisable(pf.getText().isBlank() || tf.getText().isBlank() || af.getText().isBlank() || gf.getText().isBlank());
        });
        tf.setOnKeyTyped(tfKeyTyped -> {
            addBtn.setDisable(pf.getText().isBlank() || tf.getText().isBlank() || af.getText().isBlank() || gf.getText().isBlank());
        });
        af.setOnKeyTyped(afKeyTyped -> {
            addBtn.setDisable(pf.getText().isBlank() || tf.getText().isBlank() || af.getText().isBlank() || gf.getText().isBlank());

        });
        gf.setOnKeyTyped(gfKeyTyped -> {
            addBtn.setDisable(pf.getText().isBlank() || tf.getText().isBlank() || af.getText().isBlank() || gf.getText().isBlank());

        });
        addBtn.setOnAction(addBtnOn -> {
            String path = pf.getText();
            if (lib.findBookByPath(path) == null) {
                if (!new File(path).exists()) {
                    Alert pathFound = new Alert(Alert.AlertType.ERROR);
                    pathFound.setHeaderText("No Text File at Path");
                    pathFound.show();
                }
                else {
                    try {
                        lib.addBook(new Book(path, tf.getText(), af.getText(), gf.getText()));
                    } catch (FileNotFoundException ex) {
                        ex.printStackTrace();
                    }
                    setHomeScene(); 
                }
            }
            else {
                Alert pathFound = new Alert(Alert.AlertType.ERROR);
                pathFound.setHeaderText("Text File at this Path Already in Library");
                pathFound.show();
            }
        });
        addBookBox.getChildren().addAll(addBookLbl, pathBox, tf, af, gf, addBtn);
        Scene addBookScene = new Scene(addBookBox);
        mainStage.setScene(addBookScene);
        height = mainStage.getHeight();
        width = mainStage.getWidth();
        mainStage.setHeight(height);
        mainStage.setWidth(width);
    }

    public static void bookStatsScene(Book book) {
        Button homeBtn = new Button("Home");
        homeBtn.setOnAction(homeBtnOn -> {
            setHomeScene();
        });

        //Pie Chart and Table concurrently
        ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList();
        ObservableList<WordNode> obsWordsList = FXCollections.observableArrayList();
        WordsList list = book.getWordsList();
        WordNode currentNode = list.getHead();
        while (currentNode != null) {
            pieChartData.add(new PieChart.Data(currentNode.getWord(), currentNode.getInstances()));
            obsWordsList.add(currentNode);
            currentNode = currentNode.getNext();
        }
        final PieChart pieChart = new PieChart(pieChartData);   
        TableView wordsTable = new TableView(obsWordsList);
        TableColumn<WordNode, String> wordCol = new TableColumn<>("Word");
        wordCol.setCellValueFactory(new PropertyValueFactory<>("word"));
        TableColumn<WordNode, String> instanceCol = new TableColumn<>("Instances");
        instanceCol.setCellValueFactory(new PropertyValueFactory<>("instances"));
        wordsTable.getColumns().addAll(wordCol, instanceCol);
        HBox statsBox = new HBox();
        statsBox.setAlignment(Pos.CENTER);
        statsBox.getChildren().addAll(homeBtn, pieChart, wordsTable);
        Scene bookStatsScene = new Scene(statsBox);
        mainStage.setScene(bookStatsScene);
        height = mainStage.getHeight();
        width = mainStage.getWidth();
        mainStage.setHeight(height);
        mainStage.setWidth(width);
    }
}

