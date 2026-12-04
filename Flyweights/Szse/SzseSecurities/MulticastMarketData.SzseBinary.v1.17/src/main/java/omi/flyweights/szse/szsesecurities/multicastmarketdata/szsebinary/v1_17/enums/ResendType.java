package omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.enums;

/**
 * Category of Re-transmission
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ResendType {

    /**
     * Tick Data
     */
    TICK_DATA((short) 1),

    /**
     * Announcement Message
     */
    ANNOUNCEMENT_MESSAGE((short) 2);

    private static final ResendType[] BY_WIRE = new ResendType[256];

    static {
        for (ResendType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ResendType(short wire) {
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
    public static ResendType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
