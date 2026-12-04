package omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.enums;

/**
 * Position update for the account
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OpenClose {

    /**
     * Default for the account
     */
    DEFAULT((short) 0),

    /**
     * Open
     */
    OPEN((short) 1),

    /**
     * Close Net
     */
    CLOSE_NET((short) 2);

    private static final OpenClose[] BY_WIRE = new OpenClose[256];

    static {
        for (OpenClose value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OpenClose(short wire) {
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
    public static OpenClose get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
