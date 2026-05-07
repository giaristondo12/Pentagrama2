import java.io.PrintWriter;
import java.util.Random;

public class Compas
{
    Compas next;
    BList blist;

    private int durada;
    private boolean silenci;
    private int nota;

    public Compas() {
        this.next = null;

        blist = new BList();

        for (int b = temps(); b > 0;)
        {
            generarNota(b);
            blist.insertarBeat(durada, silenci, nota);
            b -= durada;
        }

    }

    public void generarNota(int b)
    {
        int limit = calcularLimit(b);

        int[] fgrs = {1, 2, 4}; // Lo d'es limit 3 es pq fgrs pugui ser 1, 2 o 4. Si fos 2, podria ser 1 o 2. Si fos 1 només podria ser 1.

        Random rnd1 = new Random();
        Random rnd2 = new Random();
        Random rnd3 = new Random();

        this.durada = fgrs[rnd1.nextInt(limit)];
        this.silenci = rnd3.nextInt(5) < 1;
        if (!silenci)
            this.nota = rnd2.nextInt(11);
        else
            this.nota = 5; // Si és silenci està enmig
    }

    public int calcularLimit(int b) {
        switch (b)
        {
            case 4:
                return 3;
            case 3, 2:
                return 2;
            case 1:
                return 1;
        }
        return 1;
    }

    public int temps() {
        int temps = Pentagrama.getTimeSignature();
        return temps / 10;
    }

    public void mostrar(PrintWriter printer)
    {
        // imprimir principi compàs
        printer.println("    <div class=\"compas\">\n" +
                        "        <div class=\"barra\"><img src=\"src/SVG/Altres/PrincipiCompas.svg\"></div>");

        blist.visualize(printer);

        // imprimir final compàs
        printer.println("        <div class=\"barra\"><img src=\"src/SVG/Altres/BarraCompas.svg\"></div>\n" +
                        "    </div>");
    }
}
