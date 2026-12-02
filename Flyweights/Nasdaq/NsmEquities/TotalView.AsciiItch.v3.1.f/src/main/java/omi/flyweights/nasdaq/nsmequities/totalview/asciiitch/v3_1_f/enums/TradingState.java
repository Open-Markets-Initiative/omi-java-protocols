package omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.enums;

/**
 * The current trading state for the stock. The 3.1f table gives only the allowable values for this field.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingState {

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Quotation only period
     */
    QUOTATION_ONLY_PERIOD('Q'),

    /**
     * Trading on NASDAQ
     */
    TRADING('T');

    private static final TradingState[] BY_WIRE = new TradingState[256];

    static {
        for (TradingState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingState(char wire) {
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
    public static TradingState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
