package omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.enums;

/**
 * Whether the order is currently being worked on
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum WorkingIndicator {

    /**
     * Unset
     */
    UNSET((short) 0),

    /**
     * Order Is Being Worked
     */
    ORDER_IS_BEING_WORKED((short) 1),

    /**
     * Order Is Not Currently In A Working State
     */
    ORDER_IS_NOT_CURRENTLY_IN_A_WORKING_STATE((short) 2);

    private static final WorkingIndicator[] BY_WIRE = new WorkingIndicator[256];

    static {
        for (WorkingIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    WorkingIndicator(short wire) {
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
    public static WorkingIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
