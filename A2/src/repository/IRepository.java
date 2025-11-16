package repository;

import model.exception.MyException;
import model.PrgState;

public interface IRepository {
    PrgState getCrtPrg() throws MyException;
    void logPrgStateExec() throws MyException;

}