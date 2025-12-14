package ua.beer.service;

import ua.beer.model.BeerCatalog;
import ua.beer.model.BeerItem;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class BeerService {

    public List<BeerItem> sortByName(BeerCatalog catalog) {
        return catalog.getItems().stream()
                .sorted(Comparator.comparing(BeerItem::getName, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    public List<BeerItem> sortByAlcoholTurnsDesc(BeerCatalog catalog) {
        return catalog.getItems().stream()
                .sorted(Comparator.comparing(BeerItem::getAlcoholTurns,
                        Comparator.nullsLast(Comparator.naturalOrder())).reversed())
                .collect(Collectors.toList());
    }
}
