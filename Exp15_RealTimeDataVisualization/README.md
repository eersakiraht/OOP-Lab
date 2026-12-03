# Exp 15 - JavaFX Real-Time Data Visualization

## Program

```java
// Tharika sree R
// 2117250020477

import com.sun.management.OperatingSystemMXBean;
import java.lang.management.ManagementFactory;
import javafx.animation.*; import javafx.application.*; import javafx.scene.*;
import javafx.scene.chart.*; import javafx.scene.control.*; import javafx.scene.layout.*;
import javafx.stage.*; import javafx.util.*;

public class Task1 {
    public static void main(String[] a) { Application.launch(App.class, a); }

    public static class App extends Application {
        int n = 1;
        boolean fail = false;
        OperatingSystemMXBean os =
            (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();

        public void start(Stage s) {
            Label nm = new Label("Tharika sree R - 2117250020477"), st = new Label("Status: Stopped");
            LineChart<Number,Number> c = new LineChart<>(new NumberAxis(), new NumberAxis(0,100,10));
            c.setTitle("Live CPU and Memory Usage"); c.setCreateSymbols(false);
            XYChart.Series<Number,Number> p = new XYChart.Series<>(); p.setName("CPU %");
            XYChart.Series<Number,Number> q = new XYChart.Series<>(); q.setName("Memory %");
            c.getData().addAll(p, q);

            Timeline t = new Timeline();
            t.getKeyFrames().add(new KeyFrame(Duration.seconds(1), e -> {
                try {
                    if (fail) throw new RuntimeException();
                    Runtime r = Runtime.getRuntime();
                    double x = os.getCpuLoad() * 100; x = x < 0 ? 0 : Math.round(x * 10) / 10.0;
                    double y = Math.round((r.totalMemory()-r.freeMemory())*1000.0/r.maxMemory())/10.0;
                    p.getData().add(new XYChart.Data<>(n, x));
                    q.getData().add(new XYChart.Data<>(n, y));
                    if (p.getData().size() > 20) { p.getData().remove(0); q.getData().remove(0); }
                    st.setText("Status: Running | CPU = " + x + "%, Memory = " + y + "%");
                    n++;
                } catch (Exception ex) { t.stop(); st.setText("Error: Unable to retrieve data."); }
            }));
            t.setCycleCount(Timeline.INDEFINITE);

            Button b1 = new Button("Start"), b2 = new Button("Pause"), b3 = new Button("Stop");
            b1.setOnAction(e -> { t.play(); st.setText("Status: Running"); });
            b2.setOnAction(e -> { t.pause(); st.setText("Status: Paused"); });
            b3.setOnAction(e -> { t.stop(); p.getData().clear(); q.getData().clear(); n = 1;
                                  st.setText("Status: Stopped"); });

            HBox h = new HBox(10, b1, b2, b3); h.setStyle("-fx-alignment:center;");
            VBox v = new VBox(10, nm, c, h, st); v.setStyle("-fx-padding:15;-fx-alignment:center;");
            s.setOnCloseRequest(e -> t.stop());
            s.setTitle("Real-Time Data Visualization");
            s.setScene(new Scene(v, 700, 500)); s.show();
        }
    }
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
