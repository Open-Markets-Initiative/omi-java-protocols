package omi.flyweights.databento.marketdata.normalized.dbn.v2.enums;

/**
 * The data record schema; no value for a file of mixed schemas
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum Schema {

    /**
     * Mbo
     */
    MBO(0),

    /**
     * Mbp1
     */
    MBP_1(1),

    /**
     * Mbp10
     */
    MBP_10(2),

    /**
     * Tbbo
     */
    TBBO(3),

    /**
     * Trades
     */
    TRADES(4),

    /**
     * Ohlcv1 S
     */
    OHLCV_1S(5),

    /**
     * Ohlcv1 M
     */
    OHLCV_1M(6),

    /**
     * Ohlcv1 H
     */
    OHLCV_1H(7),

    /**
     * Ohlcv1 D
     */
    OHLCV_1D(8),

    /**
     * Definition
     */
    DEFINITION(9),

    /**
     * Statistics
     */
    STATISTICS(10),

    /**
     * Status
     */
    STATUS(11),

    /**
     * Imbalance
     */
    IMBALANCE(12),

    /**
     * Ohlcv Eod
     */
    OHLCV_EOD(13),

    /**
     * Cmbp1
     */
    CMBP_1(14),

    /**
     * Cbbo1 S
     */
    CBBO_1S(15),

    /**
     * Cbbo1 M
     */
    CBBO_1M(16),

    /**
     * Tcbbo
     */
    TCBBO(17),

    /**
     * Bbo1 S
     */
    BBO_1S(18),

    /**
     * Bbo1 M
     */
    BBO_1M(19),

    /**
     * The data record schema; no value for a file of mixed schemas
     */
    NO_VALUE(65535);

    private static final Schema[] VALUES = values();

    private final int wire;

    Schema(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static Schema get(int wire) {
        for (Schema value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
