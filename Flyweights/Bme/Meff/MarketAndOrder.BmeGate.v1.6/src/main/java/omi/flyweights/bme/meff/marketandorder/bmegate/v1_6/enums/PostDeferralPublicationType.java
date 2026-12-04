package omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums;

/**
 * Post-deferral publication type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PostDeferralPublicationType {

    /**
     * Not Applicable No Relevant Deferral Or Enrichment Type
     */
    NOT_APPLICABLE_NO_RELEVANT_DEFERRAL_OR_ENRICHMENT_TYPE(' '),

    /**
     * Full Details Of Earlier Daily Aggregated Trade Datf
     */
    FULL_DETAILS_OF_EARLIER_DAILY_AGGREGATED_TRADE_DATF('8');

    private static final PostDeferralPublicationType[] BY_WIRE = new PostDeferralPublicationType[256];

    static {
        for (PostDeferralPublicationType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PostDeferralPublicationType(char wire) {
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
    public static PostDeferralPublicationType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
