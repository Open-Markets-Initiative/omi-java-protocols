package omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums;

/**
 * Whether Control initiated the approval
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InitiatedByControl {

    /**
     * Initiated By Control
     */
    INITIATED_BY_CONTROL('Y'),

    /**
     * Not Initiated By Control
     */
    NOT_INITIATED_BY_CONTROL('N');

    private static final InitiatedByControl[] BY_WIRE = new InitiatedByControl[256];

    static {
        for (InitiatedByControl value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InitiatedByControl(char wire) {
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
    public static InitiatedByControl get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
