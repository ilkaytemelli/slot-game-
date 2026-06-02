import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.text.Font;

import java.util.Random;

public class Main extends Application {

    // slot makinesinin işaretleri
    private final String[] isaretler = {"🍒", "⭐", "💎", "🍀"};
    private final Random random = new Random();

    @Override
    public void start(Stage primaryStage) {

        // slot pencereleri
        Label slot1 = new Label("?");
        Label slot2 = new Label("?");
        Label slot3 = new Label("?");

        slot1.setFont(new Font(48));
        slot2.setFont(new Font(48));
        slot3.setFont(new Font(48));

        Label durumEtiketi = new Label("press the button");

        // çevirme Butonu
        Button cevirButonu = new Button("GO!");

        // buton Tıklama Mantığı
        cevirButonu.setOnAction(e -> {
            // rastgele 3 işaretin seçildiği kodlar
            String sonuc1 = isaretler[random.nextInt(isaretler.length)];
            String sonuc2 = isaretler[random.nextInt(isaretler.length)];
            String sonuc3 = isaretler[random.nextInt(isaretler.length)];

            // hangi işaretlerin geldiği kontrol eden kodlar
            slot1.setText(sonuc1);
            slot2.setText(sonuc2);
            slot3.setText(sonuc3);

            if (sonuc1.equals(sonuc2) && sonuc2.equals(sonuc3)) {
                durumEtiketi.setText("YOU WON! 🎉");
            } else {
                durumEtiketi.setText("TRY AGAIN!");
            }


        });

        HBox slotKutusu = new HBox(20);
        slotKutusu.setAlignment(Pos.CENTER);
        slotKutusu.getChildren().addAll(slot1, slot2, slot3);

        VBox anaKutu = new VBox(20);
        anaKutu.setAlignment(Pos.CENTER);
        anaKutu.getChildren().addAll(slotKutusu, cevirButonu, durumEtiketi);

        Scene scene = new Scene(anaKutu, 350, 220);
        primaryStage.setTitle("Slot Machine");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}