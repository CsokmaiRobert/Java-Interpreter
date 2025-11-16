package model.type;

import model.value.IValue;
import model.value.StringValue;

public class StringType implements IType {
    public IValue defaultValue() { return new StringValue(""); }

    public boolean equals(Object another) { return another instanceof StringType; }

    public String toString() { return "string"; }
}
