package Module_3.Week_4.Lambda.Task2;

import Module_3.Week_4.Lambda.Task1.Operator;

public class SubtractOperation {
    int getSubtraction(int a, int b){
        Operator operator = (s1, s2) -> s1 - s2;
        return operator.toOperate(a, b);
    }
}
