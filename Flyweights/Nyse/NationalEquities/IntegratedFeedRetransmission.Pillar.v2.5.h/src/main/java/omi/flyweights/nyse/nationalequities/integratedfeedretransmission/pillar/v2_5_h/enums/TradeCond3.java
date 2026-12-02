package omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_h.enums;

/**
 * Extended hours/sequencing related conditions.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCond3 {

    /**
     * Na
     */
    NA(' '),

    /**
     * Extended Hours Trade
     */
    EXTENDED_HOURS_TRADE('T'),

    /**
     * Extended Hours Sold Out Of Sequence
     */
    EXTENDED_HOURS_SOLD_OUT_OF_SEQUENCE('U'),

    /**
     * Sold
     */
    SOLD('Z');

    private static final TradeCond3[] BY_WIRE = new TradeCond3[256];

    static {
        for (TradeCond3 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeCond3(char wire) {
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
    public static TradeCond3 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
