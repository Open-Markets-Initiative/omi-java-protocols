package omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums;

/**
 * Post-Trade Deferral Reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PostTradeDeferralReason {

    /**
     * Non Immediate Publication Deferral For Large In Scale Lrgs
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_LARGE_IN_SCALE_LRGS('2'),

    /**
     * Non Immediate Publication Deferral For Illiquid Instrument Ilqd
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_ILLIQUID_INSTRUMENT_ILQD('3'),

    /**
     * Non Immediate Publication Deferral For Size Specific Size
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_SIZE_SPECIFIC_SIZE('4'),

    /**
     * Non Immediate Publication Deferrals Of Ilqd And Size
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRALS_OF_ILQD_AND_SIZE('5'),

    /**
     * Non Immediate Publication Deferrals Of Ilqd And Lrgs
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRALS_OF_ILQD_AND_LRGS('6'),

    /**
     * Immediate Publication
     */
    IMMEDIATE_PUBLICATION('-');

    private static final PostTradeDeferralReason[] BY_WIRE = new PostTradeDeferralReason[256];

    static {
        for (PostTradeDeferralReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PostTradeDeferralReason(char wire) {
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
    public static PostTradeDeferralReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
