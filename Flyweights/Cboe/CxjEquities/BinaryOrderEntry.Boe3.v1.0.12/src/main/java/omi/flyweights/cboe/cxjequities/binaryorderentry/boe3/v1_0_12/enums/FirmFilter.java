package omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.enums;

/**
 * 1st character: Firm Filter
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FirmFilter {

    /**
     * No filtering by firm is performed
     */
    NO_FILTERING_BY_FIRM('A'),

    /**
     * All orders that were sent under the firm specified in TradingFirm will be cancelled
     */
    SPECIFIED_TRADING_FIRM('F');

    private static final FirmFilter[] BY_WIRE = new FirmFilter[256];

    static {
        for (FirmFilter value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    FirmFilter(char wire) {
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
    public static FirmFilter get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
