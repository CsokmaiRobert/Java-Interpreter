package controller;

import model.exception.MyException;
import model.PrgState;
import model.adt.IMyStack;
import model.statement.IStmt;
import repository.IRepository;

public class Controller {
    private final IRepository repo;
    private boolean displayFlag = true;

    public Controller(IRepository repo) {
        this.repo = repo;
    }

    public void oneStep(PrgState state) throws MyException {
        IMyStack<IStmt> stk = state.getExeStack();
        if (stk.isEmpty()) {
            throw new MyException("Program state stack is empty.");
        }
        IStmt crtStmt = stk.pop();
        crtStmt.execute(state);
    }

    public void allStep() throws MyException {
        PrgState prg = repo.getCrtPrg();

        repo.logPrgStateExec();

        if (displayFlag) {
            IO.println("Initial State:");
            IO.println(prg);
        }

        while (prg.isNotCompleted()) {
            oneStep(prg);

            repo.logPrgStateExec();

            if (displayFlag) {
                IO.println("After Step:");
                IO.println(prg);
            }
        }

        if (!displayFlag) {
            IO.println("Final State:");
            IO.println(prg);
        }
    }
}
