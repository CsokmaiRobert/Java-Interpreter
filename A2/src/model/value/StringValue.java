package model.value;

import model.type.IType;
import model.type.StringType;

public class StringValue implements IValue {
    private final String val;

    public StringValue(String val) {
        this.val = val;
    }

    public String getVal() {
        return val;
    }

    public IType getType() {
        return new StringType();
    }

    public boolean equals(Object another) {
        if (!(another instanceof StringValue)) return false;
        return this.val.equals(((StringValue) another).val);
    }

    public String toString() {
        return val;
    }
}
