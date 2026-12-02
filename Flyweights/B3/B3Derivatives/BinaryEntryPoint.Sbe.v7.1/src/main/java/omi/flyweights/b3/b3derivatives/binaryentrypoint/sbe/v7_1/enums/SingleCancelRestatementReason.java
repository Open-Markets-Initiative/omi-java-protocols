package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums;

/**
 * execRestatementReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SingleCancelRestatementReason {

    /**
     * CANCEL_ORDER_DUE_TO_OPERATIONAL_ERROR
     */
    CANCEL_ORDER_DUE_TO_OPERATIONAL_ERROR((short) 203),

    /**
     * execRestatementReason
     */
    NO_VALUE((short) 0);

    private static final SingleCancelRestatementReason[] BY_WIRE = new SingleCancelRestatementReason[256];

    static {
        for (SingleCancelRestatementReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SingleCancelRestatementReason(short wire) {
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
    public static SingleCancelRestatementReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
