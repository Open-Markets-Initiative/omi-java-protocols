package omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums;

/**
 * Special field type
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum SpecialFieldId {

    /**
     * Eris Futures Price
     */
    ALT_PRICE((byte) 1),

    /**
     * High Eris Futures Price
     */
    ALT_HIGH_PRICE((byte) 2),

    /**
     * Low Eris Futures Price
     */
    ALT_LOW_PRICE((byte) 3),

    /**
     * Volume-weighted Average Eris Futures Price
     */
    ALT_VWAP((byte) 4),

    /**
     * Last Trade Eris Futures Price
     */
    ALT_LAST_TRADE_PRICE((byte) 5),

    /**
     * Order is All-Or-None
     */
    AON((byte) 6),

    /**
     * The sum of all daily distributions. Daily Distribution on a given day is equal to the latest UKXCD value (published the business day prior) subtracted from the prior value of UKXCD. Daily Distributions (t) = Distribution Index (t) - Distribution Index (t-1) NumDecimals will be 2.
     */
    ACCRUED_DISTRIBUTION((byte) 18),

    /**
     * The sum of all daily funding values. Daily Funding is calculated on a given day using the following formula: Daily Funding(t) = Index Close (t-1) * Funding Rate (t-1) * (Funding Days (t) / Annualization Factor) NumDecimals will be 6
     */
    ACCRUED_FUNDING((byte) 19),

    /**
     * The number of periods used to annualize a return
     */
    ANNUALIZATION_FACTOR((byte) 20),

    /**
     * This is a weighting factor determined for each expiry calculated daily
     */
    TRF_DAYS_TO_MATURITY((byte) 21),

    /**
     * If the TPL hold is scheduled to end early this will contain the number of seconds remaining for the hold period
     */
    SECONDS_TO_END_TPL_HOLD((byte) 22);

    private static final SpecialFieldId[] BY_WIRE = new SpecialFieldId[256];

    static {
        for (SpecialFieldId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    SpecialFieldId(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SpecialFieldId get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
