package omi.flyweights.omi.sbe.example.sbe.v2.enums;

/**
 * tickerType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TickerType {

    /**
     * EQUITY
     */
    EQUITY('E'),

    /**
     * FUTURES
     */
    FUTURES('F'),

    /**
     * EQUITY_OPTION
     */
    EQUITY_OPTION('O'),

    /**
     * FUTURES_OPTION
     */
    FUTURES_OPTION('P'),

    /**
     * SPREAD
     */
    SPREAD('S'),

    /**
     * INDEX
     */
    INDEX('I'),

    /**
     * INDEX_OPTION
     */
    INDEX_OPTION('X'),

    /**
     * Option on a spot currency rate (e.g. HKEX USD/CNH options: physical delivery at the spot fixing), not on a currency future.
     */
    CURRENCY_OPTION('C'),

    /**
     * UNSET
     */
    UNSET('U');

    private static final TickerType[] BY_WIRE = new TickerType[256];

    static {
        for (TickerType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TickerType(char wire) {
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
    public static TickerType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
