import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TypeRacer extends Application {

    // UI Components
    private TextFlow textDisplay;
    private TextField inputField;
    private Label wpmLabel;
    private Label accuracyLabel;
    private Label timeLabel;
    private Label statusLabel;
    private Button startButton;
    private Button resetButton;
    private ProgressBar progressBar;

    // Game State
    private String currentText;
    private String userInput = "";
    private int currentPosition = 0;
    private Timeline gameTimer;
    private Timeline updateTimer;
    private int timeRemaining = 60; // 60 seconds default
    private int totalTimeSeconds = 60;
    private long startTime;
    private boolean gameStarted = false;
    private boolean gameFinished = false;

    // Statistics
    private int correctChars = 0;
    private int totalChars = 0;
    private int wordsTyped = 0;

    // Sample texts
    private List<String> sampleTexts;
    private Random random = new Random();

    @Override
    public void start(Stage primaryStage) {
        initializeSampleTexts();
        setupUI();
        setupEventHandlers();
        resetGame();

        Scene scene = new Scene(createMainLayout(), 800, 600);
        scene.getStylesheets().add(getClass().getResource("typeracer.css") != null ?
                getClass().getResource("typeracer.css").toExternalForm() : "");

        primaryStage.setTitle("Type Racer - JavaFX");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();

        // Focus on input field
        inputField.requestFocus();
    }

    private void initializeSampleTexts() {
        sampleTexts = new ArrayList<>();
        sampleTexts.add("The quick brown fox jumps over the lazy dog. This sentence contains every letter of the alphabet and is commonly used for typing practice.");
        sampleTexts.add("In the heart of every winter, there lies a spring waiting to emerge. The seasons teach us that change is inevitable and growth is possible.");
        sampleTexts.add("Technology has revolutionized the way we communicate, work, and live. It has brought people closer together while also creating new challenges.");
        sampleTexts.add("Success is not final, failure is not fatal: it is the courage to continue that counts. Every expert was once a beginner who never gave up.");
        sampleTexts.add("The art of programming is the art of organizing complexity. Good code is like a well-written essay: clear, concise, and elegant in its simplicity.");
        sampleTexts.add("Music is the universal language of mankind. It has the power to heal, inspire, and bring people together across all boundaries and differences.");
        sampleTexts.add("Learning never exhausts the mind. Every day brings new opportunities to grow, discover, and expand our understanding of the world around us.");
    }

    private VBox createMainLayout() {
        VBox mainLayout = new VBox(20);
        mainLayout.setPadding(new Insets(20));
        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.setStyle("-fx-background-color: #f0f0f0;");

        // Title
        Label titleLabel = new Label("Type Racer");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        titleLabel.setTextFill(Color.DARKBLUE);

        // Statistics Panel
        HBox statsPanel = createStatsPanel();

        // Text Display Area
        VBox textArea = createTextDisplayArea();

        // Input Area
        VBox inputArea = createInputArea();

        // Control Buttons
        HBox controlPanel = createControlPanel();

        mainLayout.getChildren().addAll(titleLabel, statsPanel, textArea, inputArea, controlPanel);
        return mainLayout;
    }

    private HBox createStatsPanel() {
        HBox statsPanel = new HBox(30);
        statsPanel.setAlignment(Pos.CENTER);
        statsPanel.setPadding(new Insets(10));
        statsPanel.setStyle("-fx-background-color: white; -fx-border-color: #ccc; -fx-border-radius: 5;");

        wpmLabel = new Label("WPM: 0");
        accuracyLabel = new Label("Accuracy: 100%");
        timeLabel = new Label("Time: 60s");

        Font statsFont = Font.font("Arial", FontWeight.BOLD, 16);
        wpmLabel.setFont(statsFont);
        accuracyLabel.setFont(statsFont);
        timeLabel.setFont(statsFont);

        wpmLabel.setTextFill(Color.BLUE);
        accuracyLabel.setTextFill(Color.GREEN);
        timeLabel.setTextFill(Color.RED);

        statsPanel.getChildren().addAll(wpmLabel, accuracyLabel, timeLabel);
        return statsPanel;
    }

    private VBox createTextDisplayArea() {
        VBox textArea = new VBox(10);
        textArea.setAlignment(Pos.CENTER);

        statusLabel = new Label("Click Start to begin typing!");
        statusLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        statusLabel.setTextFill(Color.DARKGREEN);

        textDisplay = new TextFlow();
        textDisplay.setPrefSize(700, 150);
        textDisplay.setStyle("-fx-background-color: white; -fx-border-color: #ccc; -fx-border-width: 2; -fx-padding: 15;");
        textDisplay.setLineSpacing(5);

        progressBar = new ProgressBar(0);
        progressBar.setPrefWidth(700);
        progressBar.setStyle("-fx-accent: #4CAF50;");

        ScrollPane scrollPane = new ScrollPane(textDisplay);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(150);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        textArea.getChildren().addAll(statusLabel, scrollPane, progressBar);
        return textArea;
    }

    private VBox createInputArea() {
        VBox inputArea = new VBox(10);
        inputArea.setAlignment(Pos.CENTER);

        Label inputLabel = new Label("Type here:");
        inputLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        inputField = new TextField();
        inputField.setPrefWidth(700);
        inputField.setFont(Font.font("Consolas", 16));
        inputField.setPromptText("Start typing when ready...");
        inputField.setDisable(true);

        inputArea.getChildren().addAll(inputLabel, inputField);
        return inputArea;
    }

    private HBox createControlPanel() {
        HBox controlPanel = new HBox(20);
        controlPanel.setAlignment(Pos.CENTER);

        startButton = new Button("Start Race");
        resetButton = new Button("Reset");
        Button newTextButton = new Button("New Text");

        startButton.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        resetButton.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        newTextButton.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        startButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-padding: 10 20;");
        resetButton.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-padding: 10 20;");
        newTextButton.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-padding: 10 20;");

        controlPanel.getChildren().addAll(startButton, resetButton, newTextButton);

        // Event handlers for buttons
        startButton.setOnAction(e -> startGame());
        resetButton.setOnAction(e -> resetGame());
        newTextButton.setOnAction(e -> loadNewText());

        return controlPanel;
    }

    private void setupUI() {
        // UI setup is handled in create methods
    }

    private void setupEventHandlers() {
        inputField.setOnKeyTyped(this::handleKeyTyped);
        inputField.textProperty().addListener((obs, oldText, newText) -> {
            if (gameStarted && !gameFinished) {
                userInput = newText;
                updateTextDisplay();
                updateProgress();
                checkGameCompletion();
            }
        });
    }

    private void handleKeyTyped(KeyEvent event) {
        if (!gameStarted) {
            startGame();
        }
    }

    private void startGame() {
        if (gameStarted) return;

        gameStarted = true;
        gameFinished = false;
        startTime = System.currentTimeMillis();
        inputField.setDisable(false);
        inputField.clear();
        inputField.requestFocus();
        startButton.setDisable(true);
        statusLabel.setText("Type the text below as fast and accurately as possible!");
        statusLabel.setTextFill(Color.DARKGREEN);

        // Start game timer
        gameTimer = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            timeRemaining--;
            timeLabel.setText("Time: " + timeRemaining + "s");

            if (timeRemaining <= 0) {
                endGame();
            }
        }));
        gameTimer.setCycleCount(Timeline.INDEFINITE);
        gameTimer.play();

        // Start update timer for real-time stats
        updateTimer = new Timeline(new KeyFrame(Duration.millis(100), e -> updateStats()));
        updateTimer.setCycleCount(Timeline.INDEFINITE);
        updateTimer.play();
    }

    private void endGame() {
        gameFinished = true;
        gameStarted = false;

        if (gameTimer != null) gameTimer.stop();
        if (updateTimer != null) updateTimer.stop();

        inputField.setDisable(true);
        startButton.setDisable(false);
        startButton.setText("Start Again");

        // Final statistics
        updateStats();

        String completionStatus = (currentPosition >= currentText.length()) ?
                "Congratulations! Text completed!" : "Time's up!";
        statusLabel.setText(completionStatus + " Final WPM: " + calculateWPM());
        statusLabel.setTextFill(Color.DARKBLUE);
    }

    private void resetGame() {
        // Stop timers
        if (gameTimer != null) gameTimer.stop();
        if (updateTimer != null) updateTimer.stop();

        // Reset game state
        gameStarted = false;
        gameFinished = false;
        currentPosition = 0;
        userInput = "";
        correctChars = 0;
        totalChars = 0;
        wordsTyped = 0;
        timeRemaining = totalTimeSeconds;

        // Reset UI
        inputField.clear();
        inputField.setDisable(true);
        startButton.setDisable(false);
        startButton.setText("Start Race");

        // Load new text if none exists
        if (currentText == null) {
            loadNewText();
        }

        updateTextDisplay();
        updateStats();
        updateProgress();

        statusLabel.setText("Click Start to begin typing!");
        statusLabel.setTextFill(Color.DARKGREEN);
        timeLabel.setText("Time: " + timeRemaining + "s");
    }

    private void loadNewText() {
        currentText = sampleTexts.get(random.nextInt(sampleTexts.size()));
        currentPosition = 0;
        userInput = "";
        updateTextDisplay();
        updateProgress();

        if (!gameStarted) {
            statusLabel.setText("New text loaded! Click Start when ready.");
        }
    }

    private void updateTextDisplay() {
        textDisplay.getChildren().clear();

        if (currentText == null) return;

        for (int i = 0; i < currentText.length(); i++) {
            Text charText = new Text(String.valueOf(currentText.charAt(i)));
            charText.setFont(Font.font("Consolas", 18));

            if (i < userInput.length()) {
                // Character has been typed
                if (userInput.charAt(i) == currentText.charAt(i)) {
                    // Correct character
                    charText.setFill(Color.GREEN);
                    charText.setStyle("-fx-background-color: #e8f5e8;");
                } else {
                    // Incorrect character
                    charText.setFill(Color.RED);
                    charText.setStyle("-fx-background-color: #ffe8e8;");
                }
            } else if (i == userInput.length()) {
                // Current character to type
                charText.setFill(Color.BLACK);
                charText.setStyle("-fx-background-color: #ffff99;");
            } else {
                // Untyped character
                charText.setFill(Color.GRAY);
            }

            textDisplay.getChildren().add(charText);
        }
    }

    private void updateProgress() {
        if (currentText != null && currentText.length() > 0) {
            double progress = (double) userInput.length() / currentText.length();
            progressBar.setProgress(Math.min(progress, 1.0));
        }
    }

    private void updateStats() {
        // Calculate statistics
        totalChars = userInput.length();
        correctChars = 0;

        for (int i = 0; i < Math.min(userInput.length(), currentText.length()); i++) {
            if (userInput.charAt(i) == currentText.charAt(i)) {
                correctChars++;
            }
        }

        // Update labels
        wpmLabel.setText("WPM: " + calculateWPM());
        accuracyLabel.setText("Accuracy: " + calculateAccuracy() + "%");
    }

    private int calculateWPM() {
        if (!gameStarted || startTime == 0) return 0;

        long elapsedTime = System.currentTimeMillis() - startTime;
        double minutes = elapsedTime / 60000.0;

        if (minutes == 0) return 0;

        // Count words (assuming average of 5 characters per word)
        int wordsTyped = correctChars / 5;
        return (int) (wordsTyped / minutes);
    }

    private int calculateAccuracy() {
        if (totalChars == 0) return 100;
        return (int) ((double) correctChars / totalChars * 100);
    }

    private void checkGameCompletion() {
        if (userInput.length() >= currentText.length()) {
            endGame();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}