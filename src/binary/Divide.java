package binary;

public class Divide implements BinOp {
    private final Op left, right;

    public Divide(Op left, Op right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public double eval(double[] values) {
        return left.eval(values) / right.eval(values);
    }

    @Override
    public Op getLeft() {
        return left;
    }

    @Override
    public Op getRight() {
        return right;
    }

    @Override
    public String toString() {
        return "(" + left + " / " + right + ")";
    }
}

