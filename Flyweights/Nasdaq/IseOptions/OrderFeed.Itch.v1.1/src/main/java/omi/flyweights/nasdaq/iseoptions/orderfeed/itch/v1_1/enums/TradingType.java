package omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.enums;

/**
 * Indicates what kind of option this is
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingType {

    /**
     * Equity
     */
    EQUITY('E'),

    /**
     * Index
     */
    INDEX('I'),

    /**
     * ETF
     */
    ETF('F'),

    /**
     * Currency
     */
    CURRENCY('C');

    private static final TradingType[] BY_WIRE = new TradingType[256];

    static {
        for (TradingType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingType(char wire) {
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
    public static TradingType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
