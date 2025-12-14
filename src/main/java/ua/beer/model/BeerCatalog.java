package ua.beer.model;

import java.util.ArrayList;
import java.util.List;

public class BeerCatalog {
    private final List<BeerItem> items = new ArrayList<>();
    public BeerCatalog() {}
    public BeerCatalog(List<BeerItem> items) { this.items.addAll(items); }
    public List<BeerItem> getItems() { return items; }
}
