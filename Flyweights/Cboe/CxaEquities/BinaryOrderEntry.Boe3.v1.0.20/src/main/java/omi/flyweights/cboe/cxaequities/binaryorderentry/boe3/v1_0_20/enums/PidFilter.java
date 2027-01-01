package omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums;

/**
 * 1st character: PID Filter
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PidFilter {

    /**
     * No filtering by PID is performed
     */
    NO_FILTERING_BY_PID('A'),

    /**
     * All orders that were sent under the PID specified in TradingParticipantID will be cancelled
     */
    SPECIFIED_TRADING_PARTICIPANT_ID('F');

    private static final PidFilter[] BY_WIRE = new PidFilter[256];

    static {
        for (PidFilter value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PidFilter(char wire) {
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
    public static PidFilter get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
