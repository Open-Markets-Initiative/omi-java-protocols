package omi.flyweights.eurex.t7.eti.fbe.v8_1.enums;

/**
 * Defines the QuoteRefPriceSource values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteRefPriceSource {

    /**
     * Underlying
     */
    UNDERLYING((short) 1),

    /**
     * Custom underlying price
     */
    CUSTOM_UNDERLYING_PRICE((short) 2),

    /**
     * Reference price
     */
    REF_PRICE((short) 3),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final QuoteRefPriceSource[] BY_WIRE = new QuoteRefPriceSource[256];

    static {
        for (QuoteRefPriceSource value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuoteRefPriceSource(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static QuoteRefPriceSource get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
