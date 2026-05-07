import java.util.Locale;
import java.util.Random;

public class Pentagrama
{
    private static int compassosTotal = 40;
    private static int timeSignature = 44;
    private String clef = "sol";

    public Pentagrama(int compassosTotal, int timeSignature, String clef) {
        if (compassosTotal < 500) this.compassosTotal = compassosTotal;
        if (timeSignature == 34 || timeSignature == 44) this.timeSignature = timeSignature;
        if (clef.toLowerCase(Locale.ROOT) == "sol" || clef.toLowerCase(Locale.ROOT) == "fa") this.clef = clef.toLowerCase(Locale.ROOT);

        Melodia melodia = new Melodia();    // Això genera sa llista de compassos

        for (int c = 0; c < this.compassosTotal; c++)
        {
            melodia.insertarCompassos();
        }

        new Grafic(melodia, this.timeSignature, this.clef);               // Això crea s'arxiu html de sa partitura
    }

    public Pentagrama()
    {
        int[] tmsgntr = {34, 44};
        String[] clfs = {"Fa", "Sol"};

        Random rnd1 = new Random();
        Random rnd2 = new Random();
        Random rnd3 = new Random();

        new Pentagrama(rnd1.nextInt(500), tmsgntr[rnd2.nextInt(2)], clfs[rnd3.nextInt(2)]);
    }

    public static int getTimeSignature() {
        return timeSignature;
    }

    public static int getCompassosTotal() {
        return compassosTotal;
    }
}
