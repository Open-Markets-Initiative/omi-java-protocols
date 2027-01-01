package omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.enums;

import java.util.Optional;

/**
 * Type of message sent or received
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionCode {

    /**
     * Asks the gateway router for the member's partition list. Carries the Request Message Header alone, with Partition Id sent as zero
     */
    GR_REQUEST_MESSAGE((short) 2400, "Asks the gateway router for the member's partition list. Carries the Request Message Header alone, with Partition Id sent as zero"),

    /**
     * Returns the addresses of every partition the member must connect to, together with the session key and the cryptographic material for those connections
     */
    GR_RESPONSE_MESSAGE((short) 2401, "Returns the addresses of every partition the member must connect to, together with the session key and the cryptographic material for those connections"),

    /**
     * Declares to an allocated gateway server that the member application is using encryption. Sent unencrypted as the first message on each partition connection, carrying the Request Message Header alone
     */
    GR_SECURE_USER_REGISTRATION_REQUEST_MESSAGE((short) 23008, "Declares to an allocated gateway server that the member application is using encryption. Sent unencrypted as the first message on each partition connection, carrying the Request Message Header alone"),

    /**
     * Acknowledges the registration. Carries the Message Header alone, whose Error Code terminates the connection when set
     */
    GR_SECURE_USER_REGISTRATION_RESPONSE_MESSAGE((short) 23009, "Acknowledges the registration. Carries the Message Header alone, whose Error Code terminates the connection when set"),

    /**
     * Keeps the connection alive, sent after thirty seconds of inactivity. The host disconnects the socket after two missed in succession. Carries the Request Message Header alone
     */
    HEARTBEAT_MESSAGE((short) 23506, "Keeps the connection alive, sent after thirty seconds of inactivity. The host disconnects the socket after two missed in succession. Carries the Request Message Header alone"),

    /**
     * Logs the member on to a partition of the drop copy service
     */
    DC_SIGNON_IN_MESSAGE((short) 2500, "Logs the member on to a partition of the drop copy service"),

    /**
     * Confirms the logon, or terminates the connection when Error Code is set
     */
    DC_SIGNON_OUT_MESSAGE((short) 2501, "Confirms the logon, or terminates the connection when Error Code is set"),

    /**
     * Signs the user off the partition
     */
    DC_SIGN_OFF_MESSAGE((short) 2320, "Signs the user off the partition"),

    /**
     * Subscribes to the trade only drop copy on this partition from the named sequence number
     */
    DC_TRD_SUBSCRIPTION_REQUEST_MESSAGE((short) 8000, "Subscribes to the trade only drop copy on this partition from the named sequence number"),

    /**
     * Subscribes to the order and trade drop copy on this partition from the named sequence number
     */
    DC_ONT_SUBSCRIPTION_REQUEST_MESSAGE((short) 9000, "Subscribes to the order and trade drop copy on this partition from the named sequence number"),

    /**
     * Rejects a trade only request, the reason given in the Error Code of the Message Header
     */
    DC_ERROR_RESPONSE_TRADE_MESSAGE((short) 8006, "Rejects a trade only request, the reason given in the Error Code of the Message Header"),

    /**
     * Rejects an order and trade request, the reason given in the Error Code of the Message Header
     */
    DC_ERROR_RESPONSE_ORDER_MESSAGE((short) 9006, "Rejects an order and trade request, the reason given in the Error Code of the Message Header"),

    /**
     * Confirms a trade
     */
    TRADE_CONFIRMATION_MESSAGE((short) 2222, "Confirms a trade"),

    /**
     * Confirms the cancellation of a trade
     */
    TRADE_CANCEL_CONFIRM_MESSAGE((short) 2282, "Confirms the cancellation of a trade"),

    /**
     * Rejects a trade cancellation
     */
    TRADE_CANCEL_REJECT_MESSAGE((short) 2286, "Rejects a trade cancellation"),

    /**
     * Confirms the modification of a trade
     */
    TRADE_MODIFY_CONFIRM_MESSAGE((short) 2287, "Confirms the modification of a trade"),

    /**
     * Rejects a trade modification
     */
    TRADE_MODIFY_REJECTED_MESSAGE((short) 2288, "Rejects a trade modification"),

    /**
     * Approves a give up, with 'A' in Giveup Flag
     */
    GIVEUP_APP_CONFIRM_MESSAGE((short) 4506, "Approves a give up, with 'A' in Giveup Flag"),

    /**
     * Rejects a give up
     */
    GIVEUP_REJ_CONFIRM_MESSAGE((short) 4507, "Rejects a give up"),

    /**
     * Confirms the price of an order
     */
    PRICE_CONFIRMATION_MESSAGE((short) 2012, "Confirms the price of an order"),

    /**
     * Rejects an order modification
     */
    ORDER_MOD_REJECT_MESSAGE((short) 2042, "Rejects an order modification"),

    /**
     * Rejects an order cancellation
     */
    ORDER_CANCEL_REJECT_MESSAGE((short) 2072, "Rejects an order cancellation"),

    /**
     * Confirms an order
     */
    ORDER_CONFIRMATION_MESSAGE((short) 2073, "Confirms an order"),

    /**
     * Confirms an order modification
     */
    ORDER_MOD_CONFIRMATION_MESSAGE((short) 2074, "Confirms an order modification"),

    /**
     * Confirms an order cancellation
     */
    ORDER_CANCEL_CONFIRMATION_MESSAGE((short) 2075, "Confirms an order cancellation"),

    /**
     * Reports an order frozen and referred to Nse Control
     */
    FREEZE_TO_CONTROL_MESSAGE((short) 2170, "Reports an order frozen and referred to Nse Control"),

    /**
     * Reports a stop loss order triggered and brought to the market
     */
    ON_STOP_NOTIFICATION_MESSAGE((short) 2212, "Reports a stop loss order triggered and brought to the market"),

    /**
     * Reports an error on an order
     */
    ORDER_ERROR_MESSAGE((short) 2231, "Reports an error on an order"),

    /**
     * Reports an order cancelled in a batch cancellation
     */
    BATCH_ORDER_CANCEL_MESSAGE((short) 9002, "Reports an order cancelled in a batch cancellation"),

    /**
     * Confirms a spread order
     */
    SP_ORDER_CONFIRMATION_MESSAGE((short) 2124, "Confirms a spread order"),

    /**
     * Confirms a two leg order
     */
    TWOL_ORDER_CONFIRMATION_MESSAGE((short) 2125, "Confirms a two leg order"),

    /**
     * Confirms a three leg order
     */
    THRL_ORDER_CONFIRMATION_MESSAGE((short) 2126, "Confirms a three leg order"),

    /**
     * Rejects a spread order cancellation
     */
    SP_ORDER_CXL_REJECTED_MESSAGE((short) 2127, "Rejects a spread order cancellation"),

    /**
     * Confirms a spread order cancellation
     */
    SP_ORDER_CXL_CONFIRMATION_MESSAGE((short) 2130, "Confirms a spread order cancellation"),

    /**
     * Confirms a two leg order cancellation
     */
    TWOL_ORDER_CXL_CONFIRMATION_MESSAGE((short) 2131, "Confirms a two leg order cancellation"),

    /**
     * Confirms a three leg order cancellation
     */
    THRL_ORDER_CXL_CONFIRMATION_MESSAGE((short) 2132, "Confirms a three leg order cancellation"),

    /**
     * Rejects a spread order modification
     */
    SP_ORDER_MOD_REJECT_MESSAGE((short) 2133, "Rejects a spread order modification"),

    /**
     * Confirms a spread order modification
     */
    SP_ORDER_MOD_CONFIRMATION_MESSAGE((short) 2136, "Confirms a spread order modification"),

    /**
     * Rejects a spread order
     */
    SP_ORDER_REJECTED_MESSAGE((short) 2154, "Rejects a spread order"),

    /**
     * Reports an error on a two leg order
     */
    TWOL_ORDER_ERROR_MESSAGE((short) 2155, "Reports an error on a two leg order"),

    /**
     * Reports an error on a three leg order
     */
    THRL_ORDER_ERROR_MESSAGE((short) 2156, "Reports an error on a three leg order"),

    /**
     * Reports a spread order cancelled in a batch cancellation
     */
    BATCH_SPREAD_CXL_OUT_MESSAGE((short) 9004, "Reports a spread order cancelled in a batch cancellation");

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
            case 2400 -> Optional.of(GR_REQUEST_MESSAGE);
            case 2401 -> Optional.of(GR_RESPONSE_MESSAGE);
            case 23008 -> Optional.of(GR_SECURE_USER_REGISTRATION_REQUEST_MESSAGE);
            case 23009 -> Optional.of(GR_SECURE_USER_REGISTRATION_RESPONSE_MESSAGE);
            case 23506 -> Optional.of(HEARTBEAT_MESSAGE);
            case 2500 -> Optional.of(DC_SIGNON_IN_MESSAGE);
            case 2501 -> Optional.of(DC_SIGNON_OUT_MESSAGE);
            case 2320 -> Optional.of(DC_SIGN_OFF_MESSAGE);
            case 8000 -> Optional.of(DC_TRD_SUBSCRIPTION_REQUEST_MESSAGE);
            case 9000 -> Optional.of(DC_ONT_SUBSCRIPTION_REQUEST_MESSAGE);
            case 8006 -> Optional.of(DC_ERROR_RESPONSE_TRADE_MESSAGE);
            case 9006 -> Optional.of(DC_ERROR_RESPONSE_ORDER_MESSAGE);
            case 2222 -> Optional.of(TRADE_CONFIRMATION_MESSAGE);
            case 2282 -> Optional.of(TRADE_CANCEL_CONFIRM_MESSAGE);
            case 2286 -> Optional.of(TRADE_CANCEL_REJECT_MESSAGE);
            case 2287 -> Optional.of(TRADE_MODIFY_CONFIRM_MESSAGE);
            case 2288 -> Optional.of(TRADE_MODIFY_REJECTED_MESSAGE);
            case 4506 -> Optional.of(GIVEUP_APP_CONFIRM_MESSAGE);
            case 4507 -> Optional.of(GIVEUP_REJ_CONFIRM_MESSAGE);
            case 2012 -> Optional.of(PRICE_CONFIRMATION_MESSAGE);
            case 2042 -> Optional.of(ORDER_MOD_REJECT_MESSAGE);
            case 2072 -> Optional.of(ORDER_CANCEL_REJECT_MESSAGE);
            case 2073 -> Optional.of(ORDER_CONFIRMATION_MESSAGE);
            case 2074 -> Optional.of(ORDER_MOD_CONFIRMATION_MESSAGE);
            case 2075 -> Optional.of(ORDER_CANCEL_CONFIRMATION_MESSAGE);
            case 2170 -> Optional.of(FREEZE_TO_CONTROL_MESSAGE);
            case 2212 -> Optional.of(ON_STOP_NOTIFICATION_MESSAGE);
            case 2231 -> Optional.of(ORDER_ERROR_MESSAGE);
            case 9002 -> Optional.of(BATCH_ORDER_CANCEL_MESSAGE);
            case 2124 -> Optional.of(SP_ORDER_CONFIRMATION_MESSAGE);
            case 2125 -> Optional.of(TWOL_ORDER_CONFIRMATION_MESSAGE);
            case 2126 -> Optional.of(THRL_ORDER_CONFIRMATION_MESSAGE);
            case 2127 -> Optional.of(SP_ORDER_CXL_REJECTED_MESSAGE);
            case 2130 -> Optional.of(SP_ORDER_CXL_CONFIRMATION_MESSAGE);
            case 2131 -> Optional.of(TWOL_ORDER_CXL_CONFIRMATION_MESSAGE);
            case 2132 -> Optional.of(THRL_ORDER_CXL_CONFIRMATION_MESSAGE);
            case 2133 -> Optional.of(SP_ORDER_MOD_REJECT_MESSAGE);
            case 2136 -> Optional.of(SP_ORDER_MOD_CONFIRMATION_MESSAGE);
            case 2154 -> Optional.of(SP_ORDER_REJECTED_MESSAGE);
            case 2155 -> Optional.of(TWOL_ORDER_ERROR_MESSAGE);
            case 2156 -> Optional.of(THRL_ORDER_ERROR_MESSAGE);
            case 9004 -> Optional.of(BATCH_SPREAD_CXL_OUT_MESSAGE);
            default -> Optional.empty();
        };
    }
}
