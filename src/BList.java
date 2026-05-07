import java.io.PrintWriter;

public class BList
{
    Beat firstB;
    Beat lastB;

    public BList() {
        this.firstB = null;
        this.lastB = null;
    }

    public void insertarBeat(int durada, boolean silenci, int nota)
    {
        Beat work = new Beat(durada, silenci, nota);

        if (firstB == null)
        {
            firstB = work;
        }
        else
        {
            lastB.next = work;
        }
        lastB = work;
    }

    public void visualize(PrintWriter printer)
    {
        String[] pitch = {"re1", "mi1", "fa1", "sol1", "la1", "si1", "do2", "re2", "mi2", "fa2", "sol2"};

        Beat work = firstB;

        String figuraActual;

        while(work != null)
        {
            figuraActual = retornarFigura(work.durada, work.nota, work.silenci);

            // printer.printf div d'es beat
            printer.printf( "        <div class=\"nota\">\n" +
                            "            <img class=\"fons %s\" src=\"src/SVG/Notes/%s\">\n" +
                            "            <img class=\"fons\" src=\"src/SVG/Altres/Fons.svg\">\n" +
                            "        </div>\n", pitch[work.nota] , figuraActual);
            work = work.next;
        }

        if (firstB == null)
        {
            System.out.println("Empty blist list");
        }
    }

    private String retornarFigura(int durada, int nota, boolean silenci)
    {
        switch (durada)
        {
            case 4:
            {
                if (silenci)
                    return "SilenciRedona.svg";
                else
                {
                    return "Redona.svg";
                }
            }
            case 2:
            {
                if (silenci)
                    return "SilenciBlanca.svg";
                else
                {
                    if (nota > 5)
                        return "BlancaInv.svg";
                    else
                        return "Blanca.svg";
                }
            }
            case 1:
            {
                if (silenci)
                    return "SilenciNegra.svg";
                else
                {
                    if (nota > 5)
                        return "NegraInv.svg";
                    else
                        return "Negra.svg";
                }
            }
        }
        return null;
    }
}
