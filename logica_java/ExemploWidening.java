package logica_java;

public class ExemploWidening {
    public static void main(String[] args) {
        int maxScore = 500, userScore = 423;

        double percentage = (double) (userScore/maxScore) * 100d;

        System.out.println("Porcentagem dos usuarios é: "+percentage);
    }
}
