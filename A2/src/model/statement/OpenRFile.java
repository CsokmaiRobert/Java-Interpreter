package model.statement;

import model.PrgState;
import model.exception.MyException;
import model.value.IValue;
import model.value.StringValue;
import model.adt.IFileTable;
import model.expression.IExp;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class OpenRFile implements IStmt {
    private final IExp exp;

    public OpenRFile(IExp exp) {
        this.exp = exp;
    }

    public PrgState execute(PrgState state) throws MyException {
        IValue val = exp.eval(state.getSymTable(), state.getHeap());
        if (!(val instanceof StringValue fileName))
            throw new MyException("OpenRFile: expression is not a string.");

        IFileTable fileTable = state.getFileTable();

        if (fileTable.isDefined(fileName))
            throw new MyException("OpenRFile: file already opened: " + fileName.getVal());

        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName.getVal()));
            fileTable.add(fileName, br);
        } catch (IOException e) {
            throw new MyException("OpenRFile: cannot open file: " + e.getMessage());
        }

        return state;
    }

    public String toString() {
        return "openRFile(" + exp + ")";
    }
}
