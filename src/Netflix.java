public class Netflix implements IStreamingService {
    private boolean prehravani;
    private int pocet =0;
    @Override
    public void prehrat(String nazevTitulu) {
        prehravani = true;
        System.out.println("Přehrávání na Netflixu: " + nazevTitulu);
        pocet +=1;
    }

      @Override
    public void stop() {
        prehravani = false;
        System.out.println("Netflix přehrávání ukončeno.");
    }

    @Override
    public boolean prehrava() {
        return prehravani;
    }


    public boolean isPrehravani() {
        return prehravani;
    }

    public int getSpusteni(){
        return pocet;
    }
}

