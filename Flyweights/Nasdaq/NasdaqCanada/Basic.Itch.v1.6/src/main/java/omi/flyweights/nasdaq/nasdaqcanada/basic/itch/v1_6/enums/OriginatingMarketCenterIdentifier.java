package omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.enums;

/**
 * Denotes the Nasdaq Canada trading book that generated the trade message.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OriginatingMarketCenterIdentifier {

    /**
     * The Nasdaq CXC Trading Book
     */
    THE_NASDAQ_CXC_TRADING_BOOK('C'),

    /**
     * The Nasdaq CX2 Trading Book
     */
    THE_NASDAQ_CX_2_TRADING_BOOK('X'),

    /**
     * The Nasdaq CXD Trading Book
     */
    THE_NASDAQ_CXD_TRADING_BOOK('D'),

    /**
     * All Markets (CXC, CX2, CXD); System Event Message only
     */
    ALL_MARKETS('A');

    private static final OriginatingMarketCenterIdentifier[] BY_WIRE = new OriginatingMarketCenterIdentifier[256];

    static {
        for (OriginatingMarketCenterIdentifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OriginatingMarketCenterIdentifier(char wire) {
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
    public static OriginatingMarketCenterIdentifier get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
