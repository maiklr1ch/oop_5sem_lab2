package ua.beer.util;

import java.io.InputStream;

public final class XmlIO {
    private XmlIO() {}

    public static InputStream resource(String name) {
        InputStream in = XmlIO.class.getClassLoader().getResourceAsStream(name);
        if (in == null) throw new IllegalArgumentException("Resource not found: " + name);
        return in;
    }
}
