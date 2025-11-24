package model.statement;

import model.adt.IMyDictionary;
import model.adt.IMyHeap;
import model.exception.MyException;
import model.expression.IExp;
import model.type.IType;
import model.type.RefType;
import model.value.IValue;
import model.value.RefValue;
import model.PrgState;

public class NewStmt implements IStmt {
    private final String varName;
    private final IExp exp;

    public NewStmt(String varName, IExp exp) {
        this.varName = varName;
        this.exp = exp;
    }

    public PrgState execute(PrgState state) throws MyException {
        IMyDictionary<String,IValue> symTable = state.getSymTable();
        IMyHeap<Integer,IValue> heap = state.getHeap();

        if (!symTable.isDefined(varName))
            throw new MyException("Variable " + varName + " is not defined.");

        IValue varVal = symTable.get(varName);
        if (!(varVal.getType() instanceof RefType))
            throw new MyException("Variable " + varName + " is not of RefType.");

        IValue evaluated = exp.eval(symTable, heap);
        IType locationType = ((RefType) varVal.getType()).getInner();
        if (!evaluated.getType().equals(locationType))
            throw new MyException("Type of expression and locationType do not match.");

        int addr = heap.allocate(evaluated);
        RefValue newRef = new RefValue(addr, locationType);
        symTable.update(varName, newRef);

        return null;
    }

    public String toString() { return "new(" + varName + "," + exp.toString() + ")"; }
}
