package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums;

/**
 * For regular order: L: Limit (price set in message) O: At Opening price W: At any price (Market Order)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceType {

    /**
     * Limit Price Set In Message
     */
    LIMIT_PRICE_SET_IN_MESSAGE('L'),

    /**
     * At Opening Price
     */
    AT_OPENING_PRICE('O'),

    /**
     * At Any Price Market Order
     */
    AT_ANY_PRICE_MARKET_ORDER('W');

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
