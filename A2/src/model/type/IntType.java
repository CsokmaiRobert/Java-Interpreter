package model.type;

import model.value.IValue;
import model.value.IntValue;

public class IntType implements IType {
    public IValue defaultValue() { return new IntValue(0); }

    public boolean equals(Object other) {
        return other instanceof IntType;
    }

    public String toString() {
        return "int";
    }
}
