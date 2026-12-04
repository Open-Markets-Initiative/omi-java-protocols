package omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums;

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
     * Non Immediate Publication Deferral For Large In Scale Lrgs
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_LARGE_IN_SCALE_LRGS('6'),

    /**
     * Non Immediate Publication Deferral For Illiquid Instrument Ilqd
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_ILLIQUID_INSTRUMENT_ILQD('7'),

    /**
     * Non Immediate Publication Deferral For Size Specific Size Rts 2
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_SIZE_SPECIFIC_SIZE_RTS_2('8');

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
