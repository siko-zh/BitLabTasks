package Module_3.Week_4.Lambda.Task3;

import Module_3.Week_4.Lambda.Task1.Operator;

public class MultiplyOperation {
    int getMultiplication(int a, int b) {
        Operator operator = (s1, s2) -> s1 * s2;
        return operator.toOperate(a, b);
    }
}
