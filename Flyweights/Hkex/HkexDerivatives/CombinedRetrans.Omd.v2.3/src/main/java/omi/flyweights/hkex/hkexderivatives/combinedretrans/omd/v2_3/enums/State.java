package omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_3.enums;

/**
 * Numeric identification of the State Type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum State {

    /**
     * START OF DAY
     */
    SOD(1),

    /**
     * MARKET PAUSE
     */
    INTERVENTION(2),

    /**
     * END OF DAY
     */
    DAYEND(3),

    /**
     * AHT PRE-MARKET ACTIVITIES
     */
    AHT_PRE_MKT_ACT(11),

    /**
     * PRE-MARKET ACTIVITIES
     */
    PRE_MKT_ACT(12),

    /**
     * PREOPEN SESSION
     */
    PREOPEN(13),

    /**
     * PREOPEN ALLOCATION SESSION
     */
    PREOPENALLOC(14),

    /**
     * OPEN ALLOCATION SESSION
     */
    OPENALLOC(15),

    /**
     * ORDER MATCHING FOR PRE-MARKET OPENING PERIOD
     */
    UNCROSS(16),

    /**
     * BLOCK TRADE ONLY
     */
    BLK_TRADE_ONLY(17),

    /**
     * MARKET OPEN
     */
    OPEN(18),

    /**
     * MARKET OPEN
     */
    OPEN_DPL_VCM_AM(19),

    /**
     * MARKET OPEN
     */
    OPEN_DPL_VCM(20),

    /**
     * AHT MARKET OPEN
     */
    AHT_OPEN(21),

    /**
     * AHT MARKET OPEN
     */
    AHT_OPEN_PL(22),

    /**
     * MARKET CLOSED
     */
    CLOSE(23),

    /**
     * MARKET PAUSE
     */
    PAUSE(24);

    private static final State[] VALUES = values();

    private final int wire;

    State(int wire) {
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
    public static State get(int wire) {
        for (State value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
