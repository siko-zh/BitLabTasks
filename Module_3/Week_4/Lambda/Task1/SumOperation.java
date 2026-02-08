package Module_3.Week_4.Lambda.Task1;

public class SumOperation {
    int getSum(int a, int b) {
        Operator operator = (s1, s2) -> s1 + s2;
        return operator.toOperate(a, b);
    }
}
