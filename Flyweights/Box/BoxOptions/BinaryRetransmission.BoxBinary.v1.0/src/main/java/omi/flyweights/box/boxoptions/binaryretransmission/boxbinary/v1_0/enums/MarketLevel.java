package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums;

/**
 * Market Depth Levels
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketLevel {

    /**
     * Public Customer Presence At Level 1
     */
    PUBLIC_CUSTOMER_PRESENCE_AT_LEVEL_1((short) 0),

    /**
     * Level 1
     */
    LEVEL_1((short) 1),

    /**
     * Level 2
     */
    LEVEL_2((short) 2),

    /**
     * Level 3
     */
    LEVEL_3((short) 3),

    /**
     * Level 4
     */
    LEVEL_4((short) 4),

    /**
     * Level 5
     */
    LEVEL_5((short) 5),

    /**
     * Implied Or Legging
     */
    IMPLIED_OR_LEGGING((short) 6);

    private static final MarketLevel[] BY_WIRE = new MarketLevel[256];

    static {
        for (MarketLevel value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MarketLevel(short wire) {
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
    public static MarketLevel get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
