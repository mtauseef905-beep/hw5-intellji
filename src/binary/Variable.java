package binary;

public class Variable implements UnOp {
    private final int index;

    public Variable(int index) {
        this.index = index;
    }

    @Override
    public double eval(double[] values) {
        if (index >= 0 && index < values.length) {
            return values[index];
        } else {
            throw new IllegalArgumentException("Invalid variable index: " + index);
        }
    }

    @Override
    public String toString() {
        return "X" + index;
    }
}


