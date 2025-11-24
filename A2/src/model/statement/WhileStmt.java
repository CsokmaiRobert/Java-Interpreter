package model.statement;

import model.PrgState;
import model.adt.IMyStack;
import model.adt.IMyDictionary;
import model.adt.IMyHeap;
import model.exception.MyException;
import model.expression.IExp;
import model.value.BoolValue;
import model.value.IValue;

public class WhileStmt implements IStmt {
    private final IExp exp;
    private final IStmt stmt;

    public WhileStmt(IExp exp, IStmt stmt) { this.exp = exp; this.stmt = stmt; }

    public PrgState execute(PrgState state) throws MyException {
        IValue v = exp.eval(state.getSymTable(), state.getHeap());
        if (!(v instanceof BoolValue)) throw new MyException("Condition is not a boolean.");
        boolean cond = ((BoolValue) v).getVal();
        IMyStack<IStmt> stk = state.getExeStack();
        if (cond) {
            stk.push(this);
            stk.push(stmt);
        }
        return null;
    }

    public String toString() { return "while(" + exp.toString() + ") " + stmt.toString(); }
}
