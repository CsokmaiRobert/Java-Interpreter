package controller;

import model.PrgState;
import model.adt.IMyStack;
import model.adt.IMyHeap;
import model.exception.MyException;
import model.statement.IStmt;
import model.value.IValue;
import model.value.RefValue;
import repository.IRepository;

import java.util.*;
import java.util.stream.Collectors;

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

        while (prg.isNotCompleted()) {

            oneStep(prg);
            repo.logPrgStateExec();

            Map<Integer, IValue> newHeap =
                    safeGarbageCollector(
                            getAddrFromSymTable(prg.getSymTable().getContent().values()),
                            prg.getHeap().getContent()
                    );

            prg.getHeap().setContent(newHeap);
            repo.logPrgStateExec();

            if (displayFlag) {
                IO.println("After Step:");
                IO.println(prg);
            }
        }

        IO.println("Program finished.");
        IO.println(prg);
    }

    private List<Integer> getAddrFromSymTable(Collection<IValue> symTableValues) {
        return symTableValues.stream()
                .filter(v -> v instanceof RefValue)
                .map(v -> ((RefValue) v).getAddr())
                .collect(Collectors.toList());
    }

    private Map<Integer, IValue> safeGarbageCollector(List<Integer> roots, Map<Integer, IValue> heap) {
        List<Integer> reachable = new ArrayList<>(roots);
        boolean changed = true;

        while (changed) {
            changed = false;

            for (Integer address : heap.keySet()) {
                if (reachable.contains(address)) {
                    IValue value = heap.get(address);

                    if (value instanceof RefValue ref) {
                        int innerAddr = ref.getAddr();
                        if (innerAddr != 0 && !reachable.contains(innerAddr)) {
                            reachable.add(innerAddr);
                            changed = true;
                        }
                    }
                }
            }
        }

        return heap.entrySet().stream()
                .filter(e -> reachable.contains(e.getKey()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }
}
