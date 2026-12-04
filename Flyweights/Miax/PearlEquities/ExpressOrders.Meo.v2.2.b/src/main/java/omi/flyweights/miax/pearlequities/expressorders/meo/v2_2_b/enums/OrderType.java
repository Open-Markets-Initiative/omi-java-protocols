package omi.flyweights.miax.pearlequities.expressorders.meo.v2_2_b.enums;

/**
 * Order Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderType {

    /**
     * Limit
     */
    LIMIT('1'),

    /**
     * Market
     */
    MARKET('2'),

    /**
     * Midpoint Peg
     */
    MIDPOINT_PEG('M'),

    /**
     * Midpoint Peg But Do Not Match When Nbbo Is Locked
     */
    MIDPOINT_PEG_BUT_DO_NOT_MATCH_WHEN_NBBO_IS_LOCKED('m'),

    /**
     * Primary Peg
     */
    PRIMARY_PEG('R'),

    /**
     * Primary Peg But Do Not Match When Nbbo Is Locked
     */
    PRIMARY_PEG_BUT_DO_NOT_MATCH_WHEN_NBBO_IS_LOCKED('r');

    private static final OrderType[] BY_WIRE = new OrderType[256];

    static {
        for (OrderType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderType(char wire) {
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
    public static OrderType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
