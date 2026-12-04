package omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_2.enums;

/**
 * Atp Message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MsgType {

    /**
     * The Login message is sent by the trading Member as the initial message used to establish a trading session. It is also used to re-establish a session after a break.
     */
    LOGIN_MESSAGE((short) 1),

    /**
     * The Login Response message is sent by Aquis to acknowledge a Login request, and either accept or reject it.
     */
    LOGIN_RESPONSE_MESSAGE((short) 2),

    /**
     * A Heartbeat message is simply a message header with msgType is set to 0 and msgSeqNo set to the sequence number that will be sent on the next business message.
     */
    HEARTBEAT((short) 0),

    /**
     * The Logout Request message is used by the trading Member to request the closure of a trading session.
     */
    LOGOUT_REQUEST_MESSAGE((short) 3),

    /**
     * The Logout message is usually sent as a response to the Logout Request. However it may also be sent by Aquis in case of a low sequence number or other protocol violation, or for other reasons. The TCP/IP connection is closed immediately after this message has been sent.
     */
    LOGOUT_MESSAGE((short) 4),

    /**
     * The Order Add message is sent by the trading Member to enter an order for a particular security.
     */
    ORDER_ADD_MESSAGE((short) 5),

    /**
     * The Order Add Extended message is sent by the trading Member to enter an order for a particular security with additional attributes.
     */
    ORDER_ADD_EXTENDED_MESSAGE((short) 21),

    /**
     * The Order Cancel message is sent when a user wishes to cancel an open order.
     */
    ORDER_CANCEL_MESSAGE((short) 7),

    /**
     * The Order Modify message is sent when a user wishes to modify an open order. Order quantity and/or limit price may be modified. Both values must be included, even if one of them is unchanged.
     */
    ORDER_MODIFY_MESSAGE((short) 9),

    /**
     * The Order Modify Extended message is sent when a user wants to modify an open Order Add Extended. All values must be included, even if some are unchanged.
     */
    ORDER_MODIFY_EXTENDED_MESSAGE((short) 22),

    /**
     * Aquis sends an Order Add Response message to acknowledge the receipt of an Order Add or an Order Add Extended message.
     */
    ORDER_ADD_RESPONSE_MESSAGE((short) 6),

    /**
     * Aquis sends an Order Cancel Response to accept or reject an Order Cancel message. The message is also used if an order is cancelled by Market Operations or due to cancel on disconnect.
     */
    ORDER_CANCEL_RESPONSE_MESSAGE((short) 8),

    /**
     * Aquis sends an Order Modify Response to accept or reject an Order Modify or an Order Modify Extended message.
     */
    ORDER_MODIFY_RESPONSE_MESSAGE((short) 10),

    /**
     * Aquis sends an Iceberg Order Refresh message to notify the Member when an iceberg order is refreshed from the non-displayed reserve quantity.
     */
    ICEBERG_ORDER_REFRESH_MESSAGE((short) 23),

    /**
     * Aquis uses a Trade Capture Report message for the purposes of allowing members to submit Large In Scale (LIS) and Benchmark Cross trades to the exchange.
     */
    TRADE_CAPTURE_MESSAGE((short) 17),

    /**
     * Aquis sends a Trade Capture Response Message to accept or reject a Trade Capture Message.
     */
    TRADE_CAPTURE_RESPONSE_MESSAGE((short) 18),

    /**
     * The Trade message is published by Aquis when an order executes. The Trade message is also used to communicate indicative trade reports at lock time for Market at Close orders, and matched firm VWAP orders beginning their crossing duration.
     */
    TRADE_MESSAGE((short) 11),

    /**
     * If a trade is invalidated, a Trade Bust message is sent to notify the trading Member.
     */
    TRADE_BUST_MESSAGE((short) 12),

    /**
     * IOI to send a conditional into the AMP or AVM. Expect a response using Order Add Response Message. IOIs can be cancelled and modified using Order Modify and Order Cancel.
     */
    IOI_ADD_MESSAGE((short) 27),

    /**
     * Message from Aquis to the member indicating a firm up invite. The invite will expire 300ms after the value in the timestamp field.
     */
    IOI_INVITE_MESSAGE((short) 28),

    /**
     * Firm up message to be used as a response to an invite.
     */
    IOI_FIRMUP_MESSAGE((short) 29);

    private static final MsgType[] BY_WIRE = new MsgType[256];

    static {
        for (MsgType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MsgType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MsgType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
