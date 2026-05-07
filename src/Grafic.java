import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class Grafic {

    Melodia melodia;
    public PrintWriter printer;

    String clef = "clauSol.svg";
    String signatura = "44.svg";

    public Grafic(Melodia melodia, int timeSignature, String clef) {
        this.melodia = melodia;

        if (timeSignature == 34)
        {
            this.signatura = "34.svg";
        }

        if (clef.equals("fa")) this.clef = "clauFa.svg";

        try (PrintWriter printer = new PrintWriter("Pentagrama1.html"))
        {
            this.printer = printer;
            html();
        }
        catch (Exception exception)
        {
            System.err.println(exception);
        }
    }

    private void html()
    {
        printer.println("<!DOCTYPE html>\n" +
                "<html lang=\"en\">\n" +
                "<head>\n" +
                "    <meta charset=\"UTF-8\">\n" +
                "    <title>Partitura - NODESSSS</title>\n" +
                "    <link rel=\"stylesheet\" href=\"src/style.css\">\n" +
                "</head>");
        body();
        printer.println("</html>");
    }

    private void body()
    {
        int comp = Pentagrama.getCompassosTotal();
        printer.printf( "<body>\n" +
                        "<h1>PARTITURA - %d compassos</h1>\n" +
                        "<div>\n" +
                        "    <div class=\"compas\">\n" +
                        "        <div class=\"nota\"><img src=\"src/SVG/Armadura/%s\"></div>\n" +
                        "        <div class=\"nota\"><img src=\"src/SVG/Armadura/%s\"></div>\n" +
                        "    </div>\n", comp, this.clef, this.signatura);
        melodia.show(printer);
        printer.println("</div>\n" +
                        "</body>\n");
    }
}
