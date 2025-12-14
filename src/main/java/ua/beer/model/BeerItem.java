package ua.beer.model;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

public class BeerItem {
    public enum Ingredient { WATER, MALT, HOPS, SUGAR, YEAST, CORN, RICE }

    private final String id;                 // XSD: xs:ID
    private final String name;
    private final BeerType type;
    private final boolean alcoholic;
    private final String manufacturer;

    private final List<Ingredient> ingredients;

    private final BigDecimal alcoholTurns;   // optional for non-alcoholic
    private final int transparency;          // 0..100
    private final boolean filtered;
    private final int nutritionKcal;         // 0..200
    private final Bottling bottling;

    public BeerItem(String id, String name, BeerType type, boolean alcoholic, String manufacturer,
                    List<Ingredient> ingredients, BigDecimal alcoholTurns, int transparency,
                    boolean filtered, int nutritionKcal, Bottling bottling) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.alcoholic = alcoholic;
        this.manufacturer = manufacturer;
        this.ingredients = ingredients;
        this.alcoholTurns = alcoholTurns;
        this.transparency = transparency;
        this.filtered = filtered;
        this.nutritionKcal = nutritionKcal;
        this.bottling = bottling;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public BeerType getType() { return type; }
    public boolean isAlcoholic() { return alcoholic; }
    public String getManufacturer() { return manufacturer; }
    public List<Ingredient> getIngredients() { return ingredients; }
    public BigDecimal getAlcoholTurns() { return alcoholTurns; }
    public int getTransparency() { return transparency; }
    public boolean isFiltered() { return filtered; }
    public int getNutritionKcal() { return nutritionKcal; }
    public Bottling getBottling() { return bottling; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BeerItem beerItem)) return false;
        return alcoholic == beerItem.alcoholic &&
                transparency == beerItem.transparency &&
                filtered == beerItem.filtered &&
                nutritionKcal == beerItem.nutritionKcal &&
                Objects.equals(id, beerItem.id) &&
                Objects.equals(name, beerItem.name) &&
                type == beerItem.type &&
                Objects.equals(manufacturer, beerItem.manufacturer) &&
                Objects.equals(ingredients, beerItem.ingredients) &&
                Objects.equals(alcoholTurns, beerItem.alcoholTurns) &&
                Objects.equals(bottling, beerItem.bottling);
    }
    @Override public int hashCode() {
        return Objects.hash(id, name, type, alcoholic, manufacturer, ingredients,
                alcoholTurns, transparency, filtered, nutritionKcal, bottling);
    }
}
