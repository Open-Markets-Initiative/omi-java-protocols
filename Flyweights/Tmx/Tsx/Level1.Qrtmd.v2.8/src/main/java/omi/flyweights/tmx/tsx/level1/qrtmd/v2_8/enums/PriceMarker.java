package omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.enums;

/**
 * Identifies the price type.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceMarker {

    /**
     * Indicative Closing Price
     */
    INDICATIVE_CLOSING_PRICE('C'),

    /**
     * Calculated Opening Price
     */
    CALCULATED_OPENING_PRICE('O');

    private static final PriceMarker[] BY_WIRE = new PriceMarker[256];

    static {
        for (PriceMarker value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriceMarker(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static PriceMarker get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
