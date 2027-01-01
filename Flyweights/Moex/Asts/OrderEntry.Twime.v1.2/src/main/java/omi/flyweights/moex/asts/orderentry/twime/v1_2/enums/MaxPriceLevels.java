package omi.flyweights.moex.asts.orderentry.twime.v1_2.enums;

/**
 * MaxPriceLevels
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum MaxPriceLevels {

    /**
     * Price split allowed
     */
    SPLIT((byte) 0),

    /**
     * One price only
     */
    ONE((byte) 1);

    private static final MaxPriceLevels[] BY_WIRE = new MaxPriceLevels[256];

    static {
        for (MaxPriceLevels value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    MaxPriceLevels(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MaxPriceLevels get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
