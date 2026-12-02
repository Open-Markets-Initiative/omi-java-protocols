package omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.enums;

/**
 * MMT Level 4.1
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PublicationModeDeferralReason {

    /**
     * Trade Report Reported Late Without Permitted Deferral
     */
    TRADE_REPORT_REPORTED_LATE_WITHOUT_PERMITTED_DEFERRAL('1'),

    /**
     * Deferral Trade For Large In Scale
     */
    DEFERRAL_TRADE_FOR_LARGE_IN_SCALE('2'),

    /**
     * Deferral Trade For Illiquid Instrument
     */
    DEFERRAL_TRADE_FOR_ILLIQUID_INSTRUMENT('3'),

    /**
     * Deferral Trade For Size Specific
     */
    DEFERRAL_TRADE_FOR_SIZE_SPECIFIC('4'),

    /**
     * Deferral Trade For Illiquid Instrument And Size Specific
     */
    DEFERRAL_TRADE_FOR_ILLIQUID_INSTRUMENT_AND_SIZE_SPECIFIC('5'),

    /**
     * Deferral Trade For Illiquid Instrument And Large In Scale
     */
    DEFERRAL_TRADE_FOR_ILLIQUID_INSTRUMENT_AND_LARGE_IN_SCALE('6'),

    /**
     * Not Specified Immediate Publication
     */
    NOT_SPECIFIED_IMMEDIATE_PUBLICATION('-');

    private static final PublicationModeDeferralReason[] BY_WIRE = new PublicationModeDeferralReason[256];

    static {
        for (PublicationModeDeferralReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PublicationModeDeferralReason(char wire) {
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
    public static PublicationModeDeferralReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
