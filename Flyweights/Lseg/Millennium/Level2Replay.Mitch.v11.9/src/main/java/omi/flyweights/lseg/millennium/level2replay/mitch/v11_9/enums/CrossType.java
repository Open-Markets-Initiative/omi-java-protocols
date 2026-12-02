package omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.enums;

/**
 * The type of the Cross/BTF Order.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CrossType {

    /**
     * Internal Cross
     */
    INTERNAL_CROSS((short) 5),

    /**
     * Internal Btf
     */
    INTERNAL_BTF((short) 6),

    /**
     * Committed Cross
     */
    COMMITTED_CROSS((short) 7),

    /**
     * Committed Btf
     */
    COMMITTED_BTF((short) 8),

    /**
     * Cross Type not applicable
     */
    NO_VALUE((short) 0);

    private static final CrossType[] BY_WIRE = new CrossType[256];

    static {
        for (CrossType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CrossType(short wire) {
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
    public static CrossType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
