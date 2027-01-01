package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

/**
 * Dynamic Price Limit Type Code 0: Removal 1: Applying 2: Reapplying.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DynamicPriceLimitTypeCode {

    /**
     * Removal
     */
    REMOVAL('0'),

    /**
     * Applying
     */
    APPLYING('1'),

    /**
     * Reapplying
     */
    REAPPLYING('2');

    private static final DynamicPriceLimitTypeCode[] BY_WIRE = new DynamicPriceLimitTypeCode[256];

    static {
        for (DynamicPriceLimitTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DynamicPriceLimitTypeCode(char wire) {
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
    public static DynamicPriceLimitTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
