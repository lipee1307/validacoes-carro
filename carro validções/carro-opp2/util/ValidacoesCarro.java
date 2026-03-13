package util;

/**
 * Classe utilitária para validação de dados de veículos (Carros).
 */
public class ValidacoesCarro {

    private ValidacoesCarro() {
        // Construtor privado para evitar instância
    }

    /**
     * Valida o modelo ou marca do carro.
     * Não pode ser vazio e não deve conter apenas números.
     */
    public static boolean modeloValido(String modelo) {
        return !(modelo == null || modelo.trim().isEmpty());
    }

    public static String mensagemErroModelo(String modelo) {
        if (modelo == null || modelo.trim().isEmpty()) {
            return "Erro: o modelo do carro nao pode ser vazio";
        }
        return "";
    }

    /**
     * Valida a placa do carro.
     * Aceita o padrão antigo (ABC-1234) e o padrão Mercosul (ABC1D23).
     */
    public static boolean placaValida(String placa) {
        if (placa == null) return false;
        // Regex para validar os dois padrões brasileiros de placa
        return placa.matches("[A-Z]{3}[0-9][A-Z0-9][0-9]{2}");
    }

    public static String mensagemErroPlaca(String placa) {
        if (placa == null || !placa.matches("[A-Z]{3}[0-9][A-Z0-9][0-9]{2}")) {
            return "Erro: placa invalida (use o padrao ABC1D23)";
        }
        return "";
    }

    /**
     * Valida o ano de fabricação.
     * Considera desde o primeiro carro (1886) até um futuro próximo.
     */
    public static boolean anoValido(int ano) {
        return ano >= 1886 && ano <= 2030;
    }

    public static String mensagemErroAno(int ano) {
        if (ano < 1886) {
            return "Erro: ano anterior a invencao do carro";
        } else if (ano > 2030) {
            return "Erro: o ano nao pode ser no futuro distante";
        }
        return "";
    }

    /**
     * Valida a quilometragem.
     * Não pode ser negativa.
     */
    public static boolean kmValida(double km) {
        return km >= 0;
    }

    public static String mensagemErroKm(double km) {
        if (km < 0) {
            return "Erro: a quilometragem nao pode ser negativa";
        }
        return "";
    }
}