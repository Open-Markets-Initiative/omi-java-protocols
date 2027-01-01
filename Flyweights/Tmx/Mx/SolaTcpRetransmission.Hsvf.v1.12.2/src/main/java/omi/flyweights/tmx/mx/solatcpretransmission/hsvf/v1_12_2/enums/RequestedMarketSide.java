package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_12_2.enums;

/**
 * Defines the RequestedMarketSide values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RequestedMarketSide {

    /**
     * Buy
     */
    BUY('B'),

    /**
     * Sell
     */
    SELL('S'),

    /**
     * Both
     */
    BOTH('2');

    private static final RequestedMarketSide[] BY_WIRE = new RequestedMarketSide[256];

    static {
        for (RequestedMarketSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RequestedMarketSide(char wire) {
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
    public static RequestedMarketSide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
