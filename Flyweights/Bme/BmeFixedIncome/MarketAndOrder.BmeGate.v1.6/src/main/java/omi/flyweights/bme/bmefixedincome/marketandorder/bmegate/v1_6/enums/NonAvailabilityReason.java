package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

/**
 * Reason security halted
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum NonAvailabilityReason {

    /**
     * Not Halted
     */
    NOT_HALTED((short) 0),

    /**
     * Halted By Regulator
     */
    HALTED_BY_REGULATOR((short) 100),

    /**
     * Halted By Market Surveillance
     */
    HALTED_BY_MARKET_SURVEILLANCE((short) 101),

    /**
     * Knock Out
     */
    KNOCK_OUT((short) 102),

    /**
     * Knock In Pending
     */
    KNOCK_IN_PENDING((short) 103);

    private static final NonAvailabilityReason[] BY_WIRE = new NonAvailabilityReason[256];

    static {
        for (NonAvailabilityReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    NonAvailabilityReason(short wire) {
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
    public static NonAvailabilityReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
