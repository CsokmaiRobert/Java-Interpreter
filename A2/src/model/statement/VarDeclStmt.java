package model.statement;

import model.exception.MyException;
import model.PrgState;
import model.adt.IMyDictionary;
import model.type.*;
import model.value.*;

public class VarDeclStmt implements IStmt {
    private final String name;
    private final IType typ;

    public VarDeclStmt(String name, IType typ) {
        this.name = name;
        this.typ = typ;
    }

    public PrgState execute(PrgState state) throws MyException {
        IMyDictionary<String, IValue> tbl = state.getSymTable();

        if (tbl.isDefined(name)) {
            throw new MyException("Variable " + name + " is already declared.");
        }

        IValue defaultValue = typ.defaultValue();
        tbl.put(name, defaultValue);

        return state;
    }

    public String toString() {
        return typ.toString() + " " + name;
    }
}