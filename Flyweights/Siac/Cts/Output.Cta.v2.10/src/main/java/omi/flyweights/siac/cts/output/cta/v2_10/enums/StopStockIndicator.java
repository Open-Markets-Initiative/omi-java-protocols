package omi.flyweights.siac.cts.output.cta.v2_10.enums;

/**
 * The transaction that constituted the trade-through was the execution by a trading center of an order for which, at the time of receipt of the order, the trading center had guaranteed an execution at no worse than a specified price
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StopStockIndicator {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('0'),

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
