package omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.enums;

import java.util.Optional;

/**
 * Type of message sent or received
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionCode {

    /**
     * Logs the user on to the drop copy feed
     */
    SIGNON_IN_MESSAGE((short) 2300, "Logs the user on to the drop copy feed"),

    /**
     * Confirms the logon. Alpha Char carries the number of streams the drop copy feed is sent from, one download request being needed per stream. On an error the same transaction code carries the Error Response layout instead, distinguished only by a non zero Error Code
     */
    SIGN_ON_OUT_MESSAGE((short) 2301, "Confirms the logon. Alpha Char carries the number of streams the drop copy feed is sent from, one download request being needed per stream. On an error the same transaction code carries the Error Response layout instead, distinguished only by a non zero Error Code"),

    /**
     * Keeps the connection alive, sent only after 30 seconds of inactivity; two missed heartbeats in succession disconnect the socket. Carries the Message Header alone
     */
    HEARTBEAT_MESSAGE((short) 23506, "Keeps the connection alive, sent only after 30 seconds of inactivity; two missed heartbeats in succession disconnect the socket. Carries the Message Header alone"),

    /**
     * Requests the trade download for one stream, named in the first byte of Alpha Char, from the time given in Sequence Number; only trade messages are sent
     */
    DC_DOWNLOAD_REQUEST_MESSAGE((short) 8000, "Requests the trade download for one stream, named in the first byte of Alpha Char, from the time given in Sequence Number; only trade messages are sent"),

    /**
     * Requests the order download for one stream, named in the first byte of Alpha Char, from the time given in Sequence Number; only order messages are sent
     */
    DC_ORDER_REQUEST_MESSAGE((short) 8400, "Requests the order download for one stream, named in the first byte of Alpha Char, from the time given in Sequence Number; only order messages are sent"),

    /**
     * Requests the order and trade download for one stream, named in the first byte of Alpha Char, from the time given in Sequence Number; orders are sent first, then trades, then live messages
     */
    DC_ORD_TRD_REQUEST_MESSAGE((short) 8500, "Requests the order and trade download for one stream, named in the first byte of Alpha Char, from the time given in Sequence Number; orders are sent first, then trades, then live messages"),

    /**
     * Confirms a trade
     */
    TRADE_CONFIRMATION_MESSAGE((short) 2222, "Confirms a trade"),

    /**
     * Confirms a trade modification and carries the new trade data; Log Time holds the activity time, the latest modified time
     */
    TRADE_MODIFY_CONFIRM_MESSAGE((short) 2287, "Confirms a trade modification and carries the new trade data; Log Time holds the activity time, the latest modified time"),

    /**
     * Rejection of a trade modification by NSE IFSC Control
     */
    TRADE_MODIFY_REJECT_MESSAGE((short) 2288, "Rejection of a trade modification by NSE IFSC Control"),

    /**
     * Approval of a trade cancellation by NSE IFSC Control; Log Time holds the activity time, the latest modified time
     */
    TRADE_CANCEL_CONFIRM_MESSAGE((short) 2282, "Approval of a trade cancellation by NSE IFSC Control; Log Time holds the activity time, the latest modified time"),

    /**
     * Rejection of a trade cancellation by NSE IFSC Control
     */
    TRADE_CANCEL_REJECT_MESSAGE((short) 2286, "Rejection of a trade cancellation by NSE IFSC Control"),

    /**
     * Confirms an NLT trade, in the Trade Confirmation structure
     */
    NLT_TRADE_CONFIRMATION_MESSAGE((short) 2090, "Confirms an NLT trade, in the Trade Confirmation structure"),

    /**
     * Confirms an NLT trade modification, in the Trade Confirmation structure
     */
    NLT_TRD_MOD_CONFIRMATION_MESSAGE((short) 5449, "Confirms an NLT trade modification, in the Trade Confirmation structure"),

    /**
     * Rejects an NLT trade modification, in the Trade Confirmation structure
     */
    NLT_TRD_MOD_REJECT_MESSAGE((short) 5450, "Rejects an NLT trade modification, in the Trade Confirmation structure"),

    /**
     * Confirms an NLT trade cancellation, in the Trade Confirmation structure
     */
    NLT_TRD_CXL_CONFIRMATION_MESSAGE((short) 5452, "Confirms an NLT trade cancellation, in the Trade Confirmation structure"),

    /**
     * Rejects an NLT trade cancellation, in the Trade Confirmation structure
     */
    NLT_TRD_CXL_REJECT_MESSAGE((short) 5453, "Rejects an NLT trade cancellation, in the Trade Confirmation structure"),

    /**
     * Approves a give up
     */
    GIVEUP_APP_CONFIRM_TM_MESSAGE((short) 4506, "Approves a give up"),

    /**
     * Rejects a give up
     */
    GIVEUP_REJ_CONFIRM_TM_MESSAGE((short) 4507, "Rejects a give up"),

    /**
     * Order entry, in the Order Confirmation structure
     */
    BOARD_LOT_OUT_MESSAGE((short) 2001, "Order entry, in the Order Confirmation structure"),

    /**
     * Order modification, in the Order Confirmation structure
     */
    ORDER_MOD_OUT_MESSAGE((short) 2041, "Order modification, in the Order Confirmation structure"),

    /**
     * Rejects an order modification, the reason given by the Error Code in the header
     */
    ORDER_MOD_REJECT_MESSAGE((short) 2042, "Rejects an order modification, the reason given by the Error Code in the header"),

    /**
     * Order cancellation, in the Order Confirmation structure
     */
    ORDER_CANCEL_OUT_MESSAGE((short) 2071, "Order cancellation, in the Order Confirmation structure"),

    /**
     * Rejects an order cancellation, the reason given by the Error Code in the header
     */
    ORDER_CANCEL_REJECT_MESSAGE((short) 2072, "Rejects an order cancellation, the reason given by the Error Code in the header"),

    /**
     * Confirms an order
     */
    ORDER_CONFIRMATION_MESSAGE((short) 2073, "Confirms an order"),

    /**
     * Confirms an order modification; Entry Date Time carries the user modified order time
     */
    ORDER_MOD_CONFIRMATION_MESSAGE((short) 2074, "Confirms an order modification; Entry Date Time carries the user modified order time"),

    /**
     * Confirms an order cancellation, unsolicited when NSE IFSC Control cancels the order, and also sent for the partial cancellation of an IOC order; Last Modified is the cancellation time, the same as Log Time
     */
    ORDER_CANCEL_CONFIRMATION_MESSAGE((short) 2075, "Confirms an order cancellation, unsolicited when NSE IFSC Control cancels the order, and also sent for the partial cancellation of an IOC order; Last Modified is the cancellation time, the same as Log Time"),

    /**
     * The order has gone for a freeze
     */
    FREEZE_TO_CONTROL_MESSAGE((short) 2170, "The order has gone for a freeze"),

    /**
     * Rejects an order because of an error, the error number in the Error Code of the header; also the kill switch error response
     */
    ORDER_ERROR_MESSAGE((short) 2231, "Rejects an order because of an error, the error number in the Error Code of the header; also the kill switch error response"),

    /**
     * Batch order cancellation; Last Modified is the cancellation time, the same as Log Time
     */
    BATCH_ORDER_CANCEL_MESSAGE((short) 9002, "Batch order cancellation; Last Modified is the cancellation time, the same as Log Time"),

    /**
     * Rejects an order because of an error, the error number in the Error Code of the header
     */
    NET_ORDER_ERROR_MESSAGE((short) 27100, "Rejects an order because of an error, the error number in the Error Code of the header"),

    /**
     * Confirms an NLT order
     */
    NLT_CONFIRMATION_MESSAGE((short) 2083, "Confirms an NLT order"),

    /**
     * Confirms an NLT order modification; Entry Date Time carries the user modified order time
     */
    NLT_MOD_CONFIRMATION_MESSAGE((short) 2085, "Confirms an NLT order modification; Entry Date Time carries the user modified order time"),

    /**
     * Confirms an NLT order cancellation; Last Modified is the cancellation time, the same as Log Time
     */
    NLT_CXL_CONFIRMATION_MESSAGE((short) 2087, "Confirms an NLT order cancellation; Last Modified is the cancellation time, the same as Log Time"),

    /**
     * Rejects an NLT order modification, the reason given by the Error Code in the header
     */
    NLT_MOD_REJECT_MESSAGE((short) 2088, "Rejects an NLT order modification, the reason given by the Error Code in the header"),

    /**
     * Rejects an NLT order cancellation, the reason given by the Error Code in the header
     */
    NLT_CXL_REJECT_MESSAGE((short) 2089, "Rejects an NLT order cancellation, the reason given by the Error Code in the header"),

    /**
     * Confirms a spread order
     */
    SPREAD_ORDER_CONFIRMATION_MESSAGE((short) 2124, "Confirms a spread order"),

    /**
     * Rejects a spread order, the error number in the Error Code of the header
     */
    SP_ORDER_ERROR_MESSAGE((short) 2154, "Rejects a spread order, the error number in the Error Code of the header"),

    /**
     * Rejects a spread order, in the MS_SPD_OE_REQUEST structure
     */
    SP_NET_ORDER_ERROR_MESSAGE((short) 27102, "Rejects a spread order, in the MS_SPD_OE_REQUEST structure"),

    /**
     * Confirms the cancellation of a spread order; Last Modified is the cancellation time, the same as Log Time
     */
    SPREAD_CXL_CONFIRMATION_MESSAGE((short) 2130, "Confirms the cancellation of a spread order; Last Modified is the cancellation time, the same as Log Time"),

    /**
     * Confirms a spread order modification; Last Modified is the modification time
     */
    SPREAD_MOD_CONFIRMATION_MESSAGE((short) 2136, "Confirms a spread order modification; Last Modified is the modification time"),

    /**
     * Rejects a spread order modification, the reason given by the Error Code in the header
     */
    SPREAD_MOD_REJECT_MESSAGE((short) 2133, "Rejects a spread order modification, the reason given by the Error Code in the header"),

    /**
     * Rejects a spread order cancellation, the reason given by the Error Code in the header
     */
    SPREAD_CXL_REJECT_MESSAGE((short) 2127, "Rejects a spread order cancellation, the reason given by the Error Code in the header"),

    /**
     * Spread batch order cancellation; Last Modified is the cancellation time, the same as Log Time
     */
    BATCH_SPREAD_ORDER_CANCEL_MESSAGE((short) 9004, "Spread batch order cancellation; Last Modified is the cancellation time, the same as Log Time"),

    /**
     * Confirms a two leg order
     */
    TWOL_ORDER_CONFIRMATION_MESSAGE((short) 2125, "Confirms a two leg order"),

    /**
     * Confirms a three leg order
     */
    THRL_ORDER_CONFIRMATION_MESSAGE((short) 2126, "Confirms a three leg order"),

    /**
     * Rejects a two leg order, the error number in the Error Code of the header
     */
    TWOL_ORDER_ERROR_MESSAGE((short) 2155, "Rejects a two leg order, the error number in the Error Code of the header"),

    /**
     * Rejects a three leg order, the error number in the Error Code of the header
     */
    THRL_ORDER_ERROR_MESSAGE((short) 2156, "Rejects a three leg order, the error number in the Error Code of the header"),

    /**
     * Rejects a two leg order, the error number in the Error Code of the header
     */
    TWOL_NET_ORDER_ERROR_MESSAGE((short) 27103, "Rejects a two leg order, the error number in the Error Code of the header"),

    /**
     * Rejects a three leg order, the error number in the Error Code of the header
     */
    THRL_NET_ORDER_ERROR_MESSAGE((short) 27104, "Rejects a three leg order, the error number in the Error Code of the header"),

    /**
     * Confirms the cancellation of a two leg order; Last Modified is the cancellation time, the same as Log Time
     */
    TWOL_ORDER_CXL_CONFIRMATION_MESSAGE((short) 2131, "Confirms the cancellation of a two leg order; Last Modified is the cancellation time, the same as Log Time"),

    /**
     * Confirms the cancellation of a three leg order; Last Modified is the cancellation time, the same as Log Time
     */
    THRL_ORDER_CXL_CONFIRMATION_MESSAGE((short) 2132, "Confirms the cancellation of a three leg order; Last Modified is the cancellation time, the same as Log Time");

    private final short wire;

    private final String description;

    TransactionCode(short wire, String description) {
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
    public static Optional<TransactionCode> fromWire(short wire) {
        return switch (wire) {
            case 2300 -> Optional.of(SIGNON_IN_MESSAGE);
            case 2301 -> Optional.of(SIGN_ON_OUT_MESSAGE);
            case 23506 -> Optional.of(HEARTBEAT_MESSAGE);
            case 8000 -> Optional.of(DC_DOWNLOAD_REQUEST_MESSAGE);
            case 8400 -> Optional.of(DC_ORDER_REQUEST_MESSAGE);
            case 8500 -> Optional.of(DC_ORD_TRD_REQUEST_MESSAGE);
            case 2222 -> Optional.of(TRADE_CONFIRMATION_MESSAGE);
            case 2287 -> Optional.of(TRADE_MODIFY_CONFIRM_MESSAGE);
            case 2288 -> Optional.of(TRADE_MODIFY_REJECT_MESSAGE);
            case 2282 -> Optional.of(TRADE_CANCEL_CONFIRM_MESSAGE);
            case 2286 -> Optional.of(TRADE_CANCEL_REJECT_MESSAGE);
            case 2090 -> Optional.of(NLT_TRADE_CONFIRMATION_MESSAGE);
            case 5449 -> Optional.of(NLT_TRD_MOD_CONFIRMATION_MESSAGE);
            case 5450 -> Optional.of(NLT_TRD_MOD_REJECT_MESSAGE);
            case 5452 -> Optional.of(NLT_TRD_CXL_CONFIRMATION_MESSAGE);
            case 5453 -> Optional.of(NLT_TRD_CXL_REJECT_MESSAGE);
            case 4506 -> Optional.of(GIVEUP_APP_CONFIRM_TM_MESSAGE);
            case 4507 -> Optional.of(GIVEUP_REJ_CONFIRM_TM_MESSAGE);
            case 2001 -> Optional.of(BOARD_LOT_OUT_MESSAGE);
            case 2041 -> Optional.of(ORDER_MOD_OUT_MESSAGE);
            case 2042 -> Optional.of(ORDER_MOD_REJECT_MESSAGE);
            case 2071 -> Optional.of(ORDER_CANCEL_OUT_MESSAGE);
            case 2072 -> Optional.of(ORDER_CANCEL_REJECT_MESSAGE);
            case 2073 -> Optional.of(ORDER_CONFIRMATION_MESSAGE);
            case 2074 -> Optional.of(ORDER_MOD_CONFIRMATION_MESSAGE);
            case 2075 -> Optional.of(ORDER_CANCEL_CONFIRMATION_MESSAGE);
            case 2170 -> Optional.of(FREEZE_TO_CONTROL_MESSAGE);
            case 2231 -> Optional.of(ORDER_ERROR_MESSAGE);
            case 9002 -> Optional.of(BATCH_ORDER_CANCEL_MESSAGE);
            case 27100 -> Optional.of(NET_ORDER_ERROR_MESSAGE);
            case 2083 -> Optional.of(NLT_CONFIRMATION_MESSAGE);
            case 2085 -> Optional.of(NLT_MOD_CONFIRMATION_MESSAGE);
            case 2087 -> Optional.of(NLT_CXL_CONFIRMATION_MESSAGE);
            case 2088 -> Optional.of(NLT_MOD_REJECT_MESSAGE);
            case 2089 -> Optional.of(NLT_CXL_REJECT_MESSAGE);
            case 2124 -> Optional.of(SPREAD_ORDER_CONFIRMATION_MESSAGE);
            case 2154 -> Optional.of(SP_ORDER_ERROR_MESSAGE);
            case 27102 -> Optional.of(SP_NET_ORDER_ERROR_MESSAGE);
            case 2130 -> Optional.of(SPREAD_CXL_CONFIRMATION_MESSAGE);
            case 2136 -> Optional.of(SPREAD_MOD_CONFIRMATION_MESSAGE);
            case 2133 -> Optional.of(SPREAD_MOD_REJECT_MESSAGE);
            case 2127 -> Optional.of(SPREAD_CXL_REJECT_MESSAGE);
            case 9004 -> Optional.of(BATCH_SPREAD_ORDER_CANCEL_MESSAGE);
            case 2125 -> Optional.of(TWOL_ORDER_CONFIRMATION_MESSAGE);
            case 2126 -> Optional.of(THRL_ORDER_CONFIRMATION_MESSAGE);
            case 2155 -> Optional.of(TWOL_ORDER_ERROR_MESSAGE);
            case 2156 -> Optional.of(THRL_ORDER_ERROR_MESSAGE);
            case 27103 -> Optional.of(TWOL_NET_ORDER_ERROR_MESSAGE);
            case 27104 -> Optional.of(THRL_NET_ORDER_ERROR_MESSAGE);
            case 2131 -> Optional.of(TWOL_ORDER_CXL_CONFIRMATION_MESSAGE);
            case 2132 -> Optional.of(THRL_ORDER_CXL_CONFIRMATION_MESSAGE);
            default -> Optional.empty();
        };
    }
}
