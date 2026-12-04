package omi.flyweights.bmv.bmvmarketdata.product26.intra.v1_1.enums;

/**
 * Type of Price sent. See Catalogue of types of price on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceType {

    /**
     * Reference
     */
    REFERENCE('R'),

    /**
     * Closing Price
     */
    CLOSING_PRICE('C'),

    /**
     * INAV (for ITCH INDEX only)
     */
    INAV('I'),

    /**
     * Volume Weighted Average Price
     */
    VOLUME_WEIGHTED_AVERAGE_PRICE('V');

    private static final PriceType[] BY_WIRE = new PriceType[256];

    static {
        for (PriceType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriceType(char wire) {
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
    public static PriceType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
