package omi.flyweights.tadawul.saudiexchange.orderentry.ouch.v0_7.enums;

/**
 * The reason the order was rejected. Refer to reason codes enum
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RejectedReason {

    /**
     * Order Not Allowed At This Time
     */
    ORDER_NOT_ALLOWED_AT_THIS_TIME('R'),

    /**
     * Invalid Order Type Eg Bad Time In Force
     */
    INVALID_ORDER_TYPE_EG_BAD_TIME_IN_FORCE('Y'),

    /**
     * Invalid Account
     */
    INVALID_ACCOUNT('a'),

    /**
     * Invalid Csd Account
     */
    INVALID_CSD_ACCOUNT('c'),

    /**
     * Orderbook Is Not Tradeable
     */
    ORDERBOOK_IS_NOT_TRADEABLE('H'),

    /**
     * Invalid Orderbook Identifier
     */
    INVALID_ORDERBOOK_IDENTIFIER('S'),

    /**
     * Invalid Minimum Quantity
     */
    INVALID_MINIMUM_QUANTITY('N'),

    /**
     * Invalid Price
     */
    INVALID_PRICE('X'),

    /**
     * Invalid Quantity
     */
    INVALID_QUANTITY('Z'),

    /**
     * Flow Control Throttled
     */
    FLOW_CONTROL_THROTTLED('F'),

    /**
     * Invalid Self Match Prevention Id
     */
    INVALID_SELF_MATCH_PREVENTION_ID('s'),

    /**
     * Market Maker Restriction
     */
    MARKET_MAKER_RESTRICTION('M'),

    /**
     * Unknown
     */
    UNKNOWN('W');

    private static final RejectedReason[] BY_WIRE = new RejectedReason[256];

    static {
        for (RejectedReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RejectedReason(char wire) {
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
    public static RejectedReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
