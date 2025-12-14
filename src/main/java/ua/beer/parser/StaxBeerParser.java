package ua.beer.parser;

import ua.beer.model.*;

import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.events.XMLEvent;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class StaxBeerParser implements BeerParser {

    @Override
    public BeerCatalog parse(InputStream xml) throws Exception {
        var factory = XMLInputFactory.newInstance();
        var reader = factory.createXMLEventReader(xml);

        List<BeerItem> items = new ArrayList<>();

        String id = null, name = null, manufacturer = null;
        BeerType type = null;
        boolean alcoholic = false;
        List<BeerItem.Ingredient> ingredients = null;
        BigDecimal turns = null, volume = null;
        int transparency = 0, kcal = 0;
        boolean filtered = false;
        Bottling.Material material = null;

        String currentTag = null;

        while (reader.hasNext()) {
            XMLEvent event = reader.nextEvent();

            if (event.isStartElement()) {
                currentTag = event.asStartElement().getName().getLocalPart();

                if ("BeerItem".equals(currentTag)) {
                    id = event.asStartElement().getAttributeByName(javax.xml.namespace.QName.valueOf("id")).getValue();
                    ingredients = new ArrayList<>();
                    turns = null;
                }
            } else if (event.isCharacters() && currentTag != null) {
                String text = event.asCharacters().getData().trim();
                if (text.isEmpty()) continue;

                switch (currentTag) {
                    case "Name": name = text; break;
                    case "Type": type = BeerType.valueOf(text); break;
                    case "Al": alcoholic = Boolean.parseBoolean(text); break;
                    case "Manufacturer": manufacturer = text; break;
                    case "Ingredient": ingredients.add(BeerItem.Ingredient.valueOf(text)); break;
                    case "AlcoholTurns": turns = new BigDecimal(text); break;
                    case "Transparency": transparency = Integer.parseInt(text); break;
                    case "Filtered": filtered = Boolean.parseBoolean(text); break;
                    case "NutritionKcal": kcal = Integer.parseInt(text); break;
                    case "Volume": volume = new BigDecimal(text); break;
                    case "Material": material = Bottling.Material.valueOf(text); break;
                    default: break;
                }
            } else if (event.isEndElement()) {
                String end = event.asEndElement().getName().getLocalPart();
                if ("BeerItem".equals(end)) {
                    Bottling bottling = new Bottling(volume, material);
                    items.add(new BeerItem(id, name, type, alcoholic, manufacturer, ingredients,
                            turns, transparency, filtered, kcal, bottling));
                }
                currentTag = null;
            }
        }

        return new BeerCatalog(items);
    }
}
