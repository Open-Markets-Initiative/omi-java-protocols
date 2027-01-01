package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_16.enums;

/**
 * changeType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ChangeType {

    /**
     * Status_Changes
     */
    STATUS_CHANGES((short) 0),

    /**
     * Scheduled_Event_Notification
     */
    SCHEDULED_EVENT_NOTIFICATION((short) 1),

    /**
     * Status_Change_and_Scheduled_Event_Notification
     */
    STATUS_CHANGE_AND_SCHEDULED_EVENT_NOTIFICATION((short) 2);

    private static final ChangeType[] BY_WIRE = new ChangeType[256];

    static {
        for (ChangeType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ChangeType(short wire) {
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
    public static ChangeType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
