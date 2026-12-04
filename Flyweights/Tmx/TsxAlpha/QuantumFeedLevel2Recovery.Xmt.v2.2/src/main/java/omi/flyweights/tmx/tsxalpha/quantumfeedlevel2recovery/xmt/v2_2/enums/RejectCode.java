package omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.enums;

/**
 * Code for rejection.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RejectCode {

    /**
     * Information.
     */
    INFORMATION((short) 0),

    /**
     * Warning.
     */
    WARNING((short) 1),

    /**
     * Critical.
     */
    CRITICAL((short) 2),

    /**
     * Fatal.
     */
    FATAL((short) 3);

    private static final RejectCode[] BY_WIRE = new RejectCode[256];

    static {
        for (RejectCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RejectCode(short wire) {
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
    public static RejectCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
