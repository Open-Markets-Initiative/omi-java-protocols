package omi.flyweights.nyse.nyseequities.openbook.ultra.v2_1_b.enums;

/**
 * The current trading status of the equity.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingStatus {

    /**
     * Pre Opening
     */
    PRE_OPENING('P'),

    /**
     * Core Session
     */
    CORE_SESSION('O'),

    /**
     * Closed
     */
    CLOSED('X'),

    /**
     * Halted
     */
    HALTED('H');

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
