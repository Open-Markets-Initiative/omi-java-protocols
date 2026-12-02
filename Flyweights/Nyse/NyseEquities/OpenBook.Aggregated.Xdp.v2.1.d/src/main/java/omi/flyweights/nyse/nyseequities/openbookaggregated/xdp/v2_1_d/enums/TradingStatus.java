package omi.flyweights.nyse.nyseequities.openbookaggregated.xdp.v2_1_d.enums;

/**
 * This field indicates the market condition of the security.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingStatus {

    /**
     * Pre Opening
     */
    PRE_OPENING('P'),

    /**
     * Begin Accepting Orders
     */
    BEGIN_ACCEPTING_ORDERS('B'),

    /**
     * Early Session
     */
    EARLY_SESSION('E'),

    /**
     * Core Session
     */
    CORE_SESSION('O'),

    /**
     * Late Session
     */
    LATE_SESSION('L'),

    /**
     * Closed
     */
    CLOSED('C'),

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Suspended
     */
    SUSPENDED('6');

    private static final TradingStatus[] BY_WIRE = new TradingStatus[256];

    static {
        for (TradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingStatus(char wire) {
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
    public static TradingStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
