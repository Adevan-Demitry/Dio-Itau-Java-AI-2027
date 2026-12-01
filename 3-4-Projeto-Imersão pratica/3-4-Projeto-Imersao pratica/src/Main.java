
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Telefone telefone;
        ValidadorTelefone validador = new ValidadorTelefone();

        System.out.println("================================");
        System.out.println("   FORMATADOR DE TELEFONES");
        System.out.println("================================");

        System.out.print("Digite um número de telefone: ");
        String entrada = scanner.nextLine();

        telefone = new Telefone(entrada);

        boolean valido = validador.validar(telefone);

        System.out.println();

        if (valido) {
            System.out.println("Tipo: " + telefone.getTipo());
            System.out.println("DDD: " +
                    (telefone.getDdd() == null
                            ? "Não informado"
                            : telefone.getDdd()));
            System.out.println("Telefone formatado: "
                    + telefone.getNumeroFormatado());
        } else {
            System.out.println("Resultado: Número inválido");
        }

        scanner.close();
    }
}
