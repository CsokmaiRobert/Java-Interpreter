package model.value;

import model.type.IType;
import model.type.RefType;

public class RefValue implements IValue {
    private final int address;
    private final IType locationType;

    public RefValue(int address, IType locationType) {
        this.address = address;
        this.locationType = locationType;
    }

    public int getAddr() {
        return address;
    }

    public IType getLocationType() {
        return locationType;
    }

    public IType getType() {
        return new RefType(locationType);
    }

    public String toString() {
        return "(" + address + ", " + locationType.toString() + ")";
    }
}
