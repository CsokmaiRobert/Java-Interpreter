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

        // string varf; varf="test.in"; openRFile(varf); int varc; readFile(varf,varc); print(varc); readFile(varf,varc); print(varc); closeRFile(varf);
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

        // int a; int b; a=2+3*5; b=a+1; print(b);
        IStmt ex2 = new CompStmt(
                new VarDeclStmt("a", new IntType()),
                new CompStmt(
                        new VarDeclStmt("b", new IntType()),
                        new CompStmt(
                                new AssignStmt("a",
                                        new ArithExp(1,
                                                new ValueExp(new IntValue(2)),
                                                new ArithExp(3,
                                                        new ValueExp(new IntValue(3)),
                                                        new ValueExp(new IntValue(5))
                                                )
                                        )
                                ),
                                new CompStmt(
                                        new AssignStmt("b",
                                                new ArithExp(1,
                                                        new VarExp("a"),
                                                        new ValueExp(new IntValue(1))
                                                )
                                        ),
                                        new PrintStmt(new VarExp("b"))
                                )
                        )
                )
        );

        // bool flag; int v; flag=true; if(flag) then v=2 else v=3; print(v);
        IStmt ex3 = new CompStmt(
                new VarDeclStmt("flag", new BoolType()),
                new CompStmt(
                        new VarDeclStmt("v", new IntType()),
                        new CompStmt(
                                new AssignStmt("flag", new ValueExp(new BoolValue(true))),
                                new CompStmt(
                                        new IfStmt(
                                                new VarExp("flag"),
                                                new AssignStmt("v", new ValueExp(new IntValue(2))),
                                                new AssignStmt("v", new ValueExp(new IntValue(3)))
                                        ),
                                        new PrintStmt(new VarExp("v"))
                                )
                        )
                )
        );

        // int a; int b; a=5; b=10; NOP; if ((a<b) and (a!=0)) then print(1) else print(0);
        IStmt ex4 = new CompStmt(
                new VarDeclStmt("a", new IntType()),
                new CompStmt(
                        new VarDeclStmt("b", new IntType()),
                        new CompStmt(
                                new AssignStmt("a", new ValueExp(new IntValue(5))),
                                new CompStmt(
                                        new AssignStmt("b", new ValueExp(new IntValue(10))),
                                        new CompStmt(
                                                new NopStmt(),
                                                new IfStmt(
                                                        new LogicExp(
                                                                "and",
                                                                new RelationalExp(
                                                                        new VarExp("a"), new VarExp("b"), "<"
                                                                ),
                                                                new RelationalExp(
                                                                        new VarExp("a"), new ValueExp(new IntValue(0)), "!="
                                                                )
                                                        ),
                                                        new PrintStmt(new ValueExp(new IntValue(1))),
                                                        new PrintStmt(new ValueExp(new IntValue(0)))
                                                )
                                        )
                                )
                        )
                )
        );

        // ref int v; new(v,20); print(rH(v));
        IStmt ex5 = new CompStmt(
                new VarDeclStmt("v", new RefType(new IntType())),
                new CompStmt(
                        new NewStmt("v", new ValueExp(new IntValue(20))),
                        new PrintStmt(new ReadHeapExp(new VarExp("v")))
                )
        );

        // ref int v; new(v,20); print(rH(v)); wH(v,30); print(rH(v)+5);
        IStmt ex6 = new CompStmt(
                new VarDeclStmt("v", new RefType(new IntType())),
                new CompStmt(
                        new NewStmt("v", new ValueExp(new IntValue(20))),
                        new CompStmt(
                                new PrintStmt(new ReadHeapExp(new VarExp("v"))),
                                new CompStmt(
                                        new WriteHeapStmt("v", new ValueExp(new IntValue(30))),
                                        new PrintStmt(
                                                new ArithExp(1,
                                                        new ReadHeapExp(new VarExp("v")),
                                                        new ValueExp(new IntValue(5))
                                                )
                                        )
                                )
                        )
                )
        );

        // ref int v; ref ref int a; new(v,20); new(a,v); print(rH(v)); print(rH(rH(a))+5);
        IStmt ex7 = new CompStmt(
                new VarDeclStmt("v", new RefType(new IntType())),
                new CompStmt(
                        new VarDeclStmt("a", new RefType(new RefType(new IntType()))),
                        new CompStmt(
                                new NewStmt("v", new ValueExp(new IntValue(20))),
                                new CompStmt(
                                        new NewStmt("a", new VarExp("v")),
                                        new CompStmt(
                                                new PrintStmt(new ReadHeapExp(new VarExp("v"))),
                                                new PrintStmt(
                                                        new ArithExp(1,
                                                                new ReadHeapExp(
                                                                        new ReadHeapExp(new VarExp("a"))
                                                                ),
                                                                new ValueExp(new IntValue(5))
                                                        )
                                                )
                                        )
                                )
                        )
                )
        );

        // int v; v=4; while(v > 0) { print(v); v = v - 1; } print(v);
        IStmt ex8 = new CompStmt(
                new VarDeclStmt("v", new IntType()),
                new CompStmt(
                        new AssignStmt("v", new ValueExp(new IntValue(4))),
                        new CompStmt(
                                new WhileStmt(
                                        new RelationalExp(
                                                new VarExp("v"),
                                                new ValueExp(new IntValue(0)),
                                                ">"
                                        ),
                                        new CompStmt(
                                                new PrintStmt(new VarExp("v")),
                                                new AssignStmt("v",
                                                        new ArithExp(2,
                                                                new VarExp("v"),
                                                                new ValueExp(new IntValue(1))
                                                        )
                                                )
                                        )
                                ),
                                new PrintStmt(new VarExp("v"))
                        )
                )
        );

        // Ref int v; Ref int a; new(v, 20); new(a, 30); v = a; print(rH(v));
        IStmt ex9 = new CompStmt(
                new VarDeclStmt("v", new RefType(new IntType())),
                new CompStmt(
                        new VarDeclStmt("a", new RefType(new IntType())),
                        new CompStmt(
                                new NewStmt("v", new ValueExp(new IntValue(20))),
                                new CompStmt(
                                        new NewStmt("a", new ValueExp(new IntValue(30))),
                                        new CompStmt(
                                                new AssignStmt("v", new VarExp("a")),
                                                new PrintStmt(new ReadHeapExp(new VarExp("v")))
                                        )
                                )
                        )
                )
        );

        // ---------------- MENU -------------------

        TextMenu menu = new TextMenu();
        menu.addCommand(new ExitCommand("0", "exit"));

        addExampleToMenu(menu, "1", ex1, "log1.txt");
        addExampleToMenu(menu, "2", ex2, "log2.txt");
        addExampleToMenu(menu, "3", ex3, "log3.txt");
        addExampleToMenu(menu, "4", ex4, "log4.txt");
        addExampleToMenu(menu, "5", ex5, "log5.txt");
        addExampleToMenu(menu, "6", ex6, "log6.txt");
        addExampleToMenu(menu, "7", ex7, "log7.txt");
        addExampleToMenu(menu, "8", ex8, "log8.txt");
        addExampleToMenu(menu, "9", ex9, "log9.txt");

        menu.show();
    }

    private static void addExampleToMenu(TextMenu menu, String key, IStmt ex, String logFile) {
        IMyStack<IStmt> stk = new MyStack<>();
        IMyDictionary<String, IValue> sym = new MyDictionary<>();
        IMyList<IValue> out = new MyList<>();
        IFileTable ft = new FileTable();
        IMyHeap heap = new MyHeap();

        PrgState prg = new PrgState(stk, sym, out, ft, heap, ex);
        IRepository repo = new Repository(prg, logFile);
        Controller ctr = new Controller(repo);

        menu.addCommand(new RunExample(key, ex.toString(), ctr));
    }
}
