package omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.enums;

import java.util.Optional;

/**
 * Transaction code of the record carried
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionCode {

    /**
     * Trimmed order entry request, and the same structure sent as an immediate acknowledgement request
     */
    BOARD_LOT_IN_TRIMMED_MESSAGE_20000((short) 20000, "Trimmed order entry request, and the same structure sent as an immediate acknowledgement request"),

    /**
     * Trimmed order entry request, and the same structure sent as an immediate acknowledgement request
     */
    BOARD_LOT_IN_TRIMMED_MESSAGE_20400((short) 20400, "Trimmed order entry request, and the same structure sent as an immediate acknowledgement request"),

    /**
     * Trimmed order modification and cancellation requests and their immediate acknowledgement requests
     */
    ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20040((short) 20040, "Trimmed order modification and cancellation requests and their immediate acknowledgement requests"),

    /**
     * Trimmed order modification and cancellation requests and their immediate acknowledgement requests
     */
    ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20060((short) 20060, "Trimmed order modification and cancellation requests and their immediate acknowledgement requests"),

    /**
     * Trimmed order modification and cancellation requests and their immediate acknowledgement requests
     */
    ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20070((short) 20070, "Trimmed order modification and cancellation requests and their immediate acknowledgement requests"),

    /**
     * Trimmed order modification and cancellation requests and their immediate acknowledgement requests
     */
    ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20402((short) 20402, "Trimmed order modification and cancellation requests and their immediate acknowledgement requests"),

    /**
     * Trimmed order modification and cancellation requests and their immediate acknowledgement requests
     */
    ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20404((short) 20404, "Trimmed order modification and cancellation requests and their immediate acknowledgement requests"),

    /**
     * Trimmed order, modification and cancellation confirmations
     */
    ORDER_CONFIRMATION_TRIMMED_MESSAGE_20073((short) 20073, "Trimmed order, modification and cancellation confirmations"),

    /**
     * Trimmed order, modification and cancellation confirmations
     */
    ORDER_CONFIRMATION_TRIMMED_MESSAGE_20074((short) 20074, "Trimmed order, modification and cancellation confirmations"),

    /**
     * Trimmed order, modification and cancellation confirmations
     */
    ORDER_CONFIRMATION_TRIMMED_MESSAGE_20075((short) 20075, "Trimmed order, modification and cancellation confirmations"),

    /**
     * Trimmed trade confirmation
     */
    TRADE_CONFIRMATION_TRIMMED_MESSAGE((short) 20222, "Trimmed trade confirmation"),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20401((short) 20401, "Immediate acknowledgement that an order related request reached the exchange"),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20403((short) 20403, "Immediate acknowledgement that an order related request reached the exchange"),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20405((short) 20405, "Immediate acknowledgement that an order related request reached the exchange"),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20407((short) 20407, "Immediate acknowledgement that an order related request reached the exchange"),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20409((short) 20409, "Immediate acknowledgement that an order related request reached the exchange"),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20411((short) 20411, "Immediate acknowledgement that an order related request reached the exchange"),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20413((short) 20413, "Immediate acknowledgement that an order related request reached the exchange"),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20415((short) 20415, "Immediate acknowledgement that an order related request reached the exchange"),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20417((short) 20417, "Immediate acknowledgement that an order related request reached the exchange"),

    /**
     * Carries a general message broadcast to the trading terminals; BCAST_MKT_ORD_RSTRCTN_MSG (6532) is sent in this structure when the preopen market order entry restriction period begins
     */
    BROADCAST_JOURNAL_VCT_MESSAGE_6501((short) 6501, "Carries a general message broadcast to the trading terminals; BCAST_MKT_ORD_RSTRCTN_MSG (6532) is sent in this structure when the preopen market order entry restriction period begins"),

    /**
     * Carries a general message broadcast to the trading terminals; BCAST_MKT_ORD_RSTRCTN_MSG (6532) is sent in this structure when the preopen market order entry restriction period begins
     */
    BROADCAST_JOURNAL_VCT_MESSAGE_6532((short) 6532, "Carries a general message broadcast to the trading terminals; BCAST_MKT_ORD_RSTRCTN_MSG (6532) is sent in this structure when the preopen market order entry restriction period begins"),

    /**
     * Carries the open price of a security once it opens
     */
    SECURITY_OPEN_PRICE_MESSAGE((short) 6013, "Carries the open price of a security once it opens"),

    /**
     * Broadcasts a change to the security master, and periodically the securities changed during the day
     */
    SECURITY_MASTER_CHANGE_MESSAGE_7305((short) 7305, "Broadcasts a change to the security master, and periodically the securities changed during the day"),

    /**
     * Broadcasts a change to the security master, and periodically the securities changed during the day
     */
    SECURITY_MASTER_CHANGE_MESSAGE_7340((short) 7340, "Broadcasts a change to the security master, and periodically the securities changed during the day"),

    /**
     * Broadcasts a change to the instrument master
     */
    INSTRUMENT_MASTER_CHANGE_MESSAGE((short) 7324, "Broadcasts a change to the instrument master"),

    /**
     * Broadcasts a change to the participant master
     */
    PARTICIPANT_MASTER_CHANGE_MESSAGE((short) 7306, "Broadcasts a change to the participant master"),

    /**
     * Broadcasts the status of securities across markets, and in pre open
     */
    SECURITY_STATUS_CHANGE_MESSAGE_7320((short) 7320, "Broadcasts the status of securities across markets, and in pre open"),

    /**
     * Broadcasts the status of securities across markets, and in pre open
     */
    SECURITY_STATUS_CHANGE_MESSAGE_7210((short) 7210, "Broadcasts the status of securities across markets, and in pre open"),

    /**
     * Broadcasts the order book of a contract, order by order and aggregated by price
     */
    MARKET_BY_ORDER_AND_MARKET_BY_PRICE_MESSAGE((short) 7200, "Broadcasts the order book of a contract, order by order and aggregated by price"),

    /**
     * Broadcasts the price aggregated order book for two contracts
     */
    ONLY_MARKET_BY_PRICE_MESSAGE((short) 7208, "Broadcasts the price aggregated order book for two contracts"),

    /**
     * Broadcasts the price aggregated order book for two contracts with wider quantity fields
     */
    ENHANCED_ONLY_MARKET_BY_PRICE_MESSAGE((short) 17208, "Broadcasts the price aggregated order book for two contracts with wider quantity fields"),

    /**
     * Broadcasts the last trade of each contract as a ticker
     */
    TICKER_AND_MARKET_INDEX_MESSAGE((short) 7202, "Broadcasts the last trade of each contract as a ticker"),

    /**
     * Broadcasts the ticker with wider open interest fields
     */
    ENHANCED_TICKER_AND_MARKET_INDEX_MESSAGE((short) 17202, "Broadcasts the ticker with wider open interest fields"),

    /**
     * Broadcasts the market watch for four contracts in rotation
     */
    MARKET_WATCH_ROUND_ROBIN_MESSAGE((short) 7201, "Broadcasts the market watch for four contracts in rotation"),

    /**
     * Broadcasts the market watch for five contracts in rotation
     */
    ENHANCED_MARKET_WATCH_ROUND_ROBIN_MESSAGE((short) 17201, "Broadcasts the market watch for five contracts in rotation"),

    /**
     * Broadcasts the value of each market index
     */
    INDICES_MESSAGE((short) 7207, "Broadcasts the value of each market index"),

    /**
     * Broadcasts the value of each industry index
     */
    INDUSTRY_INDEX_UPDATE_MESSAGE((short) 7203, "Broadcasts the value of each industry index"),

    /**
     * Broadcasts the price aggregated book of a spread combination
     */
    SPREAD_MARKET_BY_PRICE_DELTA_MESSAGE((short) 7211, "Broadcasts the price aggregated book of a spread combination"),

    /**
     * Broadcasts the spread book with wider volume fields
     */
    ENHANCED_SPREAD_MARKET_BY_PRICE_DELTA_MESSAGE((short) 17211, "Broadcasts the spread book with wider volume fields"),

    /**
     * Broadcasts the open interest of each asset
     */
    ASSET_OPEN_INTEREST_MESSAGE((short) 7130, "Broadcasts the open interest of each asset"),

    /**
     * Broadcasts the open interest of each asset with a wider field
     */
    ENHANCED_ASSET_OPEN_INTEREST_MESSAGE((short) 17130, "Broadcasts the open interest of each asset with a wider field"),

    /**
     * Broadcasts the execution price bands for a set of contracts
     */
    LIMIT_PRICE_PROTECTION_RANGE_MESSAGE((short) 7220, "Broadcasts the execution price bands for a set of contracts"),

    /**
     * Broadcasts the call auction reference price for a set of contracts
     */
    CAS_REFERENCE_PRICE_MESSAGE((short) 7338, "Broadcasts the call auction reference price for a set of contracts"),

    /**
     * Broadcast when a broker's turnover limit is exceeded or the broker is reactivated
     */
    TURNOVER_EXCEEDED_MESSAGE_9010((short) 9010, "Broadcast when a broker's turnover limit is exceeded or the broker is reactivated"),

    /**
     * Broadcast when a broker's turnover limit is exceeded or the broker is reactivated
     */
    TURNOVER_EXCEEDED_MESSAGE_9011((short) 9011, "Broadcast when a broker's turnover limit is exceeded or the broker is reactivated"),

    /**
     * Broadcast when a market opens, closes, enters post close, pre opens or ends pre open. Transaction Code names which
     */
    MARKET_STATUS_MESSAGE_6511((short) 6511, "Broadcast when a market opens, closes, enters post close, pre opens or ends pre open. Transaction Code names which"),

    /**
     * Broadcast when a market opens, closes, enters post close, pre opens or ends pre open. Transaction Code names which
     */
    MARKET_STATUS_MESSAGE_6521((short) 6521, "Broadcast when a market opens, closes, enters post close, pre opens or ends pre open. Transaction Code names which"),

    /**
     * Broadcast when a market opens, closes, enters post close, pre opens or ends pre open. Transaction Code names which
     */
    MARKET_STATUS_MESSAGE_6522((short) 6522, "Broadcast when a market opens, closes, enters post close, pre opens or ends pre open. Transaction Code names which"),

    /**
     * Broadcast when a market opens, closes, enters post close, pre opens or ends pre open. Transaction Code names which
     */
    MARKET_STATUS_MESSAGE_6531((short) 6531, "Broadcast when a market opens, closes, enters post close, pre opens or ends pre open. Transaction Code names which"),

    /**
     * Broadcast when a market opens, closes, enters post close, pre opens or ends pre open. Transaction Code names which
     */
    MARKET_STATUS_MESSAGE_6571((short) 6571, "Broadcast when a market opens, closes, enters post close, pre opens or ends pre open. Transaction Code names which"),

    /**
     * Pulse sent when there has been no data on the broadcast circuit for a stipulated period, carrying no body beyond the header
     */
    CIRCUIT_CHECK_MESSAGE((short) 6541, "Pulse sent when there has been no data on the broadcast circuit for a stipulated period, carrying no body beyond the header"),

    /**
     * Broadcasts a change to the spread combination master, and periodically the combinations changed during the day
     */
    SPREAD_COMBINATION_MASTER_CHANGE_MESSAGE_7309((short) 7309, "Broadcasts a change to the spread combination master, and periodically the combinations changed during the day"),

    /**
     * Broadcasts a change to the spread combination master, and periodically the combinations changed during the day
     */
    SPREAD_COMBINATION_MASTER_CHANGE_MESSAGE_7341((short) 7341, "Broadcasts a change to the spread combination master, and periodically the combinations changed during the day"),

    /**
     * Broadcast when a global operating parameter or the status of a market changes
     */
    SYSTEM_INFORMATION_BROADCAST_MESSAGE((short) 7206, "Broadcast when a global operating parameter or the status of a market changes"),

    /**
     * Logs a trader on to the trading system
     */
    SIGN_ON_REQUEST_IN_MESSAGE_2300((short) 2300, "Logs a trader on to the trading system"),

    /**
     * Logs a trader on to the trading system
     */
    SIGN_ON_REQUEST_IN_MESSAGE_5584((short) 5584, "Logs a trader on to the trading system"),

    /**
     * Confirms that the trader has been signed on
     */
    SIGN_ON_REQUEST_OUT_MESSAGE_2301((short) 2301, "Confirms that the trader has been signed on"),

    /**
     * Confirms that the trader has been signed on
     */
    SIGN_ON_REQUEST_OUT_MESSAGE_5585((short) 5585, "Confirms that the trader has been signed on"),

    /**
     * Breaks the virtual circuit between the host and the front end
     */
    SIGN_OFF_REQUEST_OUT_MESSAGE((short) 2321, "Breaks the virtual circuit between the host and the front end"),

    /**
     * Requests the system information of the trading system
     */
    SYSTEM_INFORMATION_IN_MESSAGE((short) 1600, "Requests the system information of the trading system"),

    /**
     * Carries the system information of the trading system
     */
    SYSTEM_INFORMATION_OUT_MESSAGE_1601((short) 1601, "Carries the system information of the trading system"),

    /**
     * Carries the system information of the trading system
     */
    SYSTEM_INFORMATION_OUT_MESSAGE_7321((short) 7321, "Carries the system information of the trading system"),

    /**
     * Asks the gateway router which gateway server to connect to
     */
    GATEWAY_ROUTER_REQUEST_MESSAGE((short) 2400, "Asks the gateway router which gateway server to connect to"),

    /**
     * Returns the allocated gateway server and the keys used to encrypt the session
     */
    GATEWAY_ROUTER_RESPONSE_MESSAGE((short) 2401, "Returns the allocated gateway server and the keys used to encrypt the session"),

    /**
     * Breaks the virtual circuit between the front end and the host
     */
    SIGN_OFF_REQUEST_IN_MESSAGE((short) 2320, "Breaks the virtual circuit between the front end and the host"),

    /**
     * Requests the local database download of contracts and participants
     */
    UPDATE_LOCAL_DATABASE_IN_MESSAGE((short) 7300, "Requests the local database download of contracts and participants"),

    /**
     * Opens the local database download
     */
    UPDATE_LOCAL_DATABASE_HEADER_MESSAGE((short) 7307, "Opens the local database download"),

    /**
     * Closes the local database download
     */
    UPDATE_LOCAL_DATABASE_TRAILER_MESSAGE((short) 7308, "Closes the local database download"),

    /**
     * Requests the message download for one stream
     */
    DOWNLOAD_REQUEST_MESSAGE((short) 7000, "Requests the message download for one stream"),

    /**
     * Carries one local database record wrapped in an inner header
     */
    UPDATE_LOCAL_DATABASE_DATA_MESSAGE((short) 7304, "Carries one local database record wrapped in an inner header"),

    /**
     * Opens the message download for a stream
     */
    HEADER_RECORD_MESSAGE((short) 7011, "Opens the message download for a stream"),

    /**
     * Carries one downloaded message wrapped in a second message header
     */
    MESSAGE_RECORD_MESSAGE((short) 7021, "Carries one downloaded message wrapped in a second message header"),

    /**
     * Signals the message download is complete for a stream
     */
    TRAILER_RECORD_MESSAGE((short) 7031, "Signals the message download is complete for a stream"),

    /**
     * Order entry request, carried in the shared order entry structure
     */
    ORDER_ENTRY_REQUEST_MESSAGE((short) 2000, "Order entry request, carried in the shared order entry structure"),

    /**
     * Order modification request, carried in the shared order entry structure
     */
    ORDER_MODIFICATION_REQUEST_MESSAGE((short) 2040, "Order modification request, carried in the shared order entry structure"),

    /**
     * Order cancellation request, carried in the shared order entry structure
     */
    ORDER_CANCELLATION_REQUEST_MESSAGE((short) 2070, "Order cancellation request, carried in the shared order entry structure"),

    /**
     * Order entry confirmation, carried in the shared order entry structure
     */
    ORDER_CONFIRMATION_MESSAGE((short) 2073, "Order entry confirmation, carried in the shared order entry structure"),

    /**
     * Order modification confirmation, carried in the shared order entry structure
     */
    ORDER_MODIFICATION_CONFIRMATION_MESSAGE((short) 2074, "Order modification confirmation, carried in the shared order entry structure"),

    /**
     * Price confirmation, modification and cancellation rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2012((short) 2012, "Price confirmation, modification and cancellation rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response"),

    /**
     * Price confirmation, modification and cancellation rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2042((short) 2042, "Price confirmation, modification and cancellation rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response"),

    /**
     * Price confirmation, modification and cancellation rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2072((short) 2072, "Price confirmation, modification and cancellation rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response"),

    /**
     * Price confirmation, modification and cancellation rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2170((short) 2170, "Price confirmation, modification and cancellation rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response"),

    /**
     * Price confirmation, modification and cancellation rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2231((short) 2231, "Price confirmation, modification and cancellation rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response"),

    /**
     * Price confirmation, modification and cancellation rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_9002((short) 9002, "Price confirmation, modification and cancellation rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response"),

    /**
     * Price confirmation, modification and cancellation rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2008((short) 2008, "Price confirmation, modification and cancellation rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response"),

    /**
     * Price confirmation, modification and cancellation rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2009((short) 2009, "Price confirmation, modification and cancellation rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response"),

    /**
     * Price confirmation, modification and cancellation rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2076((short) 2076, "Price confirmation, modification and cancellation rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response"),

    /**
     * Cancels all of a trader's orders, or all on one contract, carried in the shared order entry structure
     */
    KILL_SWITCH_REQUEST_MESSAGE((short) 2062, "Cancels all of a trader's orders, or all on one contract, carried in the shared order entry structure"),

    /**
     * Modifies the price of a live order, and its acknowledgement
     */
    PRICE_MODIFICATION_MESSAGE_2013((short) 2013, "Modifies the price of a live order, and its acknowledgement"),

    /**
     * Modifies the price of a live order, and its acknowledgement
     */
    PRICE_MODIFICATION_MESSAGE_20406((short) 20406, "Modifies the price of a live order, and its acknowledgement"),

    /**
     * Trade modification and cancellation requests in the shared trade structure, which the exchange also answers in (TRADE_CANCEL_OUT 5441, TRADE_ERROR 2223). Transaction Code in the header names the operation
     */
    TRADE_INQUIRY_MESSAGE_5445((short) 5445, "Trade modification and cancellation requests in the shared trade structure, which the exchange also answers in (TRADE_CANCEL_OUT 5441, TRADE_ERROR 2223). Transaction Code in the header names the operation"),

    /**
     * Trade modification and cancellation requests in the shared trade structure, which the exchange also answers in (TRADE_CANCEL_OUT 5441, TRADE_ERROR 2223). Transaction Code in the header names the operation
     */
    TRADE_INQUIRY_MESSAGE_5440((short) 5440, "Trade modification and cancellation requests in the shared trade structure, which the exchange also answers in (TRADE_CANCEL_OUT 5441, TRADE_ERROR 2223). Transaction Code in the header names the operation"),

    /**
     * Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation
     */
    SPREAD_ORDER_ENTRY_MESSAGE_2100((short) 2100, "Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation"),

    /**
     * Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation
     */
    SPREAD_ORDER_ENTRY_MESSAGE_2102((short) 2102, "Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation"),

    /**
     * Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation
     */
    SPREAD_ORDER_ENTRY_MESSAGE_2104((short) 2104, "Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation"),

    /**
     * Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation
     */
    SPREAD_ORDER_ENTRY_MESSAGE_2106((short) 2106, "Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation"),

    /**
     * Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation
     */
    SPREAD_ORDER_ENTRY_MESSAGE_2118((short) 2118, "Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation"),

    /**
     * Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation
     */
    SPREAD_ORDER_ENTRY_MESSAGE_20408((short) 20408, "Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation"),

    /**
     * Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation
     */
    SPREAD_ORDER_ENTRY_MESSAGE_20410((short) 20410, "Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation"),

    /**
     * Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation
     */
    SPREAD_ORDER_ENTRY_MESSAGE_20412((short) 20412, "Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation"),

    /**
     * Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation
     */
    SPREAD_ORDER_ENTRY_MESSAGE_20414((short) 20414, "Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation"),

    /**
     * Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation
     */
    SPREAD_ORDER_ENTRY_MESSAGE_20416((short) 20416, "Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation"),

    /**
     * Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2124((short) 2124, "Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2125((short) 2125, "Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2126((short) 2126, "Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2127((short) 2127, "Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2130((short) 2130, "Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2131((short) 2131, "Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2132((short) 2132, "Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2133((short) 2133, "Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2136((short) 2136, "Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2154((short) 2154, "Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2155((short) 2155, "Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2156((short) 2156, "Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_9004((short) 9004, "Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response"),

    /**
     * Trade confirmation, stop loss trigger notification, and trade cancellation and modification confirmations and rejections. Transaction Code in the header names the operation
     */
    TRADE_CONFIRMATION_MESSAGE_2222((short) 2222, "Trade confirmation, stop loss trigger notification, and trade cancellation and modification confirmations and rejections. Transaction Code in the header names the operation"),

    /**
     * Trade confirmation, stop loss trigger notification, and trade cancellation and modification confirmations and rejections. Transaction Code in the header names the operation
     */
    TRADE_CONFIRMATION_MESSAGE_2212((short) 2212, "Trade confirmation, stop loss trigger notification, and trade cancellation and modification confirmations and rejections. Transaction Code in the header names the operation"),

    /**
     * Trade confirmation, stop loss trigger notification, and trade cancellation and modification confirmations and rejections. Transaction Code in the header names the operation
     */
    TRADE_CONFIRMATION_MESSAGE_2282((short) 2282, "Trade confirmation, stop loss trigger notification, and trade cancellation and modification confirmations and rejections. Transaction Code in the header names the operation"),

    /**
     * Trade confirmation, stop loss trigger notification, and trade cancellation and modification confirmations and rejections. Transaction Code in the header names the operation
     */
    TRADE_CONFIRMATION_MESSAGE_2286((short) 2286, "Trade confirmation, stop loss trigger notification, and trade cancellation and modification confirmations and rejections. Transaction Code in the header names the operation"),

    /**
     * Trade confirmation, stop loss trigger notification, and trade cancellation and modification confirmations and rejections. Transaction Code in the header names the operation
     */
    TRADE_CONFIRMATION_MESSAGE_2287((short) 2287, "Trade confirmation, stop loss trigger notification, and trade cancellation and modification confirmations and rejections. Transaction Code in the header names the operation"),

    /**
     * Trade confirmation, stop loss trigger notification, and trade cancellation and modification confirmations and rejections. Transaction Code in the header names the operation
     */
    TRADE_CONFIRMATION_MESSAGE_2288((short) 2288, "Trade confirmation, stop loss trigger notification, and trade cancellation and modification confirmations and rejections. Transaction Code in the header names the operation"),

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
     * Interactive message sent to the trader from Nse Control
     */
    CONTROL_MESSAGE_TO_TRADER_MESSAGE((short) 5295, "Interactive message sent to the trader from Nse Control"),

    /**
     * Bhavcopy header, market statistics records or trailer. Message Type selects which
     */
    MARKET_STATISTICS_REPORT_MESSAGE((short) 1833, "Bhavcopy header, market statistics records or trailer. Message Type selects which"),

    /**
     * Enhanced bhavcopy market statistics records
     */
    ENHANCED_MARKET_STATISTICS_REPORT_MESSAGE((short) 11833, "Enhanced bhavcopy market statistics records"),

    /**
     * Bhavcopy market index report
     */
    MARKET_INDEX_REPORT_MESSAGE((short) 1836, "Bhavcopy market index report"),

    /**
     * Bhavcopy industry index report
     */
    INDUSTRY_INDEX_REPORT_MESSAGE((short) 1837, "Bhavcopy industry index report"),

    /**
     * Bhavcopy sector index report
     */
    SECTOR_INDEX_REPORT_MESSAGE((short) 1838, "Bhavcopy sector index report"),

    /**
     * Spread bhavcopy header, spread statistics records or trailer. Message Type selects which
     */
    SPREAD_BHAVCOPY_MESSAGE((short) 1862, "Spread bhavcopy header, spread statistics records or trailer. Message Type selects which"),

    /**
     * Carries the values of a global index
     */
    GLOBAL_INDICES_MESSAGE((short) 7732, "Carries the values of a global index"),

    /**
     * Carries the values of a global contract
     */
    GLOBAL_CONTRACTS_MESSAGE((short) 7733, "Carries the values of a global contract"),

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
     * Signs the box off the gateway server
     */
    BOX_SIGN_OFF_MESSAGE((short) 20322, "Signs the box off the gateway server"),

    /**
     * Signals the start or end of an outage on one or all matching engine streams
     */
    CONTINGENCY_BROADCAST_MESSAGE((short) 5294, "Signals the start or end of an outage on one or all matching engine streams"),

    /**
     * Sets the buy and sell value limits for a branch
     */
    BRANCH_ORDER_VALUE_LIMIT_UPDATE_MESSAGE((short) 5716, "Sets the buy and sell value limits for a branch"),

    /**
     * Sets the buy and sell order value limits for a user
     */
    USER_ORDER_VALUE_LIMIT_UPDATE_MESSAGE((short) 5730, "Sets the buy and sell order value limits for a user"),

    /**
     * Sets the order quantity and value limits for a user
     */
    NORMAL_ORDER_LIMIT_UPDATE_MESSAGE_5732((short) 5732, "Sets the order quantity and value limits for a user"),

    /**
     * Sets the order quantity and value limits for a user
     */
    NORMAL_ORDER_LIMIT_UPDATE_MESSAGE_5771((short) 5771, "Sets the order quantity and value limits for a user"),

    /**
     * Requests a reset of the user password
     */
    RESET_USER_PASSWORD_MESSAGE((short) 5740, "Requests a reset of the user password"),

    /**
     * Changes the collateral status of a user
     */
    COLLATERAL_USER_STATUS_CHANGE_REQUEST_MESSAGE((short) 5744, "Changes the collateral status of a user"),

    /**
     * Confirms the collateral status change
     */
    COLLATERAL_USER_STATUS_CHANGE_RESPONSE_MESSAGE((short) 5745, "Confirms the collateral status change"),

    /**
     * Changes whether a user may modify or cancel trades
     */
    USER_TRADE_MODIFY_CANCEL_STATUS_CHANGE_REQUEST_MESSAGE((short) 5738, "Changes whether a user may modify or cancel trades"),

    /**
     * Confirms the trade modify and cancel permission change
     */
    USER_TRADE_MODIFY_CANCEL_STATUS_CHANGE_RESPONSE_MESSAGE((short) 5739, "Confirms the trade modify and cancel permission change"),

    /**
     * Requests that a locked user address be unlocked
     */
    USER_ADDRESS_UNLOCK_REQUEST_MESSAGE((short) 5427, "Requests that a locked user address be unlocked"),

    /**
     * Confirms that the unlock request was received
     */
    USER_ADDRESS_UNLOCK_CONFIRM_MESSAGE((short) 5428, "Confirms that the unlock request was received"),

    /**
     * Approves the unlock of a user address
     */
    USER_ADDRESS_UNLOCK_APPROVE_MESSAGE_5483((short) 5483, "Approves the unlock of a user address"),

    /**
     * Approves the unlock of a user address
     */
    USER_ADDRESS_UNLOCK_APPROVE_MESSAGE_5484((short) 5484, "Approves the unlock of a user address"),

    /**
     * Confirms or rejects a give up of a trade to another trading member. Transaction Code in the header names which
     */
    GIVEUP_CONFIRMATION_MESSAGE_4506((short) 4506, "Confirms or rejects a give up of a trade to another trading member. Transaction Code in the header names which"),

    /**
     * Confirms or rejects a give up of a trade to another trading member. Transaction Code in the header names which
     */
    GIVEUP_CONFIRMATION_MESSAGE_4507((short) 4507, "Confirms or rejects a give up of a trade to another trading member. Transaction Code in the header names which"),

    /**
     * Confirms an order cancellation. Message Length selects the ordinary or the two and three leg layout
     */
    ORDER_CANCELLATION_CONFIRMATION_MESSAGE((short) 2075, "Confirms an order cancellation. Message Length selects the ordinary or the two and three leg layout"),

    /**
     * Requests the exchange defined portfolios updated since a time
     */
    EXCHANGE_PORTFOLIO_REQUEST_MESSAGE((short) 1775, "Requests the exchange defined portfolios updated since a time"),

    /**
     * Exchange defined portfolios, up to fifteen a packet
     */
    EXCHANGE_PORTFOLIO_RESPONSE_MESSAGE((short) 1776, "Exchange defined portfolios, up to fifteen a packet"),

    /**
     * Describes an error returned for a request
     */
    ERROR_RESPONSE_MESSAGE((short) 2302, "Describes an error returned for a request"),

    /**
     * Confirms the buy and sell value limits set for a branch
     */
    BRANCH_ORDER_VALUE_LIMIT_UPDATE_RESPONSE_MESSAGE((short) 5717, "Confirms the buy and sell value limits set for a branch"),

    /**
     * Confirms a reset of the user password
     */
    RESET_USER_PASSWORD_RESPONSE_MESSAGE((short) 5741, "Confirms a reset of the user password"),

    /**
     * Returns a request sent with a message length the host does not expect
     */
    INVALID_MESSAGE_LENGTH_RESPONSE_MESSAGE((short) 2322, "Returns a request sent with a message length the host does not expect");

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
            case 20000 -> Optional.of(BOARD_LOT_IN_TRIMMED_MESSAGE_20000);
            case 20400 -> Optional.of(BOARD_LOT_IN_TRIMMED_MESSAGE_20400);
            case 20040 -> Optional.of(ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20040);
            case 20060 -> Optional.of(ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20060);
            case 20070 -> Optional.of(ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20070);
            case 20402 -> Optional.of(ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20402);
            case 20404 -> Optional.of(ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20404);
            case 20073 -> Optional.of(ORDER_CONFIRMATION_TRIMMED_MESSAGE_20073);
            case 20074 -> Optional.of(ORDER_CONFIRMATION_TRIMMED_MESSAGE_20074);
            case 20075 -> Optional.of(ORDER_CONFIRMATION_TRIMMED_MESSAGE_20075);
            case 20222 -> Optional.of(TRADE_CONFIRMATION_TRIMMED_MESSAGE);
            case 20401 -> Optional.of(QUICK_ACKNOWLEDGEMENT_MESSAGE_20401);
            case 20403 -> Optional.of(QUICK_ACKNOWLEDGEMENT_MESSAGE_20403);
            case 20405 -> Optional.of(QUICK_ACKNOWLEDGEMENT_MESSAGE_20405);
            case 20407 -> Optional.of(QUICK_ACKNOWLEDGEMENT_MESSAGE_20407);
            case 20409 -> Optional.of(QUICK_ACKNOWLEDGEMENT_MESSAGE_20409);
            case 20411 -> Optional.of(QUICK_ACKNOWLEDGEMENT_MESSAGE_20411);
            case 20413 -> Optional.of(QUICK_ACKNOWLEDGEMENT_MESSAGE_20413);
            case 20415 -> Optional.of(QUICK_ACKNOWLEDGEMENT_MESSAGE_20415);
            case 20417 -> Optional.of(QUICK_ACKNOWLEDGEMENT_MESSAGE_20417);
            case 6501 -> Optional.of(BROADCAST_JOURNAL_VCT_MESSAGE_6501);
            case 6532 -> Optional.of(BROADCAST_JOURNAL_VCT_MESSAGE_6532);
            case 6013 -> Optional.of(SECURITY_OPEN_PRICE_MESSAGE);
            case 7305 -> Optional.of(SECURITY_MASTER_CHANGE_MESSAGE_7305);
            case 7340 -> Optional.of(SECURITY_MASTER_CHANGE_MESSAGE_7340);
            case 7324 -> Optional.of(INSTRUMENT_MASTER_CHANGE_MESSAGE);
            case 7306 -> Optional.of(PARTICIPANT_MASTER_CHANGE_MESSAGE);
            case 7320 -> Optional.of(SECURITY_STATUS_CHANGE_MESSAGE_7320);
            case 7210 -> Optional.of(SECURITY_STATUS_CHANGE_MESSAGE_7210);
            case 7200 -> Optional.of(MARKET_BY_ORDER_AND_MARKET_BY_PRICE_MESSAGE);
            case 7208 -> Optional.of(ONLY_MARKET_BY_PRICE_MESSAGE);
            case 17208 -> Optional.of(ENHANCED_ONLY_MARKET_BY_PRICE_MESSAGE);
            case 7202 -> Optional.of(TICKER_AND_MARKET_INDEX_MESSAGE);
            case 17202 -> Optional.of(ENHANCED_TICKER_AND_MARKET_INDEX_MESSAGE);
            case 7201 -> Optional.of(MARKET_WATCH_ROUND_ROBIN_MESSAGE);
            case 17201 -> Optional.of(ENHANCED_MARKET_WATCH_ROUND_ROBIN_MESSAGE);
            case 7207 -> Optional.of(INDICES_MESSAGE);
            case 7203 -> Optional.of(INDUSTRY_INDEX_UPDATE_MESSAGE);
            case 7211 -> Optional.of(SPREAD_MARKET_BY_PRICE_DELTA_MESSAGE);
            case 17211 -> Optional.of(ENHANCED_SPREAD_MARKET_BY_PRICE_DELTA_MESSAGE);
            case 7130 -> Optional.of(ASSET_OPEN_INTEREST_MESSAGE);
            case 17130 -> Optional.of(ENHANCED_ASSET_OPEN_INTEREST_MESSAGE);
            case 7220 -> Optional.of(LIMIT_PRICE_PROTECTION_RANGE_MESSAGE);
            case 7338 -> Optional.of(CAS_REFERENCE_PRICE_MESSAGE);
            case 9010 -> Optional.of(TURNOVER_EXCEEDED_MESSAGE_9010);
            case 9011 -> Optional.of(TURNOVER_EXCEEDED_MESSAGE_9011);
            case 6511 -> Optional.of(MARKET_STATUS_MESSAGE_6511);
            case 6521 -> Optional.of(MARKET_STATUS_MESSAGE_6521);
            case 6522 -> Optional.of(MARKET_STATUS_MESSAGE_6522);
            case 6531 -> Optional.of(MARKET_STATUS_MESSAGE_6531);
            case 6571 -> Optional.of(MARKET_STATUS_MESSAGE_6571);
            case 6541 -> Optional.of(CIRCUIT_CHECK_MESSAGE);
            case 7309 -> Optional.of(SPREAD_COMBINATION_MASTER_CHANGE_MESSAGE_7309);
            case 7341 -> Optional.of(SPREAD_COMBINATION_MASTER_CHANGE_MESSAGE_7341);
            case 7206 -> Optional.of(SYSTEM_INFORMATION_BROADCAST_MESSAGE);
            case 2300 -> Optional.of(SIGN_ON_REQUEST_IN_MESSAGE_2300);
            case 5584 -> Optional.of(SIGN_ON_REQUEST_IN_MESSAGE_5584);
            case 2301 -> Optional.of(SIGN_ON_REQUEST_OUT_MESSAGE_2301);
            case 5585 -> Optional.of(SIGN_ON_REQUEST_OUT_MESSAGE_5585);
            case 2321 -> Optional.of(SIGN_OFF_REQUEST_OUT_MESSAGE);
            case 1600 -> Optional.of(SYSTEM_INFORMATION_IN_MESSAGE);
            case 1601 -> Optional.of(SYSTEM_INFORMATION_OUT_MESSAGE_1601);
            case 7321 -> Optional.of(SYSTEM_INFORMATION_OUT_MESSAGE_7321);
            case 2400 -> Optional.of(GATEWAY_ROUTER_REQUEST_MESSAGE);
            case 2401 -> Optional.of(GATEWAY_ROUTER_RESPONSE_MESSAGE);
            case 2320 -> Optional.of(SIGN_OFF_REQUEST_IN_MESSAGE);
            case 7300 -> Optional.of(UPDATE_LOCAL_DATABASE_IN_MESSAGE);
            case 7307 -> Optional.of(UPDATE_LOCAL_DATABASE_HEADER_MESSAGE);
            case 7308 -> Optional.of(UPDATE_LOCAL_DATABASE_TRAILER_MESSAGE);
            case 7000 -> Optional.of(DOWNLOAD_REQUEST_MESSAGE);
            case 7304 -> Optional.of(UPDATE_LOCAL_DATABASE_DATA_MESSAGE);
            case 7011 -> Optional.of(HEADER_RECORD_MESSAGE);
            case 7021 -> Optional.of(MESSAGE_RECORD_MESSAGE);
            case 7031 -> Optional.of(TRAILER_RECORD_MESSAGE);
            case 2000 -> Optional.of(ORDER_ENTRY_REQUEST_MESSAGE);
            case 2040 -> Optional.of(ORDER_MODIFICATION_REQUEST_MESSAGE);
            case 2070 -> Optional.of(ORDER_CANCELLATION_REQUEST_MESSAGE);
            case 2073 -> Optional.of(ORDER_CONFIRMATION_MESSAGE);
            case 2074 -> Optional.of(ORDER_MODIFICATION_CONFIRMATION_MESSAGE);
            case 2012 -> Optional.of(ORDER_RESPONSE_MESSAGE_2012);
            case 2042 -> Optional.of(ORDER_RESPONSE_MESSAGE_2042);
            case 2072 -> Optional.of(ORDER_RESPONSE_MESSAGE_2072);
            case 2170 -> Optional.of(ORDER_RESPONSE_MESSAGE_2170);
            case 2231 -> Optional.of(ORDER_RESPONSE_MESSAGE_2231);
            case 9002 -> Optional.of(ORDER_RESPONSE_MESSAGE_9002);
            case 2008 -> Optional.of(ORDER_RESPONSE_MESSAGE_2008);
            case 2009 -> Optional.of(ORDER_RESPONSE_MESSAGE_2009);
            case 2076 -> Optional.of(ORDER_RESPONSE_MESSAGE_2076);
            case 2062 -> Optional.of(KILL_SWITCH_REQUEST_MESSAGE);
            case 2013 -> Optional.of(PRICE_MODIFICATION_MESSAGE_2013);
            case 20406 -> Optional.of(PRICE_MODIFICATION_MESSAGE_20406);
            case 5445 -> Optional.of(TRADE_INQUIRY_MESSAGE_5445);
            case 5440 -> Optional.of(TRADE_INQUIRY_MESSAGE_5440);
            case 2100 -> Optional.of(SPREAD_ORDER_ENTRY_MESSAGE_2100);
            case 2102 -> Optional.of(SPREAD_ORDER_ENTRY_MESSAGE_2102);
            case 2104 -> Optional.of(SPREAD_ORDER_ENTRY_MESSAGE_2104);
            case 2106 -> Optional.of(SPREAD_ORDER_ENTRY_MESSAGE_2106);
            case 2118 -> Optional.of(SPREAD_ORDER_ENTRY_MESSAGE_2118);
            case 20408 -> Optional.of(SPREAD_ORDER_ENTRY_MESSAGE_20408);
            case 20410 -> Optional.of(SPREAD_ORDER_ENTRY_MESSAGE_20410);
            case 20412 -> Optional.of(SPREAD_ORDER_ENTRY_MESSAGE_20412);
            case 20414 -> Optional.of(SPREAD_ORDER_ENTRY_MESSAGE_20414);
            case 20416 -> Optional.of(SPREAD_ORDER_ENTRY_MESSAGE_20416);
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
            case 2222 -> Optional.of(TRADE_CONFIRMATION_MESSAGE_2222);
            case 2212 -> Optional.of(TRADE_CONFIRMATION_MESSAGE_2212);
            case 2282 -> Optional.of(TRADE_CONFIRMATION_MESSAGE_2282);
            case 2286 -> Optional.of(TRADE_CONFIRMATION_MESSAGE_2286);
            case 2287 -> Optional.of(TRADE_CONFIRMATION_MESSAGE_2287);
            case 2288 -> Optional.of(TRADE_CONFIRMATION_MESSAGE_2288);
            case 5731 -> Optional.of(USER_ORDER_LIMIT_UPDATE_MESSAGE);
            case 5733 -> Optional.of(DEALER_LIMIT_UPDATE_MESSAGE);
            case 5772 -> Optional.of(SPREAD_ORDER_LIMIT_UPDATE_MESSAGE);
            case 5295 -> Optional.of(CONTROL_MESSAGE_TO_TRADER_MESSAGE);
            case 1833 -> Optional.of(MARKET_STATISTICS_REPORT_MESSAGE);
            case 11833 -> Optional.of(ENHANCED_MARKET_STATISTICS_REPORT_MESSAGE);
            case 1836 -> Optional.of(MARKET_INDEX_REPORT_MESSAGE);
            case 1837 -> Optional.of(INDUSTRY_INDEX_REPORT_MESSAGE);
            case 1838 -> Optional.of(SECTOR_INDEX_REPORT_MESSAGE);
            case 1862 -> Optional.of(SPREAD_BHAVCOPY_MESSAGE);
            case 7732 -> Optional.of(GLOBAL_INDICES_MESSAGE);
            case 7733 -> Optional.of(GLOBAL_CONTRACTS_MESSAGE);
            case 23008 -> Optional.of(SECURE_BOX_REGISTRATION_REQUEST_IN_MESSAGE);
            case 23009 -> Optional.of(SECURE_BOX_REGISTRATION_RESPONSE_OUT_MESSAGE);
            case 23000 -> Optional.of(BOX_SIGN_ON_REQUEST_IN_MESSAGE);
            case 23001 -> Optional.of(BOX_SIGN_ON_REQUEST_OUT_MESSAGE);
            case 23506 -> Optional.of(HEARTBEAT_MESSAGE);
            case 20322 -> Optional.of(BOX_SIGN_OFF_MESSAGE);
            case 5294 -> Optional.of(CONTINGENCY_BROADCAST_MESSAGE);
            case 5716 -> Optional.of(BRANCH_ORDER_VALUE_LIMIT_UPDATE_MESSAGE);
            case 5730 -> Optional.of(USER_ORDER_VALUE_LIMIT_UPDATE_MESSAGE);
            case 5732 -> Optional.of(NORMAL_ORDER_LIMIT_UPDATE_MESSAGE_5732);
            case 5771 -> Optional.of(NORMAL_ORDER_LIMIT_UPDATE_MESSAGE_5771);
            case 5740 -> Optional.of(RESET_USER_PASSWORD_MESSAGE);
            case 5744 -> Optional.of(COLLATERAL_USER_STATUS_CHANGE_REQUEST_MESSAGE);
            case 5745 -> Optional.of(COLLATERAL_USER_STATUS_CHANGE_RESPONSE_MESSAGE);
            case 5738 -> Optional.of(USER_TRADE_MODIFY_CANCEL_STATUS_CHANGE_REQUEST_MESSAGE);
            case 5739 -> Optional.of(USER_TRADE_MODIFY_CANCEL_STATUS_CHANGE_RESPONSE_MESSAGE);
            case 5427 -> Optional.of(USER_ADDRESS_UNLOCK_REQUEST_MESSAGE);
            case 5428 -> Optional.of(USER_ADDRESS_UNLOCK_CONFIRM_MESSAGE);
            case 5483 -> Optional.of(USER_ADDRESS_UNLOCK_APPROVE_MESSAGE_5483);
            case 5484 -> Optional.of(USER_ADDRESS_UNLOCK_APPROVE_MESSAGE_5484);
            case 4506 -> Optional.of(GIVEUP_CONFIRMATION_MESSAGE_4506);
            case 4507 -> Optional.of(GIVEUP_CONFIRMATION_MESSAGE_4507);
            case 2075 -> Optional.of(ORDER_CANCELLATION_CONFIRMATION_MESSAGE);
            case 1775 -> Optional.of(EXCHANGE_PORTFOLIO_REQUEST_MESSAGE);
            case 1776 -> Optional.of(EXCHANGE_PORTFOLIO_RESPONSE_MESSAGE);
            case 2302 -> Optional.of(ERROR_RESPONSE_MESSAGE);
            case 5717 -> Optional.of(BRANCH_ORDER_VALUE_LIMIT_UPDATE_RESPONSE_MESSAGE);
            case 5741 -> Optional.of(RESET_USER_PASSWORD_RESPONSE_MESSAGE);
            case 2322 -> Optional.of(INVALID_MESSAGE_LENGTH_RESPONSE_MESSAGE);
            default -> Optional.empty();
        };
    }
}
