package model.statement;

import model.exception.MyException;
import model.PrgState;
import model.adt.IMyDictionary;
import model.expression.IExp;
import model.value.IValue;

public class AssignStmt implements IStmt {
    private final String id;
    private final IExp exp;

    public AssignStmt(String id, IExp exp) {
        this.id = id;
        this.exp = exp;
    }

    public PrgState execute(PrgState state) throws MyException {
        IMyDictionary<String, IValue> tbl = state.getSymTable();

        if (tbl.isDefined(id)) {
            IValue val = exp.eval(tbl, state.getHeap());
            IValue idVal = tbl.get(id);

            if (val.getType().equals(idVal.getType())) {
                tbl.update(id, val);
            } else {
                throw new MyException("Declared type of variable " + id + " and type do not match.");
            }
        } else {
            throw new MyException("The variable " + id + " was not declared.");
        }

        return state;
    }

    public String toString() {
        return id + "=" + exp.toString();
    }
}