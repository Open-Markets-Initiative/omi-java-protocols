package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums;

/**
 * Must contain one of the following Price Types: C = Committed L = Limit (price set in message) O = At opening price M = At best opposite price (Top Order)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceType {

    /**
     * Committed
     */
    COMMITTED('C'),

    /**
     * Limit Price Set In Message
     */
    LIMIT_PRICE_SET_IN_MESSAGE('L'),

    /**
     * At Opening Price
     */
    AT_OPENING_PRICE('O'),

    /**
     * At Best Opposite Price Top Order
     */
    AT_BEST_OPPOSITE_PRICE_TOP_ORDER('M');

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
