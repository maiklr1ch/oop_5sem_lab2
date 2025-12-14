package ua.beer.parser;

import org.w3c.dom.Element;
import ua.beer.model.*;

import javax.xml.parsers.DocumentBuilderFactory;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class DomBeerParser implements BeerParser {

    @Override
    public BeerCatalog parse(InputStream xml) throws Exception {
        var dbf = DocumentBuilderFactory.newInstance();
        dbf.setNamespaceAware(false);

        var doc = dbf.newDocumentBuilder().parse(xml);
        var root = doc.getDocumentElement();

        var items = new ArrayList<BeerItem>();
        var nodes = root.getElementsByTagName("BeerItem");
        for (int i = 0; i < nodes.getLength(); i++) {
            items.add(parseBeerItem((Element) nodes.item(i)));
        }
        return new BeerCatalog(items);
    }

    private BeerItem parseBeerItem(Element e) {
        String id = e.getAttribute("id");
        String name = text(e, "Name");
        BeerType type = BeerType.valueOf(text(e, "Type"));
        boolean al = Boolean.parseBoolean(text(e, "Al"));
        String manufacturer = text(e, "Manufacturer");

        List<BeerItem.Ingredient> ingredients = new ArrayList<>();
        var ingParent = (Element) e.getElementsByTagName("Ingredients").item(0);
        var ingNodes = ingParent.getElementsByTagName("Ingredient");
        for (int j = 0; j < ingNodes.getLength(); j++) {
            ingredients.add(BeerItem.Ingredient.valueOf(ingNodes.item(j).getTextContent().trim()));
        }

        var chars = (Element) e.getElementsByTagName("Chars").item(0);
        BigDecimal turns = optDecimal(chars, "AlcoholTurns");
        int transparency = Integer.parseInt(text(chars, "Transparency"));
        boolean filtered = Boolean.parseBoolean(text(chars, "Filtered"));
        int kcal = Integer.parseInt(text(chars, "NutritionKcal"));

        var bottlingEl = (Element) chars.getElementsByTagName("Bottling").item(0);
        var bottling = new Bottling(
                new BigDecimal(text(bottlingEl, "Volume")),
                Bottling.Material.valueOf(text(bottlingEl, "Material"))
        );

        return new BeerItem(id, name, type, al, manufacturer, ingredients,
                turns, transparency, filtered, kcal, bottling);
    }

    private static String text(Element parent, String tag) {
        return parent.getElementsByTagName(tag).item(0).getTextContent().trim();
    }

    private static BigDecimal optDecimal(Element parent, String tag) {
        var nl = parent.getElementsByTagName(tag);
        if (nl.getLength() == 0) return null;
        String v = nl.item(0).getTextContent().trim();
        return v.isEmpty() ? null : new BigDecimal(v);
    }
}
