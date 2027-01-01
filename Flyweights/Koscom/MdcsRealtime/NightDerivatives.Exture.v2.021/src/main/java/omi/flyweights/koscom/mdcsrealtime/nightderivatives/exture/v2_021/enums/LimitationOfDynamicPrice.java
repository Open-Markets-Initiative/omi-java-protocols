package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

/**
 * Limitation of Dynamic Price.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LimitationOfDynamicPrice {

    /**
     * Y
     */
    YES('Y'),

    /**
     * N
     */
    NO('N');

    private static final LimitationOfDynamicPrice[] BY_WIRE = new LimitationOfDynamicPrice[256];

    static {
        for (LimitationOfDynamicPrice value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LimitationOfDynamicPrice(char wire) {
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
    public static LimitationOfDynamicPrice get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
