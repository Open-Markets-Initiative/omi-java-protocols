package omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.enums;

/**
 * Version, indicating the message version, with 1 denoting the use of the new FLEX message.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Version {

    /**
     * Regular Trading
     */
    REGULAR_TRADING((short) 0),

    /**
     * Regular Trading And Flex Trading
     */
    REGULAR_TRADING_AND_FLEX_TRADING((short) 1);

    private static final Version[] BY_WIRE = new Version[256];

    static {
        for (Version value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Version(short wire) {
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
    public static Version get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
