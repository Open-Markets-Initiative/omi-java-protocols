package omi.flyweights.bmv.bmvmarketdata.product10.intra.v1_1.enums;

/**
 * C-Buy V-Sell
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OfferDirection {

    /**
     * Buy
     */
    BUY('C'),

    /**
     * Sell
     */
    SELL('V');

    private static final OfferDirection[] BY_WIRE = new OfferDirection[256];

    static {
        for (OfferDirection value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OfferDirection(char wire) {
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
    public static OfferDirection get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
