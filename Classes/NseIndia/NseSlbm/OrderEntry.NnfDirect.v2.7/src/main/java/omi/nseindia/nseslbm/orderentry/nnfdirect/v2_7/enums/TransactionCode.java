package omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums;

import java.util.Optional;

/**
 * Type of message sent or received
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionCode {

    /**
     * Sent as SIGN_ON_REQUEST_IN to establish an interactive circuit with the host
     */
    LOGON_REQUEST_MESSAGE((short) 2300, "Sent as SIGN_ON_REQUEST_IN to establish an interactive circuit with the host"),

    /**
     * Sent as SIGN_ON_REQUEST_OUT: a logon confirmation, or an error response when the logon fails
     */
    LOGON_RESPONSE_MESSAGE((short) 2301, "Sent as SIGN_ON_REQUEST_OUT: a logon confirmation, or an error response when the logon fails"),

    /**
     * Sent as SYSTEM_INFORMATION_IN once the user has logged on
     */
    SYSTEM_INFORMATION_REQUEST_MESSAGE((short) 1600, "Sent as SYSTEM_INFORMATION_IN once the user has logged on"),

    /**
     * Sent as SYSTEM_INFORMATION_OUT with the market status and global variables
     */
    SYSTEM_INFORMATION_RESPONSE_MESSAGE((short) 1601, "Sent as SYSTEM_INFORMATION_OUT with the market status and global variables"),

    /**
     * Sent as PARTIAL_SYSTEM_INFORMATION when the market status the trader sent is not current
     */
    PARTIAL_SYSTEM_INFORMATION_RESPONSE_MESSAGE((short) 7321, "Sent as PARTIAL_SYSTEM_INFORMATION when the market status the trader sent is not current"),

    /**
     * Sent as UPDATE_LOCALDB_IN to request the local database download
     */
    UPDATE_LOCAL_DATABASE_REQUEST_MESSAGE((short) 7300, "Sent as UPDATE_LOCALDB_IN to request the local database download"),

    /**
     * Sent as UPDATE_LOCALDB_HEADER to signal that the local database download is starting
     */
    UPDATE_LOCAL_DATABASE_HEADER_MESSAGE((short) 7307, "Sent as UPDATE_LOCALDB_HEADER to signal that the local database download is starting"),

    /**
     * Sent as UPDATE_LOCALDB_DATA, wrapping a security master, security status or participant master record
     */
    UPDATE_LOCAL_DATABASE_DATA_MESSAGE((short) 7304, "Sent as UPDATE_LOCALDB_DATA, wrapping a security master, security status or participant master record"),

    /**
     * Sent as UPDATE_LOCALDB_TRAILER to signal that the local database download is complete
     */
    UPDATE_LOCAL_DATABASE_TRAILER_MESSAGE((short) 7308, "Sent as UPDATE_LOCALDB_TRAILER to signal that the local database download is complete"),

    /**
     * Sent as DOWNLOAD_REQUEST to download the messages intended for the trader
     */
    MESSAGE_DOWNLOAD_REQUEST_MESSAGE((short) 7000, "Sent as DOWNLOAD_REQUEST to download the messages intended for the trader"),

    /**
     * Sent as HEADER_RECORD to signal that the message download is starting
     */
    MESSAGE_DOWNLOAD_HEADER_MESSAGE((short) 7011, "Sent as HEADER_RECORD to signal that the message download is starting"),

    /**
     * Sent as MESSAGE_RECORD, wrapping one trader specific or broadcast message
     */
    MESSAGE_DOWNLOAD_DATA_MESSAGE((short) 7021, "Sent as MESSAGE_RECORD, wrapping one trader specific or broadcast message"),

    /**
     * Sent as TRAILER_RECORD to signal that the message download is complete
     */
    MESSAGE_DOWNLOAD_TRAILER_MESSAGE((short) 7031, "Sent as TRAILER_RECORD to signal that the message download is complete"),

    /**
     * Sent as SIGN_OFF_REQUEST_IN to sign off from the trading system
     */
    LOGOFF_REQUEST_MESSAGE((short) 2320, "Sent as SIGN_OFF_REQUEST_IN to sign off from the trading system"),

    /**
     * Sent as SIGN_OFF_REQUEST_OUT, giving the logoff time in Log Time
     */
    LOGOFF_CONFIRMATION_RESPONSE_MESSAGE((short) 2321, "Sent as SIGN_OFF_REQUEST_OUT, giving the logoff time in Log Time"),

    /**
     * Sent as BOARD_LOT_IN to place an order
     */
    ORDER_ENTRY_REQUEST_MESSAGE((short) 2000, "Sent as BOARD_LOT_IN to place an order"),

    /**
     * Sent as BOARD_LOT_OUT
     */
    BOARD_LOT_OUT_MESSAGE((short) 2001, "Sent as BOARD_LOT_OUT"),

    /**
     * Sent as ORDER_CONFIRMATION when an order is confirmed, or when its freeze is approved
     */
    ORDER_CONFIRMATION_RESPONSE_MESSAGE((short) 2073, "Sent as ORDER_CONFIRMATION when an order is confirmed, or when its freeze is approved"),

    /**
     * Sent as PRICE_CONFIRMATION when a market order is not fully traded
     */
    MARKET_PRICE_CONFIRMATION_RESPONSE_MESSAGE((short) 2012, "Sent as PRICE_CONFIRMATION when a market order is not fully traded"),

    /**
     * Sent as FREEZE_TO_CONTROL when an order awaits approval from the exchange
     */
    ORDER_FREEZE_RESPONSE_MESSAGE((short) 2170, "Sent as FREEZE_TO_CONTROL when an order awaits approval from the exchange"),

    /**
     * Sent as ORDER_ERROR when an order is rejected, or its freeze is rejected
     */
    ORDER_ERROR_RESPONSE_MESSAGE((short) 2231, "Sent as ORDER_ERROR when an order is rejected, or its freeze is rejected"),

    /**
     * Sent as ORDER_MOD_IN to modify an unmatched order
     */
    ORDER_MODIFICATION_REQUEST_MESSAGE((short) 2040, "Sent as ORDER_MOD_IN to modify an unmatched order"),

    /**
     * Sent as ORDER_MOD_OUT when an order modification is requested
     */
    ORDER_MODIFICATION_RESPONSE_MESSAGE((short) 2041, "Sent as ORDER_MOD_OUT when an order modification is requested"),

    /**
     * Sent as ORDER_MOD_CONFIRMATION when a modification is confirmed, or its freeze is approved
     */
    ORDER_MODIFICATION_CONFIRMATION_RESPONSE_MESSAGE((short) 2074, "Sent as ORDER_MOD_CONFIRMATION when a modification is confirmed, or its freeze is approved"),

    /**
     * Sent as ORDER_MOD_REJECT when a modification is rejected, or its freeze is rejected
     */
    ORDER_MODIFICATION_ERROR_RESPONSE_MESSAGE((short) 2042, "Sent as ORDER_MOD_REJECT when a modification is rejected, or its freeze is rejected"),

    /**
     * Sent as ORDER_CANCEL_IN to cancel an order
     */
    ORDER_CANCELLATION_REQUEST_MESSAGE((short) 2070, "Sent as ORDER_CANCEL_IN to cancel an order"),

    /**
     * Sent as ORDER_CANCEL_OUT when an order cancellation is requested
     */
    ORDER_CANCELLATION_RESPONSE_MESSAGE((short) 2071, "Sent as ORDER_CANCEL_OUT when an order cancellation is requested"),

    /**
     * Sent as ORDER_CANCEL_CONFIRMATION when an order is cancelled
     */
    ORDER_CANCELLATION_CONFIRMATION_RESPONSE_MESSAGE((short) 2075, "Sent as ORDER_CANCEL_CONFIRMATION when an order is cancelled"),

    /**
     * Sent as ORDER_CANCEL_REJECT when a cancellation is rejected
     */
    ORDER_CANCELLATION_ERROR_RESPONSE_MESSAGE((short) 2072, "Sent as ORDER_CANCEL_REJECT when a cancellation is rejected"),

    /**
     * Sent as BATCH_ORDER_CANCEL when untraded orders are deleted at the end of the day
     */
    CANCELLATION_OF_ORDERS_IN_BATCH_MESSAGE((short) 9002, "Sent as BATCH_ORDER_CANCEL when untraded orders are deleted at the end of the day"),

    /**
     * Sent as NEG_ORDER_BY_CPID to every user of the broker named as counter party
     */
    NEGOTIATED_ORDER_ENTERED_BY_COUNTER_PARTY_MESSAGE((short) 2009, "Sent as NEG_ORDER_BY_CPID to every user of the broker named as counter party"),

    /**
     * Sent as NEG_ORDER_TO_BL to the party whose negotiated order is sent to the regular lot book
     */
    NEGOTIATED_ORDER_TO_REGULAR_LOT_MESSAGE((short) 2008, "Sent as NEG_ORDER_TO_BL to the party whose negotiated order is sent to the regular lot book"),

    /**
     * Sent as CANCEL_NEG_ORDER to the party whose negotiated order is cancelled
     */
    CANCEL_NEGOTIATED_ORDER_MESSAGE((short) 2076, "Sent as CANCEL_NEG_ORDER to the party whose negotiated order is cancelled"),

    /**
     * Sent as TRADE_CANCEL_IN to request cancellation of a trade
     */
    TRADE_CANCELLATION_REQUEST_MESSAGE((short) 5440, "Sent as TRADE_CANCEL_IN to request cancellation of a trade"),

    /**
     * Sent as TRADE_CANCEL_OUT to acknowledge that the request reached the trading system
     */
    TRADE_CANCELLATION_REQUESTED_RESPONSE_MESSAGE((short) 5441, "Sent as TRADE_CANCEL_OUT to acknowledge that the request reached the trading system"),

    /**
     * Sent as TRADE_ERROR when an error is detected in the request
     */
    TRADE_CANCELLATION_ERROR_MESSAGE((short) 2223, "Sent as TRADE_ERROR when an error is detected in the request"),

    /**
     * Sent as TRADE_MOD_IN; trade modification is currently not allowed
     */
    TRADE_MODIFICATION_REQUEST_MESSAGE((short) 5445, "Sent as TRADE_MOD_IN; trade modification is currently not allowed"),

    /**
     * Sent as TRADE_MOD_OUT; trade modification is currently not allowed
     */
    TRADE_MODIFICATION_REQUESTED_RESPONSE_MESSAGE((short) 5446, "Sent as TRADE_MOD_OUT; trade modification is currently not allowed"),

    /**
     * Sent as TRADE_CONFIRMATION when an order of the trader trades, or a negotiated trade is approved
     */
    TRADE_CONFIRMATION_MESSAGE((short) 2222, "Sent as TRADE_CONFIRMATION when an order of the trader trades, or a negotiated trade is approved"),

    /**
     * Sent as ON_STOP_NOTIFICATION when a stop loss order is triggered
     */
    STOP_LOSS_ORDER_TRIGGERING_MESSAGE((short) 2212, "Sent as ON_STOP_NOTIFICATION when a stop loss order is triggered"),

    /**
     * Sent as TRADE_CANCEL_CONFIRM when the exchange approves a trade cancellation
     */
    TRADE_CANCELLATION_CONFIRMATION_RESPONSE_MESSAGE((short) 2282, "Sent as TRADE_CANCEL_CONFIRM when the exchange approves a trade cancellation"),

    /**
     * Sent as TRADE_CANCEL_REJECT when the exchange rejects a trade cancellation
     */
    TRADE_CANCELLATION_REJECTION_MESSAGE((short) 2286, "Sent as TRADE_CANCEL_REJECT when the exchange rejects a trade cancellation"),

    /**
     * Sent as TRADE_MODIFY_CONFIRM
     */
    TRADE_MODIFICATION_CONFIRMATION_MESSAGE((short) 2287, "Sent as TRADE_MODIFY_CONFIRM"),

    /**
     * Sent as TRADE_MODIFY_REJECT
     */
    TRADE_MODIFICATION_REJECTION_MESSAGE((short) 2288, "Sent as TRADE_MODIFY_REJECT"),

    /**
     * Sent as CTRL_MSG_TO_TRADER for a message from NSE-Control to a particular user, and for a counter party's trade cancellation request
     */
    CONTROL_MESSAGE_TO_TRADER_MESSAGE((short) 5295, "Sent as CTRL_MSG_TO_TRADER for a message from NSE-Control to a particular user, and for a counter party's trade cancellation request"),

    /**
     * Sent as ERROR_RESPONSE_OUT when the Error Code of the header is not zero
     */
    ERROR_RESPONSE_MESSAGE((short) 2302, "Sent as ERROR_RESPONSE_OUT when the Error Code of the header is not zero"),

    /**
     * Sent as GR_REQUEST to the gateway router over a TLS connection
     */
    GATEWAY_ROUTER_REQUEST_MESSAGE((short) 2400, "Sent as GR_REQUEST to the gateway router over a TLS connection"),

    /**
     * Sent as GR_RESPONSE with the allocated gateway server, its session key and the cryptographic key and vector
     */
    GATEWAY_ROUTER_RESPONSE_MESSAGE((short) 2401, "Sent as GR_RESPONSE with the allocated gateway server, its session key and the cryptographic key and vector"),

    /**
     * Sent as SECURE_BOX_REGISTRATION_REQUEST_IN on the new connection to the allocated gateway server
     */
    SECURE_BOX_REGISTRATION_REQUEST_MESSAGE((short) 23008, "Sent as SECURE_BOX_REGISTRATION_REQUEST_IN on the new connection to the allocated gateway server"),

    /**
     * Sent as SECURE_BOX_REGISTRATION_RESPONSE_OUT; an error terminates the box connection
     */
    SECURE_BOX_REGISTRATION_RESPONSE_MESSAGE((short) 23009, "Sent as SECURE_BOX_REGISTRATION_RESPONSE_OUT; an error terminates the box connection"),

    /**
     * Sent as BOX_SIGN_ON_REQUEST_IN, the first encrypted message on the box connection
     */
    BOX_SIGN_ON_REQUEST_MESSAGE((short) 23000, "Sent as BOX_SIGN_ON_REQUEST_IN, the first encrypted message on the box connection"),

    /**
     * Sent as BOX_SIGN_ON_REQUEST_OUT; an error terminates the box connection
     */
    BOX_SIGN_ON_RESPONSE_MESSAGE((short) 23001, "Sent as BOX_SIGN_ON_REQUEST_OUT; an error terminates the box connection"),

    /**
     * Sent as HEARTBEAT after thirty seconds of inactivity on the box connection
     */
    HEARTBEAT_MESSAGE((short) 23506, "Sent as HEARTBEAT after thirty seconds of inactivity on the box connection"),

    /**
     * Sent as BOX_SIGN_OFF with an error code when the exchange terminates the connection
     */
    BOX_SIGN_OFF_MESSAGE((short) 20322, "Sent as BOX_SIGN_OFF with an error code when the exchange terminates the connection");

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
            case 2300 -> Optional.of(LOGON_REQUEST_MESSAGE);
            case 2301 -> Optional.of(LOGON_RESPONSE_MESSAGE);
            case 1600 -> Optional.of(SYSTEM_INFORMATION_REQUEST_MESSAGE);
            case 1601 -> Optional.of(SYSTEM_INFORMATION_RESPONSE_MESSAGE);
            case 7321 -> Optional.of(PARTIAL_SYSTEM_INFORMATION_RESPONSE_MESSAGE);
            case 7300 -> Optional.of(UPDATE_LOCAL_DATABASE_REQUEST_MESSAGE);
            case 7307 -> Optional.of(UPDATE_LOCAL_DATABASE_HEADER_MESSAGE);
            case 7304 -> Optional.of(UPDATE_LOCAL_DATABASE_DATA_MESSAGE);
            case 7308 -> Optional.of(UPDATE_LOCAL_DATABASE_TRAILER_MESSAGE);
            case 7000 -> Optional.of(MESSAGE_DOWNLOAD_REQUEST_MESSAGE);
            case 7011 -> Optional.of(MESSAGE_DOWNLOAD_HEADER_MESSAGE);
            case 7021 -> Optional.of(MESSAGE_DOWNLOAD_DATA_MESSAGE);
            case 7031 -> Optional.of(MESSAGE_DOWNLOAD_TRAILER_MESSAGE);
            case 2320 -> Optional.of(LOGOFF_REQUEST_MESSAGE);
            case 2321 -> Optional.of(LOGOFF_CONFIRMATION_RESPONSE_MESSAGE);
            case 2000 -> Optional.of(ORDER_ENTRY_REQUEST_MESSAGE);
            case 2001 -> Optional.of(BOARD_LOT_OUT_MESSAGE);
            case 2073 -> Optional.of(ORDER_CONFIRMATION_RESPONSE_MESSAGE);
            case 2012 -> Optional.of(MARKET_PRICE_CONFIRMATION_RESPONSE_MESSAGE);
            case 2170 -> Optional.of(ORDER_FREEZE_RESPONSE_MESSAGE);
            case 2231 -> Optional.of(ORDER_ERROR_RESPONSE_MESSAGE);
            case 2040 -> Optional.of(ORDER_MODIFICATION_REQUEST_MESSAGE);
            case 2041 -> Optional.of(ORDER_MODIFICATION_RESPONSE_MESSAGE);
            case 2074 -> Optional.of(ORDER_MODIFICATION_CONFIRMATION_RESPONSE_MESSAGE);
            case 2042 -> Optional.of(ORDER_MODIFICATION_ERROR_RESPONSE_MESSAGE);
            case 2070 -> Optional.of(ORDER_CANCELLATION_REQUEST_MESSAGE);
            case 2071 -> Optional.of(ORDER_CANCELLATION_RESPONSE_MESSAGE);
            case 2075 -> Optional.of(ORDER_CANCELLATION_CONFIRMATION_RESPONSE_MESSAGE);
            case 2072 -> Optional.of(ORDER_CANCELLATION_ERROR_RESPONSE_MESSAGE);
            case 9002 -> Optional.of(CANCELLATION_OF_ORDERS_IN_BATCH_MESSAGE);
            case 2009 -> Optional.of(NEGOTIATED_ORDER_ENTERED_BY_COUNTER_PARTY_MESSAGE);
            case 2008 -> Optional.of(NEGOTIATED_ORDER_TO_REGULAR_LOT_MESSAGE);
            case 2076 -> Optional.of(CANCEL_NEGOTIATED_ORDER_MESSAGE);
            case 5440 -> Optional.of(TRADE_CANCELLATION_REQUEST_MESSAGE);
            case 5441 -> Optional.of(TRADE_CANCELLATION_REQUESTED_RESPONSE_MESSAGE);
            case 2223 -> Optional.of(TRADE_CANCELLATION_ERROR_MESSAGE);
            case 5445 -> Optional.of(TRADE_MODIFICATION_REQUEST_MESSAGE);
            case 5446 -> Optional.of(TRADE_MODIFICATION_REQUESTED_RESPONSE_MESSAGE);
            case 2222 -> Optional.of(TRADE_CONFIRMATION_MESSAGE);
            case 2212 -> Optional.of(STOP_LOSS_ORDER_TRIGGERING_MESSAGE);
            case 2282 -> Optional.of(TRADE_CANCELLATION_CONFIRMATION_RESPONSE_MESSAGE);
            case 2286 -> Optional.of(TRADE_CANCELLATION_REJECTION_MESSAGE);
            case 2287 -> Optional.of(TRADE_MODIFICATION_CONFIRMATION_MESSAGE);
            case 2288 -> Optional.of(TRADE_MODIFICATION_REJECTION_MESSAGE);
            case 5295 -> Optional.of(CONTROL_MESSAGE_TO_TRADER_MESSAGE);
            case 2302 -> Optional.of(ERROR_RESPONSE_MESSAGE);
            case 2400 -> Optional.of(GATEWAY_ROUTER_REQUEST_MESSAGE);
            case 2401 -> Optional.of(GATEWAY_ROUTER_RESPONSE_MESSAGE);
            case 23008 -> Optional.of(SECURE_BOX_REGISTRATION_REQUEST_MESSAGE);
            case 23009 -> Optional.of(SECURE_BOX_REGISTRATION_RESPONSE_MESSAGE);
            case 23000 -> Optional.of(BOX_SIGN_ON_REQUEST_MESSAGE);
            case 23001 -> Optional.of(BOX_SIGN_ON_RESPONSE_MESSAGE);
            case 23506 -> Optional.of(HEARTBEAT_MESSAGE);
            case 20322 -> Optional.of(BOX_SIGN_OFF_MESSAGE);
            default -> Optional.empty();
        };
    }
}
