package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

/**
 * 1: Simple Interest 2: Compounding Interest 3: Coupon Bond
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InterestTypeCodeDuringAmortization {

    /**
     * Simple Interest
     */
    SIMPLE_INTEREST('1'),

    /**
     * Compounding Interest
     */
    COMPOUNDING_INTEREST('2'),

    /**
     * Coupon Bond
     */
    COUPON_BOND('3');

    private static final InterestTypeCodeDuringAmortization[] BY_WIRE = new InterestTypeCodeDuringAmortization[256];

    static {
        for (InterestTypeCodeDuringAmortization value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InterestTypeCodeDuringAmortization(char wire) {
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
    public static InterestTypeCodeDuringAmortization get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
