package omi.flyweights.siac.opra.output.obi.v6_3_a.enums;

/**
 * Equity and Index End of Day Summary Message Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EquityAndIndexEndOfDaySummaryMessageType {

    /**
     * Equity and Index End of Day Summary Message
     */
    EQUITY_AND_INDEX_END_OF_DAY_SUMMARY(' ');

    private static final EquityAndIndexEndOfDaySummaryMessageType[] BY_WIRE = new EquityAndIndexEndOfDaySummaryMessageType[256];

    static {
        for (EquityAndIndexEndOfDaySummaryMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EquityAndIndexEndOfDaySummaryMessageType(char wire) {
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
    public static EquityAndIndexEndOfDaySummaryMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
