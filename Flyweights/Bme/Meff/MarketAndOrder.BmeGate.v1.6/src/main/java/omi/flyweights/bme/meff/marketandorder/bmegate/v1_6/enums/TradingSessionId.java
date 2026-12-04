package omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums;

/**
 * Trading mode
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingSessionId {

    /**
     * Continuous Trading
     */
    CONTINUOUS_TRADING((short) 100),

    /**
     * Block Trades
     */
    BLOCK_TRADES((short) 102),

    /**
     * Normal Hours
     */
    NORMAL_HOURS((short) 105),

    /**
     * Delta And Basis Trade
     */
    DELTA_AND_BASIS_TRADE((short) 106),

    /**
     * Bono Hours
     */
    BONO_HOURS((short) 107),

    /**
     * Cross Trades Normal Hours
     */
    CROSS_TRADES_NORMAL_HOURS((short) 108),

    /**
     * Cross Trades Bono Hours
     */
    CROSS_TRADES_BONO_HOURS((short) 109),

    /**
     * Rfq Ibex Futures Hours
     */
    RFQ_IBEX_FUTURES_HOURS((short) 115),

    /**
     * Rfq Normal Hours
     */
    RFQ_NORMAL_HOURS((short) 116),

    /**
     * Rfq Bono Hours
     */
    RFQ_BONO_HOURS((short) 117),

    /**
     * X Rolling On Stocks
     */
    X_ROLLING_ON_STOCKS((short) 118);

    private static final TradingSessionId[] BY_WIRE = new TradingSessionId[256];

    static {
        for (TradingSessionId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingSessionId(short wire) {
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
    public static TradingSessionId get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
