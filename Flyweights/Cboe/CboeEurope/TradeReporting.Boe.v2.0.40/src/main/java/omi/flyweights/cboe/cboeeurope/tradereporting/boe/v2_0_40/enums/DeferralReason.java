package omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_40.enums;

/**
 * Defines the DeferralReason values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DeferralReason {

    /**
     * No Deferral Reason
     */
    NO_DEFERRAL_REASON('-'),

    /**
     * Deferral for Large In Scale (LRGS)
     */
    DEFERRAL_FOR_LARGE_IN_SCALE('6'),

    /**
     * Deferral for Illiquid Instrument (for RTS2 only) (ILQD) (Deprecated)
     */
    DEFERRAL_FOR_ILLIQUID_INSTRUMENT('7'),

    /**
     * Deferral for Size Specific (for RTS2 only) (SIZE) (Dep- recated)
     */
    DEFERRAL_FOR_SIZE_SPECIFIC('8'),

    /**
     * Deferral for Illiquid Instrument (for RTS2 only) (ILQD) AND Deferral for Large In Scale (LRGS) (Deprecated)
     */
    DEFERRAL_FOR_ILLIQUID_INSTRUMENT_AND_DEFERRAL_FOR_LARGE_IN_SCALE('C'),

    /**
     * Deferral for Illiquid Instrument (for RTS2 only) (ILQD) AND Deferral for Size Specific (for RTS2 only) (SIZE) (Deprecated)
     */
    DEFERRAL_FOR_ILLIQUID_INSTRUMENT_AND_DEFERRAL_FOR_SIZE_SPECIFIC('D'),

    /**
     * Deferral for transactions in ETCs, ETNs, etc (for RTS only), only applicable on EU APA (DEFF)
     */
    DEFERRAL_FOR_TRANSACTIONS_IN_ET_CS_ET_NS_ETC('G'),

    /**
     * Indicates a Net Asset Value (NAV) Trade. Cboe will publish such trades immediately on receipt and they will not be considered as late reporting, regardless of the arrangement time on the message. Each Deferral Reason is represented by a distinct value that can be requested individually. Deferrals that can be applied together are represented by values that indicates the deferrals being set together. Based upon what is requested, the system calculates which of these are valid. The business confirmation contains the deferral(s) that have been appplied. The values 7, 8, C, D are deprecated and are only valid on EU APA with TradeTime set to a date before 2 March 2026.
     */
    INDICATES_A_NET_ASSET_VALUE_TRADE('V');

    private static final DeferralReason[] BY_WIRE = new DeferralReason[256];

    static {
        for (DeferralReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DeferralReason(char wire) {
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
    public static DeferralReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
