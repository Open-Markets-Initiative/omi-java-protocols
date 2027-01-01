package omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.enums;

/**
 * Whether publication of the trade is deferred
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DeferralIndicator {

    /**
     * False
     */
    FALSE('0'),

    /**
     * True
     */
    TRUE('1');

    private static final DeferralIndicator[] BY_WIRE = new DeferralIndicator[256];

    static {
        for (DeferralIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DeferralIndicator(char wire) {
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
    public static DeferralIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
