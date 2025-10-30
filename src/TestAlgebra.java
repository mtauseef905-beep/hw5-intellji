import binary.*;
import java.util.Random;

public class TestAlgebra {
    private static final Random rand = new Random();

    public static void main(String[] args) {
        double[][] testValues = {
                {3.0, 1.0, 2.0},
                {5.0, 3.0, 6.0}
        };

        for (double[] vals : testValues) {
            System.out.println("When {X0,X1,X2} = {" + vals[0] + "," + vals[1] + "," + vals[2] + "}:");
            Op tree = makeRandomTree();
            double result = tree.eval(vals);
            System.out.println(tree + " = " + result);
            System.out.println();
        }
    }

    private static Op makeRandomTree() {
        Op left = randomTerminal();
        Op right = randomTerminal();
        switch (rand.nextInt(4)) {
            case 0: return new Plus(left, right);
            case 1: return new Minus(left, right);
            case 2: return new Times(left, right);
            default: return new Divide(left, right);
        }
    }

    private static Op randomTerminal() {
        if (rand.nextBoolean()) {
            return new Const(rand.nextInt(20) + 1);
        } else {
            return new Variable(rand.nextInt(3)); // X0, X1, X2
        }
    }
}


