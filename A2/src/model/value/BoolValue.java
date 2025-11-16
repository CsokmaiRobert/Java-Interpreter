package model.value;

import model.type.BoolType;
import model.type.IType;

public class BoolValue implements IValue {
    private final boolean val;

    public BoolValue(boolean v) {
        val = v;
    }

    public boolean getVal() {
        return val;
    }

    public String toString() {
        return String.valueOf(val);
    }

    public IType getType() {
        return new BoolType();
    }
}
