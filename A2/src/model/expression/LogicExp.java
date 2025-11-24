package model.expression;

import model.exception.MyException;
import model.adt.IMyDictionary;
import model.adt.IMyHeap;
import model.type.BoolType;
import model.value.BoolValue;
import model.value.IValue;

public class LogicExp implements IExp {
    private final IExp e1;
    private final IExp e2;
    private final String operator; // "and", "or"

    public LogicExp(String operator, IExp e1, IExp e2) {
        this.e1 = e1;
        this.e2 = e2;
        this.operator = operator;
    }

    public IValue eval(IMyDictionary<String, IValue> tbl, IMyHeap<Integer, IValue> heap) throws MyException {
        IValue v1, v2;
        v1 = e1.eval(tbl, heap);
        if (v1.getType().equals(new BoolType())) {
            v2 = e2.eval(tbl, heap);
            if (v2.getType().equals(new BoolType())) {
                BoolValue b1 = (BoolValue) v1;
                BoolValue b2 = (BoolValue) v2;
                boolean n1 = b1.getVal();
                boolean n2 = b2.getVal();

                return switch (operator) {
                    case "and" -> new BoolValue(n1 && n2);
                    case "or" -> new BoolValue(n1 || n2);
                    default -> throw new MyException("Invalid operator!");
                };
            } else {
                throw new MyException("Second operand is not a boolean");
            }
        } else {
            throw new MyException("First operand is not a boolean");
        }
    }

    public String toString() {
        return e1.toString() + " " + operator + " " + e2.toString();
    }
}