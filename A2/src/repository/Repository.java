package repository;

import model.exception.MyException;
import model.PrgState;
import java.util.List;
import java.util.ArrayList;
import java.io.PrintWriter;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Repository implements IRepository {
    private final List<PrgState> programStates;
    private final String logFilePath;

    public Repository(PrgState prg, String logFilePath) {
        this.logFilePath = logFilePath;
        this.programStates = new ArrayList<>();
        this.programStates.add(prg);
    }

    public PrgState getCrtPrg() throws MyException {
        if (programStates.isEmpty()) {
            throw new MyException("No program states in repository.");
        }
        return programStates.getFirst();
    }

    public void logPrgStateExec() throws MyException {
        try (PrintWriter logFile = new PrintWriter(new BufferedWriter(new FileWriter(logFilePath, true)))) {
            PrgState prg = getCrtPrg();

            logFile.println("=== Execution Stack ===");
            prg.getExeStack().getStack().forEach(s -> logFile.println(s.toString()));

            logFile.println("=== Symbol Table ===");
            prg.getSymTable().getContent().forEach((k, v) -> logFile.println(k + " --> " + v));

            logFile.println("=== Output ===");
            prg.getOut().getList().forEach(logFile::println);

            logFile.println("=== File Table ===");
            prg.getFileTable().getContent().forEach((k, v) -> logFile.println(k.getVal()));

            logFile.println("=== Heap ===");
            prg.getHeap().getContent().forEach((k,v) -> logFile.println(k + " -> " + v.toString()));


            logFile.println("====================================\n");

        } catch (IOException e) {
            throw new MyException("Error writing to log file: " + e.getMessage());
        }
    }
}