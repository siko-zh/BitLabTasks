package Module_3.Week_4.Lambda.Task4;

import Module_3.Week_4.Lambda.Task1.Operator;

public class PowerOperation {
    int getPower(int a, int b) {
        Operator operator = (s1, s2) -> (int) Math.pow(s1, s2);
        return operator.toOperate(a, b);
    }
}
