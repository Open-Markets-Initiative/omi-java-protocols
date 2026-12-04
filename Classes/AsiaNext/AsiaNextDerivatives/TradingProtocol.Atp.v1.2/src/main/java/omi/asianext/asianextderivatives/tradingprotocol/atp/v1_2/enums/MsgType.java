package omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums;

import java.util.Optional;

/**
 * Atp Message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MsgType {

    /**
     * The Login message is sent by the trading Member as the initial message used to establish a trading session. It is also used to re-establish a session after a break.
     */
    LOGIN_MESSAGE((short) 1, "The Login message is sent by the trading Member as the initial message used to establish a trading session. It is also used to re-establish a session after a break."),

    /**
     * The Login Response message is sent by AsiaNext to acknowledge a Login request, and either accept or reject it.
     */
    LOGIN_RESPONSE_MESSAGE((short) 2, "The Login Response message is sent by AsiaNext to acknowledge a Login request, and either accept or reject it."),

    /**
     * A Heartbeat message is simply a message header with msgType is set to 0 and msgSeqNo set to the sequence number that will be sent on the next business message.
     */
    HEARTBEAT_MESSAGE((short) 0, "A Heartbeat message is simply a message header with msgType is set to 0 and msgSeqNo set to the sequence number that will be sent on the next business message."),

    /**
     * The Logout Request message is used by the trading Member to request the closure of a trading session.
     */
    LOGOUT_REQUEST_MESSAGE((short) 3, "The Logout Request message is used by the trading Member to request the closure of a trading session."),

    /**
     * The Logout message is usually sent as a response to the Logout Request. However it may also be sent by AsiaNext in case of a low sequence number or other protocol violation, or for other reasons.
     */
    LOGOUT_MESSAGE((short) 4, "The Logout message is usually sent as a response to the Logout Request. However it may also be sent by AsiaNext in case of a low sequence number or other protocol violation, or for other reasons."),

    /**
     * The Order Add message is sent by the trading Member to enter an order for a particular security.
     */
    ORDER_ADD_MESSAGE((short) 5, "The Order Add message is sent by the trading Member to enter an order for a particular security."),

    /**
     * The Order Add Extended message is sent by the trading Member to enter an order for a particular security with additional attributes.
     */
    ORDER_ADD_EXTENDED_MESSAGE((short) 21, "The Order Add Extended message is sent by the trading Member to enter an order for a particular security with additional attributes."),

    /**
     * The Order Cancel message is sent when a user wishes to cancel an open order.
     */
    ORDER_CANCEL_MESSAGE((short) 7, "The Order Cancel message is sent when a user wishes to cancel an open order."),

    /**
     * The Order Modify message is sent when a user wishes to modify an open order. Order quantity and/or limit price may be modified.
     */
    ORDER_MODIFY_MESSAGE((short) 9, "The Order Modify message is sent when a user wishes to modify an open order. Order quantity and/or limit price may be modified."),

    /**
     * The Order Modify Extended message is sent when a user wants to modify an open Order Add Extended.
     */
    ORDER_MODIFY_EXTENDED_MESSAGE((short) 22, "The Order Modify Extended message is sent when a user wants to modify an open Order Add Extended."),

    /**
     * AsiaNext sends an Order Add Response message to acknowledge the receipt of an Order Add or an Order Add Extended message.
     */
    ORDER_ADD_RESPONSE_MESSAGE((short) 6, "AsiaNext sends an Order Add Response message to acknowledge the receipt of an Order Add or an Order Add Extended message."),

    /**
     * AsiaNext sends an Order Cancel Response to accept or reject an Order Cancel message. The message is also used if an order is cancelled by Market Operations or due to cancel on disconnect.
     */
    ORDER_CANCEL_RESPONSE_MESSAGE((short) 8, "AsiaNext sends an Order Cancel Response to accept or reject an Order Cancel message. The message is also used if an order is cancelled by Market Operations or due to cancel on disconnect."),

    /**
     * AsiaNext sends an Order Modify Response to accept or reject an Order Modify or an Order Modify Extended message.
     */
    ORDER_MODIFY_RESPONSE_MESSAGE((short) 10, "AsiaNext sends an Order Modify Response to accept or reject an Order Modify or an Order Modify Extended message."),

    /**
     * The Quote Request Message is sent to commence RFQ session.
     */
    QUOTE_REQUEST_MESSAGE((short) 30, "The Quote Request Message is sent to commence RFQ session."),

    /**
     * The Quote Request Notification is sent back to requestor to acknowledge the Quote Request. It is also sent to Market Maker to share the Quote Request.
     */
    QUOTE_REQUEST_NOTIFICATION_MESSAGE((short) 31, "The Quote Request Notification is sent back to requestor to acknowledge the Quote Request. It is also sent to Market Maker to share the Quote Request."),

    /**
     * The Quote Add Message is used to disseminate quotes sent by Market Makers to the RFQ session requestor.
     */
    QUOTE_ADD_MESSAGE((short) 13, "The Quote Add Message is used to disseminate quotes sent by Market Makers to the RFQ session requestor."),

    /**
     * Quote Modify Message is used to disseminate any quote modification submitted by the market makers to the RFQ session requestor.
     */
    QUOTE_MODIFY_MESSAGE((short) 14, "Quote Modify Message is used to disseminate any quote modification submitted by the market makers to the RFQ session requestor."),

    /**
     * Quote Cancel Message is used to disseminate any quote cancelation messages submitted by the market makers to the RFQ session requestor.
     */
    QUOTE_CANCEL_MESSAGE((short) 15, "Quote Cancel Message is used to disseminate any quote cancelation messages submitted by the market makers to the RFQ session requestor."),

    /**
     * The Trade message is published by AsiaNext when an order executes.
     */
    TRADE_MESSAGE((short) 11, "The Trade message is published by AsiaNext when an order executes."),

    /**
     * If a trade is invalidated, a Trade Bust message is sent to notify the trading Member.
     */
    TRADE_BUST_MESSAGE((short) 12, "If a trade is invalidated, a Trade Bust message is sent to notify the trading Member.");

    private final short wire;

    private final String description;

    MsgType(short wire, String description) {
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
    public static Optional<MsgType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(LOGIN_MESSAGE);
            case 2 -> Optional.of(LOGIN_RESPONSE_MESSAGE);
            case 0 -> Optional.of(HEARTBEAT_MESSAGE);
            case 3 -> Optional.of(LOGOUT_REQUEST_MESSAGE);
            case 4 -> Optional.of(LOGOUT_MESSAGE);
            case 5 -> Optional.of(ORDER_ADD_MESSAGE);
            case 21 -> Optional.of(ORDER_ADD_EXTENDED_MESSAGE);
            case 7 -> Optional.of(ORDER_CANCEL_MESSAGE);
            case 9 -> Optional.of(ORDER_MODIFY_MESSAGE);
            case 22 -> Optional.of(ORDER_MODIFY_EXTENDED_MESSAGE);
            case 6 -> Optional.of(ORDER_ADD_RESPONSE_MESSAGE);
            case 8 -> Optional.of(ORDER_CANCEL_RESPONSE_MESSAGE);
            case 10 -> Optional.of(ORDER_MODIFY_RESPONSE_MESSAGE);
            case 30 -> Optional.of(QUOTE_REQUEST_MESSAGE);
            case 31 -> Optional.of(QUOTE_REQUEST_NOTIFICATION_MESSAGE);
            case 13 -> Optional.of(QUOTE_ADD_MESSAGE);
            case 14 -> Optional.of(QUOTE_MODIFY_MESSAGE);
            case 15 -> Optional.of(QUOTE_CANCEL_MESSAGE);
            case 11 -> Optional.of(TRADE_MESSAGE);
            case 12 -> Optional.of(TRADE_BUST_MESSAGE);
            default -> Optional.empty();
        };
    }
}
