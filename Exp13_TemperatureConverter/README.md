# Exp 13 - Temperature Converter GUI

## Program

```java
// Tharika sree R
// 2117250020477

import javax.swing.*; import java.awt.*;

public class Task1 {
    static double r(double x) { return Math.round(x * 100.0) / 100.0; }

    public static void main(String[] a) {
        JFrame f = new JFrame("Temperature Converter - Tharika sree R - 2117250020477");
        f.setLayout(new FlowLayout());

        JTextField t = new JTextField(8);
        JButton b1 = new JButton("C to F"), b2 = new JButton("F to C"), b3 = new JButton("Clear");
        JLabel out = new JLabel("Result:");

        b1.addActionListener(e -> {
            String s = t.getText().trim();
            if (s.isEmpty()) { out.setText("Please enter a temperature value."); return; }
            try {
                out.setText("Result: " + r(Double.parseDouble(s) * 9 / 5 + 32) + " \u00B0F");
            } catch (NumberFormatException ex) {
                out.setText("Invalid input! Please enter a numeric value.");
            }
        });

        b2.addActionListener(e -> {
            String s = t.getText().trim();
            if (s.isEmpty()) { out.setText("Please enter a temperature value."); return; }
            try {
                out.setText("Result: " + r((Double.parseDouble(s) - 32) * 5 / 9) + " \u00B0C");
            } catch (NumberFormatException ex) {
                out.setText("Invalid input! Please enter a numeric value.");
            }
        });

        b3.addActionListener(e -> { t.setText(""); out.setText("Result:"); });

        f.add(new JLabel("Temperature:")); f.add(t);
        f.add(b1); f.add(b2); f.add(b3); f.add(out);

        f.setSize(500, 180);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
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
