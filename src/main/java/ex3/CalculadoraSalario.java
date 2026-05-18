package ex3;

public class CalculadoraSalario {
    public static double calcularSalarioLiquido(Funcionario funcionario) {
        double salarioBase = funcionario.getSalarioBase();
        
        switch (funcionario.getCargo()) {
            case DESENVOLVEDOR:
                return salarioBase >= 3000.0 ? salarioBase * 0.80 : salarioBase * 0.90;
            case DBA:
            case TESTADOR:
                return salarioBase >= 2000.0 ? salarioBase * 0.75 : salarioBase * 0.85;
            case GERENTE:
                return salarioBase >= 5000.0 ? salarioBase * 0.70 : salarioBase * 0.80;
            default:
                throw new IllegalArgumentException("Cargo inválido");
        }
    }
}
