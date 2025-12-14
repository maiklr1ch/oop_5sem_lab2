package ua.beer.parser;

import ua.beer.model.BeerCatalog;
import ua.beer.parser.sax.BeerSaxHandler;

import javax.xml.parsers.SAXParserFactory;
import java.io.InputStream;

public class SaxBeerParser implements BeerParser {

    @Override
    public BeerCatalog parse(InputStream xml) throws Exception {
        var spf = SAXParserFactory.newInstance();
        spf.setNamespaceAware(false);

        var parser = spf.newSAXParser();
        var handler = new BeerSaxHandler();
        parser.parse(xml, handler);

        return new BeerCatalog(handler.getItems());
    }
}
