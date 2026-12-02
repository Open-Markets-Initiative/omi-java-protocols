package omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.enums;

/**
 * Position update indicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OpenClose {

    /**
     * No change to the current position.
     */
    NO_CHANGE((short) 0),

    /**
     * Open position.
     */
    OPEN((short) 1),

    /**
     * Close or net the position.
     */
    CLOSE_NET((short) 2),

    /**
     * Mandatory close of the position.
     */
    MANDATORY_CLOSE((short) 3),

    /**
     * Default behavior for the account.
     */
    DEFAULT((short) 4);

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
