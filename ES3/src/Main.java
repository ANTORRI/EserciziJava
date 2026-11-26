import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("contocorrente");
        System.out.print("inserisci il nome: ");
        String nome = in.nextLine();

        System.out.print("inserisci il cognome: ");
        String cognome = in.nextLine();

        System.out.print("inserisci il codice univoco: ");
        String codUni = in.nextLine();

        Contocorrente conto = new Contocorrente(nome, cognome, codUni);
        System.out.println("\nConto creato con successo! Saldo iniziale: " + conto.getSaldo() + " euro.\n");

        int scelta;

        do {
            System.out.println("menu");
            System.out.println("1. Preleva");
            System.out.println("2. Deposita");
            System.out.println("3. Visualizza saldo");
            System.out.println("4. Visualizza nominativo");
            System.out.println("5. Visualizza codice univoco");
            System.out.println("6. Visualizza informazioni complete (stringa)");
            System.out.println("0. Esci");
            System.out.print("opzione utente: ");
            scelta = in.nextInt();

            switch (scelta) {
                case 1:

                    System.out.print("Inserisci l'importo da prelevare: ");
                    double importoPrelievo = in.nextDouble();

                    try {

                        conto.preleva(importoPrelievo);
                        System.out.println("Prelievo riuscito! Nuovo saldo: " + conto.getSaldo());

                    } catch (OperazioneNonValidaException e) {

                        System.out.println("Errore: " + e.getMessage());

                    }
                    break;

                case 2:

                    System.out.print("Inserisci l'importo da depositare: ");
                    double importoDeposito = in.nextDouble();

                    try {
                        conto.deposita(importoDeposito);

                        System.out.println("Deposito riuscito. Nuovo saldo: " + conto.getSaldo());

                    } catch (OperazioneNonValidaException e) {

                        System.out.println("Errore: " + e.getMessage());

                    }
                    break;

                case 3:
                    System.out.println("Saldo attuale: " + conto.getSaldo());
                    break;

                case 4:
                    System.out.println("Nominativo: " + conto.getNominativo());
                    break;

                case 5:
                    System.out.println("Codice univoco: " + conto.getCodice());
                    break;

                case 6:
                    System.out.println(conto.toString());
                    break;

                case 0:
                    System.out.println("Uscita dal programma...");
                    break;

                default:
                    System.out.println("Scelta non valida, riprova.");
            }
            System.out.println();

        } while (scelta != 0);

    }
}
