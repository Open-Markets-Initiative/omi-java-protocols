package omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v2_0.enums;

/**
 * Type of the trade.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MifidTradeType {

    /**
     * Regular Or Continuous Trade
     */
    REGULAR_OR_CONTINUOUS_TRADE((short) 0),

    /**
     * Trade Cancellation
     */
    TRADE_CANCELLATION((short) 9),

    /**
     * Rfq Trade
     */
    RFQ_TRADE((short) 22),

    /**
     * Rfq Trade Cancellation
     */
    RFQ_TRADE_CANCELLATION((short) 23);

    private static final MifidTradeType[] BY_WIRE = new MifidTradeType[256];

    static {
        for (MifidTradeType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MifidTradeType(short wire) {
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
    public static MifidTradeType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
