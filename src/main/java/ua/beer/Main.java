package ua.beer;

import ua.beer.parser.*;
import ua.beer.service.*;
import ua.beer.util.XmlIO;

import java.io.FileOutputStream;

public class Main {
    public static void main(String[] args) throws Exception {
        var validator = new XmlValidator();
        validator.validate(XmlIO.resource("beer.xml"), XmlIO.resource("beer.xsd"));

        BeerParser parser = new DomBeerParser(); // DomBeerParser / SaxBeerParser / StaxBeerParser
        var catalog = parser.parse(XmlIO.resource("beer.xml"));

        var service = new BeerService();
        var sorted = service.sortByName(catalog);

        System.out.println("Items: " + sorted.size());
        sorted.forEach(b -> System.out.println(b.getId() + " | " + b.getName() + " | " + b.getType()));

        var transformer = new XmlTransformer();
        try (var out = new FileOutputStream("beer.html")) {
            transformer.toHtml(XmlIO.resource("beer.xml"), XmlIO.resource("beer-to-html.xsl"), out);
        }
        System.out.println("Saved: beer.html");
    }
}
