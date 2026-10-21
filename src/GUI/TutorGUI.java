package GUI;
import Questions.Questions;
import Questions.VectorQuestions;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;

/*
 * All screens share one Stage and Scene. Navigation replaces the Scene root,
 * rather than opening additional windows.
 */
public class TutorGUI extends Application {
    // The single application window and scene, shared by all screens.
    private Stage mainStage;
    private Scene mainScene;

    // Generates practice questions for supported topics.
    private VectorQuestions vectorQuestions = new VectorQuestions();

    // Updated by generateQuestion() and displayed on the practice screen.
    private Label questionLabel;
    // Tracks whether the user is in Study or Practice mode so the shared topic
    // list can route each selected subtopic to the appropriate screen.
    private String currentMode = "";

    @Override
    public void start(Stage firstStage) throws Exception {
        mainStage = firstStage;
        BorderPane root = new BorderPane();

        mainScene = new Scene(root, 600, 400);

        // Build the initial screen before displaying the shared window.
        startPage();

        mainStage.setScene(mainScene);
        mainStage.setTitle("A-Level Mathematics Learning Assistant");
        mainStage.show();
    }

    public void startPage() {
        BorderPane startPage = new BorderPane();
        Label title = new Label("EmanMaths");
        title.setFont(Font.font("Futura Md BT", 60));

        HBox titleBox = new HBox(title);
        titleBox.setAlignment(Pos.CENTER);
        titleBox.setPadding(new Insets(20));
        startPage.setTop(titleBox); // Keeps the title centred at the top.

        Button studyButton = new Button("Study");
        studyButton.setPrefWidth(350);
        studyButton.setPrefHeight(95);
        studyButton.setFont(Font.font("Futura Md BT", 35));
        studyButton.setOnAction(e -> {TopicList("Study");});

        Button practiceButton = new Button("Practice");
        practiceButton.setPrefWidth(350);
        practiceButton.setPrefHeight(95);
        practiceButton.setFont(Font.font("Futura Md BT", 35));
        practiceButton.setOnAction(e -> {TopicList("Practice");});

        VBox buttonBox = new VBox(30, studyButton, practiceButton);
        buttonBox.setAlignment(Pos.CENTER);

        startPage.setCenter(buttonBox); // Keeps both navigation buttons centred.

        // Replace the current screen without opening another window.
        mainScene.setRoot(startPage);
    }

    public void TopicList(String mode) {
        // Store the mode so each subtopic button opens the correct type of page.
        currentMode = mode;
        BorderPane topicListPage = new BorderPane();

        topicListPage.setTop(TopBar(mode, () -> startPage()));

        VBox topicBox = new VBox(15);
        topicBox.setPadding(new Insets(15));

        topicBox.getChildren().add(TopicPane("Vectors",
                "Vector Notation", "Magnitude & Direction", "Vector Geometry"));

        topicBox.getChildren().add(TopicPane("Exponentials & Logarithms",
                "Laws of Logs", "Exponential Functions", "Solving Exponential/Log Equations"));

        topicBox.getChildren().add(TopicPane("Integration",
                "Integration Rules", "Definite Integrals", "Area Under Curves"));

        topicBox.getChildren().add(TopicPane("Trigonometry",
                "Trig Functions", "Graphs of Trig Functions", "Trig Identities", "Solving Trig Equations"));

        topicBox.getChildren().add(TopicPane("Advanced Differentiation",
                "Chain Rule", "Product Rule", "Quotient Rule"));

        // Groups additional subtopics here, separate from the main syllabus topics.
        topicBox.getChildren().add(TopicPane("Extra Subtopic",
                "Functions, Modulus & Composite Functions", "Geometric Sequences", "Convergence"));

        ScrollPane scrollPane = new ScrollPane(topicBox);
        scrollPane.setFitToWidth(true);
        topicListPage.setCenter(scrollPane);

        // Display the topic list in the existing scene.
        mainScene.setRoot(topicListPage);
    }

    public void StudyPage(String subtopic) {
        currentMode = "Study";
        BorderPane studyPage = new BorderPane();

        // The Back button returns to the topic list in Study mode.
        studyPage.setTop(TopBar("Study", () -> TopicList(currentMode)));

        Label studyPlaceholder = new Label("Study Material for " + subtopic + " will be placed here");
        studyPlaceholder.setFont(new Font(20));
        studyPlaceholder.setWrapText(true);

        VBox studyMaterialBox = new VBox(studyPlaceholder);
        studyMaterialBox.setAlignment(Pos.TOP_CENTER);
        studyMaterialBox.setPadding(new Insets(20));

        studyPage.setCenter(studyMaterialBox);

        // Show the study page in the shared scene.
        mainScene.setRoot(studyPage);
    }

    public void PracticePage(String topicName, String subtopic) {
        currentMode = "Practice";
        BorderPane practicePage = new BorderPane();
        practicePage.setTop(TopBar("Practice", () -> TopicList(currentMode)));


        // Keep a reference to the label so generated questions can update it.
        questionLabel = new Label();
        questionLabel.setFont(new Font(20));
        questionLabel.setWrapText(true);

        // Load the first question for the selected topic and subtopic.
        generateQuestion(topicName, subtopic);

        TextField answerBox = new TextField();
        answerBox.setPromptText("Attempt the Question...");
        answerBox.setMaxWidth(250);

        Button submitButton = new Button("Submit");
        Button previousButton = new Button("Previous");
        Button nextButton = new Button("Next");

        String[] keyboardKeys = {"(", ")", "^", "√", "±", "≤", "≥", "π", "∞"};
        HBox mathKeyboard = keyboard(keyboardKeys, answerBox);

        Region separator = new Region();
        HBox.setHgrow(separator, Priority.ALWAYS);

        HBox Prev_NextButtons = new HBox(previousButton, separator, nextButton);

        // Request another question when Next is selected.
        nextButton.setOnAction(event -> {
            answerBox.setText("");
            generateQuestion(topicName, subtopic);
        });

        VBox practiceBox = new VBox(20, questionLabel, answerBox, submitButton, Prev_NextButtons, mathKeyboard);
        practiceBox.setAlignment(Pos.TOP_CENTER);
        practiceBox.setPadding(new Insets(25));
        practicePage.setCenter(practiceBox);

        // Display the practice page without creating a new window.
        mainScene.setRoot(practicePage);
    }

    private HBox TopBar(String Title, Runnable backAction) {
        Label title = new Label(Title);
        title.setFont(Font.font("Futura Md BT",30));

        Button backButton = new Button("Back");
        // Let the calling page decide where the Back button navigates.
        backButton.setOnAction(event -> backAction.run());

        Region separator = new Region();
        HBox.setHgrow(separator, Priority.ALWAYS);

        HBox topBar = new HBox(15, title, separator, backButton);
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setPadding(new Insets(15));

        return topBar;
    }


    private TitledPane TopicPane(String topicName, String... subtopics) {
        VBox subtopicBox = new VBox(8);

        for (String subtopic : subtopics) {
            Button subtopicButton = new Button(subtopic);
            subtopicButton.setFont(Font.font("Ariel",14));
            subtopicButton.setMaxWidth(Double.MAX_VALUE);
            // Route the button according to the mode selected on the start page.
            if (currentMode.equals("Study")) {
                subtopicButton.setOnAction(event -> StudyPage(subtopic));
            }
            else{
                subtopicButton.setOnAction(event -> PracticePage(topicName, subtopic));
            }
            subtopicBox.getChildren().add(subtopicButton);
        }

        TitledPane topicPane = new TitledPane(topicName, subtopicBox);
        topicPane.setFont(Font.font("Ariel",16));
        topicPane.setExpanded(false);
        return topicPane;
    }

    public HBox keyboard(String[] symbols, TextField answerBox) {
        HBox keyboard = new HBox(10); // Lay out the mathematical symbol buttons in a row.

        for (String symbol : symbols) {
            Button keys = new Button(symbol);

            keys.setMaxWidth(Double.MAX_VALUE);
            HBox.setHgrow(keys, Priority.ALWAYS);

            // Keep focus on the answer field so mouse clicks do not disrupt text entry.
            keys.setFocusTraversable(false);
            keys.setOnMousePressed(event -> {
                // Insert the symbol at the current caret position, not just at the end.
                int caretPosition = answerBox.getCaretPosition();
                String text = answerBox.getText();
                String newText =
                        text.substring(0, caretPosition)
                                + symbol
                                + text.substring(caretPosition);

                answerBox.setText(newText);
                // Leave the caret immediately after the inserted symbol.
                answerBox.positionCaret(caretPosition + symbol.length());
                event.consume();
            });
            keyboard.getChildren().add(keys);
        }
        return keyboard;
    }



    private void generateQuestion(String topicName, String subtopic) {
        switch (topicName) {
            case "Vectors":
                // Ask the vector generator for a question matching the selected subtopic.
                Questions questions = vectorQuestions.generate(subtopic);

                // Display the question returned by the generator.
                questionLabel.setText(questions.getQuestionText());
                break;
            default:
                // Make unsupported topics clear to the user until their generators are added.
                questionLabel.setText("Question generator for "+ topicName + " has not been made yet");
        }
    }

    public static void main(String[] args) {
        // Start the JavaFX application.
        launch(args);
    }
}
