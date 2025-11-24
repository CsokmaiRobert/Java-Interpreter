package model.statement;

import model.exception.MyException;
import model.PrgState;
import model.adt.IMyStack;
import model.expression.IExp;
import model.type.BoolType;
import model.value.BoolValue;
import model.value.IValue;

public class IfStmt implements IStmt {
    private final IExp exp;
    private final IStmt thenS;
    private final IStmt elseS;

    public IfStmt(IExp e, IStmt t, IStmt el) {
        exp = e;
        thenS = t;
        elseS = el;
    }

    public PrgState execute(PrgState state) throws MyException {
        IValue cond = exp.eval(state.getSymTable(), state.getHeap());
        IMyStack<IStmt> stack = state.getExeStack();

        if (!cond.getType().equals(new BoolType())) {
            throw new MyException("Expression is not a boolean.");
        }

        BoolValue bCond = (BoolValue) cond;
        if (bCond.getVal()) {
            stack.push(thenS);
        } else {
            stack.push(elseS);
        }

        return state;
    }

    public String toString() {
        return "(IF(" + exp.toString() + ") THEN(" + thenS.toString() + ")ELSE(" + elseS.toString() + "))";
    }
}