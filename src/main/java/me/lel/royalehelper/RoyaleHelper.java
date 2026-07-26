package me.lel.royalehelper;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

@SuppressWarnings("SpellCheckingInspection")
public class RoyaleHelper extends Application {
    public static final String NAME = "RoyaleHelper";

    public ClashRoyaleCard[] currentCards;
    public Queue<ClashRoyaleCard> queuedCards;

    public static void main(String[] args) {
        launch();
    }

    @Override
    public void init() {
        this.currentCards = new ClashRoyaleCard[4];
        for (int i = 0; i < 3; i++) {
            this.currentCards[i] = new ClashRoyaleEmptyCard();
        }
        this.queuedCards = CircularQueue.fromArray(currentCards);
    }

    @Override
    public void start(Stage stage) throws IOException, InterruptedException {
        Gson gson = new GsonBuilder()
                .registerTypeAdapter(ClashRoyaleCard.class, new ClashRoyaleCardDeserializer())
                .setPrettyPrinting()
                .create();

        String token = "<redacted>";
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.clashroyale.com/v1/cards"))
                .setHeader("Authorization", "Bearer " + token)
                .GET()
                .build();
        HttpResponse<String> response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
        final ClashRoyaleCard[] allCards = gson.fromJson(response.body(), new TypeToken<Map<String, ClashRoyaleCard[]>>() {}).get("items");


        ImageView image1 = new ImageView();
        image1.setFitWidth(86);
        image1.setFitHeight(126);
        image1.setPreserveRatio(true);

        ImageView image2 = new ImageView();
        image2.setFitWidth(86);
        image2.setFitHeight(126);
        image2.setPreserveRatio(true);

        ImageView image3 = new ImageView();
        image3.setFitWidth(86);
        image3.setFitHeight(126);
        image3.setPreserveRatio(true);

        ImageView image4 = new ImageView();
        image4.setFitWidth(86);
        image4.setFitHeight(126);
        image4.setPreserveRatio(true);

        HBox images = new HBox(image1, image2, image3, image4); // deck
        images.setLayoutX(0);
        images.setLayoutY(188);

        ImageView image12 = new ImageView();
        image12.setFitWidth(46);
        image12.setFitHeight(82);
        image12.setPreserveRatio(true);

        ImageView image13 = new ImageView();
        image13.setFitWidth(46);
        image13.setFitHeight(82);
        image13.setPreserveRatio(true);

        ImageView image14 = new ImageView();
        image14.setFitWidth(46);
        image14.setFitHeight(82);
        image14.setPreserveRatio(true);

        ImageView image15 = new ImageView();
        image15.setFitWidth(46);
        image15.setFitHeight(82);
        image15.setPreserveRatio(true);

        VBox images2 = new VBox(image12, image13, image14, image15);
        images2.setLayoutX(344);
        images2.setLayoutY(2);

        Text avgT = new Text("AE: ");
        avgT.setFont(Font.font(20));

        Text avgT2 = new Text("0");
        avgT2.setFont(Font.font(20));

        ImageView elixer = new ImageView("https://cdn.royaleapi.com/static/img/overlay/elixir.png?2");
        elixer.setFitWidth(30);
        elixer.setFitHeight(30);

        HBox avgE = new HBox(avgT, avgT2, elixer);
        avgE.setLayoutX(25);
        avgE.setLayoutY(87);

        Text cycleT = new Text("AE: ");
        cycleT.setFont(Font.font(20));

        Text cycleT2 = new Text("0");
        cycleT2.setFont(Font.font(20));

        ImageView elixer2 = new ImageView("https://cdn.royaleapi.com/static/img/overlay/elixir.png?2");
        elixer2.setFitWidth(30);
        elixer2.setFitHeight(30);

        HBox cycleTBox = new HBox(cycleT, cycleT2, elixer2);
        cycleTBox.setLayoutX(25);
        cycleTBox.setLayoutY(117);


        Text cElixerT = new Text("Current: ");
        cElixerT.setFont(Font.font(30));

        Text cElixerT2 = new Text("0");
        cElixerT2.setFont(Font.font(30));

        ImageView elixer3 = new ImageView("https://cdn.royaleapi.com/static/img/overlay/elixir.png?2");
        elixer3.setFitWidth(40);
        elixer3.setFitHeight(42);

        HBox cElixer = new HBox(cElixerT, cElixerT2, elixer3);
        cElixer.setLayoutX(133);
        cElixer.setLayoutY(82);

        Button addButton = new Button("+");
        addButton.setFont(Font.font("System", FontWeight.BOLD, 15));
        // add 1 to the cElixerT2

        Button subButton = new Button("-");
        subButton.setFont(Font.font("System", FontWeight.BOLD, 15));
        // subtract 1 to the cElixerT2

        Button clearButton = new Button();
        clearButton.setStyle("-fx-background-color: "); //  green: #00FF00, red: #FF0000
        clearButton.setPrefWidth(79);
        clearButton.setPrefHeight(31);
        // clear everything

        HBox controls = new HBox(addButton, subButton, clearButton);
        controls.setLayoutX(143);
        controls.setLayoutY(122);

        AutoCompleteTextField deployTroop = new AutoCompleteTextField();
        deployTroop.setPromptText("Search for Troop");
        //deployTroop add the stuff
        deployTroop.setPrefWidth(308);
        deployTroop.setPrefHeight(25);

        Button deployButton = new Button("Deploy");

        HBox deployBox = new HBox(deployTroop, deployButton);
        deployBox.setLayoutX(16);
        deployBox.setLayoutY(314);

        TextField tokenField = new TextField();
        tokenField.setPromptText("Enter Token");
        tokenField.setPrefWidth(360);
        tokenField.setPrefHeight(25);
        tokenField.setLayoutX(16);
        tokenField.setLayoutY(347);

        Pane display = new Pane(images, images2, avgE, cycleTBox, cElixer, controls, deployBox, tokenField);
        display.setPadding(new Insets(10));

        stage.setScene(new Scene(display));

        stage.setTitle(NAME);
//        if (FitTracker.icon != null) {
//            stage.getIcons().add(FitTracker.icon);
//        }

        stage.show();
    }

    @Override
    public void stop() {

    }

}
