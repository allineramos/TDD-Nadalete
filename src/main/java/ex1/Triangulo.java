package ex1;

public class Triangulo {
    public static String classificar(int a, int b, int c) {
        if (a <= 0 || b <= 0 || c <= 0) {
            return "Inválido";
        }
        if (a + b <= c || a + c <= b || b + c <= a) {
            return "Inválido";
        }
        
        if (a == b && b == c) {
            return "Equilátero";
        } else if (a == b || a == c || b == c) {
            return "Isósceles";
        } else {
            return "Escaleno";
        }
    }
}
