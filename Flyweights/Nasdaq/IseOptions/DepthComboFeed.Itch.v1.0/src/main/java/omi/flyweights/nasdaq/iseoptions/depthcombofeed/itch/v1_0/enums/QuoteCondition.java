package omi.flyweights.nasdaq.iseoptions.depthcombofeed.itch.v1_0.enums;

/**
 * Whether the strategy is quoting regularly or is pre-open or halted
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteCondition {

    /**
     * Regular quote, autox eligible
     */
    REGULAR_QUOTE(' '),

    /**
     * Pre-Open/Halted
     */
    HALTED('X');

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
