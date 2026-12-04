package omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums;

import java.util.Optional;

/**
 * Message Type (Refer to Section 3.1)
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * This message is used by Data Recipients to login to the TCP Retransmission Service.
     */
    LOGIN_MESSAGE((short) 1, "This message is used by Data Recipients to login to the TCP Retransmission Service."),

    /**
     * On successful login, BOX returns an acknowledgement to the Data Recipient.
     */
    LOGIN_ACKNOWLEDGEMENT_MESSAGE((short) 2, "On successful login, BOX returns an acknowledgement to the Data Recipient."),

    /**
     * This message is used by Data Recipients to logout from the TCP Retransmission Service.
     */
    LOGOUT_MESSAGE((short) 3, "This message is used by Data Recipients to logout from the TCP Retransmission Service."),

    /**
     * This message acknowledges the successful logout of Data Recipient from the TCP Retransmission Service.
     */
    LOGOUT_ACKNOWLEDGEMENT_MESSAGE((short) 4, "This message acknowledges the successful logout of Data Recipient from the TCP Retransmission Service."),

    /**
     * This message is used by Data Recipient to request retransmission of messages by Retransmission Request Types.
     */
    RETRANSMISSION_REQUEST_MESSAGE((short) 5, "This message is used by Data Recipient to request retransmission of messages by Retransmission Request Types."),

    /**
     * This message is to inform Data Recipients about the beginning of a Retransmission.
     */
    RETRANSMISSION_BEGIN_MESSAGE((short) 6, "This message is to inform Data Recipients about the beginning of a Retransmission."),

    /**
     * This message is to inform Data Recipients about the End of a Retransmission.
     */
    RETRANSMISSION_END_MESSAGE((short) 7, "This message is to inform Data Recipients about the End of a Retransmission."),

    /**
     * Indicates the last message number sent for each line of that trading slice.
     */
    RETRANSMISSION_LINE_STATUS_MESSAGE((short) 8, "Indicates the last message number sent for each line of that trading slice."),

    /**
     * The Heartbeat message is sent out if no messages are sent by BOX for more than one second after the broadcast has started.
     */
    HEARTBEAT_MESSAGE((short) 9, "The Heartbeat message is sent out if no messages are sent by BOX for more than one second after the broadcast has started."),

    /**
     * This message will be sent to indicate that the day's transmission is complete.
     */
    END_OF_TRANSMISSION_MESSAGE((short) 11, "This message will be sent to indicate that the day's transmission is complete."),

    /**
     * This message will be sent to indicate an error.
     */
    ERROR_MESSAGE((short) 12, "This message will be sent to indicate an error."),

    /**
     * Non-FLEX Option Instrument
     */
    NON_FLEX_OPTION_INSTRUMENT_MESSAGE((short) 20, "Non-FLEX Option Instrument"),

    /**
     * FLEX Option Instrument
     */
    FLEX_OPTION_INSTRUMENT_MESSAGE((short) 21, "FLEX Option Instrument"),

    /**
     * Complex Instrument with Non-FLEX Legs
     */
    COMPLEX_NON_FLEX_INSTRUMENT_MESSAGE((short) 25, "Complex Instrument with Non-FLEX Legs"),

    /**
     * Complex Instrument with FLEX Legs
     */
    COMPLEX_FLEX_INSTRUMENT_MESSAGE((short) 26, "Complex Instrument with FLEX Legs"),

    /**
     * This message is used to disseminate the Opening Price on an Option instrument.
     */
    OPTION_OPENING_PRICE_MESSAGE((short) 58, "This message is used to disseminate the Opening Price on an Option instrument."),

    /**
     * Option Market Depth Long
     */
    OPTION_MARKET_DEPTH_LONG_MESSAGE((short) 30, "Option Market Depth Long"),

    /**
     * Complex Market Depth Long
     */
    COMPLEX_MARKET_DEPTH_LONG_MESSAGE((short) 40, "Complex Market Depth Long"),

    /**
     * Market Depth (MD) Short message is applicable to Options only
     */
    OPTION_MARKET_DEPTH_SHORT_MESSAGE((short) 32, "Market Depth (MD) Short message is applicable to Options only"),

    /**
     * Option 2-Sided Quote - Long
     */
    OPTION_2_SIDED_QUOTE_LONG_MESSAGE((short) 50, "Option 2-Sided Quote - Long"),

    /**
     * Complex 2-Sided Quote - Long
     */
    COMPLEX_2_SIDED_QUOTE_LONG_MESSAGE((short) 60, "Complex 2-Sided Quote - Long"),

    /**
     * Option 2-Sided Quote - Short
     */
    OPTION_2_SIDED_QUOTE_SHORT_MESSAGE((short) 52, "Option 2-Sided Quote - Short"),

    /**
     * Option 1-Sided Quote Long
     */
    OPTION_1_SIDED_QUOTE_LONG_MESSAGE((short) 70, "Option 1-Sided Quote Long"),

    /**
     * Complex 1-Sided Quote Long
     */
    COMPLEX_1_SIDED_QUOTE_LONG_MESSAGE((short) 80, "Complex 1-Sided Quote Long"),

    /**
     * Option 1-Sided Quote Short
     */
    OPTION_1_SIDED_QUOTE_SHORT_MESSAGE((short) 72, "Option 1-Sided Quote Short"),

    /**
     * This message is sent out to Data Recipients to request a quote on a given Product ID.
     */
    OPTION_REQUEST_FOR_QUOTE_MESSAGE((short) 59, "This message is sent out to Data Recipients to request a quote on a given Product ID."),

    /**
     * Option Trade
     */
    OPTION_TRADE_MESSAGE((short) 90, "Option Trade"),

    /**
     * Option Trade Cancel
     */
    OPTION_TRADE_CANCEL_MESSAGE((short) 91, "Option Trade Cancel"),

    /**
     * Complex Order Trade
     */
    COMPLEX_ORDER_TRADE_MESSAGE((short) 95, "Complex Order Trade"),

    /**
     * Complex Order Trade Cancel
     */
    COMPLEX_ORDER_TRADE_CANCEL_MESSAGE((short) 96, "Complex Order Trade Cancel"),

    /**
     * Option Auction
     */
    OPTION_AUCTION_MESSAGE((short) 100, "Option Auction"),

    /**
     * Option Exposition
     */
    OPTION_EXPOSITION_MESSAGE((short) 101, "Option Exposition"),

    /**
     * Complex Order Auction
     */
    COMPLEX_ORDER_AUCTION_MESSAGE((short) 105, "Complex Order Auction"),

    /**
     * Complex Order Exposition
     */
    COMPLEX_ORDER_EXPOSITION_MESSAGE((short) 106, "Complex Order Exposition"),

    /**
     * The trading status of Options on a given Underlying.
     */
    TRADING_STATUS_MESSAGE((short) 110, "The trading status of Options on a given Underlying.");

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
            case 1 -> Optional.of(LOGIN_MESSAGE);
            case 2 -> Optional.of(LOGIN_ACKNOWLEDGEMENT_MESSAGE);
            case 3 -> Optional.of(LOGOUT_MESSAGE);
            case 4 -> Optional.of(LOGOUT_ACKNOWLEDGEMENT_MESSAGE);
            case 5 -> Optional.of(RETRANSMISSION_REQUEST_MESSAGE);
            case 6 -> Optional.of(RETRANSMISSION_BEGIN_MESSAGE);
            case 7 -> Optional.of(RETRANSMISSION_END_MESSAGE);
            case 8 -> Optional.of(RETRANSMISSION_LINE_STATUS_MESSAGE);
            case 9 -> Optional.of(HEARTBEAT_MESSAGE);
            case 11 -> Optional.of(END_OF_TRANSMISSION_MESSAGE);
            case 12 -> Optional.of(ERROR_MESSAGE);
            case 20 -> Optional.of(NON_FLEX_OPTION_INSTRUMENT_MESSAGE);
            case 21 -> Optional.of(FLEX_OPTION_INSTRUMENT_MESSAGE);
            case 25 -> Optional.of(COMPLEX_NON_FLEX_INSTRUMENT_MESSAGE);
            case 26 -> Optional.of(COMPLEX_FLEX_INSTRUMENT_MESSAGE);
            case 58 -> Optional.of(OPTION_OPENING_PRICE_MESSAGE);
            case 30 -> Optional.of(OPTION_MARKET_DEPTH_LONG_MESSAGE);
            case 40 -> Optional.of(COMPLEX_MARKET_DEPTH_LONG_MESSAGE);
            case 32 -> Optional.of(OPTION_MARKET_DEPTH_SHORT_MESSAGE);
            case 50 -> Optional.of(OPTION_2_SIDED_QUOTE_LONG_MESSAGE);
            case 60 -> Optional.of(COMPLEX_2_SIDED_QUOTE_LONG_MESSAGE);
            case 52 -> Optional.of(OPTION_2_SIDED_QUOTE_SHORT_MESSAGE);
            case 70 -> Optional.of(OPTION_1_SIDED_QUOTE_LONG_MESSAGE);
            case 80 -> Optional.of(COMPLEX_1_SIDED_QUOTE_LONG_MESSAGE);
            case 72 -> Optional.of(OPTION_1_SIDED_QUOTE_SHORT_MESSAGE);
            case 59 -> Optional.of(OPTION_REQUEST_FOR_QUOTE_MESSAGE);
            case 90 -> Optional.of(OPTION_TRADE_MESSAGE);
            case 91 -> Optional.of(OPTION_TRADE_CANCEL_MESSAGE);
            case 95 -> Optional.of(COMPLEX_ORDER_TRADE_MESSAGE);
            case 96 -> Optional.of(COMPLEX_ORDER_TRADE_CANCEL_MESSAGE);
            case 100 -> Optional.of(OPTION_AUCTION_MESSAGE);
            case 101 -> Optional.of(OPTION_EXPOSITION_MESSAGE);
            case 105 -> Optional.of(COMPLEX_ORDER_AUCTION_MESSAGE);
            case 106 -> Optional.of(COMPLEX_ORDER_EXPOSITION_MESSAGE);
            case 110 -> Optional.of(TRADING_STATUS_MESSAGE);
            default -> Optional.empty();
        };
    }
}
