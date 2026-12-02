package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.enums;

/**
 * type of message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum FirmMessageType {

    /**
     * A Login Request message must be sent as the first message upon connection
     */
    LOGIN_REQUEST_MESSAGE(1),

    /**
     * A Login Request message must be sent as the first message upon connection
     */
    LOGOUT_REQUEST_MESSAGE(2),

    /**
     * Client Heartbeat
     */
    CLIENT_HEARTBEAT_MESSAGE(3),

    /**
     * New order futures message
     */
    NEW_ORDER(1008),

    /**
     * New order option on futures message
     */
    NEW_ORDER_OPTION(1009),

    /**
     * Request to modify an order
     */
    MODIFY_ORDER(1002),

    /**
     * Request to cancel a single order or quote
     */
    CANCEL_ORDER(1003),

    /**
     * A Mass Cancel Order message is a request to cancel a group of orders or quotes
     */
    MASS_CANCEL_ORDER(1004),

    /**
     * Request to cancel a group of orders or quotes across all the TPH's sessions for that port’s matching unit
     */
    PURGE_ORDERS(1005),

    /**
     * Request to enter or update one or more quotes
     */
    QUOTE_UPDATE(1006),

    /**
     * Request to enter or update one or more option quotes
     */
    QUOTE_UPDATE_OPTION(1010),

    /**
     * Reset or release Firm/EFID, Product, or Custom Group Id level lockout conditions resulting from risk profile trips or self-imposed lockouts issued viaMass Cancel Order or Purge Orders messages
     */
    RESET_RISK(1007),

    /**
     * A New Complex Instrument message is used to request that the system create a complex strategy
     */
    NEW_COMPLEX_INSTRUMENT_OPTION(1011);

    private static final FirmMessageType[] VALUES = values();

    private final int wire;

    FirmMessageType(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static FirmMessageType get(int wire) {
        for (FirmMessageType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
