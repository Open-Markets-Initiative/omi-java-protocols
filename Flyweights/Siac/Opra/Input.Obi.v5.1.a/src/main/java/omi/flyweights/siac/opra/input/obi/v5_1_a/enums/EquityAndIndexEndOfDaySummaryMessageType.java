package omi.flyweights.siac.opra.input.obi.v5_1_a.enums;

/**
 * Equity And Index End Of Day Summary message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EquityAndIndexEndOfDaySummaryMessageType {

    /**
     * End Of Day Summary
     */
    END_OF_DAY_SUMMARY(' ');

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
