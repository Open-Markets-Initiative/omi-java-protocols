package omi.flyweights.jpx.nseequities.standard.flex.v19_5.enums;

/**
 * Indicates whether a closing price was reached.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ClosingPriceInputFlag {

    /**
     * When the trade isn’t established at closing (ZARABA Close).
     */
    TRADE_NOT_ESTABLISHED_AT_CLOSING('1'),

    /**
     * When the trade is established with closing (Close at the Closing Price).
     */
    TRADE_ESTABLISHED_WITH_CLOSING('2'),

    /**
     * Other Than The Above
     */
    OTHER_THAN_THE_ABOVE(' ');

    private static final ClosingPriceInputFlag[] BY_WIRE = new ClosingPriceInputFlag[256];

    static {
        for (ClosingPriceInputFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ClosingPriceInputFlag(char wire) {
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
    public static ClosingPriceInputFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
