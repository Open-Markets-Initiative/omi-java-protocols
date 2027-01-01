package omi.flyweights.nasdaq.nsmequities.orders.ouch.v5_0.enums;

/**
 * HandleInst
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum HandleInst {

    /**
     * no handling instructions
     */
    NO_HANDLING_INSTRUCTIONS(' '),

    /**
     * imbalance only (CrossType O and C)
     */
    IMBALANCE_ONLY('I'),

    /**
     * retail order type 1 (CrossType R)
     */
    RETAIL_ORDER_TYPE_1('O'),

    /**
     * retail order type 2 (CrossType R)
     */
    RETAIL_ORDER_TYPE_2('T'),

    /**
     * retail price improvement (CrossType R)
     */
    RETAIL_PRICE_IMPROVEMENT('Q'),

    /**
     * Extended Life + Continuous (CrossType E)
     */
    EXTENDED_LIFE_CONTINUOUS('B'),

    /**
     * Direct Listing Capital Raise (CrossType H)
     */
    DIRECT_LISTING_CAPITAL_RAISE('D');

    private static final HandleInst[] BY_WIRE = new HandleInst[256];

    static {
        for (HandleInst value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    HandleInst(char wire) {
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
    public static HandleInst get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
