package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_b.enums;

/**
 * Event Reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventReason {

    /**
     * This Event Resulted From Automaticmarket Driven Event
     */
    THIS_EVENT_RESULTED_FROM_AUTOMATICMARKET_DRIVEN_EVENT('A'),

    /**
     * Emerald Manually Initiated This Event
     */
    EMERALD_MANUALLY_INITIATED_THIS_EVENT('M');

    private static final EventReason[] BY_WIRE = new EventReason[256];

    static {
        for (EventReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EventReason(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static EventReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
