package omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v27_2_2.enums;

/**
 * Post trade deferral reason short code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PostTradeDeferralReason {

    /**
     * Non Immediate Publication Deferral For Large In Scale
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_LARGE_IN_SCALE('2'),

    /**
     * Non Immediate Publication Deferral For Illiquid Instrument
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_ILLIQUID_INSTRUMENT('3'),

    /**
     * Non Immediate Publication Deferral For Size Specific
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_SIZE_SPECIFIC('4'),

    /**
     * Non Immediate Publication Deferrals Of Illiquid Instrument And Size Specific
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRALS_OF_ILLIQUID_INSTRUMENT_AND_SIZE_SPECIFIC('5'),

    /**
     * Non Immediate Publication Deferrals Of Illiquid Instrument And Large In Scale
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRALS_OF_ILLIQUID_INSTRUMENT_AND_LARGE_IN_SCALE('6'),

    /**
     * Non Immediate Publication Deferral For Medium Size Liquid Market
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_MEDIUM_SIZE_LIQUID_MARKET('A'),

    /**
     * Non Immediate Publication Deferral For Medium Size Illiquid Market
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_MEDIUM_SIZE_ILLIQUID_MARKET('B'),

    /**
     * Non Immediate Publication Deferral For Large Size Liquid Market
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_LARGE_SIZE_LIQUID_MARKET('C'),

    /**
     * Non Immediate Publication Deferral For Large Size Illiquid Market
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_LARGE_SIZE_ILLIQUID_MARKET('D'),

    /**
     * Non Immediate Publication Deferral For Very Large Size Liquid Market
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_VERY_LARGE_SIZE_LIQUID_MARKET('E'),

    /**
     * Non Immediate Publication Deferral For Very Large Size Illiquid Market
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_VERY_LARGE_SIZE_ILLIQUID_MARKET('F'),

    /**
     * Non Immediate Publication Deferral For Et Cs Et Ns Sf Ps Emission Allowances
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_ET_CS_ET_NS_SF_PS_EMISSION_ALLOWANCES('G'),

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
