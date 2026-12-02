package omi.flyweights.eurex.t7.eti.fbe.v14_1.enums;

/**
 * Defines the ReversalIndicator values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ReversalIndicator {

    /**
     * No
     */
    NO((short) 0),

    /**
     * Yes
     */
    YES((short) 1),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final ReversalIndicator[] BY_WIRE = new ReversalIndicator[256];

    static {
        for (ReversalIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ReversalIndicator(short wire) {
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
    public static ReversalIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
