package omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_3_a.enums;

/**
 * This is the Minimum Price Variation as agreed to by the Options industry (penny pilot program) and as published by MIAX
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MiaxBboPostingIncrementIndicator {

    /**
     * Penny (0.01) for all prices
     */
    PENNY('P'),

    /**
     * Penny (0.01) if Price &lt;= $3, Nickel (0.05) if Price &gt; $3
     */
    PENNY_OR_NICKEL('N'),

    /**
     * Nickel (0.05) if Price &lt;= $3, Dime (0.10) if Price &gt; $3
     */
    NICKEL_OR_DIME('D');

    private static final MiaxBboPostingIncrementIndicator[] BY_WIRE = new MiaxBboPostingIncrementIndicator[256];

    static {
        for (MiaxBboPostingIncrementIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MiaxBboPostingIncrementIndicator(char wire) {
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
    public static MiaxBboPostingIncrementIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
