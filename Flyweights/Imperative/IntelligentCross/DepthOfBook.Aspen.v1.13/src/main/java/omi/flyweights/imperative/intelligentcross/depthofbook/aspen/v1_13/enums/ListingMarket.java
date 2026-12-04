package omi.flyweights.imperative.intelligentcross.depthofbook.aspen.v1_13.enums;

/**
 * Code identifying the primary listing market
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ListingMarket {

    /**
     * Nyse
     */
    NYSE('N'),

    /**
     * Nasdaq
     */
    NASDAQ('Q'),

    /**
     * Arca
     */
    ARCA('P'),

    /**
     * Bats Z
     */
    BATS_Z('Z'),

    /**
     * Amex
     */
    AMEX('A'),

    /**
     * Iex
     */
    IEX('V'),

    /**
     * Txse
     */
    TXSE('F'),

    /**
     * Xchi
     */
    XCHI('M'),

    /**
     * Xbox
     */
    XBOX('B');

    private static final ListingMarket[] BY_WIRE = new ListingMarket[256];

    static {
        for (ListingMarket value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ListingMarket(char wire) {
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
    public static ListingMarket get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
