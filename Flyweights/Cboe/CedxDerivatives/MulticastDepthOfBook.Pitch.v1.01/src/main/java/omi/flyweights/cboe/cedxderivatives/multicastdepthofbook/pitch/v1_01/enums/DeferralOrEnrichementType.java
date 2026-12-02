package omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.enums;

/**
 * MMT Level 4.2
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DeferralOrEnrichementType {

    /**
     * Limited Details Trade
     */
    LIMITED_DETAILS_TRADE('1'),

    /**
     * Daily Aggregated Trade
     */
    DAILY_AGGREGATED_TRADE('2'),

    /**
     * Volume Omission Trade
     */
    VOLUME_OMISSION_TRADE('3'),

    /**
     * Four Weeks Aggregation Trade
     */
    FOUR_WEEKS_AGGREGATION_TRADE('4'),

    /**
     * Indefinite Aggregation Trade
     */
    INDEFINITE_AGGREGATION_TRADE('5'),

    /**
     * Volume Omission Trade Eligible For Subsequent Enrichment In Aggregated Form
     */
    VOLUME_OMISSION_TRADE_ELIGIBLE_FOR_SUBSEQUENT_ENRICHMENT_IN_AGGREGATED_FORM('6'),

    /**
     * Full Details Of Earlier Limited Details Trade
     */
    FULL_DETAILS_OF_EARLIER_LIMITED_DETAILS_TRADE('7'),

    /**
     * Full Details Of Earlier Daily Aggregated Trade
     */
    FULL_DETAILS_OF_EARLIER_DAILY_AGGREGATED_TRADE('8'),

    /**
     * Full Details Of Earlier Volume Omission Trade
     */
    FULL_DETAILS_OF_EARLIER_VOLUME_OMISSION_TRADE('9'),

    /**
     * Full Details Of Four Weeks Aggregation Trade
     */
    FULL_DETAILS_OF_FOUR_WEEKS_AGGREGATION_TRADE('V'),

    /**
     * Full Details Of Earlier Volume Omission Trade Eligible For Subsequent Enrichment In Aggregated Form
     */
    FULL_DETAILS_OF_EARLIER_VOLUME_OMISSION_TRADE_ELIGIBLE_FOR_SUBSEQUENT_ENRICHMENT_IN_AGGREGATED_FORM('W'),

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('-');

    private static final DeferralOrEnrichementType[] BY_WIRE = new DeferralOrEnrichementType[256];

    static {
        for (DeferralOrEnrichementType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DeferralOrEnrichementType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static DeferralOrEnrichementType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
