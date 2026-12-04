package omi.qse.qsecash.marketdata.xdp.v2_6.enums;

import java.util.Optional;

/**
 * Identifier for the type of data contained in the packet. If all messages within a packet are of the same message type the packet type equals that message type, and if not it is set to the generic packet type of the feed
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum PacketType {

    /**
     * Generic Quotes, all current quotes (5/10BBO's)
     */
    GENERIC_QUOTES(994, "Generic Quotes, all current quotes (5/10BBO's)"),

    /**
     * Generic Market Information, current Data dictionary for stocks and indices
     */
    GENERIC_MARKET_INFORMATION(995, "Generic Market Information, current Data dictionary for stocks and indices"),

    /**
     * Generic Indices, current indices values
     */
    GENERIC_INDICES(996, "Generic Indices, current indices values"),

    /**
     * Generic Trades, last trades for each instrument
     */
    GENERIC_TRADES(998, "Generic Trades, last trades for each instrument"),

    /**
     * Generic Orderbook, current snapshot of the order book
     */
    GENERIC_ORDERBOOK(230, "Generic Orderbook, current snapshot of the order book"),

    /**
     * Refresh combined packet type, used when a refresh packet contains different generic packet types
     */
    REFRESH_COMBINED_PACKET_TYPE(999, "Refresh combined packet type, used when a refresh packet contains different generic packet types");

    private final int wire;

    private final String description;

    PacketType(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<PacketType> fromWire(int wire) {
        return switch (wire) {
            case 994 -> Optional.of(GENERIC_QUOTES);
            case 995 -> Optional.of(GENERIC_MARKET_INFORMATION);
            case 996 -> Optional.of(GENERIC_INDICES);
            case 998 -> Optional.of(GENERIC_TRADES);
            case 230 -> Optional.of(GENERIC_ORDERBOOK);
            case 999 -> Optional.of(REFRESH_COMBINED_PACKET_TYPE);
            default -> Optional.empty();
        };
    }
}
