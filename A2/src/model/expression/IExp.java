package model.expression;

import model.exception.MyException;
import model.adt.IMyDictionary;
import model.adt.IMyHeap;
import model.value.IValue;


public interface IExp {
    IValue eval(IMyDictionary<String,IValue> tbl, IMyHeap<Integer,IValue> hp) throws MyException;
    String toString();
}
