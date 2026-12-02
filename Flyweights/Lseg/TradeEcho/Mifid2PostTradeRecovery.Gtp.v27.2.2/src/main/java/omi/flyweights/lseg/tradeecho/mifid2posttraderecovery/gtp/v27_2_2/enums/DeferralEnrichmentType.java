package omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v27_2_2.enums;

/**
 * Deferral or enrichment type short code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DeferralEnrichmentType {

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
     * Full Details Of Earlier Four Weeks Aggregation Trade
     */
    FULL_DETAILS_OF_EARLIER_FOUR_WEEKS_AGGREGATION_TRADE('V'),

    /**
     * Full Details In Aggregated Form Of Earlier Volume Omission Trade
     */
    FULL_DETAILS_IN_AGGREGATED_FORM_OF_EARLIER_VOLUME_OMISSION_TRADE('W'),

    /**
     * Volume Omission For Sovereign Bonds Trade
     */
    VOLUME_OMISSION_FOR_SOVEREIGN_BONDS_TRADE('J'),

    /**
     * Full Details Of Earlier Volume Omission Sovereign Bond Trade
     */
    FULL_DETAILS_OF_EARLIER_VOLUME_OMISSION_SOVEREIGN_BOND_TRADE('L'),

    /**
     * Four Weeks Aggregation For Sovereign Bonds Trade
     */
    FOUR_WEEKS_AGGREGATION_FOR_SOVEREIGN_BONDS_TRADE('K'),

    /**
     * Full Details Of Earlier Aggregated Sovereign Bond Trade
     */
    FULL_DETAILS_OF_EARLIER_AGGREGATED_SOVEREIGN_BOND_TRADE('M'),

    /**
     * Not Applicable Or No Relevant Enrichment Type
     */
    NOT_APPLICABLE_OR_NO_RELEVANT_ENRICHMENT_TYPE('-');

    private static final DeferralEnrichmentType[] BY_WIRE = new DeferralEnrichmentType[256];

    static {
        for (DeferralEnrichmentType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DeferralEnrichmentType(char wire) {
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
    public static DeferralEnrichmentType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
