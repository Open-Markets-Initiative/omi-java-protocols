package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_d.enums;

/**
 * This is the side of the liquidity that is being canceled
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteeQuoteSide {

    /**
     * Bid
     */
    BID('B'),

    /**
     * Ask
     */
    ASK('A');

    private static final QuoteeQuoteSide[] BY_WIRE = new QuoteeQuoteSide[256];

    static {
        for (QuoteeQuoteSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    QuoteeQuoteSide(char wire) {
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
    public static QuoteeQuoteSide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
