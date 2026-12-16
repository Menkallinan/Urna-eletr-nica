enum Candidato {
    // numero, presidente, partido do presidente, vice, partido do vice
    LULA(13, "Lula", "PT", "Geraldo Alckmin", "PSB"),
    FLAVIO(22, "Flávio", "PL", "Alfredo Gaspar", "PL");

    private final int numero;
    private final String nomePresidente;
    private final String siglaPartidoPresidente;
    private final String nomeVice;
    private final String siglaPartidoVice;

    private int votos;              // um contador para cada candidato
    private static int votosTotais; // um único contador para todos

    Candidato(int numero, String nomePresidente, String siglaPartidoPresidente, String nomeVice, String siglaPartidoVice) {
        this.numero = numero;
        this.nomePresidente = nomePresidente;
        this.siglaPartidoPresidente = siglaPartidoPresidente;
        this.nomeVice = nomeVice;
        this.siglaPartidoVice = siglaPartidoVice;
    }

    public int getNumero() {
        return numero;
    }

    public String getNomePresidente() {
        return nomePresidente;
    }

    public String getSiglaPartidoPresidente() {
        return siglaPartidoPresidente;
    }

    public String getNomeVice() {
        return nomeVice;
    }

    public String getSiglaPartidoVice() {
        return siglaPartidoVice;
    }

    public int getVotos() {
        return votos;
    }

    public static int getVotosTotais() {
        return votosTotais;
    }

    public void votar() {
        votos++;
        votosTotais++;
    }

    public static Candidato porNumero(int numero) {
        for (Candidato c : values()) {
            if (c.numero == numero) {
                return c;
            }
        }
    }
}