package omi.flyweights.siac.cts.input.cta.v2_8_b.enums;

/**
 * Identifies whether a trade is considered a stop stock at the time of the trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StopStockIndicator {

    /**
     * Stop Stock Not Applicable
     */
    STOP_STOCK_NOT_APPLICABLE('0'),

    /**
     * Stop Stock
     */
    STOP_STOCK('1');

    private static final StopStockIndicator[] BY_WIRE = new StopStockIndicator[256];

    static {
        for (StopStockIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StopStockIndicator(char wire) {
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
    public static StopStockIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
