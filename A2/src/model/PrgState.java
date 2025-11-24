package model;

import model.exception.MyException;
import model.adt.*;
import model.statement.IStmt;
import model.value.IValue;

public class PrgState {
    private final IMyStack<IStmt> exeStack;
    private final IMyDictionary<String, IValue> symTable;
    private final IMyList<IValue> out;
    private final IFileTable fileTable;
    private final IMyHeap<Integer,IValue> heap;

    public PrgState(IMyStack<IStmt> stk, IMyDictionary<String, IValue> symtbl, IMyList<IValue> out,
                    IFileTable fileTable, IMyHeap<Integer, IValue> heap, IStmt prg) {
        this.exeStack = stk;
        this.symTable = symtbl;
        this.out = out;
        this.heap = heap;
        this.exeStack.push(prg);
        this.fileTable = fileTable;
    }

    public IMyStack<IStmt> getExeStack() {
        return exeStack;
    }

    public IMyDictionary<String, IValue> getSymTable() {
        return symTable;
    }

    public IMyList<IValue> getOut() {
        return out;
    }

    public IFileTable getFileTable() {
        return fileTable;
    }

    public IMyHeap<Integer,IValue> getHeap() { return heap; }

    public boolean isNotCompleted() {
        return !exeStack.isEmpty();
    }

    public String toString() {
        return "\n*** Program State ***" +
                "\nExecution Stack: " + exeStack +
                "\nSymbol Table: " + symTable +
                "\nOutput List: " + out.getList() +
                "\nFile Table: " + fileTable.getContent() +
                "\nHeap: " + heap.getContent() +
                "\n";
    }
}