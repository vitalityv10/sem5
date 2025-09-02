package intelect;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Arrays;

public class PerceptronGUI extends JFrame {
    private BinaryPerceptron perceptron;
    private JTable table;
    private DefaultTableModel tableModel;

    public PerceptronGUI() {
        setTitle("Binary Perceptron Training");
        setSize(1000, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        String[] columnNames = {"w1", "w2", "w3", "θ", "X", "a", "Y", "T", "δ", "Δw1", "Δw2", "Δw3", "Δθ"};
        tableModel = new DefaultTableModel(columnNames, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton trainButton = new JButton("Навчати");
        add(trainButton, BorderLayout.SOUTH);

        perceptron = new BinaryPerceptron(1, 0.05, 0.1, 0.3);

        int[][] inputs = {
                {0, 0, 0},
                {0, 0, 1},
                {0, 1, 0},
                {0, 1, 1},
                {1, 0, 0},
                {1, 0, 1},
                {1, 1, 0},
                {1, 1, 1}
        };

        int[] targets = {1, 1, 1, 1, 0, 1, 1, 1};

        trainButton.addActionListener(e -> {
            tableModel.setRowCount(0); // очистити таблицю
            boolean allCorrect;
            int epoch = 0;
            do {
                allCorrect = true;
                for (int i = 0; i < inputs.length; i++) {
                    TrainResult result = perceptron.trainWithResult(inputs[i], targets[i]);
                    if (!result.correct) allCorrect = false;

                    // Додаємо рядок у таблицю
                    tableModel.addRow(new Object[]{
                            result.weights[0],
                            result.weights[1],
                            result.weights[2],
                            result.theta,
                            Arrays.toString(result.x),
                            result.a,
                            result.y,
                            result.t,
                            result.delta,
                            result.deltaW[0],
                            result.deltaW[1],
                            result.deltaW[2],
                            result.deltaTheta
                    });
                }
                epoch++;
            } while (!allCorrect && epoch < 1000);
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PerceptronGUI().setVisible(true));
    }
}

class TrainResult {
    double[] weights;
    double theta;
    int[] x;
    double a;
    int y;
    int t;
    int delta;
    double[] deltaW;
    double deltaTheta;
    boolean correct;
}

