package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_63.enums;

/**
 * declarationEventType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DeclarationEventType {

    /**
     * New
     */
    NEW((short) 1),

    /**
     * Confirmed
     */
    CONFIRMED((short) 2),

    /**
     * Canceled
     */
    CANCELED((short) 3),

    /**
     * Matched
     */
    MATCHED((short) 4),

    /**
     * Rejected
     */
    REJECTED((short) 5),

    /**
     * Refused
     */
    REFUSED((short) 6),

    /**
     * Expired
     */
    EXPIRED((short) 7),

    /**
     * Eliminated_by_the_System
     */
    ELIMINATED_BY_THE_SYSTEM((short) 8),

    /**
     * Declaration_Created_by_MO
     */
    DECLARATION_CREATED_BY_MO((short) 9),

    /**
     * Cancelled_Upon_CSD_request
     */
    CANCELLED_UPON_CSD_REQUEST((short) 10);

    private static final DeclarationEventType[] BY_WIRE = new DeclarationEventType[256];

    static {
        for (DeclarationEventType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    DeclarationEventType(short wire) {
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
    public static DeclarationEventType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
