package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

/**
 * Deferral Waiver
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DeferralWaiver {

    /**
     * Immediate Publication
     */
    IMMEDIATE_PUBLICATION(' '),

    /**
     * Non Immediate Publication Deferral For Medium Size Liquid Market Mlf 1
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_MEDIUM_SIZE_LIQUID_MARKET_MLF_1('A'),

    /**
     * Non Immediate Publication Deferral For Medium Size Illiquid Market Mif 2
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_MEDIUM_SIZE_ILLIQUID_MARKET_MIF_2('B'),

    /**
     * Non Immediate Publication Deferral For Large Size Liquid Market Llf 3
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_LARGE_SIZE_LIQUID_MARKET_LLF_3('C'),

    /**
     * Non Immediate Publication Deferral For Large Size Illiquid Market Lif 4
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_LARGE_SIZE_ILLIQUID_MARKET_LIF_4('D'),

    /**
     * Non Immediate Publication Deferral For Very Large Size Liquid Market Vlf 5
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_VERY_LARGE_SIZE_LIQUID_MARKET_VLF_5('E'),

    /**
     * Non Immediate Publication Deferral For Very Large Size Illiquid Market Vif 5
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_VERY_LARGE_SIZE_ILLIQUID_MARKET_VIF_5('F'),

    /**
     * Non-Immediate Publication: Deferral for ETCs, ETNs, SFPs, Emission Allowances "DEFF"
     */
    DEFERRAL_FOR_ETCS_ETNS_SFPS_EMISSION_ALLOWANCES_DEFF('G');

    private static final DeferralWaiver[] BY_WIRE = new DeferralWaiver[256];

    static {
        for (DeferralWaiver value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DeferralWaiver(char wire) {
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
    public static DeferralWaiver get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
