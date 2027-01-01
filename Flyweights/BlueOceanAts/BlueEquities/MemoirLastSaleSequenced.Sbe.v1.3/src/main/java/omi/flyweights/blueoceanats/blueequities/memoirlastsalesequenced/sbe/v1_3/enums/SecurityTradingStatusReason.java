package omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.enums;

/**
 * The source of the trading status change
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityTradingStatusReason {

    /**
     * None
     */
    NONE('X'),

    /**
     * Regulatory
     */
    REGULATORY('R'),

    /**
     * Administrative
     */
    ADMINISTRATIVE('A');

    private static final SecurityTradingStatusReason[] BY_WIRE = new SecurityTradingStatusReason[256];

    static {
        for (SecurityTradingStatusReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SecurityTradingStatusReason(char wire) {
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
    public static SecurityTradingStatusReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
