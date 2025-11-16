package model.value;

import model.type.IntType;
import model.type.IType;

public class IntValue implements IValue {
    private final int val;

    public IntValue(int v) {
        val = v;
    }

    public int getVal() {
        return val;
    }

    public String toString() {
        return String.valueOf(val);
    }

    public IType getType() {
        return new IntType();
    }
}
