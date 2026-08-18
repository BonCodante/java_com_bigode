package flamingo.java.aprendendo.basico;

public class TiposPrimitivos {
    // Byte = -128 até 127
    // Short = -32.768 até 32.767

    public static void main(String[] args) {
        byte idade = 127;
        short ano = 2026;
        int municipio = 2147483647; // 32 Bits
        long salarioGui = 999999999999999L; // 64 Bits
        float salario = 1500.00f; // 32 Bits
        double salarioExtra = 9999999.999; // 64 Bits
        char primeiraLetra = 'G'; // 16 Bits
        boolean isGui = true; // 8 bits
        String nome = "Guilherme";


        System.out.println(idade);

    }
}
