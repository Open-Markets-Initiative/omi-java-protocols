package omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.enums;

/**
 * Offer Condition Values
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OfferCondition {

    /**
     * Regular (Eligible for Automatic Execution)
     */
    REGULAR('A'),

    /**
     * Quote contains Public Customer interest (Priority and Non-Priority Customer Interest)
     */
    PUBLIC_CUSTOMER_INTEREST('B'),

    /**
     * Quote is not firm on this side
     */
    NOT_FIRM('C'),

    /**
     * Reserved for future use
     */
    RESERVED('R'),

    /**
     * Trading Halt
     */
    TRADING_HALT('T');

    private static final OfferCondition[] BY_WIRE = new OfferCondition[256];

    static {
        for (OfferCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OfferCondition(char wire) {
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
    public static OfferCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
