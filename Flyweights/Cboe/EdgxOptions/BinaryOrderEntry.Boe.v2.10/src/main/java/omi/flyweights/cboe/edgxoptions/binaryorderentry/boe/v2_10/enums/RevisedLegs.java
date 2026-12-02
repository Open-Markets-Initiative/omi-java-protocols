package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.enums;

/**
 * Indicates if the legs on the created complex strategy have been reordered from the original request.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RevisedLegs {

    /**
     * Not Reordered
     */
    NOT_REORDERED('1'),

    /**
     * Reordered
     */
    REORDERED('2');

    private static final RevisedLegs[] BY_WIRE = new RevisedLegs[256];

    static {
        for (RevisedLegs value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RevisedLegs(char wire) {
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
    public static RevisedLegs get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
