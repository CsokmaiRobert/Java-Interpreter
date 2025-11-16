package model.expression;

import model.exception.MyException;
import model.adt.IMyDictionary;
import model.value.IValue;

public class VarExp implements IExp {
    private final String id;

    public VarExp(String id) {
        this.id = id;
    }

    public IValue eval(IMyDictionary<String, IValue> tbl) throws MyException {
        return tbl.get(id);
    }

    public String toString() {
        return id;
    }
}