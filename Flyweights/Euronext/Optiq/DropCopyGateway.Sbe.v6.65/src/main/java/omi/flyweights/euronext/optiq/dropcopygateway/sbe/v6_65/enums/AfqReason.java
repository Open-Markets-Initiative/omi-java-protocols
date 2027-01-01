package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.enums;

/**
 * aFQReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AfqReason {

    /**
     * Quote_cancelled_by_the_Liquidity_Provider
     */
    QUOTE_CANCELLED_BY_THE_LIQUIDITY_PROVIDER((short) 1),

    /**
     * Quote_cancelled_by_Market_Control
     */
    QUOTE_CANCELLED_BY_MARKET_CONTROL((short) 2),

    /**
     * No_quote_M_minutes_before_an_uncrossing
     */
    NO_QUOTE_M_MINUTES_BEFORE_AN_UNCROSSING((short) 3),

    /**
     * No_quote_S_seconds_before_an_uncrossing
     */
    NO_QUOTE_S_SECONDS_BEFORE_AN_UNCROSSING((short) 4),

    /**
     * Quote_completely_matched
     */
    QUOTE_COMPLETELY_MATCHED((short) 5),

    /**
     * aFQReason
     */
    NO_VALUE((short) 255);

    private static final AfqReason[] BY_WIRE = new AfqReason[256];

    static {
        for (AfqReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AfqReason(short wire) {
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
    public static AfqReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
