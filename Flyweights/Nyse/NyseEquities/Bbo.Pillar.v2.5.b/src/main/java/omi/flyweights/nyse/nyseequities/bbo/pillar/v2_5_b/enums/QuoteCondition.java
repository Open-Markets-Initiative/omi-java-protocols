package omi.flyweights.nyse.nyseequities.bbo.pillar.v2_5_b.enums;

/**
 * Quote condition values. For markets other than NYSE, only condition R is applicable.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteCondition {

    /**
     * Opening Quote
     */
    OPENING_QUOTE('O'),

    /**
     * Regular quote value
     */
    REGULAR_QUOTE('R');

    private static final QuoteCondition[] BY_WIRE = new QuoteCondition[256];

    static {
        for (QuoteCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    QuoteCondition(char wire) {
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
    public static QuoteCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
