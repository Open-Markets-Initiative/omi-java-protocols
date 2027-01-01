package omi.nseindia.nseix.orderentry.nnfdirect.v1_12.enums;

import java.util.Optional;

/**
 * Type of message sent or received
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionCode {

    /**
     * Logs a trader on to the trading system, and the same structure sent by a corporate or branch manager to reset a user's session
     */
    SIGN_ON_REQUEST_IN_MESSAGE_2300((short) 2300, "Logs a trader on to the trading system, and the same structure sent by a corporate or branch manager to reset a user's session"),

    /**
     * Logs a trader on to the trading system, and the same structure sent by a corporate or branch manager to reset a user's session
     */
    SIGN_ON_REQUEST_IN_MESSAGE_5584((short) 5584, "Logs a trader on to the trading system, and the same structure sent by a corporate or branch manager to reset a user's session"),

    /**
     * Confirms that the trader has been signed on, or that a user's session has been reset
     */
    SIGN_ON_REQUEST_OUT_MESSAGE_2301((short) 2301, "Confirms that the trader has been signed on, or that a user's session has been reset"),

    /**
     * Confirms that the trader has been signed on, or that a user's session has been reset
     */
    SIGN_ON_REQUEST_OUT_MESSAGE_5585((short) 5585, "Confirms that the trader has been signed on, or that a user's session has been reset"),

    /**
     * Details of the user's last log off, sent when the user logs on again
     */
    SIGN_OFF_REQUEST_OUT_MESSAGE((short) 2321, "Details of the user's last log off, sent when the user logs on again"),

    /**
     * Breaks the virtual circuit between the front end and the host, carrying only the message header
     */
    SIGN_OFF_REQUEST_IN_MESSAGE((short) 2320, "Breaks the virtual circuit between the front end and the host, carrying only the message header"),

    /**
     * Requests the system information of the trading system
     */
    SYSTEM_INFORMATION_IN_MESSAGE((short) 1600, "Requests the system information of the trading system"),

    /**
     * Carries the system information of the trading system, in full or as the partial response to a local database request
     */
    SYSTEM_INFORMATION_OUT_MESSAGE_1601((short) 1601, "Carries the system information of the trading system, in full or as the partial response to a local database request"),

    /**
     * Carries the system information of the trading system, in full or as the partial response to a local database request
     */
    SYSTEM_INFORMATION_OUT_MESSAGE_7321((short) 7321, "Carries the system information of the trading system, in full or as the partial response to a local database request"),

    /**
     * Requests the local database download of securities, participants and open orders
     */
    UPDATE_LOCAL_DATABASE_IN_MESSAGE((short) 7300, "Requests the local database download of securities, participants and open orders"),

    /**
     * Opens the local database download
     */
    UPDATE_LOCAL_DATABASE_HEADER_MESSAGE((short) 7307, "Opens the local database download"),

    /**
     * Closes the local database download
     */
    UPDATE_LOCAL_DATABASE_TRAILER_MESSAGE((short) 7308, "Closes the local database download"),

    /**
     * Carries one local database record wrapped in an inner header
     */
    UPDATE_LOCAL_DATABASE_DATA_MESSAGE((short) 7304, "Carries one local database record wrapped in an inner header"),

    /**
     * Requests the message download for one stream
     */
    DOWNLOAD_REQUEST_MESSAGE((short) 7000, "Requests the message download for one stream"),

    /**
     * Opens the message download for a stream
     */
    HEADER_RECORD_MESSAGE((short) 7011, "Opens the message download for a stream"),

    /**
     * Carries one downloaded message wrapped in an inner header
     */
    MESSAGE_RECORD_MESSAGE((short) 7021, "Carries one downloaded message wrapped in an inner header"),

    /**
     * Signals the message download is complete for a stream
     */
    TRAILER_RECORD_MESSAGE((short) 7031, "Signals the message download is complete for a stream"),

    /**
     * Order entry request, and the negotiated large trade order entry, carried in the shared order entry structure
     */
    ORDER_ENTRY_REQUEST_MESSAGE_2000((short) 2000, "Order entry request, and the negotiated large trade order entry, carried in the shared order entry structure"),

    /**
     * Order entry request, and the negotiated large trade order entry, carried in the shared order entry structure
     */
    ORDER_ENTRY_REQUEST_MESSAGE_2082((short) 2082, "Order entry request, and the negotiated large trade order entry, carried in the shared order entry structure"),

    /**
     * Order modification request, and the negotiated large trade modification, carried in the shared order entry structure
     */
    ORDER_MODIFICATION_REQUEST_MESSAGE_2040((short) 2040, "Order modification request, and the negotiated large trade modification, carried in the shared order entry structure"),

    /**
     * Order modification request, and the negotiated large trade modification, carried in the shared order entry structure
     */
    ORDER_MODIFICATION_REQUEST_MESSAGE_2084((short) 2084, "Order modification request, and the negotiated large trade modification, carried in the shared order entry structure"),

    /**
     * Order cancellation request, and the negotiated large trade cancellation, carried in the shared order entry structure
     */
    ORDER_CANCELLATION_REQUEST_MESSAGE_2070((short) 2070, "Order cancellation request, and the negotiated large trade cancellation, carried in the shared order entry structure"),

    /**
     * Order cancellation request, and the negotiated large trade cancellation, carried in the shared order entry structure
     */
    ORDER_CANCELLATION_REQUEST_MESSAGE_2086((short) 2086, "Order cancellation request, and the negotiated large trade cancellation, carried in the shared order entry structure"),

    /**
     * Cancels all of a trader's orders, or with a Trader Id of zero all of the trading member's, carried in the shared order entry structure
     */
    KILL_SWITCH_REQUEST_MESSAGE((short) 2062, "Cancels all of a trader's orders, or with a Trader Id of zero all of the trading member's, carried in the shared order entry structure"),

    /**
     * Order entry confirmation, and the negotiated large trade confirmation, carried in the shared order entry structure
     */
    ORDER_CONFIRMATION_MESSAGE_2073((short) 2073, "Order entry confirmation, and the negotiated large trade confirmation, carried in the shared order entry structure"),

    /**
     * Order entry confirmation, and the negotiated large trade confirmation, carried in the shared order entry structure
     */
    ORDER_CONFIRMATION_MESSAGE_2083((short) 2083, "Order entry confirmation, and the negotiated large trade confirmation, carried in the shared order entry structure"),

    /**
     * Order modification confirmation, and the negotiated large trade modification confirmation, carried in the shared order entry structure
     */
    ORDER_MODIFICATION_CONFIRMATION_MESSAGE_2074((short) 2074, "Order modification confirmation, and the negotiated large trade modification confirmation, carried in the shared order entry structure"),

    /**
     * Order modification confirmation, and the negotiated large trade modification confirmation, carried in the shared order entry structure
     */
    ORDER_MODIFICATION_CONFIRMATION_MESSAGE_2085((short) 2085, "Order modification confirmation, and the negotiated large trade modification confirmation, carried in the shared order entry structure"),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2001((short) 2001, "Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response"),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2008((short) 2008, "Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response"),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2009((short) 2009, "Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response"),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2012((short) 2012, "Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response"),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2041((short) 2041, "Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response"),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2042((short) 2042, "Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response"),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2071((short) 2071, "Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response"),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2072((short) 2072, "Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response"),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2076((short) 2076, "Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response"),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2087((short) 2087, "Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response"),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2088((short) 2088, "Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response"),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2089((short) 2089, "Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response"),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2170((short) 2170, "Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response"),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2231((short) 2231, "Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response"),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_9002((short) 9002, "Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response"),

    /**
     * Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_27100((short) 27100, "Order requested, price confirmation, modification and cancellation responses and rejections, negotiated large trade cancellation confirmation and rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response"),

    /**
     * Confirms an order cancellation. Message Length selects the ordinary or the two and three leg layout
     */
    ORDER_CANCELLATION_CONFIRMATION_MESSAGE((short) 2075, "Confirms an order cancellation. Message Length selects the ordinary or the two and three leg layout"),

    /**
     * Modifies the price of a live regular lot order
     */
    PRICE_MODIFICATION_MESSAGE((short) 2013, "Modifies the price of a live regular lot order"),

    /**
     * Trade modification and cancellation requests, including the negotiated large trade forms, carried in the shared trade structure
     */
    TRADE_INQUIRY_MESSAGE_5440((short) 5440, "Trade modification and cancellation requests, including the negotiated large trade forms, carried in the shared trade structure"),

    /**
     * Trade modification and cancellation requests, including the negotiated large trade forms, carried in the shared trade structure
     */
    TRADE_INQUIRY_MESSAGE_5445((short) 5445, "Trade modification and cancellation requests, including the negotiated large trade forms, carried in the shared trade structure"),

    /**
     * Trade modification and cancellation requests, including the negotiated large trade forms, carried in the shared trade structure
     */
    TRADE_INQUIRY_MESSAGE_5448((short) 5448, "Trade modification and cancellation requests, including the negotiated large trade forms, carried in the shared trade structure"),

    /**
     * Trade modification and cancellation requests, including the negotiated large trade forms, carried in the shared trade structure
     */
    TRADE_INQUIRY_MESSAGE_5451((short) 5451, "Trade modification and cancellation requests, including the negotiated large trade forms, carried in the shared trade structure"),

    /**
     * Trade cancellation response, trade error, trade modification rejection and the negotiated large trade rejections and cancellation confirmation, carried in the shared trade structure. Transaction Code in the header names the response
     */
    TRADE_INQUIRY_RESPONSE_MESSAGE_2223((short) 2223, "Trade cancellation response, trade error, trade modification rejection and the negotiated large trade rejections and cancellation confirmation, carried in the shared trade structure. Transaction Code in the header names the response"),

    /**
     * Trade cancellation response, trade error, trade modification rejection and the negotiated large trade rejections and cancellation confirmation, carried in the shared trade structure. Transaction Code in the header names the response
     */
    TRADE_INQUIRY_RESPONSE_MESSAGE_2288((short) 2288, "Trade cancellation response, trade error, trade modification rejection and the negotiated large trade rejections and cancellation confirmation, carried in the shared trade structure. Transaction Code in the header names the response"),

    /**
     * Trade cancellation response, trade error, trade modification rejection and the negotiated large trade rejections and cancellation confirmation, carried in the shared trade structure. Transaction Code in the header names the response
     */
    TRADE_INQUIRY_RESPONSE_MESSAGE_5441((short) 5441, "Trade cancellation response, trade error, trade modification rejection and the negotiated large trade rejections and cancellation confirmation, carried in the shared trade structure. Transaction Code in the header names the response"),

    /**
     * Trade cancellation response, trade error, trade modification rejection and the negotiated large trade rejections and cancellation confirmation, carried in the shared trade structure. Transaction Code in the header names the response
     */
    TRADE_INQUIRY_RESPONSE_MESSAGE_5450((short) 5450, "Trade cancellation response, trade error, trade modification rejection and the negotiated large trade rejections and cancellation confirmation, carried in the shared trade structure. Transaction Code in the header names the response"),

    /**
     * Trade cancellation response, trade error, trade modification rejection and the negotiated large trade rejections and cancellation confirmation, carried in the shared trade structure. Transaction Code in the header names the response
     */
    TRADE_INQUIRY_RESPONSE_MESSAGE_5452((short) 5452, "Trade cancellation response, trade error, trade modification rejection and the negotiated large trade rejections and cancellation confirmation, carried in the shared trade structure. Transaction Code in the header names the response"),

    /**
     * Trade cancellation response, trade error, trade modification rejection and the negotiated large trade rejections and cancellation confirmation, carried in the shared trade structure. Transaction Code in the header names the response
     */
    TRADE_INQUIRY_RESPONSE_MESSAGE_5453((short) 5453, "Trade cancellation response, trade error, trade modification rejection and the negotiated large trade rejections and cancellation confirmation, carried in the shared trade structure. Transaction Code in the header names the response"),

    /**
     * Trade confirmation, stop loss trigger notification, trade cancellation confirmation and rejection, and trade modification confirmations, including the negotiated large trade forms. Transaction Code in the header names the operation
     */
    TRADE_CONFIRMATION_MESSAGE_2090((short) 2090, "Trade confirmation, stop loss trigger notification, trade cancellation confirmation and rejection, and trade modification confirmations, including the negotiated large trade forms. Transaction Code in the header names the operation"),

    /**
     * Trade confirmation, stop loss trigger notification, trade cancellation confirmation and rejection, and trade modification confirmations, including the negotiated large trade forms. Transaction Code in the header names the operation
     */
    TRADE_CONFIRMATION_MESSAGE_2212((short) 2212, "Trade confirmation, stop loss trigger notification, trade cancellation confirmation and rejection, and trade modification confirmations, including the negotiated large trade forms. Transaction Code in the header names the operation"),

    /**
     * Trade confirmation, stop loss trigger notification, trade cancellation confirmation and rejection, and trade modification confirmations, including the negotiated large trade forms. Transaction Code in the header names the operation
     */
    TRADE_CONFIRMATION_MESSAGE_2222((short) 2222, "Trade confirmation, stop loss trigger notification, trade cancellation confirmation and rejection, and trade modification confirmations, including the negotiated large trade forms. Transaction Code in the header names the operation"),

    /**
     * Trade confirmation, stop loss trigger notification, trade cancellation confirmation and rejection, and trade modification confirmations, including the negotiated large trade forms. Transaction Code in the header names the operation
     */
    TRADE_CONFIRMATION_MESSAGE_2282((short) 2282, "Trade confirmation, stop loss trigger notification, trade cancellation confirmation and rejection, and trade modification confirmations, including the negotiated large trade forms. Transaction Code in the header names the operation"),

    /**
     * Trade confirmation, stop loss trigger notification, trade cancellation confirmation and rejection, and trade modification confirmations, including the negotiated large trade forms. Transaction Code in the header names the operation
     */
    TRADE_CONFIRMATION_MESSAGE_2286((short) 2286, "Trade confirmation, stop loss trigger notification, trade cancellation confirmation and rejection, and trade modification confirmations, including the negotiated large trade forms. Transaction Code in the header names the operation"),

    /**
     * Trade confirmation, stop loss trigger notification, trade cancellation confirmation and rejection, and trade modification confirmations, including the negotiated large trade forms. Transaction Code in the header names the operation
     */
    TRADE_CONFIRMATION_MESSAGE_2287((short) 2287, "Trade confirmation, stop loss trigger notification, trade cancellation confirmation and rejection, and trade modification confirmations, including the negotiated large trade forms. Transaction Code in the header names the operation"),

    /**
     * Trade confirmation, stop loss trigger notification, trade cancellation confirmation and rejection, and trade modification confirmations, including the negotiated large trade forms. Transaction Code in the header names the operation
     */
    TRADE_CONFIRMATION_MESSAGE_5449((short) 5449, "Trade confirmation, stop loss trigger notification, trade cancellation confirmation and rejection, and trade modification confirmations, including the negotiated large trade forms. Transaction Code in the header names the operation"),

    /**
     * Spread, two leg and three leg order entry, and spread modification and cancellation, carried in the shared spread structure. Transaction Code in the header names the request
     */
    SPREAD_ORDER_ENTRY_REQUEST_MESSAGE_2100((short) 2100, "Spread, two leg and three leg order entry, and spread modification and cancellation, carried in the shared spread structure. Transaction Code in the header names the request"),

    /**
     * Spread, two leg and three leg order entry, and spread modification and cancellation, carried in the shared spread structure. Transaction Code in the header names the request
     */
    SPREAD_ORDER_ENTRY_REQUEST_MESSAGE_2102((short) 2102, "Spread, two leg and three leg order entry, and spread modification and cancellation, carried in the shared spread structure. Transaction Code in the header names the request"),

    /**
     * Spread, two leg and three leg order entry, and spread modification and cancellation, carried in the shared spread structure. Transaction Code in the header names the request
     */
    SPREAD_ORDER_ENTRY_REQUEST_MESSAGE_2104((short) 2104, "Spread, two leg and three leg order entry, and spread modification and cancellation, carried in the shared spread structure. Transaction Code in the header names the request"),

    /**
     * Spread, two leg and three leg order entry, and spread modification and cancellation, carried in the shared spread structure. Transaction Code in the header names the request
     */
    SPREAD_ORDER_ENTRY_REQUEST_MESSAGE_2106((short) 2106, "Spread, two leg and three leg order entry, and spread modification and cancellation, carried in the shared spread structure. Transaction Code in the header names the request"),

    /**
     * Spread, two leg and three leg order entry, and spread modification and cancellation, carried in the shared spread structure. Transaction Code in the header names the request
     */
    SPREAD_ORDER_ENTRY_REQUEST_MESSAGE_2118((short) 2118, "Spread, two leg and three leg order entry, and spread modification and cancellation, carried in the shared spread structure. Transaction Code in the header names the request"),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2101((short) 2101, "Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2103((short) 2103, "Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2105((short) 2105, "Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2107((short) 2107, "Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2119((short) 2119, "Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2124((short) 2124, "Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2125((short) 2125, "Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2126((short) 2126, "Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2127((short) 2127, "Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2130((short) 2130, "Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2131((short) 2131, "Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2132((short) 2132, "Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2133((short) 2133, "Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2136((short) 2136, "Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2154((short) 2154, "Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2155((short) 2155, "Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2156((short) 2156, "Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_9004((short) 9004, "Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_27102((short) 27102, "Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_27103((short) 27103, "Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_27104((short) 27104, "Spread, two leg and three leg order responses, confirmations, rejections, errors and batch cancellation, carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Carries the branch and user order value limits
     */
    USER_ORDER_LIMIT_UPDATE_MESSAGE((short) 5731, "Carries the branch and user order value limits"),

    /**
     * Carries the dealer order quantity and value limits
     */
    DEALER_LIMIT_UPDATE_MESSAGE((short) 5733, "Carries the dealer order quantity and value limits"),

    /**
     * Carries the spread order quantity and value limits
     */
    SPREAD_ORDER_LIMIT_UPDATE_MESSAGE((short) 5772, "Carries the spread order quantity and value limits"),

    /**
     * Interactive message sent to the trader from Nse Ix Control
     */
    CONTROL_MESSAGE_TO_TRADER_MESSAGE((short) 5295, "Interactive message sent to the trader from Nse Ix Control"),

    /**
     * Requests the market by aggregate details for a user defined quantity, total value or weighted average price
     */
    MBA_INQUIRY_REQUEST_MESSAGE_1684((short) 1684, "Requests the market by aggregate details for a user defined quantity, total value or weighted average price"),

    /**
     * Requests the market by aggregate details for a user defined quantity, total value or weighted average price
     */
    MBA_INQUIRY_REQUEST_MESSAGE_1686((short) 1686, "Requests the market by aggregate details for a user defined quantity, total value or weighted average price"),

    /**
     * Requests the market by aggregate details for a user defined quantity, total value or weighted average price
     */
    MBA_INQUIRY_REQUEST_MESSAGE_1688((short) 1688, "Requests the market by aggregate details for a user defined quantity, total value or weighted average price"),

    /**
     * Market by aggregate details for a user defined quantity, total value or weighted average price
     */
    MBA_INQUIRY_RESPONSE_MESSAGE_1685((short) 1685, "Market by aggregate details for a user defined quantity, total value or weighted average price"),

    /**
     * Market by aggregate details for a user defined quantity, total value or weighted average price
     */
    MBA_INQUIRY_RESPONSE_MESSAGE_1687((short) 1687, "Market by aggregate details for a user defined quantity, total value or weighted average price"),

    /**
     * Market by aggregate details for a user defined quantity, total value or weighted average price
     */
    MBA_INQUIRY_RESPONSE_MESSAGE_1689((short) 1689, "Market by aggregate details for a user defined quantity, total value or weighted average price"),

    /**
     * Bhavcopy header, market statistics records or trailer. Message Type selects which
     */
    MARKET_STATISTICS_REPORT_MESSAGE((short) 1833, "Bhavcopy header, market statistics records or trailer. Message Type selects which"),

    /**
     * Spread bhavcopy header, spread statistics records or trailer. Message Type selects which
     */
    SPREAD_BHAVCOPY_MESSAGE((short) 6502, "Spread bhavcopy header, spread statistics records or trailer. Message Type selects which"),

    /**
     * Confirms the approval or rejection of a give up to the trading member who placed the participant order. Transaction Code in the header names which
     */
    GIVEUP_CONFIRMATION_MESSAGE_4506((short) 4506, "Confirms the approval or rejection of a give up to the trading member who placed the participant order. Transaction Code in the header names which"),

    /**
     * Confirms the approval or rejection of a give up to the trading member who placed the participant order. Transaction Code in the header names which
     */
    GIVEUP_CONFIRMATION_MESSAGE_4507((short) 4507, "Confirms the approval or rejection of a give up to the trading member who placed the participant order. Transaction Code in the header names which"),

    /**
     * Asks the gateway router which gateway server to connect to
     */
    GATEWAY_ROUTER_REQUEST_MESSAGE((short) 2400, "Asks the gateway router which gateway server to connect to"),

    /**
     * Returns the allocated gateway server and the keys used to encrypt the session
     */
    GATEWAY_ROUTER_RESPONSE_MESSAGE((short) 2401, "Returns the allocated gateway server and the keys used to encrypt the session"),

    /**
     * Registers the box with the allocated gateway server
     */
    SECURE_BOX_REGISTRATION_REQUEST_IN_MESSAGE((short) 23008, "Registers the box with the allocated gateway server"),

    /**
     * Confirms the box registration, carrying only the message header
     */
    SECURE_BOX_REGISTRATION_RESPONSE_OUT_MESSAGE((short) 23009, "Confirms the box registration, carrying only the message header"),

    /**
     * Signs the box on to the allocated gateway server
     */
    BOX_SIGN_ON_REQUEST_IN_MESSAGE((short) 23000, "Signs the box on to the allocated gateway server"),

    /**
     * Confirms the box sign on
     */
    BOX_SIGN_ON_REQUEST_OUT_MESSAGE((short) 23001, "Confirms the box sign on"),

    /**
     * Keeps the interactive connection alive, carrying only the message header
     */
    HEARTBEAT_MESSAGE((short) 23506, "Keeps the interactive connection alive, carrying only the message header"),

    /**
     * Signs the box off the gateway server when the exchange terminates the connection
     */
    BOX_SIGN_OFF_MESSAGE((short) 20322, "Signs the box off the gateway server when the exchange terminates the connection"),

    /**
     * Signals the start or end of an outage on one or all matching engine streams
     */
    CONTINGENCY_BROADCAST_MESSAGE((short) 5294, "Signals the start or end of an outage on one or all matching engine streams"),

    /**
     * Sets the buy and sell value limits for a branch
     */
    BRANCH_ORDER_VALUE_LIMIT_UPDATE_REQUEST_MESSAGE((short) 5716, "Sets the buy and sell value limits for a branch"),

    /**
     * Confirms the branch order value limit update
     */
    BRANCH_ORDER_VALUE_LIMIT_UPDATE_RESPONSE_MESSAGE((short) 5717, "Confirms the branch order value limit update"),

    /**
     * Sets the buy and sell order value limits for a user
     */
    USER_ORDER_VALUE_LIMIT_UPDATE_MESSAGE((short) 5730, "Sets the buy and sell order value limits for a user"),

    /**
     * Sets the order quantity and value limits for a user, or with 5771 the spread order limits
     */
    NORMAL_ORDER_LIMIT_UPDATE_MESSAGE_5732((short) 5732, "Sets the order quantity and value limits for a user, or with 5771 the spread order limits"),

    /**
     * Sets the order quantity and value limits for a user, or with 5771 the spread order limits
     */
    NORMAL_ORDER_LIMIT_UPDATE_MESSAGE_5771((short) 5771, "Sets the order quantity and value limits for a user, or with 5771 the spread order limits"),

    /**
     * Requests a reset of a user's password to the default
     */
    RESET_USER_PASSWORD_MESSAGE((short) 5740, "Requests a reset of a user's password to the default"),

    /**
     * Answers the password reset request, Error Code in the header saying whether it succeeded
     */
    RESET_USER_PASSWORD_RESPONSE_MESSAGE((short) 5741, "Answers the password reset request, Error Code in the header saying whether it succeeded"),

    /**
     * Enables or disables cancel on logout for a user
     */
    COLLATERAL_USER_STATUS_CHANGE_REQUEST_MESSAGE((short) 5744, "Enables or disables cancel on logout for a user"),

    /**
     * Answers the cancel on logout status change
     */
    COLLATERAL_USER_STATUS_CHANGE_RESPONSE_MESSAGE((short) 5745, "Answers the cancel on logout status change"),

    /**
     * Enables or disables trade modification or, with Alpha Char TX, trade cancellation for a user
     */
    USER_TRADE_MODIFY_CANCEL_STATUS_CHANGE_REQUEST_MESSAGE((short) 5738, "Enables or disables trade modification or, with Alpha Char TX, trade cancellation for a user"),

    /**
     * Answers the trade modification or cancellation status change
     */
    USER_TRADE_MODIFY_CANCEL_STATUS_CHANGE_RESPONSE_MESSAGE((short) 5739, "Answers the trade modification or cancellation status change"),

    /**
     * Requests that a locked user be unlocked
     */
    USER_ADDRESS_UNLOCK_REQUEST_MESSAGE((short) 5427, "Requests that a locked user be unlocked"),

    /**
     * Acknowledges that the unlock request reached the trading system
     */
    USER_ADDRESS_UNLOCK_CONFIRM_MESSAGE((short) 5428, "Acknowledges that the unlock request reached the trading system"),

    /**
     * Approves or rejects the unlock of a user. Transaction Code in the header names which
     */
    USER_ADDRESS_UNLOCK_APPROVE_MESSAGE_5483((short) 5483, "Approves or rejects the unlock of a user. Transaction Code in the header names which"),

    /**
     * Approves or rejects the unlock of a user. Transaction Code in the header names which
     */
    USER_ADDRESS_UNLOCK_APPROVE_MESSAGE_5484((short) 5484, "Approves or rejects the unlock of a user. Transaction Code in the header names which"),

    /**
     * Tells the counter member's corporate manager of a negotiated large trade order placed against it
     */
    NLT_ORDER_MESSAGE_TO_TRADER_MESSAGE((short) 2093, "Tells the counter member's corporate manager of a negotiated large trade order placed against it"),

    /**
     * One time inquiry by a corporate manager for the negotiated large trade counter orders placed against the member
     */
    NLT_ORDER_INQUIRY_REQUEST_MESSAGE((short) 1242, "One time inquiry by a corporate manager for the negotiated large trade counter orders placed against the member"),

    /**
     * One negotiated large trade counter order, in answer to the inquiry
     */
    NLT_ORDER_INQUIRY_RESPONSE_MESSAGE((short) 1243, "One negotiated large trade counter order, in answer to the inquiry"),

    /**
     * Ends the negotiated large trade inquiry responses, carrying only the message header
     */
    NLT_TRAILER_RECORD_MESSAGE((short) 7032, "Ends the negotiated large trade inquiry responses, carrying only the message header");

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
            case 2300 -> Optional.of(SIGN_ON_REQUEST_IN_MESSAGE_2300);
            case 5584 -> Optional.of(SIGN_ON_REQUEST_IN_MESSAGE_5584);
            case 2301 -> Optional.of(SIGN_ON_REQUEST_OUT_MESSAGE_2301);
            case 5585 -> Optional.of(SIGN_ON_REQUEST_OUT_MESSAGE_5585);
            case 2321 -> Optional.of(SIGN_OFF_REQUEST_OUT_MESSAGE);
            case 2320 -> Optional.of(SIGN_OFF_REQUEST_IN_MESSAGE);
            case 1600 -> Optional.of(SYSTEM_INFORMATION_IN_MESSAGE);
            case 1601 -> Optional.of(SYSTEM_INFORMATION_OUT_MESSAGE_1601);
            case 7321 -> Optional.of(SYSTEM_INFORMATION_OUT_MESSAGE_7321);
            case 7300 -> Optional.of(UPDATE_LOCAL_DATABASE_IN_MESSAGE);
            case 7307 -> Optional.of(UPDATE_LOCAL_DATABASE_HEADER_MESSAGE);
            case 7308 -> Optional.of(UPDATE_LOCAL_DATABASE_TRAILER_MESSAGE);
            case 7304 -> Optional.of(UPDATE_LOCAL_DATABASE_DATA_MESSAGE);
            case 7000 -> Optional.of(DOWNLOAD_REQUEST_MESSAGE);
            case 7011 -> Optional.of(HEADER_RECORD_MESSAGE);
            case 7021 -> Optional.of(MESSAGE_RECORD_MESSAGE);
            case 7031 -> Optional.of(TRAILER_RECORD_MESSAGE);
            case 2000 -> Optional.of(ORDER_ENTRY_REQUEST_MESSAGE_2000);
            case 2082 -> Optional.of(ORDER_ENTRY_REQUEST_MESSAGE_2082);
            case 2040 -> Optional.of(ORDER_MODIFICATION_REQUEST_MESSAGE_2040);
            case 2084 -> Optional.of(ORDER_MODIFICATION_REQUEST_MESSAGE_2084);
            case 2070 -> Optional.of(ORDER_CANCELLATION_REQUEST_MESSAGE_2070);
            case 2086 -> Optional.of(ORDER_CANCELLATION_REQUEST_MESSAGE_2086);
            case 2062 -> Optional.of(KILL_SWITCH_REQUEST_MESSAGE);
            case 2073 -> Optional.of(ORDER_CONFIRMATION_MESSAGE_2073);
            case 2083 -> Optional.of(ORDER_CONFIRMATION_MESSAGE_2083);
            case 2074 -> Optional.of(ORDER_MODIFICATION_CONFIRMATION_MESSAGE_2074);
            case 2085 -> Optional.of(ORDER_MODIFICATION_CONFIRMATION_MESSAGE_2085);
            case 2001 -> Optional.of(ORDER_RESPONSE_MESSAGE_2001);
            case 2008 -> Optional.of(ORDER_RESPONSE_MESSAGE_2008);
            case 2009 -> Optional.of(ORDER_RESPONSE_MESSAGE_2009);
            case 2012 -> Optional.of(ORDER_RESPONSE_MESSAGE_2012);
            case 2041 -> Optional.of(ORDER_RESPONSE_MESSAGE_2041);
            case 2042 -> Optional.of(ORDER_RESPONSE_MESSAGE_2042);
            case 2071 -> Optional.of(ORDER_RESPONSE_MESSAGE_2071);
            case 2072 -> Optional.of(ORDER_RESPONSE_MESSAGE_2072);
            case 2076 -> Optional.of(ORDER_RESPONSE_MESSAGE_2076);
            case 2087 -> Optional.of(ORDER_RESPONSE_MESSAGE_2087);
            case 2088 -> Optional.of(ORDER_RESPONSE_MESSAGE_2088);
            case 2089 -> Optional.of(ORDER_RESPONSE_MESSAGE_2089);
            case 2170 -> Optional.of(ORDER_RESPONSE_MESSAGE_2170);
            case 2231 -> Optional.of(ORDER_RESPONSE_MESSAGE_2231);
            case 9002 -> Optional.of(ORDER_RESPONSE_MESSAGE_9002);
            case 27100 -> Optional.of(ORDER_RESPONSE_MESSAGE_27100);
            case 2075 -> Optional.of(ORDER_CANCELLATION_CONFIRMATION_MESSAGE);
            case 2013 -> Optional.of(PRICE_MODIFICATION_MESSAGE);
            case 5440 -> Optional.of(TRADE_INQUIRY_MESSAGE_5440);
            case 5445 -> Optional.of(TRADE_INQUIRY_MESSAGE_5445);
            case 5448 -> Optional.of(TRADE_INQUIRY_MESSAGE_5448);
            case 5451 -> Optional.of(TRADE_INQUIRY_MESSAGE_5451);
            case 2223 -> Optional.of(TRADE_INQUIRY_RESPONSE_MESSAGE_2223);
            case 2288 -> Optional.of(TRADE_INQUIRY_RESPONSE_MESSAGE_2288);
            case 5441 -> Optional.of(TRADE_INQUIRY_RESPONSE_MESSAGE_5441);
            case 5450 -> Optional.of(TRADE_INQUIRY_RESPONSE_MESSAGE_5450);
            case 5452 -> Optional.of(TRADE_INQUIRY_RESPONSE_MESSAGE_5452);
            case 5453 -> Optional.of(TRADE_INQUIRY_RESPONSE_MESSAGE_5453);
            case 2090 -> Optional.of(TRADE_CONFIRMATION_MESSAGE_2090);
            case 2212 -> Optional.of(TRADE_CONFIRMATION_MESSAGE_2212);
            case 2222 -> Optional.of(TRADE_CONFIRMATION_MESSAGE_2222);
            case 2282 -> Optional.of(TRADE_CONFIRMATION_MESSAGE_2282);
            case 2286 -> Optional.of(TRADE_CONFIRMATION_MESSAGE_2286);
            case 2287 -> Optional.of(TRADE_CONFIRMATION_MESSAGE_2287);
            case 5449 -> Optional.of(TRADE_CONFIRMATION_MESSAGE_5449);
            case 2100 -> Optional.of(SPREAD_ORDER_ENTRY_REQUEST_MESSAGE_2100);
            case 2102 -> Optional.of(SPREAD_ORDER_ENTRY_REQUEST_MESSAGE_2102);
            case 2104 -> Optional.of(SPREAD_ORDER_ENTRY_REQUEST_MESSAGE_2104);
            case 2106 -> Optional.of(SPREAD_ORDER_ENTRY_REQUEST_MESSAGE_2106);
            case 2118 -> Optional.of(SPREAD_ORDER_ENTRY_REQUEST_MESSAGE_2118);
            case 2101 -> Optional.of(SPREAD_ORDER_RESPONSE_MESSAGE_2101);
            case 2103 -> Optional.of(SPREAD_ORDER_RESPONSE_MESSAGE_2103);
            case 2105 -> Optional.of(SPREAD_ORDER_RESPONSE_MESSAGE_2105);
            case 2107 -> Optional.of(SPREAD_ORDER_RESPONSE_MESSAGE_2107);
            case 2119 -> Optional.of(SPREAD_ORDER_RESPONSE_MESSAGE_2119);
            case 2124 -> Optional.of(SPREAD_ORDER_RESPONSE_MESSAGE_2124);
            case 2125 -> Optional.of(SPREAD_ORDER_RESPONSE_MESSAGE_2125);
            case 2126 -> Optional.of(SPREAD_ORDER_RESPONSE_MESSAGE_2126);
            case 2127 -> Optional.of(SPREAD_ORDER_RESPONSE_MESSAGE_2127);
            case 2130 -> Optional.of(SPREAD_ORDER_RESPONSE_MESSAGE_2130);
            case 2131 -> Optional.of(SPREAD_ORDER_RESPONSE_MESSAGE_2131);
            case 2132 -> Optional.of(SPREAD_ORDER_RESPONSE_MESSAGE_2132);
            case 2133 -> Optional.of(SPREAD_ORDER_RESPONSE_MESSAGE_2133);
            case 2136 -> Optional.of(SPREAD_ORDER_RESPONSE_MESSAGE_2136);
            case 2154 -> Optional.of(SPREAD_ORDER_RESPONSE_MESSAGE_2154);
            case 2155 -> Optional.of(SPREAD_ORDER_RESPONSE_MESSAGE_2155);
            case 2156 -> Optional.of(SPREAD_ORDER_RESPONSE_MESSAGE_2156);
            case 9004 -> Optional.of(SPREAD_ORDER_RESPONSE_MESSAGE_9004);
            case 27102 -> Optional.of(SPREAD_ORDER_RESPONSE_MESSAGE_27102);
            case 27103 -> Optional.of(SPREAD_ORDER_RESPONSE_MESSAGE_27103);
            case 27104 -> Optional.of(SPREAD_ORDER_RESPONSE_MESSAGE_27104);
            case 5731 -> Optional.of(USER_ORDER_LIMIT_UPDATE_MESSAGE);
            case 5733 -> Optional.of(DEALER_LIMIT_UPDATE_MESSAGE);
            case 5772 -> Optional.of(SPREAD_ORDER_LIMIT_UPDATE_MESSAGE);
            case 5295 -> Optional.of(CONTROL_MESSAGE_TO_TRADER_MESSAGE);
            case 1684 -> Optional.of(MBA_INQUIRY_REQUEST_MESSAGE_1684);
            case 1686 -> Optional.of(MBA_INQUIRY_REQUEST_MESSAGE_1686);
            case 1688 -> Optional.of(MBA_INQUIRY_REQUEST_MESSAGE_1688);
            case 1685 -> Optional.of(MBA_INQUIRY_RESPONSE_MESSAGE_1685);
            case 1687 -> Optional.of(MBA_INQUIRY_RESPONSE_MESSAGE_1687);
            case 1689 -> Optional.of(MBA_INQUIRY_RESPONSE_MESSAGE_1689);
            case 1833 -> Optional.of(MARKET_STATISTICS_REPORT_MESSAGE);
            case 6502 -> Optional.of(SPREAD_BHAVCOPY_MESSAGE);
            case 4506 -> Optional.of(GIVEUP_CONFIRMATION_MESSAGE_4506);
            case 4507 -> Optional.of(GIVEUP_CONFIRMATION_MESSAGE_4507);
            case 2400 -> Optional.of(GATEWAY_ROUTER_REQUEST_MESSAGE);
            case 2401 -> Optional.of(GATEWAY_ROUTER_RESPONSE_MESSAGE);
            case 23008 -> Optional.of(SECURE_BOX_REGISTRATION_REQUEST_IN_MESSAGE);
            case 23009 -> Optional.of(SECURE_BOX_REGISTRATION_RESPONSE_OUT_MESSAGE);
            case 23000 -> Optional.of(BOX_SIGN_ON_REQUEST_IN_MESSAGE);
            case 23001 -> Optional.of(BOX_SIGN_ON_REQUEST_OUT_MESSAGE);
            case 23506 -> Optional.of(HEARTBEAT_MESSAGE);
            case 20322 -> Optional.of(BOX_SIGN_OFF_MESSAGE);
            case 5294 -> Optional.of(CONTINGENCY_BROADCAST_MESSAGE);
            case 5716 -> Optional.of(BRANCH_ORDER_VALUE_LIMIT_UPDATE_REQUEST_MESSAGE);
            case 5717 -> Optional.of(BRANCH_ORDER_VALUE_LIMIT_UPDATE_RESPONSE_MESSAGE);
            case 5730 -> Optional.of(USER_ORDER_VALUE_LIMIT_UPDATE_MESSAGE);
            case 5732 -> Optional.of(NORMAL_ORDER_LIMIT_UPDATE_MESSAGE_5732);
            case 5771 -> Optional.of(NORMAL_ORDER_LIMIT_UPDATE_MESSAGE_5771);
            case 5740 -> Optional.of(RESET_USER_PASSWORD_MESSAGE);
            case 5741 -> Optional.of(RESET_USER_PASSWORD_RESPONSE_MESSAGE);
            case 5744 -> Optional.of(COLLATERAL_USER_STATUS_CHANGE_REQUEST_MESSAGE);
            case 5745 -> Optional.of(COLLATERAL_USER_STATUS_CHANGE_RESPONSE_MESSAGE);
            case 5738 -> Optional.of(USER_TRADE_MODIFY_CANCEL_STATUS_CHANGE_REQUEST_MESSAGE);
            case 5739 -> Optional.of(USER_TRADE_MODIFY_CANCEL_STATUS_CHANGE_RESPONSE_MESSAGE);
            case 5427 -> Optional.of(USER_ADDRESS_UNLOCK_REQUEST_MESSAGE);
            case 5428 -> Optional.of(USER_ADDRESS_UNLOCK_CONFIRM_MESSAGE);
            case 5483 -> Optional.of(USER_ADDRESS_UNLOCK_APPROVE_MESSAGE_5483);
            case 5484 -> Optional.of(USER_ADDRESS_UNLOCK_APPROVE_MESSAGE_5484);
            case 2093 -> Optional.of(NLT_ORDER_MESSAGE_TO_TRADER_MESSAGE);
            case 1242 -> Optional.of(NLT_ORDER_INQUIRY_REQUEST_MESSAGE);
            case 1243 -> Optional.of(NLT_ORDER_INQUIRY_RESPONSE_MESSAGE);
            case 7032 -> Optional.of(NLT_TRAILER_RECORD_MESSAGE);
            default -> Optional.empty();
        };
    }
}
