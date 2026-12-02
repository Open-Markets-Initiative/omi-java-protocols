package omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.enums;

/**
 * Cancellation scope
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Scope {

    /**
     * Applies to all orders for the participant.
     */
    PARTICIPANT((short) 1);

    private static final Scope[] BY_WIRE = new Scope[256];

    static {
        for (Scope value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Scope(short wire) {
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
    public static Scope get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
