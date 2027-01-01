package omi.flyweights.moex.asts.orderentry.twime.v1_2.enums;

/**
 * SessionRejectReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SessionRejectReason {

    /**
     * UserNameInvalid
     */
    USER_NAME_INVALID((short) 1),

    /**
     * ValueIsIncorrect
     */
    VALUE_IS_INCORRECT((short) 5),

    /**
     * SystemIsUnavailable
     */
    SYSTEM_IS_UNAVAILABLE((short) 100),

    /**
     * ClOrdIdIsNotUnique
     */
    CL_ORD_ID_IS_NOT_UNIQUE((short) 101),

    /**
     * Other
     */
    OTHER((short) 99);

    private static final SessionRejectReason[] BY_WIRE = new SessionRejectReason[256];

    static {
        for (SessionRejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SessionRejectReason(short wire) {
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
    public static SessionRejectReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
