package omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_56.enums;

/**
 * Defines the TradePublishIndicator values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradePublishIndicator {

    /**
     * Do not publish. Deprecated from 4th December 2017 in Certification and 2nd January 2018 in Production. Any requests to publish a trade using this indicator will not be honoured and will instead be published im- mediately.
     */
    DO_NOT_PUBLISH((short) 0),

    /**
     * Publish trade
     */
    PUBLISH_TRADE((short) 1),

    /**
     * Deferred publication In order for RTS 1 based instruments to be considered for a deferral, Capacity = P (maps to ’DEAL’) must be set. For RTS 1 and RTS 2 instruments, delayed publication/deferrals are ignored if the trade does not qualify for delayed publication.
     */
    DEFERRED_PUBLICATION((short) 2);

    private static final TradePublishIndicator[] BY_WIRE = new TradePublishIndicator[256];

    static {
        for (TradePublishIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradePublishIndicator(short wire) {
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
    public static TradePublishIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
