package ua.beer.model;

import java.math.BigDecimal;
import java.util.Objects;

public class Bottling {
    public enum Material { GLASS, CAN, PLASTIC, KEG }

    private final BigDecimal volume;
    private final Material material;

    public Bottling(BigDecimal volume, Material material) {
        this.volume = volume;
        this.material = material;
    }

    public BigDecimal getVolume() { return volume; }
    public Material getMaterial() { return material; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Bottling bottling)) return false;
        return Objects.equals(volume, bottling.volume) && material == bottling.material;
    }
    @Override public int hashCode() { return Objects.hash(volume, material); }
}
