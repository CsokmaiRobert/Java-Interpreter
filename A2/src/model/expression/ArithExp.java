package model.expression;
import model.adt.IMyDictionary;
import model.adt.IMyHeap;
import model.exception.MyException;
import model.value.*;
import model.type.IntType;

public class ArithExp implements IExp {
    private final IExp e1, e2;
    private final int operator;

    public ArithExp(int operator, IExp e1, IExp e2) {
        this.operator = operator; //1-plus, 2-minus, 3-star, 4-divide
        this.e1 = e1;
        this.e2 = e2;
    }

    public IValue eval(IMyDictionary<String, IValue> tbl, IMyHeap<Integer, IValue> heap) throws MyException {
        IValue v1 = e1.eval(tbl, heap);
        if (!v1.getType().equals(new IntType()))
            throw new MyException("First operand not int!");
        IValue v2 = e2.eval(tbl, heap);
        if (!v2.getType().equals(new IntType()))
            throw new MyException("Second operand not int!");

        int n1 = ((IntValue)v1).getVal();
        int n2 = ((IntValue)v2).getVal();
        return switch (operator) {
            case 1 -> new IntValue(n1 + n2);
            case 2 -> new IntValue(n1 - n2);
            case 3 -> new IntValue(n1 * n2);
            case 4 -> {
                if (n2 == 0) throw new MyException("Division by zero!");
                yield new IntValue(n1 / n2);
            }
            default -> throw new MyException("Invalid operator!");
        };
    }

    public String toString() {
        return switch (operator) {
            case 1 -> e1 + "+" + e2;
            case 2 -> e1 + "-" + e2;
            case 3 -> e1 + "*" + e2;
            case 4 -> e1 + "/" + e2;
            default -> "Invalid operator";
        };
    }
}
