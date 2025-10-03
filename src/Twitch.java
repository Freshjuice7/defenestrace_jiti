/**
 * Třída Spotify implementuje rozhraní IStreamingService a poskytuje
 * konkrétní implementace metod pro přehrávání, pauzu a zastavení obsahu.
 */
public class Twitch implements IStreamingService {
    private boolean prehravani;
    private int pocet;

    /**
     * Přehrává zadaný titul na Twitch.
     *
     * @param nazevTitulu Název titulu, který má být přehrán.
     */
    @Override
    public void prehrat(String nazevTitulu) {
        prehravani = true;
        System.out.println("Přehrávání na Twitch: " + nazevTitulu);
        pocet +=1;
    }

    /**
     * Zastaví aktuálně přehrávaný obsah na Spotify.
     */
    @Override
    public void stop() {
        prehravani = false;
        System.out.println("Twitch přehrávání ukončeno.");
    }

    @Override
    public boolean prehrava() {
        return prehravani;
    }

    @Override
    public int getSpusteni() {
        return 0;
    }

    public boolean isPrehravani() {
        return prehravani;
    }
}