package omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_57.enums;

/**
 * Defines the LocateReqd values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LocateReqd {

    /**
     * Client affirms ability to borrow (default)
     */
    CLIENT_AFFIRMS_ABILITY_TO_BORROW('N'),

    /**
     * Client does not affirm ability to borrow (results in reject)
     */
    CLIENT_DOES_NOT_AFFIRM_ABILITY_TO_BORROW('Y');

    private static final LocateReqd[] BY_WIRE = new LocateReqd[256];

    static {
        for (LocateReqd value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LocateReqd(char wire) {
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
    public static LocateReqd get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
