# Exp 14 - JavaFX Media Player

## Program

```java
// Tharika sree R
// 2117250020477

package programs;
import java.io.File;
import javafx.animation.*; import javafx.application.*; import javafx.scene.*;
import javafx.scene.control.*; import javafx.scene.layout.*; import javafx.scene.media.*;
import javafx.stage.*; import javafx.util.*;

public class Task10 extends Application {
  static final String FILE = "C:/Users/thari/Downloads/Girl You Loud (mp3cut.net).mp3";
    MediaPlayer mp;

    public void start(Stage s) {
        Label ti = new Label("Basic Media Player");
        Label st = new Label("Status: ");
        Slider sl = new Slider();
        MediaView mv = new MediaView();
        Button b1 = new Button("Play"), b2 = new Button("Pause"), b3 = new Button("Stop");

        try {
            Media m = new Media(new File(FILE).toURI().toString());
            mp = new MediaPlayer(m);
            mv.setMediaPlayer(mp); mv.setFitWidth(400);
            mp.setOnError(() -> st.setText("Error: " + mp.getError().getMessage()));
            mp.setOnReady(() -> sl.setMax(m.getDuration().toSeconds()));
            mp.currentTimeProperty().addListener((o, x, y) -> {
                if (!sl.isValueChanging()) sl.setValue(y.toSeconds());
            });
            sl.setOnMouseReleased(e -> mp.seek(Duration.seconds(sl.getValue())));
        } catch (Exception e) {
            st.setText("Error: Unable to load media file.");
        }

        b1.setOnAction(e -> { if (mp != null) { mp.play(); st.setText("Status: Playing"); } });
        b2.setOnAction(e -> {
            if (mp != null && mp.getStatus() == MediaPlayer.Status.PLAYING) {
                mp.pause(); st.setText("Status: Paused");
            }
        });
        b3.setOnAction(e -> { if (mp != null) { mp.stop(); st.setText("Status: Stopped"); } });

        HBox h = new HBox(10, b1, b2, b3); h.setStyle("-fx-alignment:center;");
        VBox v = new VBox(12, ti, mv, sl, h, st);
        v.setStyle("-fx-padding:20;-fx-alignment:center;");

        s.setTitle("Media Player - Tharika sree R - 2117250020477");
        s.setScene(new Scene(v, 460, 400));
        s.show();
    }

    public static void main(String[] a) { launch(a); }
}
```

## Output

### Output 1

![Output 1](output/1.png)

### Output 2

![Output 2](output/2.png)

### Output 3

![Output 3](output/3.png)

### Output 4

![Output 4](output/4.png)

### Output 5

![Output 5](output/5.png)

### Output 6

![Output 6](output/6.png)

### Output 7

![Output 7](output/7.png)

### Output 8

![Output 8](output/8.png)

### Output 9

![Output 9](output/9.png)

### Output 10

![Output 10](output/10.png)
