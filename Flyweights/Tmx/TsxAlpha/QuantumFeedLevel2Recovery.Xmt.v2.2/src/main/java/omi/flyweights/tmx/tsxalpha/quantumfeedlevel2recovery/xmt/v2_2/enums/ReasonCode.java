package omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.enums;

/**
 * Reason code for the jump.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ReasonCode {

    /**
     * Do not resend.
     */
    DO_NOT_RESEND((short) 1),

    /**
     * No longer available.
     */
    NO_LONGER_AVAILABLE((short) 2),

    /**
     * Disaster.
     */
    DISASTER((short) 3);

    private static final ReasonCode[] BY_WIRE = new ReasonCode[256];

    static {
        for (ReasonCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ReasonCode(short wire) {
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
    public static ReasonCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
