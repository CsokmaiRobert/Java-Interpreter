package model.expression;

import model.adt.IMyDictionary;
import model.adt.IMyHeap;
import model.exception.MyException;
import model.value.IValue;
import model.value.RefValue;
import model.value.IValue;

public class ReadHeapExp implements IExp {
    private final IExp exp;

    public ReadHeapExp(IExp exp) { this.exp = exp; }

    public IValue eval(IMyDictionary<String,IValue> tbl, IMyHeap<Integer,IValue> hp) throws MyException {
        IValue v = exp.eval(tbl, hp);
        if (!(v instanceof RefValue)) throw new MyException("rH argument is not a RefValue.");
        int addr = ((RefValue) v).getAddr();
        if (!hp.containsKey(addr)) throw new MyException("Address not found in heap: " + addr);
        return hp.read(addr);
    }

    public String toString() { return "rH(" + exp.toString() + ")"; }
}
