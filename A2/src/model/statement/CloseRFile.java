package model.statement;

import model.PrgState;
import model.exception.MyException;
import model.value.IValue;
import model.value.StringValue;
import model.adt.IFileTable;
import model.expression.IExp;

import java.io.BufferedReader;
import java.io.IOException;

public class CloseRFile implements IStmt {
    private final IExp exp;

    public CloseRFile(IExp exp) {
        this.exp = exp;
    }

    public PrgState execute(PrgState state) throws MyException {
        IValue val = exp.eval(state.getSymTable(), state.getHeap());
        if (!(val instanceof StringValue fileName))
            throw new MyException("CloseRFile: expression is not a string.");

        IFileTable fileTable = state.getFileTable();

        if (!fileTable.isDefined(fileName))
            throw new MyException("CloseRFile: file not opened: " + fileName.getVal());

        BufferedReader br = fileTable.get(fileName);

        try {
            br.close();
        } catch (IOException e) {
            throw new MyException("CloseRFile: error closing file: " + e.getMessage());
        }

        fileTable.remove(fileName);

        return state;
    }

    public String toString() {
        return "closeRFile(" + exp + ")";
    }
}
