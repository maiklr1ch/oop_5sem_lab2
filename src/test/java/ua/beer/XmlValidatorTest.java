package ua.beer;

import org.junit.jupiter.api.Test;
import ua.beer.service.XmlValidator;
import ua.beer.util.XmlIO;

import static org.junit.jupiter.api.Assertions.*;

class XmlValidatorTest {

    @Test
    void validXmlPasses() {
        assertDoesNotThrow(() ->
                new XmlValidator().validate(XmlIO.resource("beer.xml"), XmlIO.resource("beer.xsd")));
    }

    @Test
    void invalidXmlFails() {
        assertThrows(Exception.class, () ->
                new XmlValidator().validate(XmlIO.resource("invalid-beer.xml"), XmlIO.resource("beer.xsd")));
    }
}
