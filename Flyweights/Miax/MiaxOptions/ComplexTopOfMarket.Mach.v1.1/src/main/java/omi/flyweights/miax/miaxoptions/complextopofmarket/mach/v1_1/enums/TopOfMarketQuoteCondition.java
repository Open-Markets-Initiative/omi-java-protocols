package omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.enums;

/**
 * Top of Strategy Market Quote Conditions
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TopOfMarketQuoteCondition {

    /**
     * Miax Has Halted Trading For This Underlying Symbol
     */
    HALTED('H'),

    /**
     * Miax Will Resume Trading Reopen For This Underlying Symbol
     */
    RESUMED('R'),

    /**
     * Miax Will Open Trading For This Underlying Symbol
     */
    OPENED('O');

    private static final TopOfMarketQuoteCondition[] BY_WIRE = new TopOfMarketQuoteCondition[256];

    static {
        for (TopOfMarketQuoteCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TopOfMarketQuoteCondition(char wire) {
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
    public static TopOfMarketQuoteCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
