package omi.flyweights.eurex.t7.eti.fbe.v14_1.enums;

/**
 * Defines the TradeRequestResult values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeRequestResult {

    /**
     * Deal cancellation pending
     */
    CANCEL_PENDING((short) 100),

    /**
     * Deal cancellation declined
     */
    CANCEL_DECLINED((short) 101),

    /**
     * Deal cancellation approved
     */
    CANCEL_APPROVED((short) 102),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final TradeRequestResult[] BY_WIRE = new TradeRequestResult[256];

    static {
        for (TradeRequestResult value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradeRequestResult(short wire) {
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
    public static TradeRequestResult get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
