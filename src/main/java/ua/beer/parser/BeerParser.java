package ua.beer.parser;

import ua.beer.model.BeerCatalog;
import java.io.InputStream;

public interface BeerParser {
    BeerCatalog parse(InputStream xml) throws Exception;
}
