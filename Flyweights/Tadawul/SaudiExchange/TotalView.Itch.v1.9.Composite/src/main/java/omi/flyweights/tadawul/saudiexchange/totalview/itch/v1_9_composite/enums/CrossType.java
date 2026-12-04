package omi.flyweights.tadawul.saudiexchange.totalview.itch.v1_9_composite.enums;

/**
 * Cross Types
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CrossType {

    /**
     * Opening Auction Pre Open
     */
    OPENING_AUCTION_PRE_OPEN('O'),

    /**
     * Intraday Auction
     */
    INTRADAY_AUCTION('I'),

    /**
     * Closing Auction Pre Close
     */
    CLOSING_AUCTION_PRE_CLOSE('C'),

    /**
     * No Auction
     */
    NO_AUCTION(' ');

    private static final CrossType[] BY_WIRE = new CrossType[256];

    static {
        for (CrossType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CrossType(char wire) {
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
    public static CrossType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
