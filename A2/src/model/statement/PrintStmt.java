package model.statement;

import model.exception.MyException;
import model.PrgState;
import model.adt.IMyList;
import model.expression.IExp;
import model.value.IValue;

public class PrintStmt implements IStmt {
    private final IExp exp;

    public PrintStmt(IExp exp) {
        this.exp = exp;
    }

    public PrgState execute(PrgState state) throws MyException {
        IMyList<IValue> out = state.getOut();
        IValue val = exp.eval(state.getSymTable(), state.getHeap());
        out.add(val);
        return state;
    }

    public String toString() {
        return "Print(" + exp.toString() + ")";
    }
}