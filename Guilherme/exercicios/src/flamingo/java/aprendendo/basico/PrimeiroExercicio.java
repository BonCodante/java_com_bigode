package flamingo.java.aprendendo.basico;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class PrimeiroExercicio {
    public static void main(String[] args) {
        /* Eu <nome>, morando no endereço < endereço >, confirmo
        * o salário de <salario> na data <data> */

      String nome = "Guilherme";
      String endereco = "Rua das Casinha";
      float salario =  1000.0f;
      LocalDate hoje = LocalDate.now();
      DateTimeFormatter formatterBr = DateTimeFormatter.ofPattern("dd/MM/yyyy");
      String dataFormatada = hoje.format(formatterBr);



        System.out.printf("Eu %s, Morando no endereço %s, tenho o Salário de %f, na data de Hoje %s", nome, endereco, salario , dataFormatada
        );

    }
}
