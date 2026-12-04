package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums;

/**
 * Session-level default BOLD designation
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BoldDesignation {

    /**
     * Not applicable or do not change default
     */
    NOT_APPLICABLE((short) 0),

    /**
     * BOLD expose order information only
     */
    EXPOSE_ORDER_INFO_ONLY((short) 4),

    /**
     * BOLD expose order information and capacity
     */
    EXPOSE_ORDER_INFO_AND_CAPACITY((short) 5),

    /**
     * BOLD expose order information and participant ID
     */
    EXPOSE_ORDER_INFO_AND_PARTICIPANT_ID((short) 6),

    /**
     * BOLD expose order information, capacity, and participant ID
     */
    EXPOSE_ORDER_INFO_CAPACITY_AND_PARTICIPANT_ID((short) 7),

    /**
     * No BOLD designation defaulting
     */
    NO_BOLD_DEFAULTING((short) 8);

    private static final BoldDesignation[] BY_WIRE = new BoldDesignation[256];

    static {
        for (BoldDesignation value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    BoldDesignation(short wire) {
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
    public static BoldDesignation get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
