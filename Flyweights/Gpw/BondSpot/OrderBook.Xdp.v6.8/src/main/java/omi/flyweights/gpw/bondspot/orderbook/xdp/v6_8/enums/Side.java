package omi.flyweights.gpw.bondspot.orderbook.xdp.v6_8.enums;

/**
 * Indicates the side of the order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Side {

    /**
     * Buy
     */
    BUY('1'),

    /**
     * Sell
     */
    SELL('2'),

    /**
     * Sell Short Equivalent To Value 2 Sell Optional For Exchange Members And Not Monitored By The Wse
     */
    SELL_SHORT_EQUIVALENT_TO_VALUE_2_SELL_OPTIONAL_FOR_EXCHANGE_MEMBERS_AND_NOT_MONITORED_BY_THE_WSE('5');

    private static final Side[] BY_WIRE = new Side[256];

    static {
        for (Side value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Side(char wire) {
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
    public static Side get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
