package omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums;

/**
 * Defines the PendingStatus values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PendingStatus {

    /**
     * Not applicable
     */
    NOT_APPLICABLE('N'),

    /**
     * Pending See ‘Section Error! Reference source not found. – Error! Reference source not found.’ For a description products for which PendingStatus is applicable.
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
