package omi.flyweights.siac.cts.output.cta.v1_91.enums;

/**
 * The Message Category represents the message classification
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageCategory {

    /**
     * Administrative Messages Header
     */
    ADMINISTRATIVE('A'),

    /**
     * Control Messages Header
     */
    CONTROL('C'),

    /**
     * Index Messages Header
     */
    INDICES('I'),

    /**
     * Market Status Messages Header
     */
    MARKET_STATUS('M'),

    /**
     * Prior Day Messages
     */
    PRIOR_DAY('P'),

    /**
     * Summary Messages
     */
    SUMMARY('S'),

    /**
     * Trade Messages
     */
    TRADE('T');

    private static final MessageCategory[] BY_WIRE = new MessageCategory[256];

    static {
        for (MessageCategory value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MessageCategory(char wire) {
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
    public static MessageCategory get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
