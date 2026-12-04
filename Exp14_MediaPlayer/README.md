# Exp 14 - JavaFX Media Player

## Program

### Task10.java

```java
// Tharika sree R
// 2117250020477

package programs;

import java.io.File;
import java.util.*;
import javafx.application.*;
import javafx.collections.*;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.media.*;
import javafx.scene.paint.*;
import javafx.scene.shape.*;
import javafx.stage.*;
import javafx.util.*;

public class Task10 extends Application {

    // Songs are read from the "songs" folder of this project
    static final String SONGS_FOLDER = "songs";

    List<File> songs = new ArrayList<>();
    ListView<String> list = new ListView<>();
    MediaPlayer mp;
    int current = -1;
    boolean shuffle = false;
    int repeat = 0;                       // 0 = Off, 1 = All, 2 = One
    Random random = new Random();

    Label songTitle = new Label("No song selected");
    Label songArtist = new Label("");
    Label status = new Label("Status: Stopped");
    Label elapsed = new Label("0:00"), total = new Label("0:00");
    Slider seek = new Slider(0, 1, 0);
    Slider volume = new Slider(0, 1, 0.7);
    Button play = new Button();
    Button shuffleBtn = new Button("Shuffle: Off");
    Button repeatBtn = new Button("Repeat: Off");

    // Button icons drawn as shapes so they look the same on every computer
    static final String PLAY = "M0 0 L14 8 L0 16 Z";
    static final String PAUSE = "M0 0 H5 V16 H0 Z M9 0 H14 V16 H9 Z";
    static final String STOP = "M0 0 H13 V13 H0 Z";
    static final String NEXT = "M0 0 L10 7 L0 14 Z M11 0 H14 V14 H11 Z";
    static final String PREV = "M14 0 L4 7 L14 14 Z M0 0 H3 V14 H0 Z";

    SVGPath icon(String shape, Color color) {
        SVGPath p = new SVGPath();
        p.setContent(shape);
        p.setFill(color);
        return p;
    }

    void setPlayIcon(boolean playing) {
        play.setGraphic(icon(playing ? PAUSE : PLAY, Color.BLACK));
    }

    public void start(Stage stage) {
        loadSongs();

        Label heading = new Label("Music Player");
        heading.setStyle("-fx-font-size:22px;-fx-font-weight:bold;-fx-text-fill:white;");

        // ---------- Playlist ----------
        list.setPrefWidth(300);
        list.setOnMouseClicked(e -> {
            if (e.getClickCount() == 2 && list.getSelectionModel().getSelectedIndex() >= 0)
                playSong(list.getSelectionModel().getSelectedIndex());
        });
        Label playlistLabel = new Label("Playlist (" + songs.size() + " songs)");
        playlistLabel.setStyle("-fx-text-fill:#b3b3b3;-fx-font-weight:bold;");
        VBox left = new VBox(8, playlistLabel, list);
        VBox.setVgrow(list, Priority.ALWAYS);

        // ---------- Now playing ----------
        songTitle.setStyle("-fx-font-size:20px;-fx-font-weight:bold;-fx-text-fill:white;");
        songArtist.setStyle("-fx-font-size:14px;-fx-text-fill:#b3b3b3;");
        Label art = new Label("\u266B");
        art.setStyle("-fx-font-size:80px;-fx-text-fill:#1DB954;");
        art.setMinSize(180, 180);
        art.setAlignment(Pos.CENTER);
        art.setStyle(art.getStyle() + "-fx-background-color:#282828;-fx-background-radius:8;");

        // ---------- Seek bar ----------
        seek.setOnMousePressed(e -> { if (mp != null) mp.seek(Duration.seconds(seek.getValue())); });
        seek.setOnMouseReleased(e -> { if (mp != null) mp.seek(Duration.seconds(seek.getValue())); });
        HBox.setHgrow(seek, Priority.ALWAYS);
        HBox seekBox = new HBox(8, elapsed, seek, total);
        seekBox.setAlignment(Pos.CENTER);

        // ---------- Controls ----------
        Button prev = new Button(), next = new Button(), stop = new Button();
        prev.setGraphic(icon(PREV, Color.WHITE));
        next.setGraphic(icon(NEXT, Color.WHITE));
        stop.setGraphic(icon(STOP, Color.WHITE));
        setPlayIcon(false);
        for (Button b : new Button[]{prev, play, next, stop}) b.getStyleClass().add("round");
        play.getStyleClass().add("main");

        prev.setOnAction(e -> previous());
        play.setOnAction(e -> togglePlay());
        next.setOnAction(e -> next(true));
        stop.setOnAction(e -> stopSong());
        shuffleBtn.setOnAction(e -> {
            shuffle = !shuffle;
            shuffleBtn.setText("Shuffle: " + (shuffle ? "On" : "Off"));
            shuffleBtn.getStyleClass().remove("on");
            if (shuffle) shuffleBtn.getStyleClass().add("on");
        });
        repeatBtn.setOnAction(e -> {
            repeat = (repeat + 1) % 3;
            repeatBtn.setText("Repeat: " + new String[]{"Off", "All", "One"}[repeat]);
            repeatBtn.getStyleClass().remove("on");
            if (repeat != 0) repeatBtn.getStyleClass().add("on");
        });

        HBox controls = new HBox(12, shuffleBtn, prev, play, next, stop, repeatBtn);
        controls.setAlignment(Pos.CENTER);

        // ---------- Volume ----------
        volume.valueProperty().addListener((o, a, b) -> { if (mp != null) mp.setVolume(b.doubleValue()); });
        volume.setPrefWidth(150);
        Label volLabel = new Label("Volume");
        volLabel.setStyle("-fx-text-fill:#b3b3b3;");
        HBox volBox = new HBox(8, volLabel, volume);
        volBox.setAlignment(Pos.CENTER);

        VBox right = new VBox(14, art, songTitle, songArtist, seekBox, controls, volBox, status);
        right.setAlignment(Pos.CENTER);
        right.setPadding(new Insets(10));
        HBox.setHgrow(right, Priority.ALWAYS);

        HBox body = new HBox(20, left, right);
        VBox.setVgrow(body, Priority.ALWAYS);

        Label name = new Label("Tharika sree R - 2117250020477");
        name.setStyle("-fx-text-fill:#b3b3b3;");

        VBox root = new VBox(12, heading, body, name);
        root.setPadding(new Insets(18));
        root.setStyle("-fx-background-color:#121212;");

        Scene scene = new Scene(root, 860, 520);
        scene.getStylesheets().add(getClass().getResource("player.css").toExternalForm());

        if (songs.isEmpty()) {
            status.setText("Error: No songs found in the \"" + SONGS_FOLDER + "\" folder.");
        } else {
            list.getSelectionModel().select(0);
            showSong(0);
        }

        stage.setTitle("Music Player - Tharika sree R - 2117250020477");
        stage.setScene(scene);
        stage.setOnCloseRequest(e -> { if (mp != null) mp.dispose(); });
        stage.show();
    }

    // Reads every audio file from the songs folder
    void loadSongs() {
        File dir = new File(SONGS_FOLDER);
        File[] files = dir.listFiles((d, n) -> {
            String s = n.toLowerCase();
            return s.endsWith(".mp3") || s.endsWith(".wav") || s.endsWith(".m4a");
        });
        if (files == null) return;
        Arrays.sort(files);
        for (File f : files) {
            songs.add(f);
            list.getItems().add(title(f) + "  \u2022  " + artist(f));
        }
    }

    // File names are "Artist - Title.mp3"
    String artist(File f) {
        String n = f.getName().replaceFirst("\\.[^.]+$", "");
        return n.contains(" - ") ? n.substring(0, n.indexOf(" - ")) : "Unknown Artist";
    }

    String title(File f) {
        String n = f.getName().replaceFirst("\\.[^.]+$", "");
        return n.contains(" - ") ? n.substring(n.indexOf(" - ") + 3) : n;
    }

    void showSong(int i) {
        songTitle.setText(title(songs.get(i)));
        songArtist.setText(artist(songs.get(i)));
    }

    void playSong(int i) {
        if (songs.isEmpty()) return;
        if (mp != null) mp.dispose();

        current = i;
        list.getSelectionModel().select(i);
        list.scrollTo(i);
        showSong(i);

        try {
            Media m = new Media(songs.get(i).toURI().toString());
            mp = new MediaPlayer(m);
            mp.setVolume(volume.getValue());

            mp.setOnReady(() -> {
                seek.setMax(m.getDuration().toSeconds());
                total.setText(format(m.getDuration()));
            });
            mp.currentTimeProperty().addListener((o, a, t) -> {
                if (!seek.isValueChanging() && !seek.isPressed()) seek.setValue(t.toSeconds());
                elapsed.setText(format(t));
            });
            mp.setOnEndOfMedia(() -> {
                if (repeat == 2) { mp.seek(Duration.ZERO); mp.play(); }
                else next(false);
            });
            mp.setOnError(() -> status.setText("Error: " + mp.getError().getMessage()));

            mp.play();
            setPlayIcon(true);
            status.setText("Status: Playing");
        } catch (Exception e) {
            status.setText("Error: Unable to load " + songs.get(i).getName());
        }
    }

    void togglePlay() {
        if (songs.isEmpty()) return;
        if (mp == null) {
            int sel = list.getSelectionModel().getSelectedIndex();
            playSong(sel >= 0 ? sel : 0);
        } else if (mp.getStatus() == MediaPlayer.Status.PLAYING) {
            mp.pause();
            setPlayIcon(false);
            status.setText("Status: Paused");
        } else {
            mp.play();
            setPlayIcon(true);
            status.setText("Status: Playing");
        }
    }

    void stopSong() {
        if (mp != null) mp.stop();
        setPlayIcon(false);
        seek.setValue(0);
        elapsed.setText("0:00");
        status.setText("Status: Stopped");
    }

    void next(boolean userClicked) {
        if (songs.isEmpty()) return;
        int n;
        if (shuffle && songs.size() > 1) {
            do { n = random.nextInt(songs.size()); } while (n == current);
        } else {
            n = current + 1;
        }
        if (n >= songs.size()) {
            if (repeat == 1 || userClicked) n = 0;
            else { stopSong(); status.setText("Status: Playlist finished"); return; }
        }
        playSong(n);
    }

    void previous() {
        if (songs.isEmpty()) return;
        // Like Spotify: restart the song if more than 3 seconds have played
        if (mp != null && mp.getCurrentTime().toSeconds() > 3) {
            mp.seek(Duration.ZERO);
            return;
        }
        int p = current - 1;
        if (p < 0) p = songs.size() - 1;
        playSong(p);
    }

    String format(Duration d) {
        int s = (int) Math.floor(d.toSeconds());
        return (s / 60) + ":" + String.format("%02d", s % 60);
    }

    public static void main(String[] a) { launch(a); }
}
```

### player.css

```css
/* Tharika sree R - 2117250020477 */

.list-view{-fx-background-color:#181818;-fx-control-inner-background:#181818;}

.list-cell{-fx-text-fill:white;-fx-padding:10;-fx-background-color:#181818;}

.list-cell:filled:hover{-fx-background-color:#2a2a2a;}

.list-cell:filled:selected{-fx-background-color:#333333;-fx-text-fill:#1DB954;}

.button{-fx-background-color:#282828;-fx-text-fill:white;-fx-background-radius:20;-fx-cursor:hand;}

.button:hover{-fx-background-color:#3e3e3e;}

.round{-fx-font-size:16px;-fx-min-width:44;-fx-min-height:44;-fx-background-radius:22;}

.main{-fx-background-color:#1DB954;-fx-text-fill:black;-fx-min-width:56;-fx-min-height:56;-fx-background-radius:28;}

.main:hover{-fx-background-color:#1ed760;}

.on{-fx-text-fill:#1DB954;}

.label{-fx-text-fill:white;}

.slider .track{-fx-background-color:#535353;}

.slider .thumb{-fx-background-color:white;}
```

### Songs

The player plays every song in the `songs` folder (file names are `Artist - Title.mp3`).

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
