interface Project {
    int action(int a);
}

public class LambdaExpression {
    public static void main(String[] args) {
        Project Team1 = (a) -> (a * a);
        Project Team2 = (a) -> (a * a * a);

        int submission1 = Team1.action(5);
        int submission2 = Team2.action(6);

        System.out.println(submission1);
        System.out.println(submission2);
    }
}

