package omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_5_a.enums;

/**
 * MBBO Condition Values
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MbboCondition {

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

    private static final MbboCondition[] BY_WIRE = new MbboCondition[256];

    static {
        for (MbboCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MbboCondition(char wire) {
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
    public static MbboCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
