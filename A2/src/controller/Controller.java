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
            System.out.println("Initial State:");
            System.out.println(prg);
        }

        while (prg.isNotCompleted()) {
            oneStep(prg);

            repo.logPrgStateExec();

            if (displayFlag) {
                System.out.println("After Step:");
                System.out.println(prg);
            }
        }

        if (!displayFlag) {
            System.out.println("Final State:");
            System.out.println(prg);
        }
    }
}
