package omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_26.enums;

/**
 * Indicates breach-based blocking status.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BlockedByBreachIndicator {

    /**
     * Not Blocked by Breach
     */
    NOT_BLOCKED_BY_BREACH((short) 0),

    /**
     * Blocked by Breach
     */
    BLOCKED_BY_BREACH((short) 1),

    /**
     * Blocked by Arbitrage Check (Options Market Maker only)
     */
    BLOCKED_BY_ARBITRAGE_CHECK((short) 2),

    /**
     * Blocked by Intrinsic Value Check (Options Market Maker only)
     */
    BLOCKED_BY_INTRINSIC_VALUE_CHECK((short) 3);

    private static final BlockedByBreachIndicator[] BY_WIRE = new BlockedByBreachIndicator[256];

    static {
        for (BlockedByBreachIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    BlockedByBreachIndicator(short wire) {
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
    public static BlockedByBreachIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
