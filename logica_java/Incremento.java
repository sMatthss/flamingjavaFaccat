package logica_java;

public class Incremento {
    public static void main(String[] args) {
        byte a = 10;
        System.out.println(a++);  // print 10 (usa antes de incrementar)
        System.out.println(a);    // print 11

        byte b = 10;
        System.out.println(++b);  // print 11 (incrementa antes de usar)
        System.out.println(b);    // print 11
    }
}