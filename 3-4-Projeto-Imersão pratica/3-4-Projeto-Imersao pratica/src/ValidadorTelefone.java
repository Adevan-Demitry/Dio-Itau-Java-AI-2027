
public class ValidadorTelefone {

    private FormatadorTelefone formatador = new FormatadorTelefone();

    public boolean validar(Telefone telefone) {

        String entrada = telefone.getEntrada();

        String numero = formatador.removerCaracteres(entrada);

        telefone.setNumero(numero);

        int quantidade = numero.length();
        String tipo;

        if (quantidade == 8 || quantidade == 10) {
            tipo = "Fixo";
        } else if (quantidade == 9 || quantidade == 11) {
            tipo = "Celular";
        } else {
            telefone.setDdd(null);
            telefone.setTipo("Inválido");
            telefone.setNumeroFormatado("Número inválido");
            return false;
        }

        if (quantidade == 10 || quantidade == 11) {
            telefone.setDdd(numero.substring(0, 2));
        } else {
            telefone.setDdd(null);
        }

        telefone.setTipo(tipo);

        telefone.setNumeroFormatado(
                formatador.formatar(entrada, tipo)
        );

        return true;
    }
}
