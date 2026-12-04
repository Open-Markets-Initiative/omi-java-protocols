package omi.flyweights.memx.memxequities.memo.sbe.v1_9.enums;

/**
 * When ExecRestatementReason = 99 (Other) this field contains additional information about the restatement.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExtendedRestatementReason {

    /**
     * None
     */
    NONE((short) 0),

    /**
     * SetNBBO
     */
    SET_NBBO((short) 1),

    /**
     * JoinedNBBO
     */
    JOINED_NBBO((short) 2),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255),

    /**
     * ExtendedRestatementReason
     */
    NO_VALUE((short) 255);

    private static final ExtendedRestatementReason[] BY_WIRE = new ExtendedRestatementReason[256];

    static {
        for (ExtendedRestatementReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ExtendedRestatementReason(short wire) {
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
    public static ExtendedRestatementReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
