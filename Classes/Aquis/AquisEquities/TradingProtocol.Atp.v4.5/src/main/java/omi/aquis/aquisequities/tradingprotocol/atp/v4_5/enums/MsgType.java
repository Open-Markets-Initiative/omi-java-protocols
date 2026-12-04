package omi.aquis.aquisequities.tradingprotocol.atp.v4_5.enums;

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
     * The Login Response message is sent by Aquis to acknowledge a Login request, and either accept or reject it.
     */
    LOGIN_RESPONSE_MESSAGE((short) 2, "The Login Response message is sent by Aquis to acknowledge a Login request, and either accept or reject it."),

    /**
     * A Heartbeat message is simply a message header with msgType is set to 0 and msgSeqNo set to the sequence number that will be sent on the next business message.
     */
    HEARTBEAT((short) 0, "A Heartbeat message is simply a message header with msgType is set to 0 and msgSeqNo set to the sequence number that will be sent on the next business message."),

    /**
     * The Logout Request message is used by the trading Member to request the closure of a trading session.
     */
    LOGOUT_REQUEST_MESSAGE((short) 3, "The Logout Request message is used by the trading Member to request the closure of a trading session."),

    /**
     * The Logout message is usually sent as a response to the Logout Request. However it may also be sent by Aquis in case of a low sequence number or other protocol violation, or for other reasons. The TCP/IP connection is closed immediately after this message has been sent.
     */
    LOGOUT_MESSAGE((short) 4, "The Logout message is usually sent as a response to the Logout Request. However it may also be sent by Aquis in case of a low sequence number or other protocol violation, or for other reasons. The TCP/IP connection is closed immediately after this message has been sent."),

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
     * The Order Modify message is sent when a user wishes to modify an open order. Order quantity and/or limit price may be modified. Both values must be included, even if one of them is unchanged.
     */
    ORDER_MODIFY_MESSAGE((short) 9, "The Order Modify message is sent when a user wishes to modify an open order. Order quantity and/or limit price may be modified. Both values must be included, even if one of them is unchanged."),

    /**
     * The Order Modify Extended message is sent when a user wants to modify an open Order Add Extended. All values must be included, even if some are unchanged.
     */
    ORDER_MODIFY_EXTENDED_MESSAGE((short) 22, "The Order Modify Extended message is sent when a user wants to modify an open Order Add Extended. All values must be included, even if some are unchanged."),

    /**
     * Aquis sends an Order Add Response message to acknowledge the receipt of an Order Add or an Order Add Extended message.
     */
    ORDER_ADD_RESPONSE_MESSAGE((short) 6, "Aquis sends an Order Add Response message to acknowledge the receipt of an Order Add or an Order Add Extended message."),

    /**
     * Aquis sends an Order Cancel Response to accept or reject an Order Cancel message. The message is also used if an order is cancelled by Market Operations or due to cancel on disconnect.
     */
    ORDER_CANCEL_RESPONSE_MESSAGE((short) 8, "Aquis sends an Order Cancel Response to accept or reject an Order Cancel message. The message is also used if an order is cancelled by Market Operations or due to cancel on disconnect."),

    /**
     * Aquis sends an Order Modify Response to accept or reject an Order Modify or an Order Modify Extended message.
     */
    ORDER_MODIFY_RESPONSE_MESSAGE((short) 10, "Aquis sends an Order Modify Response to accept or reject an Order Modify or an Order Modify Extended message."),

    /**
     * Aquis sends an Iceberg Order Refresh message to notify the Member when an iceberg order is refreshed from the non-displayed reserve quantity.
     */
    ICEBERG_ORDER_REFRESH_MESSAGE((short) 23, "Aquis sends an Iceberg Order Refresh message to notify the Member when an iceberg order is refreshed from the non-displayed reserve quantity."),

    /**
     * Aquis uses a Trade Capture Report message for the purposes of allowing members to submit Large In Scale (LIS) and Benchmark Cross trades to the exchange.
     */
    TRADE_CAPTURE_MESSAGE((short) 17, "Aquis uses a Trade Capture Report message for the purposes of allowing members to submit Large In Scale (LIS) and Benchmark Cross trades to the exchange."),

    /**
     * Aquis sends a Trade Capture Response Message to accept or reject a Trade Capture Message.
     */
    TRADE_CAPTURE_RESPONSE_MESSAGE((short) 18, "Aquis sends a Trade Capture Response Message to accept or reject a Trade Capture Message."),

    /**
     * The Trade message is published by Aquis when an order executes. The Trade message is also used to communicate indicative trade reports at lock time for Market at Close orders, and matched firm VWAP orders beginning their crossing duration.
     */
    TRADE_MESSAGE((short) 11, "The Trade message is published by Aquis when an order executes. The Trade message is also used to communicate indicative trade reports at lock time for Market at Close orders, and matched firm VWAP orders beginning their crossing duration."),

    /**
     * If a trade is invalidated, a Trade Bust message is sent to notify the trading Member.
     */
    TRADE_BUST_MESSAGE((short) 12, "If a trade is invalidated, a Trade Bust message is sent to notify the trading Member."),

    /**
     * IOI to send a conditional into the AMP or AVM. Expect a response using Order Add Response Message. IOIs can be cancelled and modified using Order Modify and Order Cancel.
     */
    IOI_ADD_MESSAGE((short) 27, "IOI to send a conditional into the AMP or AVM. Expect a response using Order Add Response Message. IOIs can be cancelled and modified using Order Modify and Order Cancel."),

    /**
     * Message from Aquis to the member indicating a firm up invite. The invite will expire 300ms after the value in the timestamp field.
     */
    IOI_INVITE_MESSAGE((short) 28, "Message from Aquis to the member indicating a firm up invite. The invite will expire 300ms after the value in the timestamp field."),

    /**
     * Firm up message to be used as a response to an invite.
     */
    IOI_FIRMUP_MESSAGE((short) 29, "Firm up message to be used as a response to an invite.");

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
            case 0 -> Optional.of(HEARTBEAT);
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
            case 23 -> Optional.of(ICEBERG_ORDER_REFRESH_MESSAGE);
            case 17 -> Optional.of(TRADE_CAPTURE_MESSAGE);
            case 18 -> Optional.of(TRADE_CAPTURE_RESPONSE_MESSAGE);
            case 11 -> Optional.of(TRADE_MESSAGE);
            case 12 -> Optional.of(TRADE_BUST_MESSAGE);
            case 27 -> Optional.of(IOI_ADD_MESSAGE);
            case 28 -> Optional.of(IOI_INVITE_MESSAGE);
            case 29 -> Optional.of(IOI_FIRMUP_MESSAGE);
            default -> Optional.empty();
        };
    }
}
