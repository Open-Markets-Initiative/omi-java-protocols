package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * 1: Issuing date 2: Redemption date.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InterestPayment {

    /**
     * Issuing Date
     */
    ISSUING_DATE('1'),

    /**
     * Redemption Date
     */
    REDEMPTION_DATE('2'),

    /**
     * Interest Payment null sentinel
     */
    NO_VALUE(' ');

    private static final InterestPayment[] BY_WIRE = new InterestPayment[256];

    static {
        for (InterestPayment value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InterestPayment(char wire) {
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
    public static InterestPayment get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
