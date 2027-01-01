package omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.enums;

/**
 * Type of message sent or received
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionCode {

    /**
     * Logs the user on to the drop copy feed
     */
    SIGNON_IN_MESSAGE((short) 2300),

    /**
     * Confirms the logon. Alpha Char carries the number of streams the drop copy feed is sent from, one download request being needed per stream. On an error the same transaction code carries the Error Response layout instead, distinguished only by a non zero Error Code
     */
    SIGN_ON_OUT_MESSAGE((short) 2301),

    /**
     * Keeps the connection alive, sent only after 30 seconds of inactivity; two missed heartbeats in succession disconnect the socket. Carries the Message Header alone
     */
    HEARTBEAT_MESSAGE((short) 23506),

    /**
     * Requests the trade download for one stream, named in the first byte of Alpha Char, from the time given in Sequence Number; only trade messages are sent
     */
    DC_DOWNLOAD_REQUEST_MESSAGE((short) 8000),

    /**
     * Requests the order download for one stream, named in the first byte of Alpha Char, from the time given in Sequence Number; only order messages are sent
     */
    DC_ORDER_REQUEST_MESSAGE((short) 8400),

    /**
     * Requests the order and trade download for one stream, named in the first byte of Alpha Char, from the time given in Sequence Number; orders are sent first, then trades, then live messages
     */
    DC_ORD_TRD_REQUEST_MESSAGE((short) 8500),

    /**
     * Confirms a trade
     */
    TRADE_CONFIRMATION_MESSAGE((short) 2222),

    /**
     * Confirms a trade modification and carries the new trade data; Log Time holds the activity time, the latest modified time
     */
    TRADE_MODIFY_CONFIRM_MESSAGE((short) 2287),

    /**
     * Rejection of a trade modification by NSE IFSC Control
     */
    TRADE_MODIFY_REJECT_MESSAGE((short) 2288),

    /**
     * Approval of a trade cancellation by NSE IFSC Control; Log Time holds the activity time, the latest modified time
     */
    TRADE_CANCEL_CONFIRM_MESSAGE((short) 2282),

    /**
     * Rejection of a trade cancellation by NSE IFSC Control
     */
    TRADE_CANCEL_REJECT_MESSAGE((short) 2286),

    /**
     * Confirms an NLT trade, in the Trade Confirmation structure
     */
    NLT_TRADE_CONFIRMATION_MESSAGE((short) 2090),

    /**
     * Confirms an NLT trade modification, in the Trade Confirmation structure
     */
    NLT_TRD_MOD_CONFIRMATION_MESSAGE((short) 5449),

    /**
     * Rejects an NLT trade modification, in the Trade Confirmation structure
     */
    NLT_TRD_MOD_REJECT_MESSAGE((short) 5450),

    /**
     * Confirms an NLT trade cancellation, in the Trade Confirmation structure
     */
    NLT_TRD_CXL_CONFIRMATION_MESSAGE((short) 5452),

    /**
     * Rejects an NLT trade cancellation, in the Trade Confirmation structure
     */
    NLT_TRD_CXL_REJECT_MESSAGE((short) 5453),

    /**
     * Approves a give up
     */
    GIVEUP_APP_CONFIRM_TM_MESSAGE((short) 4506),

    /**
     * Rejects a give up
     */
    GIVEUP_REJ_CONFIRM_TM_MESSAGE((short) 4507),

    /**
     * Order entry, in the Order Confirmation structure
     */
    BOARD_LOT_OUT_MESSAGE((short) 2001),

    /**
     * Order modification, in the Order Confirmation structure
     */
    ORDER_MOD_OUT_MESSAGE((short) 2041),

    /**
     * Rejects an order modification, the reason given by the Error Code in the header
     */
    ORDER_MOD_REJECT_MESSAGE((short) 2042),

    /**
     * Order cancellation, in the Order Confirmation structure
     */
    ORDER_CANCEL_OUT_MESSAGE((short) 2071),

    /**
     * Rejects an order cancellation, the reason given by the Error Code in the header
     */
    ORDER_CANCEL_REJECT_MESSAGE((short) 2072),

    /**
     * Confirms an order
     */
    ORDER_CONFIRMATION_MESSAGE((short) 2073),

    /**
     * Confirms an order modification; Entry Date Time carries the user modified order time
     */
    ORDER_MOD_CONFIRMATION_MESSAGE((short) 2074),

    /**
     * Confirms an order cancellation, unsolicited when NSE IFSC Control cancels the order, and also sent for the partial cancellation of an IOC order; Last Modified is the cancellation time, the same as Log Time
     */
    ORDER_CANCEL_CONFIRMATION_MESSAGE((short) 2075),

    /**
     * The order has gone for a freeze
     */
    FREEZE_TO_CONTROL_MESSAGE((short) 2170),

    /**
     * Rejects an order because of an error, the error number in the Error Code of the header; also the kill switch error response
     */
    ORDER_ERROR_MESSAGE((short) 2231),

    /**
     * Batch order cancellation; Last Modified is the cancellation time, the same as Log Time
     */
    BATCH_ORDER_CANCEL_MESSAGE((short) 9002),

    /**
     * Rejects an order because of an error, the error number in the Error Code of the header
     */
    NET_ORDER_ERROR_MESSAGE((short) 27100),

    /**
     * Confirms an NLT order
     */
    NLT_CONFIRMATION_MESSAGE((short) 2083),

    /**
     * Confirms an NLT order modification; Entry Date Time carries the user modified order time
     */
    NLT_MOD_CONFIRMATION_MESSAGE((short) 2085),

    /**
     * Confirms an NLT order cancellation; Last Modified is the cancellation time, the same as Log Time
     */
    NLT_CXL_CONFIRMATION_MESSAGE((short) 2087),

    /**
     * Rejects an NLT order modification, the reason given by the Error Code in the header
     */
    NLT_MOD_REJECT_MESSAGE((short) 2088),

    /**
     * Rejects an NLT order cancellation, the reason given by the Error Code in the header
     */
    NLT_CXL_REJECT_MESSAGE((short) 2089),

    /**
     * Confirms a spread order
     */
    SPREAD_ORDER_CONFIRMATION_MESSAGE((short) 2124),

    /**
     * Rejects a spread order, the error number in the Error Code of the header
     */
    SP_ORDER_ERROR_MESSAGE((short) 2154),

    /**
     * Rejects a spread order, in the MS_SPD_OE_REQUEST structure
     */
    SP_NET_ORDER_ERROR_MESSAGE((short) 27102),

    /**
     * Confirms the cancellation of a spread order; Last Modified is the cancellation time, the same as Log Time
     */
    SPREAD_CXL_CONFIRMATION_MESSAGE((short) 2130),

    /**
     * Confirms a spread order modification; Last Modified is the modification time
     */
    SPREAD_MOD_CONFIRMATION_MESSAGE((short) 2136),

    /**
     * Rejects a spread order modification, the reason given by the Error Code in the header
     */
    SPREAD_MOD_REJECT_MESSAGE((short) 2133),

    /**
     * Rejects a spread order cancellation, the reason given by the Error Code in the header
     */
    SPREAD_CXL_REJECT_MESSAGE((short) 2127),

    /**
     * Spread batch order cancellation; Last Modified is the cancellation time, the same as Log Time
     */
    BATCH_SPREAD_ORDER_CANCEL_MESSAGE((short) 9004),

    /**
     * Confirms a two leg order
     */
    TWOL_ORDER_CONFIRMATION_MESSAGE((short) 2125),

    /**
     * Confirms a three leg order
     */
    THRL_ORDER_CONFIRMATION_MESSAGE((short) 2126),

    /**
     * Rejects a two leg order, the error number in the Error Code of the header
     */
    TWOL_ORDER_ERROR_MESSAGE((short) 2155),

    /**
     * Rejects a three leg order, the error number in the Error Code of the header
     */
    THRL_ORDER_ERROR_MESSAGE((short) 2156),

    /**
     * Rejects a two leg order, the error number in the Error Code of the header
     */
    TWOL_NET_ORDER_ERROR_MESSAGE((short) 27103),

    /**
     * Rejects a three leg order, the error number in the Error Code of the header
     */
    THRL_NET_ORDER_ERROR_MESSAGE((short) 27104),

    /**
     * Confirms the cancellation of a two leg order; Last Modified is the cancellation time, the same as Log Time
     */
    TWOL_ORDER_CXL_CONFIRMATION_MESSAGE((short) 2131),

    /**
     * Confirms the cancellation of a three leg order; Last Modified is the cancellation time, the same as Log Time
     */
    THRL_ORDER_CXL_CONFIRMATION_MESSAGE((short) 2132);

    private static final TransactionCode[] VALUES = values();

    private final short wire;

    TransactionCode(short wire) {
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
    public static TransactionCode get(short wire) {
        for (TransactionCode value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
