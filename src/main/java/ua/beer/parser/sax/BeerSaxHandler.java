package ua.beer.parser.sax;

import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;
import ua.beer.model.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class BeerSaxHandler extends DefaultHandler {

    private final List<BeerItem> items = new ArrayList<>();

    private BeerItem current;
    private String currentId;

    private String name;
    private BeerType type;
    private boolean alcoholic;
    private String manufacturer;
    private List<BeerItem.Ingredient> ingredients;

    private BigDecimal alcoholTurns;
    private int transparency;
    private boolean filtered;
    private int kcal;
    private BigDecimal volume;
    private Bottling.Material material;

    private StringBuilder text = new StringBuilder();

    public List<BeerItem> getItems() { return items; }

    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) {
        text.setLength(0);
        if ("BeerItem".equals(qName)) {
            currentId = attributes.getValue("id");
            ingredients = new ArrayList<>();
            alcoholTurns = null;
        }
    }

    @Override
    public void characters(char[] ch, int start, int length) {
        text.append(ch, start, length);
    }

    @Override
    public void endElement(String uri, String localName, String qName) {
        String v = text.toString().trim();

        switch (qName) {
            case "Name": name = v; break;
            case "Type": type = BeerType.valueOf(v); break;
            case "Al": alcoholic = Boolean.parseBoolean(v); break;
            case "Manufacturer": manufacturer = v; break;
            case "Ingredient": ingredients.add(BeerItem.Ingredient.valueOf(v)); break;

            case "AlcoholTurns": alcoholTurns = new BigDecimal(v); break;
            case "Transparency": transparency = Integer.parseInt(v); break;
            case "Filtered": filtered = Boolean.parseBoolean(v); break;
            case "NutritionKcal": kcal = Integer.parseInt(v); break;
            case "Volume": volume = new BigDecimal(v); break;
            case "Material": material = Bottling.Material.valueOf(v); break;

            case "BeerItem":
                Bottling bottling = new Bottling(volume, material);
                current = new BeerItem(currentId, name, type, alcoholic, manufacturer, ingredients,
                        alcoholTurns, transparency, filtered, kcal, bottling);
                items.add(current);
                break;
            default:
                // ignore
        }
    }
}
