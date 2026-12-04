package omi.otcmarkets.linkats.quotebookglobalotc.link.v4_13.enums;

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
     * This message is sent on the Quote Book channel and the Quote Book with Global OTC data channel.
     */
    FRACTIONAL_QUOTE_MESSAGE((short) 19, "This message is sent on the Quote Book channel and the Quote Book with Global OTC data channel."),

    /**
     * Quote update information for the Quote Book channel and the Quote Book with Global OTC data channel.
     */
    FRACTIONAL_QUOTE_UPDATE_MESSAGE((short) 20, "Quote update information for the Quote Book channel and the Quote Book with Global OTC data channel."),

    /**
     * The Security Message is included in all the quote channels and provides basic security attribute information.
     */
    FRACTIONAL_SECURITY_MESSAGE((short) 23, "The Security Message is included in all the quote channels and provides basic security attribute information.");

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
            case 19 -> Optional.of(FRACTIONAL_QUOTE_MESSAGE);
            case 20 -> Optional.of(FRACTIONAL_QUOTE_UPDATE_MESSAGE);
            case 23 -> Optional.of(FRACTIONAL_SECURITY_MESSAGE);
            default -> Optional.empty();
        };
    }
}
