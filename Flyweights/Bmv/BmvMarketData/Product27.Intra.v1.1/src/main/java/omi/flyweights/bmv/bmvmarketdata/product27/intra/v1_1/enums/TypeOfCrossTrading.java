package omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.enums;

/**
 * O – Pre-opening, I – Intraday auction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TypeOfCrossTrading {

    /**
     * Pre Opening
     */
    PRE_OPENING('O'),

    /**
     * Intraday Auction
     */
    INTRADAY_AUCTION('I');

    private static final TypeOfCrossTrading[] BY_WIRE = new TypeOfCrossTrading[256];

    static {
        for (TypeOfCrossTrading value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TypeOfCrossTrading(char wire) {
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
    public static TypeOfCrossTrading get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
