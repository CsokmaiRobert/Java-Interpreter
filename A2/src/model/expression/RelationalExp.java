package model.expression;

import model.exception.MyException;
import model.adt.IMyDictionary;
import model.adt.IMyHeap;
import model.type.IntType;
import model.value.IValue;
import model.value.IntValue;
import model.value.BoolValue;

public class RelationalExp implements IExp {
    private final IExp e1;
    private final IExp e2;
    private final String operator; // "<", "<=", "==", "!=", ">", ">="

    public RelationalExp(IExp e1, IExp e2, String operator) {
        this.e1 = e1;
        this.e2 = e2;
        this.operator = operator;
    }

    public IValue eval(IMyDictionary<String, IValue> tbl, IMyHeap<Integer, IValue> heap) throws MyException {
        IValue v1 = e1.eval(tbl, heap);
        IValue v2 = e2.eval(tbl, heap);

        if (!v1.getType().equals(new IntType()))
            throw new MyException("First operand is not an integer.");
        if (!v2.getType().equals(new IntType()))
            throw new MyException("Second operand is not an integer.");

        int n1 = ((IntValue) v1).getVal();
        int n2 = ((IntValue) v2).getVal();

        return switch (operator) {
            case "<"  -> new BoolValue(n1 < n2);
            case "<=" -> new BoolValue(n1 <= n2);
            case "==" -> new BoolValue(n1 == n2);
            case "!=" -> new BoolValue(n1 != n2);
            case ">"  -> new BoolValue(n1 > n2);
            case ">=" -> new BoolValue(n1 >= n2);
            default   -> throw new MyException("Invalid relational operator: " + operator);
        };
    }

    public String toString() {
        return e1.toString() + " " + operator + " " + e2.toString();
    }
}
