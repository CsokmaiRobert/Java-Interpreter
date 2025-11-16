package view;

import model.PrgState;
import model.adt.*;
import model.exception.MyException;
import model.expression.*;
import model.statement.*;
import model.type.*;
import model.value.*;
import repository.*;
import controller.*;

public class Interpreter {
    static void main() throws MyException {
        // string varf;(varf=test.in;(openRFile(varf);(int varc;(readFile(varf, varc);(Print(varc);closeRFile(varf))))))
        IStmt ex1 = new CompStmt(
                new VarDeclStmt("varf", new StringType()),
                new CompStmt(
                        new AssignStmt("varf", new ValueExp(new StringValue("test.in"))),
                        new CompStmt(
                                new OpenRFile(new VarExp("varf")),
                                new CompStmt(
                                        new VarDeclStmt("varc", new IntType()),
                                        new CompStmt(
                                                new ReadFile(new VarExp("varf"), "varc"),
                                                new CompStmt(
                                                        new PrintStmt(new VarExp("varc")),
                                                        new CompStmt(
                                                                new ReadFile(new VarExp("varf"), "varc"),
                                                                new CompStmt(
                                                                        new PrintStmt(new VarExp("varc")),
                                                                        new CloseRFile(new VarExp("varf"))
                                                                )
                                                        )
                                                )
                                        )
                                )
                        )
                )
        );

        // int a; int b; a=2+3*5; b=a+1; Print(b)
        IStmt ex2 = new CompStmt(
                new VarDeclStmt("a", new IntType()),
                new CompStmt(
                        new VarDeclStmt("b", new IntType()),
                        new CompStmt(
                                new AssignStmt("a", new ArithExp(1,
                                        new ValueExp(new IntValue(2)),
                                        new ArithExp(3,
                                                new ValueExp(new IntValue(3)),
                                                new ValueExp(new IntValue(5))
                                        )
                                )),
                                new CompStmt(
                                        new AssignStmt("b", new ArithExp(1, new VarExp("a"), new ValueExp(new IntValue(1)))),
                                        new PrintStmt(new VarExp("b"))
                                )
                        )
                )
        );

        // bool flag; int v; flag = true; if (flag) then v=2 else v=3; Print(v);
        IStmt ex3 = new CompStmt(
                new VarDeclStmt("flag", new BoolType()),
                new CompStmt(
                        new VarDeclStmt("v", new IntType()),
                        new CompStmt(
                                new AssignStmt("flag", new ValueExp(new BoolValue(true))),
                                new CompStmt(
                                        new IfStmt(new VarExp("flag"),
                                                new AssignStmt("v", new ValueExp(new IntValue(2))),
                                                new AssignStmt("v", new ValueExp(new IntValue(3)))
                                        ),
                                        new PrintStmt(new VarExp("v"))
                                )
                        )
                )
        );
        TextMenu menu = new TextMenu();
        menu.addCommand(new ExitCommand("0", "exit"));

        IMyStack<IStmt> stk1 = new MyStack<>();
        IMyDictionary<String, IValue> symTable1 = new MyDictionary<>();
        IMyList<IValue> out1 = new MyList<>();
        IFileTable fileTable1 = new FileTable();
        PrgState prg1 = new PrgState(stk1, symTable1, out1, fileTable1, ex1);
        IRepository repo1 = new Repository(prg1, "log1.txt");
        Controller ctr1 = new Controller(repo1);
        menu.addCommand(new RunExample("1", ex1.toString(), ctr1));

        IMyStack<IStmt> stk2 = new MyStack<>();
        IMyDictionary<String, IValue> symTable2 = new MyDictionary<>();
        IMyList<IValue> out2 = new MyList<>();
        IFileTable fileTable2 = new FileTable();
        PrgState prg2 = new PrgState(stk2, symTable2, out2, fileTable2, ex2);
        IRepository repo2 = new Repository(prg2, "log2.txt");
        Controller ctr2 = new Controller(repo2);
        menu.addCommand(new RunExample("2", ex2.toString(), ctr2));


        IMyStack<IStmt> stk3 = new MyStack<>();
        IMyDictionary<String, IValue> symTable3 = new MyDictionary<>();
        IMyList<IValue> out3 = new MyList<>();
        IFileTable fileTable3 = new FileTable();
        PrgState prg3 = new PrgState(stk3, symTable3, out3, fileTable3, ex3);
        IRepository repo3 = new Repository(prg3, "log3.txt");
        Controller ctr3 = new Controller(repo3);
        menu.addCommand(new RunExample("3", ex3.toString(), ctr3));

        menu.show();
    }
}
