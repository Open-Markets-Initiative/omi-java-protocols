package omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums;

/**
 * Type of message sent or received
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionCode {

    /**
     * Logs a trader on to the trading system, and the same structure sent by a corporate or branch manager to reset a user's session
     */
    SIGN_ON_REQUEST_IN_MESSAGE_2300((short) 2300),

    /**
     * Logs a trader on to the trading system, and the same structure sent by a corporate or branch manager to reset a user's session
     */
    SIGN_ON_REQUEST_IN_MESSAGE_5584((short) 5584),

    /**
     * Confirms that the trader has been signed on, or that a user's session has been reset
     */
    SIGN_ON_REQUEST_OUT_MESSAGE_2301((short) 2301),

    /**
     * Confirms that the trader has been signed on, or that a user's session has been reset
     */
    SIGN_ON_REQUEST_OUT_MESSAGE_5585((short) 5585),

    /**
     * Details of the user's last log off, sent when the user logs on again
     */
    SIGN_OFF_REQUEST_OUT_MESSAGE((short) 2321),

    /**
     * Breaks the virtual circuit between the front end and the host, carrying only the message header
     */
    SIGN_OFF_REQUEST_IN_MESSAGE((short) 2320),

    /**
     * Requests the system information of the trading system
     */
    SYSTEM_INFORMATION_IN_MESSAGE((short) 1600),

    /**
     * Carries the system information of the trading system, in full or as the partial response to a local database request
     */
    SYSTEM_INFORMATION_OUT_MESSAGE_1601((short) 1601),

    /**
     * Carries the system information of the trading system, in full or as the partial response to a local database request
     */
    SYSTEM_INFORMATION_OUT_MESSAGE_7321((short) 7321),

    /**
     * Requests the local database download of securities, participants and open orders
     */
    UPDATE_LOCAL_DATABASE_IN_MESSAGE((short) 7300),

    /**
     * Opens the local database download
     */
    UPDATE_LOCAL_DATABASE_HEADER_MESSAGE((short) 7307),

    /**
     * Closes the local database download
     */
    UPDATE_LOCAL_DATABASE_TRAILER_MESSAGE((short) 7308),

    /**
     * Carries one local database record wrapped in an inner header
     */
    UPDATE_LOCAL_DATABASE_DATA_MESSAGE((short) 7304),

    /**
     * Requests the message download for one stream
     */
    DOWNLOAD_REQUEST_MESSAGE((short) 7000),

    /**
     * Opens the message download for a stream
     */
    HEADER_RECORD_MESSAGE((short) 7011),

    /**
     * Carries one downloaded message wrapped in an inner header
     */
    MESSAGE_RECORD_MESSAGE((short) 7021),

    /**
     * Signals the message download is complete for a stream
     */
    TRAILER_RECORD_MESSAGE((short) 7031),

    /**
     * Order entry request, and the negotiated large trade order entry, carried in the shared order entry structure
     */
    ORDER_ENTRY_REQUEST_MESSAGE_2000((short) 2000),

    /**
     * Order entry request, and the negotiated large trade order entry, carried in the shared order entry structure
     */
    ORDER_ENTRY_REQUEST_MESSAGE_2082((short) 2082),

    /**
     * Order modification request, and the negotiated large trade modification, carried in the shared order entry structure
     */
    ORDER_MODIFICATION_REQUEST_MESSAGE_2040((short) 2040),

    /**
     * Order modification request, and the negotiated large trade modification, carried in the shared order entry structure
     */
    ORDER_MODIFICATION_REQUEST_MESSAGE_2084((short) 2084),

    /**
     * Order cancellation request, and the negotiated large trade cancellation, carried in the shared order entry structure
     */
    ORDER_CANCELLATION_REQUEST_MESSAGE_2070((short) 2070),

    /**
     * Order cancellation request, and the negotiated large trade cancellation, carried in the shared order entry structure
     */
    ORDER_CANCELLATION_REQUEST_MESSAGE_2086((short) 2086),

    /**
     * Cancels all of a trader's orders, or with a Trader Id of zero all of the trading member's, carried in the shared order entry structure
     */
    KILL_SWITCH_REQUEST_MESSAGE((short) 2062),

    /**
     * Order entry confirmation, and the negotiated large trade confirmation, carried in the shared order entry structure
     */
    ORDER_CONFIRMATION_MESSAGE_2073((short) 2073),

    /**
     * Order entry confirmation, and the negotiated large trade confirmation, carried in the shared order entry structure
     */
    ORDER_CONFIRMATION_MESSAGE_2083((short) 2083),

    /**
     * Order modification confirmation, and the negotiated large trade modification confirmation, carried in the shared order entry structure
     */
    ORDER_MODIFICATION_CONFIRMATION_MESSAGE_2074((short) 2074),

    /**
     * Order modification confirmation, and the negotiated large trade modification confirmation, carried in the shared order entry structure
     */
    ORDER_MODIFICATION_CONFIRMATION_MESSAGE_2085((short) 2085),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2001((short) 2001),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2008((short) 2008),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2009((short) 2009),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2012((short) 2012),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2041((short) 2041),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2042((short) 2042),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2071((short) 2071),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2072((short) 2072),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2076((short) 2076),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2087((short) 2087),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2088((short) 2088),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2089((short) 2089),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2170((short) 2170),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2231((short) 2231),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_9002((short) 9002),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_27100((short) 27100),

    /**
     * Confirms an order cancellation. Message Length selects the ordinary or the two and three leg layout
     */
    ORDER_CANCELLATION_CONFIRMATION_MESSAGE((short) 2075),

    /**
     * Modifies the price of a live regular lot order
     */
    PRICE_MODIFICATION_MESSAGE((short) 2013),

    /**
     * Trade modification and cancellation requests, including the negotiated large trade forms, carried in the shared trade structure
     */
    TRADE_INQUIRY_MESSAGE_5440((short) 5440),

    /**
     * Trade modification and cancellation requests, including the negotiated large trade forms, carried in the shared trade structure
     */
    TRADE_INQUIRY_MESSAGE_5445((short) 5445),

    /**
     * Trade modification and cancellation requests, including the negotiated large trade forms, carried in the shared trade structure
     */
    TRADE_INQUIRY_MESSAGE_5448((short) 5448),

    /**
     * Trade modification and cancellation requests, including the negotiated large trade forms, carried in the shared trade structure
     */
    TRADE_INQUIRY_MESSAGE_5451((short) 5451),

    /**
     * Trade cancellation response, trade error, trade modification rejection and the negotiated large trade rejections and cancellation confirmation, carried in the shared trade structure. Transaction Code in the header names the response
     */
    TRADE_INQUIRY_RESPONSE_MESSAGE_2223((short) 2223),

    /**
     * Trade cancellation response, trade error, trade modification rejection and the negotiated large trade rejections and cancellation confirmation, carried in the shared trade structure. Transaction Code in the header names the response
     */
    TRADE_INQUIRY_RESPONSE_MESSAGE_2288((short) 2288),

    /**
     * Trade cancellation response, trade error, trade modification rejection and the negotiated large trade rejections and cancellation confirmation, carried in the shared trade structure. Transaction Code in the header names the response
     */
    TRADE_INQUIRY_RESPONSE_MESSAGE_5441((short) 5441),

    /**
     * Trade cancellation response, trade error, trade modification rejection and the negotiated large trade rejections and cancellation confirmation, carried in the shared trade structure. Transaction Code in the header names the response
     */
    TRADE_INQUIRY_RESPONSE_MESSAGE_5450((short) 5450),

    /**
     * Trade cancellation response, trade error, trade modification rejection and the negotiated large trade rejections and cancellation confirmation, carried in the shared trade structure. Transaction Code in the header names the response
     */
    TRADE_INQUIRY_RESPONSE_MESSAGE_5452((short) 5452),

    /**
     * Trade cancellation response, trade error, trade modification rejection and the negotiated large trade rejections and cancellation confirmation, carried in the shared trade structure. Transaction Code in the header names the response
     */
    TRADE_INQUIRY_RESPONSE_MESSAGE_5453((short) 5453),

    /**
     * Trade confirmation, stop loss trigger notification, trade cancellation confirmation and rejection, and trade modification confirmations, including the negotiated large trade forms. Transaction Code in the header names the operation
     */
    TRADE_CONFIRMATION_MESSAGE_2090((short) 2090),

    /**
     * Trade confirmation, stop loss trigger notification, trade cancellation confirmation and rejection, and trade modification confirmations, including the negotiated large trade forms. Transaction Code in the header names the operation
     */
    TRADE_CONFIRMATION_MESSAGE_2212((short) 2212),

    /**
     * Trade confirmation, stop loss trigger notification, trade cancellation confirmation and rejection, and trade modification confirmations, including the negotiated large trade forms. Transaction Code in the header names the operation
     */
    TRADE_CONFIRMATION_MESSAGE_2222((short) 2222),

    /**
     * Trade confirmation, stop loss trigger notification, trade cancellation confirmation and rejection, and trade modification confirmations, including the negotiated large trade forms. Transaction Code in the header names the operation
     */
    TRADE_CONFIRMATION_MESSAGE_2282((short) 2282),

    /**
     * Trade confirmation, stop loss trigger notification, trade cancellation confirmation and rejection, and trade modification confirmations, including the negotiated large trade forms. Transaction Code in the header names the operation
     */
    TRADE_CONFIRMATION_MESSAGE_2286((short) 2286),

    /**
     * Trade confirmation, stop loss trigger notification, trade cancellation confirmation and rejection, and trade modification confirmations, including the negotiated large trade forms. Transaction Code in the header names the operation
     */
    TRADE_CONFIRMATION_MESSAGE_2287((short) 2287),

    /**
     * Trade confirmation, stop loss trigger notification, trade cancellation confirmation and rejection, and trade modification confirmations, including the negotiated large trade forms. Transaction Code in the header names the operation
     */
    TRADE_CONFIRMATION_MESSAGE_5449((short) 5449),

    /**
     * Spread, two leg and three leg order entry, and spread modification and cancellation, carried in the shared spread structure. Transaction Code in the header names the request
     */
    SPREAD_ORDER_ENTRY_REQUEST_MESSAGE_2100((short) 2100),

    /**
     * Spread, two leg and three leg order entry, and spread modification and cancellation, carried in the shared spread structure. Transaction Code in the header names the request
     */
    SPREAD_ORDER_ENTRY_REQUEST_MESSAGE_2102((short) 2102),

    /**
     * Spread, two leg and three leg order entry, and spread modification and cancellation, carried in the shared spread structure. Transaction Code in the header names the request
     */
    SPREAD_ORDER_ENTRY_REQUEST_MESSAGE_2104((short) 2104),

    /**
     * Spread, two leg and three leg order entry, and spread modification and cancellation, carried in the shared spread structure. Transaction Code in the header names the request
     */
    SPREAD_ORDER_ENTRY_REQUEST_MESSAGE_2106((short) 2106),

    /**
     * Spread, two leg and three leg order entry, and spread modification and cancellation, carried in the shared spread structure. Transaction Code in the header names the request
     */
    SPREAD_ORDER_ENTRY_REQUEST_MESSAGE_2118((short) 2118),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2101((short) 2101),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2103((short) 2103),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2105((short) 2105),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2107((short) 2107),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2119((short) 2119),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2124((short) 2124),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2125((short) 2125),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2126((short) 2126),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2127((short) 2127),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2130((short) 2130),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2131((short) 2131),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2132((short) 2132),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2133((short) 2133),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2136((short) 2136),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2154((short) 2154),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2155((short) 2155),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2156((short) 2156),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_9004((short) 9004),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_27102((short) 27102),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_27103((short) 27103),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_27104((short) 27104),

    /**
     * Carries the branch and user order value limits
     */
    USER_ORDER_LIMIT_UPDATE_MESSAGE((short) 5731),

    /**
     * Carries the dealer order quantity and value limits
     */
    DEALER_LIMIT_UPDATE_MESSAGE((short) 5733),

    /**
     * Carries the spread order quantity and value limits
     */
    SPREAD_ORDER_LIMIT_UPDATE_MESSAGE((short) 5772),

    /**
     * Interactive message sent to the trader from Nse Ix Control
     */
    CONTROL_MESSAGE_TO_TRADER_MESSAGE((short) 5295),

    /**
     * Requests the market by aggregate details for a user defined quantity, total value or weighted average price
     */
    MBA_INQUIRY_REQUEST_MESSAGE_1684((short) 1684),

    /**
     * Requests the market by aggregate details for a user defined quantity, total value or weighted average price
     */
    MBA_INQUIRY_REQUEST_MESSAGE_1686((short) 1686),

    /**
     * Requests the market by aggregate details for a user defined quantity, total value or weighted average price
     */
    MBA_INQUIRY_REQUEST_MESSAGE_1688((short) 1688),

    /**
     * Market by aggregate details for a user defined quantity, total value or weighted average price
     */
    MBA_INQUIRY_RESPONSE_MESSAGE_1685((short) 1685),

    /**
     * Market by aggregate details for a user defined quantity, total value or weighted average price
     */
    MBA_INQUIRY_RESPONSE_MESSAGE_1687((short) 1687),

    /**
     * Market by aggregate details for a user defined quantity, total value or weighted average price
     */
    MBA_INQUIRY_RESPONSE_MESSAGE_1689((short) 1689),

    /**
     * Bhavcopy header, market statistics records or trailer. Message Type selects which
     */
    MARKET_STATISTICS_REPORT_MESSAGE((short) 1833),

    /**
     * Spread bhavcopy header, spread statistics records or trailer. Message Type selects which
     */
    SPREAD_BHAVCOPY_MESSAGE((short) 6502),

    /**
     * Confirms the approval or rejection of a give up to the trading member who placed the participant order. Transaction Code in the header names which
     */
    GIVEUP_CONFIRMATION_MESSAGE_4506((short) 4506),

    /**
     * Confirms the approval or rejection of a give up to the trading member who placed the participant order. Transaction Code in the header names which
     */
    GIVEUP_CONFIRMATION_MESSAGE_4507((short) 4507),

    /**
     * Asks the gateway router which gateway server to connect to
     */
    GATEWAY_ROUTER_REQUEST_MESSAGE((short) 2400),

    /**
     * Returns the allocated gateway server and the keys used to encrypt the session
     */
    GATEWAY_ROUTER_RESPONSE_MESSAGE((short) 2401),

    /**
     * Registers the box with the allocated gateway server
     */
    SECURE_BOX_REGISTRATION_REQUEST_IN_MESSAGE((short) 23008),

    /**
     * Confirms the box registration, carrying only the message header
     */
    SECURE_BOX_REGISTRATION_RESPONSE_OUT_MESSAGE((short) 23009),

    /**
     * Signs the box on to the allocated gateway server
     */
    BOX_SIGN_ON_REQUEST_IN_MESSAGE((short) 23000),

    /**
     * Confirms the box sign on
     */
    BOX_SIGN_ON_REQUEST_OUT_MESSAGE((short) 23001),

    /**
     * Keeps the interactive connection alive, carrying only the message header
     */
    HEARTBEAT_MESSAGE((short) 23506),

    /**
     * Signs the box off the gateway server when the exchange terminates the connection
     */
    BOX_SIGN_OFF_MESSAGE((short) 20322),

    /**
     * Signals the start or end of an outage on one or all matching engine streams
     */
    CONTINGENCY_BROADCAST_MESSAGE((short) 5294),

    /**
     * Sets the buy and sell value limits for a branch
     */
    BRANCH_ORDER_VALUE_LIMIT_UPDATE_REQUEST_MESSAGE((short) 5716),

    /**
     * Confirms the branch order value limit update
     */
    BRANCH_ORDER_VALUE_LIMIT_UPDATE_RESPONSE_MESSAGE((short) 5717),

    /**
     * Sets the buy and sell order value limits for a user
     */
    USER_ORDER_VALUE_LIMIT_UPDATE_MESSAGE((short) 5730),

    /**
     * Sets the order quantity and value limits for a user, or with 5771 the spread order limits
     */
    NORMAL_ORDER_LIMIT_UPDATE_MESSAGE_5732((short) 5732),

    /**
     * Sets the order quantity and value limits for a user, or with 5771 the spread order limits
     */
    NORMAL_ORDER_LIMIT_UPDATE_MESSAGE_5771((short) 5771),

    /**
     * Requests a reset of a user's password to the default
     */
    RESET_USER_PASSWORD_MESSAGE((short) 5740),

    /**
     * Answers the password reset request, Error Code in the header saying whether it succeeded
     */
    RESET_USER_PASSWORD_RESPONSE_MESSAGE((short) 5741),

    /**
     * Enables or disables cancel on logout for a user
     */
    COLLATERAL_USER_STATUS_CHANGE_REQUEST_MESSAGE((short) 5744),

    /**
     * Answers the cancel on logout status change
     */
    COLLATERAL_USER_STATUS_CHANGE_RESPONSE_MESSAGE((short) 5745),

    /**
     * Enables or disables trade modification or, with Alpha Char TX, trade cancellation for a user
     */
    USER_TRADE_MODIFY_CANCEL_STATUS_CHANGE_REQUEST_MESSAGE((short) 5738),

    /**
     * Answers the trade modification or cancellation status change
     */
    USER_TRADE_MODIFY_CANCEL_STATUS_CHANGE_RESPONSE_MESSAGE((short) 5739),

    /**
     * Requests that a locked user be unlocked
     */
    USER_ADDRESS_UNLOCK_REQUEST_MESSAGE((short) 5427),

    /**
     * Acknowledges that the unlock request reached the trading system
     */
    USER_ADDRESS_UNLOCK_CONFIRM_MESSAGE((short) 5428),

    /**
     * Approves or rejects the unlock of a user. Transaction Code in the header names which
     */
    USER_ADDRESS_UNLOCK_APPROVE_MESSAGE_5483((short) 5483),

    /**
     * Approves or rejects the unlock of a user. Transaction Code in the header names which
     */
    USER_ADDRESS_UNLOCK_APPROVE_MESSAGE_5484((short) 5484),

    /**
     * Tells the counter member's corporate manager of a negotiated large trade order placed against it
     */
    NLT_ORDER_MESSAGE_TO_TRADER_MESSAGE((short) 2093),

    /**
     * One time inquiry by a corporate manager for the negotiated large trade counter orders placed against the member
     */
    NLT_ORDER_INQUIRY_REQUEST_MESSAGE((short) 1242),

    /**
     * One negotiated large trade counter order, in answer to the inquiry
     */
    NLT_ORDER_INQUIRY_RESPONSE_MESSAGE((short) 1243),

    /**
     * Ends the negotiated large trade inquiry responses, carrying only the message header
     */
    NLT_TRAILER_RECORD_MESSAGE((short) 7032);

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
