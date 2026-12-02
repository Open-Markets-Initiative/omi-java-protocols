package omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.enums;

/**
 * Defines the TradePublishInd values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradePublishInd {

    /**
     * Do not publish
     */
    DO_NOT_PUBLISH((short) 0),

    /**
     * Publish trade
     */
    PUBLISH_TRADE((short) 1),

    /**
     * Deferred publication
     */
    DEFERRED_PUBLICATION((short) 2);

    private static final TradePublishInd[] BY_WIRE = new TradePublishInd[256];

    static {
        for (TradePublishInd value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradePublishInd(short wire) {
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
    public static TradePublishInd get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
