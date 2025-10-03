import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Třída DomaciAsistent spravuje seznam chytrých zařízení a streamovacích služeb.
 * Umožňuje přidávat zařízení a služby, zapínat a vypínat všechna zařízení,
 * a přehrávat obsah na všech streamovacích službách.
 */
public class DomaciAsistent {
    private List<ISmartDevice> zarizeni = new ArrayList<>();
    private List<IStreamingService> sluzby = new ArrayList<>();
    private Scanner scanner;

    public DomaciAsistent(Scanner scanner) {
        this.scanner = scanner;
        sluzby.add(new Netflix());
        sluzby.add(new Spotify());
        sluzby.add(new Twitch());
    }

    /**
     * Přidá chytré zařízení do seznamu spravovaných zařízení.
     */
    public void pridejZarizeni() {
        System.out.println("Vyberte typ zařízení:");
        System.out.println("1. SmartLight");
        System.out.println("2. SmartThermostat");
        int typ = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.print("Zadejte název zařízení: ");
        String nazev = scanner.nextLine();

        switch (typ) {
            case 1:
                zarizeni.add(new SmartLight(nazev));
                break;
            case 2:
                System.out.print("Zadejte počáteční teplotu: ");
                double teplota = scanner.nextDouble();
                scanner.nextLine(); // consume newline
                zarizeni.add(new SmartThermostat(nazev, teplota));
                break;
            default:
                System.out.println("Neplatný typ zařízení.");
        }
    }

    /**
     * Odebere chytré zařízení ze seznamu spravovaných zařízení.
     */
    public void odeberZarizeni() {
        System.out.println("Jaké zařízení chceš odebrat?:");
        for (ISmartDevice z : zarizeni) {
            System.out.println(z.toString());
        }
        String nigget = scanner.nextLine();
        zarizeni.removeIf(z -> z.getNazev().equals(nigget));
    }

    /**
     * Vypíše všechna spravovaná chytrá zařízení.
     */
    public void vypisZarizeni() {
        System.out.println("Seznam spravovaných zařízení:");
        for (ISmartDevice z : zarizeni) {
            System.out.println(z.stav());
        }
    }

    /**
     * Zapne všechna spravovaná chytrá zařízení.
     */
    public void zapniVse() {
        for (ISmartDevice z : zarizeni) {
            z.zapni();
        }
    }

    /**
     * Vypne všechna spravovaná chytrá zařízení.
     */
    public void vypniVse() {
        for (ISmartDevice STACILO : zarizeni) {
            STACILO.zapni();
        }
    }

    /**
     * Přehrává zadaný obsah na všech spravovaných streamovacích službách.
     */
    public void prehratNaVsechSluzbach() {
        System.out.print("Zadejte název obsahu, který chcete přehrát: ");
        String nazev = scanner.nextLine();
        for (IStreamingService s : sluzby) {
            s.prehrat(nazev);
        }
    }

    /**
     * Ovládá chytrý termostat podle zadaného názvu a umožňuje nastavit novou teplotu.
     * Pokud termostat s daným názvem není nalezen, zobrazí chybovou zprávu.
     */
    public void ovladaniTermostatu() {
        System.out.println("Zadejte název termostatu, který chcete ovládat:");
        for (ISmartDevice a : zarizeni) {
            if (a instanceof SmartThermostat) {
                System.out.println(a.toString());
            }

        }
        String nazev = scanner.nextLine();
        for (ISmartDevice z : zarizeni) {
            if ((z instanceof SmartThermostat) && (((SmartThermostat) z).getNazev().equals(nazev))) {
                System.out.print("Zadejte novou teplotu: ");
                double teplota = scanner.nextDouble();
                scanner.nextLine();
                ((SmartThermostat) z).nastavTeplotu(teplota);
                return;
            }
        }
        System.out.println("Termostat s názvem " + nazev + " nebyl nalezen.");
    }

    public void vypisZapnute() {
        System.out.println("zařízení, která jsou zapnutá:");
        for (ISmartDevice z : zarizeni) {
            if (z.isZapnuto() == true) {
                System.out.println(z.toString());
            }
        }
        for (IStreamingService s : sluzby) {
            if (s.prehrava() == true) {
                if (s instanceof Netflix) {
                    System.out.println("Netflix je zapnutý");
                } else if (s instanceof Spotify) {
                    System.out.println("Spotify je zapnutý");
                } else if (s instanceof Twitch) {
                    System.out.println("Twitch je zapnutý");
                }
            }
        }
    }

    public void changeNazev() {
        System.out.println("Jaké zařízení chceš Změnit?:");
        for (ISmartDevice z : zarizeni) {
            System.out.println(z.toString());
        }
        String nigget = scanner.nextLine();
        System.out.println("Jak chceš aby se nově jmenovalo?");
        String latex = scanner.nextLine();
        for (ISmartDevice z : zarizeni) {
            if (z.getNazev().equals(nigget)) {
                z.setNazev(latex);
            }
        }


    }

    public void statistika() {
        int pocet = 0;
        for (ISmartDevice z : zarizeni) {
            pocet = pocet + z.getSpusteni();
        }
        System.out.println("celkový počet spuštení pro zařízení je: " + pocet);


        int pocetS = 0;
        for (IStreamingService s : sluzby) {
            pocetS = pocetS + s.getSpusteni();
        }
        System.out.println("celkový počet spuštení pro služby je: " + pocetS);

        int nejvicSpusteni = 0;
        ISmartDevice nejvicSpusteniZ = null;
        for (ISmartDevice z : zarizeni) {
            if (nejvicSpusteniZ == null || z.getSpusteni() > nejvicSpusteniZ.getSpusteni()) {
                nejvicSpusteniZ = z;
            }
        }

        IStreamingService nejviceSpusteniS = null;
        for (IStreamingService s : sluzby) {
            if (nejviceSpusteniS == null || s.getSpusteni() > nejviceSpusteniS.getSpusteni()) {
                nejviceSpusteniS = s;
            }
        }
        if ((nejviceSpusteniS.getSpusteni() > nejvicSpusteniZ.getSpusteni()) && (nejviceSpusteniS.getSpusteni() != nejvicSpusteniZ.getSpusteni())) {
            System.out.println("Nejvíce spuštění má: " + nejviceSpusteniS.toString());
        } else if ((nejvicSpusteniZ.getSpusteni() > nejviceSpusteniS.getSpusteni()) && (nejviceSpusteniS.getSpusteni() != nejvicSpusteniZ.getSpusteni())) {
            System.out.print("Nejvíce spuštění má ");
            for (IStreamingService s : sluzby) {
                if (s.prehrava() == true) {
                    if (s instanceof Netflix) {
                        System.out.println("Netflix ");
                    } else if (s instanceof Spotify) {
                        System.out.println("Spotify");
                    } else if (s instanceof Twitch) {
                        System.out.println("Twitch");
                    }
                }
            }
        } else {
            System.out.println("Obě hodnoty jsou stejný :3");
        }


    }


}







