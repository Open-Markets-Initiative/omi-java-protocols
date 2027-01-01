package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

/**
 * 1: Yesterday's final data 2: Today's temporary data 3: Today's final data.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ImpliedVolatilityTypeCode {

    /**
     * Yesterdays Final Data
     */
    YESTERDAYS_FINAL_DATA('1'),

    /**
     * Todays Temporary Data
     */
    TODAYS_TEMPORARY_DATA('2'),

    /**
     * Todays Final Data
     */
    TODAYS_FINAL_DATA('3');

    private static final ImpliedVolatilityTypeCode[] BY_WIRE = new ImpliedVolatilityTypeCode[256];

    static {
        for (ImpliedVolatilityTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ImpliedVolatilityTypeCode(char wire) {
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
    public static ImpliedVolatilityTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
