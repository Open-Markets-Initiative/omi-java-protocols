package omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.enums;

/**
 * Whether the security is deleted
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DeleteFlag {

    /**
     * Deleted
     */
    DELETED('Y'),

    /**
     * Not deleted
     */
    NOT_DELETED('N');

    private static final DeleteFlag[] BY_WIRE = new DeleteFlag[256];

    static {
        for (DeleteFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DeleteFlag(char wire) {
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
    public static DeleteFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
