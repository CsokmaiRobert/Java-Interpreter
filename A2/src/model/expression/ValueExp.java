package model.expression;

import model.adt.IMyDictionary;
import model.adt.IMyHeap;
import model.exception.MyException;
import model.value.IValue;


public class ValueExp implements IExp {
    private final IValue value;

    public ValueExp(IValue value) {
        this.value = value;
    }

    public IValue eval(IMyDictionary<String, IValue> symTable,
                       IMyHeap<Integer, IValue> heap) throws MyException {
        return value;
    }

    public String toString() {
        return value.toString();
    }
}