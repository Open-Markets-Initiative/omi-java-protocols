package omi.flyweights.eurex.t7.xti.fbe.v10_1.enums;

/**
 * Defines the QuotingStatus values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuotingStatus {

    /**
     * Open/Active
     */
    OPEN_ACTIVE((short) 1),

    /**
     * Open/Working
     */
    OPEN_IDLE((short) 2),

    /**
     * Closed/Inactive
     */
    CLOSED_INACTIVE((short) 3),

    /**
     * Open/Not Responded
     */
    OPEN_NOT_RESPONDED((short) 4),

    /**
     * Pre-funding amount not sufficient.
     */
    PRE_FUNDING_NOT_SUFFICIENT((short) 5),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final QuotingStatus[] BY_WIRE = new QuotingStatus[256];

    static {
        for (QuotingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuotingStatus(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static QuotingStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
