package omi.flyweights.cme.globex.streamlined.sbe.v5_8.enums;

/**
 * Code to represent the type of event.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum EventTypeIndices {

    /**
     * Activation
     */
    ACTIVATION((short) 5),

    /**
     * Deletion
     */
    DELETION((short) 6),

    /**
     * Modification
     */
    MODIFICATION((short) 120);

    private static final EventTypeIndices[] BY_WIRE = new EventTypeIndices[256];

    static {
        for (EventTypeIndices value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    EventTypeIndices(short wire) {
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
    public static EventTypeIndices get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
