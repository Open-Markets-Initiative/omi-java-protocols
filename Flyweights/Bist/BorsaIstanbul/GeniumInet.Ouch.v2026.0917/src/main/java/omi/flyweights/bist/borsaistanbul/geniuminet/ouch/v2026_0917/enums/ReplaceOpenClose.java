package omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2026_0917.enums;

/**
 * Position update for the account
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ReplaceOpenClose {

    /**
     * No Change
     */
    NO_CHANGE((short) 0),

    /**
     * Open
     */
    OPEN((short) 1),

    /**
     * Close Net
     */
    CLOSE_NET((short) 2),

    /**
     * Default for the account
     */
    DEFAULT((short) 4);

    private static final ReplaceOpenClose[] BY_WIRE = new ReplaceOpenClose[256];

    static {
        for (ReplaceOpenClose value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ReplaceOpenClose(short wire) {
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
    public static ReplaceOpenClose get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
