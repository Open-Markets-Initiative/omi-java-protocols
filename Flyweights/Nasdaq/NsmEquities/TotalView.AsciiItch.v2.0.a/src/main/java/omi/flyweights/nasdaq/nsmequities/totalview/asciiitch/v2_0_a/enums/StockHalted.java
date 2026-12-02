package omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v2_0_a.enums;

/**
 * Indicates if the stock symbol is halted on NASDAQ system.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StockHalted {

    /**
     * True, stock is halted
     */
    HALTED('T'),

    /**
     * False, stock is trading normally
     */
    TRADING('F');

    private static final StockHalted[] BY_WIRE = new StockHalted[256];

    static {
        for (StockHalted value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StockHalted(char wire) {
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
    public static StockHalted get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
