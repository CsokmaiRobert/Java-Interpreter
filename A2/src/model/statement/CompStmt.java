package model.statement;

import model.exception.MyException;
import model.PrgState;
import model.adt.IMyStack;

public class CompStmt implements IStmt {
    private final IStmt first;
    private final IStmt second;

    public CompStmt(IStmt first, IStmt second) {
        this.first = first;
        this.second = second;
    }

    public PrgState execute(PrgState state) throws MyException {
        IMyStack<IStmt> stk = state.getExeStack();
        stk.push(second);
        stk.push(first);
        return state;
    }

    public String toString() {
        return "(" + first.toString() + ";" + second.toString() + ")";
    }
}