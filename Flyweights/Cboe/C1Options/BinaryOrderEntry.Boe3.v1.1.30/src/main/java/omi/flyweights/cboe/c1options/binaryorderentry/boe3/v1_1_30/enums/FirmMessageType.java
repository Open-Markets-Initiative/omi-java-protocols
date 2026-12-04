package omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.enums;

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
     * Submission of a new simple (single leg) order to Cboe
     */
    NEW_ORDER_MESSAGE(2001),

    /**
     * Submission of a new simple (single leg) order to Cboe
     */
    NEW_ORDER_SHORT_MESSAGE(2002),

    /**
     * A New Order Cross message contains the details for both the agency (initiating) and contra ide(s) of a cross order
     */
    NEW_ORDER_CROSS_MESSAGE(2003),

    /**
     * A New Complex Instrument message is used to request that the system create a complex strategy.
     */
    NEW_COMPLEX_INSTRUMENT_MESSAGE(2005),

    /**
     * A New Complex Order message contains the details required to enter an order on a complex instrument created with previously entered New Complex Instrument message request
     */
    NEW_COMPLEX_ORDER_MESSAGE(2006),

    /**
     * A New Complex Order message contains the details required to enter an order on a complex instrument created with previously entered New Complex Instrument message request
     */
    NEW_COMPLEX_ORDER_V2_MESSAGE(2023),

    /**
     * A New Complex Order message contains the details required to enter an order on a complex instrument created with previously entered New Complex Instrument message request
     */
    NEW_COMPLEX_ORDER_SHORT_MESSAGE(2007),

    /**
     * A New Order Cross Multileg message contains the details for both the agency (initiating) and contra side(s) of a cross order
     */
    NEW_ORDER_CROSS_MULTILEG_MESSAGE(2008),

    /**
     * Request to cancel a single order
     */
    CANCEL_ORDER_MESSAGE(2010),

    /**
     * MassCancelOrderMessage
     */
    MASS_CANCEL_ORDER_MESSAGE(2015),

    /**
     * Request to modify an order
     */
    MODIFY_ORDER_MESSAGE(2011),

    /**
     * Request to enter or update one or more quotes
     */
    QUOTE_UPDATE_MESSAGE(2012),

    /**
     * QuRequest to enter or update one or more quotes
     */
    QUOTE_UPDATE_SHORT_MESSAGE(2013),

    /**
     * Request to enter or update one or more quotes for quotable complex options
     */
    COMPLEX_QUOTE_UPDATE_MESSAGE(2017),

    /**
     * A shorter version of Complex Quote Update messages which restricts the information which can be presented
     */
    COMPLEX_QUOTE_UPDATE_SHORT_MESSAGE(2018),

    /**
     * Request to cancel a group of orders across all the firm’s sessions
     */
    PURGE_ORDERS_V2_MESSAGE(2021),

    /**
     * Reset or release Firm, Risk Root, or Custom Group ID level lockout conditions resulting from risk profile trips or self-imposed lockouts issued via Cancel Order or Purge Orders messages
     */
    RESET_RISK_MESSAGE(2014),

    /**
     * TPHs are encouraged to use Floor Trade Confirmation messages to respond to Floor Trade Notification messages if they agree with the terms of the trade
     */
    FLOOR_TRADE_CONFIRMATION_MESSAGE(2020),

    /**
     * TPHs having in-person Market Makers on the Cboe trading floor can enter their version of a floor trade using the Add Floor Trade message
     */
    ADD_FLOOR_TRADE_MESSAGE(2019),

    /**
     * TPHs with in-person Market Makers on the Cboe trading floor can request the deletion of a floor trade using the Delete Floor Trade message type
     */
    DELETE_FLOOR_TRADE_MESSAGE(2022);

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
