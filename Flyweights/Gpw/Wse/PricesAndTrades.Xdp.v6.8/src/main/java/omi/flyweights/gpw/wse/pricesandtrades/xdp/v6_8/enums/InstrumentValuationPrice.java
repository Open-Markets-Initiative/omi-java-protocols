package omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.enums;

/**
 * Indicates whether the data item "last price" is a valuation price following a valuation trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentValuationPrice {

    /**
     * Not A Valuation Price
     */
    NOT_A_VALUATION_PRICE('0'),

    /**
     * Valuation Price
     */
    VALUATION_PRICE('1');

    private static final InstrumentValuationPrice[] BY_WIRE = new InstrumentValuationPrice[256];

    static {
        for (InstrumentValuationPrice value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InstrumentValuationPrice(char wire) {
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
    public static InstrumentValuationPrice get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
