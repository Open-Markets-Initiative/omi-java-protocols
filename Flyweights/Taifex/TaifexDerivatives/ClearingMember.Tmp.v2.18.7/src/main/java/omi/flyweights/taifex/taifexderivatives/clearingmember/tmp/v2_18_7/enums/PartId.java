package omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.enums;

/**
 * Partition ID, referring to Section 3.6.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PartId {

    /**
     * Flex Options Regular Market Hours
     */
    FLEX_OPTIONS_REGULAR_MARKET_HOURS((short) 102),

    /**
     * Flex Futures Regular Market Hours
     */
    FLEX_FUTURES_REGULAR_MARKET_HOURS((short) 202);

    private static final PartId[] BY_WIRE = new PartId[256];

    static {
        for (PartId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PartId(short wire) {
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
    public static PartId get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
