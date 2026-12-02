package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_20.enums;

/**
 * Field is provided as a convenience to determine whether an Order Execution message is a preliminary notification representing a pending trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PendingStatus {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('N'),

    /**
     * Pending
     */
    PENDING('P');

    private static final PendingStatus[] BY_WIRE = new PendingStatus[256];

    static {
        for (PendingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PendingStatus(char wire) {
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
    public static PendingStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
