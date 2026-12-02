package omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.enums;

/**
 * Quote condition values: 1-5
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteCondition {

    /**
     * Regular Trading
     */
    REGULAR_TRADING('1'),

    /**
     * Rotation
     */
    ROTATION('2'),

    /**
     * Trading Halted
     */
    TRADING_HALTED('3'),

    /**
     * Pre-open
     */
    PRE_OPEN('4'),

    /**
     * Rotation, legal width quote pending
     */
    ROTATION_LEGAL_WIDTH_QUOTE_PENDING('5');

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
