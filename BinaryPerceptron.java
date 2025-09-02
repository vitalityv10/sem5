package intelect;

import java.util.Arrays;

public class BinaryPerceptron {
    private double[] weights; // w1, w2, w3
    private double theta;     // поріг
    private double eta;       // коефіцієнт навчання

    public BinaryPerceptron(double theta, double... weights) {
        this.weights = weights;
        this.theta = theta;
        this.eta = Math.random() < 0.5 ? 0.05 : 0.1;
        System.out.println("Коефіцієнт навчання η = " + this.eta);
    }

    private int activate(double sum) {
        return sum > theta ? 1 : 0;
    }

    public int predict(int[] x) {
        double a = 0.0;
        for (int i = 0; i < weights.length; i++) {
            a += weights[i] * x[i];
        }
        return activate(a);
    }

    public boolean train(int[] x, int target) {
        double a = 0.0;
        for (int i = 0; i < weights.length; i++) {
            a += weights[i] * x[i];
        }

        int y = activate(a);
        int delta = target - y;

        System.out.println(Arrays.toString(weights) + "  θ=" + theta);
        System.out.print("  X=" + Arrays.toString(x));
        System.out.print("  a=" + a + "  Y=" + y + "  T=" + target);
        System.out.print("  δ=" + delta);

        for (int i = 0; i < weights.length; i++) {
            double dWi = eta * delta * x[i];
            weights[i] += dWi;
            System.out.print("  Δw" + (i + 1) + "=" + dWi);
        }

        double dTheta = -eta * delta;
        theta += dTheta;
        System.out.println("  Δθ=" + dTheta);

        return delta == 0;
    }

    public static void main(String[] args) {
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

        // Створюємо перцептрон: поріг 1, початкові ваги
        BinaryPerceptron p = new BinaryPerceptron(1, 0.05, 0.1, 0.3);

        boolean allCorrect;
        int epoch = 0;
        do {
            allCorrect = true;
            System.out.println("===  " + (++epoch) + " ===");
            for (int i = 0; i < inputs.length; i++) {
                boolean correct = p.train(inputs[i], targets[i]);
                if (!correct) allCorrect = false;
            }
        } while (!allCorrect && epoch < 50);
    }

    public TrainResult trainWithResult(int[] x, int target) {
        double a = 0.0;
        for (int i = 0; i < weights.length; i++) {
            a += weights[i] * x[i];
        }

        int y = activate(a);
        int delta = target - y;

        double[] deltaW = new double[weights.length];
        for (int i = 0; i < weights.length; i++) {
            deltaW[i] = eta * delta * x[i];
            weights[i] += deltaW[i];
        }

        double dTheta = -eta * delta;
        theta += dTheta;

        TrainResult result = new TrainResult();
        result.weights = Arrays.copyOf(weights, weights.length);
        result.theta = theta;
        result.x = Arrays.copyOf(x, x.length);
        result.a = a;
        result.y = y;
        result.t = target;
        result.delta = delta;
        result.deltaW = deltaW;
        result.deltaTheta = dTheta;
        result.correct = (delta == 0);

        return result;
    }

}
