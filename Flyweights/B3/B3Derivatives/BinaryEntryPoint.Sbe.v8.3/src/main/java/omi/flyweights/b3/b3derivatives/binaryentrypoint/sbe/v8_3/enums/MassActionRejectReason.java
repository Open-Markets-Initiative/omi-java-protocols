package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.enums;

/**
 * massActionRejectReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MassActionRejectReason {

    /**
     * MASS_ACTION_NOT_SUPPORTED
     */
    MASS_ACTION_NOT_SUPPORTED((short) 0),

    /**
     * INVALID_OR_UNKNOWN_MARKET_SEGMENT
     */
    INVALID_OR_UNKNOWN_MARKET_SEGMENT((short) 8),

    /**
     * OTHER
     */
    OTHER((short) 99),

    /**
     * massActionRejectReason
     */
    NO_VALUE((short) 255);

    private static final MassActionRejectReason[] BY_WIRE = new MassActionRejectReason[256];

    static {
        for (MassActionRejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MassActionRejectReason(short wire) {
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
    public static MassActionRejectReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
