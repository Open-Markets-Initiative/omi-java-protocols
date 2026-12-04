package omi.flyweights.miax.pearloptions.liquidityfeed.mach.v1_0_a.enums;

/**
 * This is the Minimum Price Variation as agreed to by the Options industry (penny pilot program) and as published by PEARL
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PearlBboPostingIncrementIndicator {

    /**
     * Penny (0.01) at all prices
     */
    PENNY('P'),

    /**
     * Penny if Price &lt;= $3, Nickel if Price &gt; $3
     */
    PENNY_OR_NICKEL('N'),

    /**
     * Nickel if Price &lt;= $3, Dime if Price &gt; $3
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
