package omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.enums;

/**
 * Status of the auction.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AonStatus {

    /**
     * Active
     */
    ACTIVE('A'),

    /**
     * Completed
     */
    COMPLETED('C'),

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Inactive
     */
    INACTIVE('I'),

    /**
     * Cancelled
     */
    CANCELLED('X');

    private static final AonStatus[] BY_WIRE = new AonStatus[256];

    static {
        for (AonStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AonStatus(char wire) {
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
    public static AonStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
