package omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.enums;

/**
 * This is the Minimum Price Variation as agreed to by the Options industry (penny pilot program) and as published by Pearl
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PearlBboPostingIncrementIndicator {

    /**
     * Penny If Price 3 Penny If Price 3
     */
    PENNY('P'),

    /**
     * Penny If Price 3 Nickel If Price 3
     */
    PENNY_OR_NICKEL('N'),

    /**
     * Nickel If Price 3 Dime If Price 3
     */
    NICKEL_OR_DIME('D');

    private static final PearlBboPostingIncrementIndicator[] BY_WIRE = new PearlBboPostingIncrementIndicator[256];

    static {
        for (PearlBboPostingIncrementIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PearlBboPostingIncrementIndicator(char wire) {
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
    public static PearlBboPostingIncrementIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
