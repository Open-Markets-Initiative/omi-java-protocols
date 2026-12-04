package omi.gpw.wse.pricesandtrades.xdp.v6_8.enums;

import java.util.Optional;

/**
 * The type of this message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Trade full information message is sent each time a trade or a cancellation of a trade has occurred
     */
    TRADE_FULL_INFORMATION_MESSAGE(240, "Trade full information message is sent each time a trade or a cancellation of a trade has occurred"),

    /**
     * The Price update message contains a bid price or an ask price in case of alternative indicative price (AIP), or the modification of the last reference price on a given instrument
     */
    PRICE_UPDATE_MESSAGE(241, "The Price update message contains a bid price or an ask price in case of alternative indicative price (AIP), or the modification of the last reference price on a given instrument"),

    /**
     * A trade publication message is sent by the reporting system whenever a trade is reported
     */
    TRADE_PUBLICATION_MESSAGE(243, "A trade publication message is sent by the reporting system whenever a trade is reported"),

    /**
     * An Auction Summary message summarizes an instrument's opening or auction trades
     */
    AUCTION_SUMMARY_MESSAGE(245, "An Auction Summary message summarizes an instrument's opening or auction trades"),

    /**
     * This message contains the Volume-Weighted Average Price for an instrument, along with few statistical information related to the cumulated traded value and volume
     */
    VWAP_CLOSING_PRICE_MESSAGE(247, "This message contains the Volume-Weighted Average Price for an instrument, along with few statistical information related to the cumulated traded value and volume");

    private final int wire;

    private final String description;

    MessageType(int wire, String description) {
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
    public static Optional<MessageType> fromWire(int wire) {
        return switch (wire) {
            case 240 -> Optional.of(TRADE_FULL_INFORMATION_MESSAGE);
            case 241 -> Optional.of(PRICE_UPDATE_MESSAGE);
            case 243 -> Optional.of(TRADE_PUBLICATION_MESSAGE);
            case 245 -> Optional.of(AUCTION_SUMMARY_MESSAGE);
            case 247 -> Optional.of(VWAP_CLOSING_PRICE_MESSAGE);
            default -> Optional.empty();
        };
    }
}
