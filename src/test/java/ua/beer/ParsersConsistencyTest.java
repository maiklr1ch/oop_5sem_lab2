package ua.beer;

import org.junit.jupiter.api.Test;
import ua.beer.parser.*;
import ua.beer.util.XmlIO;

import static org.junit.jupiter.api.Assertions.*;

class ParsersConsistencyTest {

    @Test
    void allParsersProduceSameCatalog() throws Exception {
        var dom = new DomBeerParser().parse(XmlIO.resource("beer.xml"));
        var sax = new SaxBeerParser().parse(XmlIO.resource("beer.xml"));
        var stax = new StaxBeerParser().parse(XmlIO.resource("beer.xml"));

        assertEquals(dom.getItems(), sax.getItems());
        assertEquals(dom.getItems(), stax.getItems());
    }
}
