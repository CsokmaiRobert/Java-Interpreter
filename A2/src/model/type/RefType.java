package model.type;

import model.value.IValue;
import model.value.RefValue;

public class RefType implements IType {
    private final IType inner;

    public RefType(IType inner) {
        this.inner = inner;
    }

    public IType getInner() {
        return inner;
    }

    public IValue defaultValue() {
        return new RefValue(0, inner);
    }

    public boolean equals(Object other) {
        if (other instanceof RefType)
            return inner.equals(((RefType) other).getInner());
        return false;
    }

    public String toString() {
        return "Ref(" + inner.toString() + ")";
    }
}
