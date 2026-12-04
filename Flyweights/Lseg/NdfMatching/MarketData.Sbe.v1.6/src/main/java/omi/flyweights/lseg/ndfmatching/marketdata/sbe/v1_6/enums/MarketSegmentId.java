package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

/**
 * MarketSegmentID
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketSegmentId {

    /**
     * Regular
     */
    REGULAR((short) 101),

    /**
     * Small
     */
    SMALL((short) 102);

    private static final MarketSegmentId[] BY_WIRE = new MarketSegmentId[256];

    static {
        for (MarketSegmentId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MarketSegmentId(short wire) {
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
    public static MarketSegmentId get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
