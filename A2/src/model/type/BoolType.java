package model.type;

import model.value.BoolValue;
import model.value.IValue;

public class BoolType implements IType {
    public IValue defaultValue() { return new BoolValue(false); }

    public boolean equals(Object other) {
        return other instanceof BoolType;
    }

    public String toString() {
        return "bool";
    }
}
