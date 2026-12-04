package omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.enums;

/**
 * Field should be ignored Short sale eligibility for a capacity different from market maker
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SsNonMarketMaker {

    /**
     * Short Sale Is Authorized
     */
    SHORT_SALE_IS_AUTHORIZED('Y'),

    /**
     * Short Sale Is Forbidden Which The 561 Session Summary Message Words As Suspended
     */
    SHORT_SALE_IS_FORBIDDEN_WHICH_THE_561_SESSION_SUMMARY_MESSAGE_WORDS_AS_SUSPENDED('N'),

    /**
     * Not Significant For Warrants And Derivatives Instruments As Well As Instruments Traded On Ipo And To Segments
     */
    NOT_SIGNIFICANT_FOR_WARRANTS_AND_DERIVATIVES_INSTRUMENTS_AS_WELL_AS_INSTRUMENTS_TRADED_ON_IPO_AND_TO_SEGMENTS(' ');

    private static final SsNonMarketMaker[] BY_WIRE = new SsNonMarketMaker[256];

    static {
        for (SsNonMarketMaker value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SsNonMarketMaker(char wire) {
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
    public static SsNonMarketMaker get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
