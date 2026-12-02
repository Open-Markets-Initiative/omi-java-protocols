package omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums;

/**
 * See Appendix A on the trading status codes
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingStatus {

    /**
     * Open
     */
    OPEN('O'),

    /**
     * Close
     */
    CLOSE('C'),

    /**
     * Expired
     */
    EXPIRED('E'),

    /**
     * Pre Open
     */
    PRE_OPEN('1'),

    /**
     * Pre Close
     */
    PRE_CLOSE('2');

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
