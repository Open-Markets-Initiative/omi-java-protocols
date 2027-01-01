package omi.flyweights.moex.asts.orderentry.twime.v1_2.enums;

/**
 * ComplianceID
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ComplianceId {

    /**
     * ComplianceID
     */
    NO_VALUE(' '),

    /**
     * because of auto-following algorithm
     */
    AUTO_FOLLOWING_ALGORITHM('A'),

    /**
     * by algorithmic code
     */
    ALGORITHMIC_CODE('R'),

    /**
     * Stop Loss/Take Profit
     */
    STOP_LOSS_TAKE_PROFIT('S'),

    /**
     * Position closing due to not executed Margin Call
     */
    POSITION_CLOSING_MARGIN_CALL('D'),

    /**
     * manual entry
     */
    MANUAL_ENTRY('M');

    private static final ComplianceId[] BY_WIRE = new ComplianceId[256];

    static {
        for (ComplianceId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ComplianceId(char wire) {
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
    public static ComplianceId get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
