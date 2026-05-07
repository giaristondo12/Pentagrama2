import java.util.Random;

public class Beat
{
    int durada;
    boolean silenci;
    int nota;

    Beat next;

    public Beat(int durada, boolean silenci, int nota)
    {
        this.next = null;

        this.durada = durada;
        this.silenci = silenci;
        this.nota = nota;
    }
}
