package omi.flyweights.eurex.t7.eti.fbe.v12_1.enums;

/**
 * Defines the EventType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum EventType {

    /**
     * Swap Start Date
     */
    SWAP_START_DATE((short) 8),

    /**
     * Swap End Date
     */
    SWAP_END_DATE((short) 9),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final EventType[] BY_WIRE = new EventType[256];

    static {
        for (EventType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    EventType(short wire) {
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
    public static EventType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
