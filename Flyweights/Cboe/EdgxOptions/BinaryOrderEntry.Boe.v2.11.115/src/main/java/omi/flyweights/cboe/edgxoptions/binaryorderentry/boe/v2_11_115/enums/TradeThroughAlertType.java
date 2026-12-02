package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums;

/**
 * Defines the TradeThroughAlertType values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeThroughAlertType {

    /**
     * No trade through
     */
    NO_TRADE_THROUGH('0'),

    /**
     * NBBO
     */
    NBBO('1'),

    /**
     * BBO (local best bid or offer)
     */
    BBO('2'),

    /**
     * SBBO (market quote of complex derived by legs)
     */
    SBBO('3'),

    /**
     * Book trade through (trade through customer size)
     */
    BOOK_TRADE_THROUGH('4'),

    /**
     * Due Dilligence trade through
     */
    DUE_DILLIGENCE_TRADE_THROUGH('5');

    private static final TradeThroughAlertType[] BY_WIRE = new TradeThroughAlertType[256];

    static {
        for (TradeThroughAlertType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeThroughAlertType(char wire) {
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
    public static TradeThroughAlertType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
