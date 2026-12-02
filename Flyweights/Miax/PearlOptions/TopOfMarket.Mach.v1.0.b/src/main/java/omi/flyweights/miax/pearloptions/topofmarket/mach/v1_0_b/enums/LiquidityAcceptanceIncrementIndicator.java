package omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.enums;

/**
 * This is the Minimum Price Variation for Quote/Order acceptance as per PEARL rules
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LiquidityAcceptanceIncrementIndicator {

    /**
     * Penny 001
     */
    PENNY('P'),

    /**
     * Penny 001 Nickel 005
     */
    PENNY_OR_NICKEL('N'),

    /**
     * Nickel 005 Dime 010
     */
    NICKEL_OR_DIME('D');

    private static final LiquidityAcceptanceIncrementIndicator[] BY_WIRE = new LiquidityAcceptanceIncrementIndicator[256];

    static {
        for (LiquidityAcceptanceIncrementIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LiquidityAcceptanceIncrementIndicator(char wire) {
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
    public static LiquidityAcceptanceIncrementIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
