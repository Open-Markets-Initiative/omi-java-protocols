package omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.enums;

/**
 * See Market State Code
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketState {

    /**
     * Open: new orders and cancels can be submitted, matches are possible
     */
    OPEN('O'),

    /**
     * Halt: the market is paused, the book is persisted, cancels are allowed but new orders and matches are not
     */
    HALT('H'),

    /**
     * Close: the market has been closed, no new orders are allowed, and the book has been cleared
     */
    CLOSE('C');

    private static final MarketState[] BY_WIRE = new MarketState[256];

    static {
        for (MarketState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketState(char wire) {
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
    public static MarketState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
