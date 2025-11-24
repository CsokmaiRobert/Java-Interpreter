package model.statement;

import model.adt.IMyDictionary;
import model.adt.IMyHeap;
import model.exception.MyException;
import model.expression.IExp;
import model.PrgState;
import model.type.IType;
import model.value.IValue;
import model.value.RefValue;
import model.type.RefType;

public class WriteHeapStmt implements IStmt {
    private final String varName;
    private final IExp exp;

    public WriteHeapStmt(String varName, IExp exp) {
        this.varName = varName;
        this.exp = exp;
    }

    public PrgState execute(PrgState state) throws MyException {
        IMyDictionary<String,IValue> symTable = state.getSymTable();
        IMyHeap<Integer,IValue> heap = state.getHeap();

        if (!symTable.isDefined(varName)) throw new MyException("Variable not defined: " + varName);
        IValue varVal = symTable.get(varName);
        if (!(varVal instanceof RefValue)) throw new MyException(varName + " is not RefValue.");

        int addr = ((RefValue) varVal).getAddr();
        if (!heap.containsKey(addr)) throw new MyException("Invalid heap address: " + addr);

        IValue evaluated = exp.eval(symTable, heap);
        IType locationType = ((RefType) varVal.getType()).getInner();
        if (!evaluated.getType().equals(locationType))
            throw new MyException("Type mismatch in write heap.");

        heap.write(addr, evaluated);
        return null;
    }

    public String toString() { return "wH(" + varName + "," + exp.toString() + ")"; }
}
