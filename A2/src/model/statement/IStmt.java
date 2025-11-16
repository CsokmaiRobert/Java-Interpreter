package model.statement;

import model.exception.MyException;
import model.PrgState;

public interface IStmt {
    PrgState execute(PrgState state) throws MyException;
    String toString();
}