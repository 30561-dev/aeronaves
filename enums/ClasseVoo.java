package enums;

/*
 * ENUM COMPLETO
 * Representa as classes de voo disponíveis.
 * Cada constante possui um código e um nome de exibição.
 * Conceito avaliado: ENUM.
 */
public enum ClasseVoo {

    REGIONAL(1, "Regional"),
    NACIONAL(2, "Nacional"),
    INTERNACIONAL(3, "Internacional");

    private final int codigo;
    private final String nomeExibicao;

    /*
     * Construtor do enum.
     * Recebe o código e o nome de exibição da classe de voo.
     */
    ClasseVoo(int codigo, String nomeExibicao) {
        this.codigo = codigo;
        this.nomeExibicao = nomeExibicao;
    }

    /*
     * Retorna o código da classe de voo.
     */
    public int getCodigo() {
        return codigo;
    }

    /*
     * Retorna o nome de exibição da classe de voo.
     */
    public String getNomeExibicao() {
        return nomeExibicao;
    }
}