package model.statement;

import model.PrgState;
import model.exception.MyException;
import model.value.IValue;
import model.value.IntValue;
import model.value.StringValue;
import model.adt.IFileTable;
import model.adt.IMyDictionary;
import model.expression.IExp;

import java.io.BufferedReader;
import java.io.IOException;

public class ReadFile implements IStmt {
    private final IExp exp;
    private final String varName;

    public ReadFile(IExp exp, String varName) {
        this.exp = exp;
        this.varName = varName;
    }

    public PrgState execute(PrgState state) throws MyException {
        IValue val = exp.eval(state.getSymTable(), state.getHeap());
        if (!(val instanceof StringValue fileName))
            throw new MyException("ReadFile: expression is not a string.");

        IFileTable fileTable = state.getFileTable();

        if (!fileTable.isDefined(fileName))
            throw new MyException("ReadFile: file not opened: " + fileName.getVal());

        BufferedReader br = fileTable.get(fileName);

        int intValue;
        try {
            String line = br.readLine();
            if (line == null)
                intValue = 0;
            else
                intValue = Integer.parseInt(line);
        } catch (IOException e) {
            throw new MyException("ReadFile: error reading file: " + e.getMessage());
        } catch (NumberFormatException e) {
            throw new MyException("ReadFile: invalid integer format in file.");
        }

        IMyDictionary<String, IValue> symTable = state.getSymTable();
        symTable.update(varName, new IntValue(intValue));

        return state;
    }

    public String toString() {
        return "readFile(" + exp + ", " + varName + ")";
    }
}
