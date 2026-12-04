package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums;

/**
 * Identifier for the type of data contained in the packet. If all messages within a packet are of the same message type the packet type equals that message type, and if not it is set to the generic packet type of the feed
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum PacketType {

    /**
     * Generic Quotes, all current quotes (5/10BBO's)
     */
    GENERIC_QUOTES(994),

    /**
     * Generic Market Information, current Data dictionary for stocks and indices
     */
    GENERIC_MARKET_INFORMATION(995),

    /**
     * Generic Indices, current indices values
     */
    GENERIC_INDICES(996),

    /**
     * Generic Trades, last trades for each instrument
     */
    GENERIC_TRADES(998),

    /**
     * Generic Orderbook, current snapshot of the order book
     */
    GENERIC_ORDERBOOK(230),

    /**
     * Refresh combined packet type, used when a refresh packet contains different generic packet types
     */
    REFRESH_COMBINED_PACKET_TYPE(999);

    private static final PacketType[] VALUES = values();

    private final int wire;

    PacketType(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static PacketType get(int wire) {
        for (PacketType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
