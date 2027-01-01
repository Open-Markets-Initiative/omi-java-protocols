package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_56.enums;

/**
 * declarationKillReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DeclarationKillReason {

    /**
     * Canceled_by_Entering_Firm
     */
    CANCELED_BY_ENTERING_FIRM((short) 1),

    /**
     * Refused_by_Counterpart
     */
    REFUSED_BY_COUNTERPART((short) 2),

    /**
     * Canceled_by_MO
     */
    CANCELED_BY_MO((short) 3),

    /**
     * Expired
     */
    EXPIRED((short) 4),

    /**
     * Eliminated_by_the_System
     */
    ELIMINATED_BY_THE_SYSTEM((short) 5),

    /**
     * Cancelled_Upon_CSD_request
     */
    CANCELLED_UPON_CSD_REQUEST((short) 6);

    private static final DeclarationKillReason[] BY_WIRE = new DeclarationKillReason[256];

    static {
        for (DeclarationKillReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    DeclarationKillReason(short wire) {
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
    public static DeclarationKillReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
