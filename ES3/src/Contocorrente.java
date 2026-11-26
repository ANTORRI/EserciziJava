public class Contocorrente {
    private String nome;
    private String cognome;
    private String codUni;
    private double saldo;

    public Contocorrente(String nome, String cognome, String codUni) {
        this.nome = nome;
        this.cognome = cognome;
        this.codUni = codUni;
        saldo = 1000;
    }

    public double preleva(double valore) throws OperazioneNonValidaException {
        if (valore <= 0) {
            throw new OperazioneNonValidaException("Importo non valido: non puoi prelevare un valore negativo o nullo.");
        }
        if (valore > saldo) {
            throw new OperazioneNonValidaException("Saldo insufficiente per prelevare " + valore + " euro.");
        }

        saldo -= valore;
        return saldo;
    }

    public double deposita(double valore) throws OperazioneNonValidaException {
        if (valore <= 0) {
            throw new OperazioneNonValidaException("importo non valido: non puoi depositare un valore negativo o nullo.");
        }

        saldo += valore;
        return saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getCodice() {
        return codUni;
    }

    public String getNominativo() {
        return nome + " " + cognome;
    }

    @Override
    public String toString() {
        return "Nominativo: " + getNominativo() + " Saldo: " + getSaldo() + " Codice univoco: " + getCodice();
    }
}


