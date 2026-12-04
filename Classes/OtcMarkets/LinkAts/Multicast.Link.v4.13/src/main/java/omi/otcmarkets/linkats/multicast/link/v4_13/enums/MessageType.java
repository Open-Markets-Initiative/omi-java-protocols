package omi.otcmarkets.linkats.multicast.link.v4_13.enums;

import java.util.Optional;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * This message appears on all quote channels and indicates the beginning of a spin message cycle.
     */
    START_OF_SPIN_MESSAGE((short) 11, "This message appears on all quote channels and indicates the beginning of a spin message cycle."),

    /**
     * This message appears on all quote channels and indicates the end of a spin message cycle.
     */
    END_OF_SPIN_MESSAGE((short) 12, "This message appears on all quote channels and indicates the end of a spin message cycle."),

    /**
     * This message is sent out at 6 AM on all channels. The message can also be sent mid-day if a technical outage caused a temporary closure of the market.
     */
    MARKET_OPEN_MESSAGE((short) 13, "This message is sent out at 6 AM on all channels. The message can also be sent mid-day if a technical outage caused a temporary closure of the market."),

    /**
     * This message is sent out at 5 PM on all channels. The message can also be sent mid-day if a technical outage causes a temporary closure of the market.
     */
    MARKET_CLOSE_MESSAGE((short) 14, "This message is sent out at 5 PM on all channels. The message can also be sent mid-day if a technical outage causes a temporary closure of the market."),

    /**
     * The Security Message is included in all quote channels and provides basic security attribute information.
     */
    SECURITY_MESSAGE((short) 9, "The Security Message is included in all quote channels and provides basic security attribute information."),

    /**
     * This message is sent on the Quote Book channel and the Quote Book with Global OTC data channel.
     */
    QUOTE_MESSAGE((short) 1, "This message is sent on the Quote Book channel and the Quote Book with Global OTC data channel."),

    /**
     * Quote update information for the Quote Book channel and the Quote Book with Global OTC data channel.
     */
    QUOTE_UPDATE_MESSAGE((short) 2, "Quote update information for the Quote Book channel and the Quote Book with Global OTC data channel."),

    /**
     * This message is sent on the Quote Inside Channel and the Quote Inside with Global OTC data channel.
     */
    INSIDE_MESSAGE((short) 3, "This message is sent on the Quote Inside Channel and the Quote Inside with Global OTC data channel."),

    /**
     * Quote update information for the Quote Inside channel and the Quote Inside with Global OTC data channel.
     */
    INSIDE_UPDATE_MESSAGE((short) 4, "Quote update information for the Quote Inside channel and the Quote Inside with Global OTC data channel."),

    /**
     * This message is sent on the Reference Prices Channel. Size fields will always be set to 1.
     */
    REFERENCE_PRICE_MESSAGE((short) 7, "This message is sent on the Reference Prices Channel. Size fields will always be set to 1."),

    /**
     * Quote update information for the Reference Price channel.
     */
    REFERENCE_PRICE_UPDATE_MESSAGE((short) 8, "Quote update information for the Reference Price channel."),

    /**
     * Extended security attribute information for OTC Markets securities.
     */
    EXTENDED_SECURITY_MESSAGE((short) 15, "Extended security attribute information for OTC Markets securities."),

    /**
     * This message is sent out at 6 AM on all channels. The message can also be sent mid-day if a technical outage caused a temporary closure of the market.
     */
    EXTENDED_SECURITY_NO_CUSIP_MESSAGE((short) 16, "This message is sent out at 6 AM on all channels. The message can also be sent mid-day if a technical outage caused a temporary closure of the market."),

    /**
     * A Trade Message is created for every trade that occurs on OTC Markets OTC Link ATS.
     */
    TRADE_MESSAGE((short) 17, "A Trade Message is created for every trade that occurs on OTC Markets OTC Link ATS."),

    /**
     * Extended Trade Channel message. Created for every trade that occurs on OTC Markets OTC Link ATS, OTC Link ECN, and OTC Link NQB platforms. Differs from Trade in that TradeID is 8 bytes, and TradeSize and TradePrice are 8 bytes with 8 decimal places assumed for fractional shares.
     */
    EXTENDED_TRADE_MESSAGE((short) 18, "Extended Trade Channel message. Created for every trade that occurs on OTC Markets OTC Link ATS, OTC Link ECN, and OTC Link NQB platforms. Differs from Trade in that TradeID is 8 bytes, and TradeSize and TradePrice are 8 bytes with 8 decimal places assumed for fractional shares."),

    /**
     * This message is sent on the Quote Book channel and the Quote Book with Global OTC data channel.
     */
    FRACTIONAL_QUOTE_MESSAGE((short) 19, "This message is sent on the Quote Book channel and the Quote Book with Global OTC data channel."),

    /**
     * Quote update information for the Quote Book channel and the Quote Book with Global OTC data channel.
     */
    FRACTIONAL_QUOTE_UPDATE_MESSAGE((short) 20, "Quote update information for the Quote Book channel and the Quote Book with Global OTC data channel."),

    /**
     * This message is sent on the Quote Inside Channel and the Quote Inside with Global OTC data channel.
     */
    FRACTIONAL_INSIDE_MESSAGE((short) 21, "This message is sent on the Quote Inside Channel and the Quote Inside with Global OTC data channel."),

    /**
     * Quote update information for the Quote Inside channel and the Quote Inside with Global OTC data channel.
     */
    FRACTIONAL_INSIDE_UPDATE_MESSAGE((short) 22, "Quote update information for the Quote Inside channel and the Quote Inside with Global OTC data channel."),

    /**
     * The Security Message is included in all the quote channels and provides basic security attribute information.
     */
    FRACTIONAL_SECURITY_MESSAGE((short) 23, "The Security Message is included in all the quote channels and provides basic security attribute information."),

    /**
     * Fractional extended security attribute information for OTC Markets securities.
     */
    FRACTIONAL_EXTENDED_SECURITY_MESSAGE((short) 24, "Fractional extended security attribute information for OTC Markets securities."),

    /**
     * Fractional extended security attribute information for OTC Markets securities, without CUSIP.
     */
    FRACTIONAL_EXTENDED_SECURITY_NO_CUSIP_MESSAGE((short) 25, "Fractional extended security attribute information for OTC Markets securities, without CUSIP.");

    private final short wire;

    private final String description;

    MessageType(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<MessageType> fromWire(short wire) {
        return switch (wire) {
            case 11 -> Optional.of(START_OF_SPIN_MESSAGE);
            case 12 -> Optional.of(END_OF_SPIN_MESSAGE);
            case 13 -> Optional.of(MARKET_OPEN_MESSAGE);
            case 14 -> Optional.of(MARKET_CLOSE_MESSAGE);
            case 9 -> Optional.of(SECURITY_MESSAGE);
            case 1 -> Optional.of(QUOTE_MESSAGE);
            case 2 -> Optional.of(QUOTE_UPDATE_MESSAGE);
            case 3 -> Optional.of(INSIDE_MESSAGE);
            case 4 -> Optional.of(INSIDE_UPDATE_MESSAGE);
            case 7 -> Optional.of(REFERENCE_PRICE_MESSAGE);
            case 8 -> Optional.of(REFERENCE_PRICE_UPDATE_MESSAGE);
            case 15 -> Optional.of(EXTENDED_SECURITY_MESSAGE);
            case 16 -> Optional.of(EXTENDED_SECURITY_NO_CUSIP_MESSAGE);
            case 17 -> Optional.of(TRADE_MESSAGE);
            case 18 -> Optional.of(EXTENDED_TRADE_MESSAGE);
            case 19 -> Optional.of(FRACTIONAL_QUOTE_MESSAGE);
            case 20 -> Optional.of(FRACTIONAL_QUOTE_UPDATE_MESSAGE);
            case 21 -> Optional.of(FRACTIONAL_INSIDE_MESSAGE);
            case 22 -> Optional.of(FRACTIONAL_INSIDE_UPDATE_MESSAGE);
            case 23 -> Optional.of(FRACTIONAL_SECURITY_MESSAGE);
            case 24 -> Optional.of(FRACTIONAL_EXTENDED_SECURITY_MESSAGE);
            case 25 -> Optional.of(FRACTIONAL_EXTENDED_SECURITY_NO_CUSIP_MESSAGE);
            default -> Optional.empty();
        };
    }
}
