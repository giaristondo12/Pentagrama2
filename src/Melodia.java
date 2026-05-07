import java.io.PrintWriter;

public class Melodia
{
    public static int compas = 0;

    private Compas first;
    private Compas last;

    public Melodia() {
        this.first = null;
        this.last = null;
    }

    public void insertarCompassos()
    {
        Compas work = new Compas();

        if (first == null)
        {
            first = work;
        }
        else
        {
            last.next = work;
        }
        last = work;
    }

    public void show(PrintWriter printer)
    {
        Compas work = first;

        while(work != null)
        {
            work.mostrar(printer);
            work = work.next;
        }

        if (first == null)
            System.out.println("Empty melodia list");
    }
}
