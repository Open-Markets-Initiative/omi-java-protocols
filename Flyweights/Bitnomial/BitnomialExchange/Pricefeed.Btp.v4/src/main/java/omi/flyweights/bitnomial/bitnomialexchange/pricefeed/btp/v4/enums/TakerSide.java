package omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.enums;

/**
 * Taker side: `B` = bid, `A` = ask
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TakerSide {

    /**
     * bid
     */
    BID('B'),

    /**
     * ask
     */
    ASK('A');

    private static final TakerSide[] BY_WIRE = new TakerSide[256];

    static {
        for (TakerSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TakerSide(char wire) {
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
    public static TakerSide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
