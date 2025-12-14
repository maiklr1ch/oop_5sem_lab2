package ua.beer;

import org.junit.jupiter.api.Test;
import ua.beer.model.BeerCatalog;
import ua.beer.model.BeerItem;
import ua.beer.model.BeerType;
import ua.beer.model.Bottling;
import ua.beer.service.BeerService;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BeerServiceTest {

    @Test
    void sortByNameWorks() {
        var b1 = new BeerItem("b1","Zeta", BeerType.LIGHT,true,"M",
                List.of(BeerItem.Ingredient.WATER, BeerItem.Ingredient.MALT),
                new BigDecimal("4.0"), 50, true, 40,
                new Bottling(new BigDecimal("0.5"), Bottling.Material.GLASS));

        var b2 = new BeerItem("b2","Alpha", BeerType.DARK,true,"M",
                List.of(BeerItem.Ingredient.WATER, BeerItem.Ingredient.MALT),
                new BigDecimal("6.0"), 60, false, 50,
                new Bottling(new BigDecimal("0.5"), Bottling.Material.CAN));

        var catalog = new BeerCatalog(List.of(b1, b2));
        var sorted = new BeerService().sortByName(catalog);

        assertEquals("Alpha", sorted.get(0).getName());
        assertEquals("Zeta", sorted.get(1).getName());
    }
}
