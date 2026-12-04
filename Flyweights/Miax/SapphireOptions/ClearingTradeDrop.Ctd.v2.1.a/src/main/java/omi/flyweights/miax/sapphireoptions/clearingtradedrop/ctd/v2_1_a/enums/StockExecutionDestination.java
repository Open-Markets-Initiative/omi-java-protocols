package omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

/**
 * Stock leg: Stock trading/reporting venue that will report and clear the stock leg trade.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StockExecutionDestination {

    /**
     * Stock leg: NASDAQ TRF
     */
    NASDAQ_TRF('1'),

    /**
     * Option leg: ‘ ‘ (space) – Not Applicable
     */
    NOT_APPLICABLE(' ');

    private static final StockExecutionDestination[] BY_WIRE = new StockExecutionDestination[256];

    static {
        for (StockExecutionDestination value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StockExecutionDestination(char wire) {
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
    public static StockExecutionDestination get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
