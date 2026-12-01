
public class FormatadorTelefone {

    public String removerCaracteres(String entrada) {
        return entrada.replaceAll("[^0-9]", "");
    }

    public String formatar(String entrada, String tipo) {

        String numero = removerCaracteres(entrada);

        if (tipo.equals("Fixo") && numero.length() == 8) {

            if (entrada.matches("\\d{4}-\\d{4}")) {
                return entrada;
            }

            return numero.substring(0, 4) + "-"
                    + numero.substring(4);
        }

        if (tipo.equals("Fixo") && numero.length() == 10) {

            if (entrada.matches("\\(\\d{2}\\)\\d{4}-\\d{4}")) {
                return entrada;
            }

            return "(" + numero.substring(0, 2) + ")"
                    + numero.substring(2, 6) + "-"
                    + numero.substring(6);
        }

        if (tipo.equals("Celular") && numero.length() == 9) {

            if (entrada.matches("\\d{5}-\\d{4}")) {
                return entrada;
            }

            return numero.substring(0, 5) + "-"
                    + numero.substring(5);
        }

        if (tipo.equals("Celular") && numero.length() == 11) {

            if (entrada.matches("\\(\\d{2}\\)\\d{5}-\\d{4}")) {
                return entrada;
            }

            return "(" + numero.substring(0, 2) + ")"
                    + numero.substring(2, 7) + "-"
                    + numero.substring(7);
        }

        return "Número inválido";
    }
}
