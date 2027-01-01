package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51.enums;

/**
 * Transaction code of the record carried
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionCode {

    /**
     * Trimmed order entry request, and the same structure sent as an immediate acknowledgement request
     */
    BOARD_LOT_IN_TRIMMED_MESSAGE_20000((short) 20000),

    /**
     * Trimmed order entry request, and the same structure sent as an immediate acknowledgement request
     */
    BOARD_LOT_IN_TRIMMED_MESSAGE_20400((short) 20400),

    /**
     * Trimmed order modification and cancellation requests and their immediate acknowledgement requests
     */
    ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20040((short) 20040),

    /**
     * Trimmed order modification and cancellation requests and their immediate acknowledgement requests
     */
    ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20060((short) 20060),

    /**
     * Trimmed order modification and cancellation requests and their immediate acknowledgement requests
     */
    ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20070((short) 20070),

    /**
     * Trimmed order modification and cancellation requests and their immediate acknowledgement requests
     */
    ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20402((short) 20402),

    /**
     * Trimmed order modification and cancellation requests and their immediate acknowledgement requests
     */
    ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20404((short) 20404),

    /**
     * Trimmed order, modification and cancellation confirmations
     */
    ORDER_CONFIRMATION_TRIMMED_MESSAGE_20073((short) 20073),

    /**
     * Trimmed order, modification and cancellation confirmations
     */
    ORDER_CONFIRMATION_TRIMMED_MESSAGE_20074((short) 20074),

    /**
     * Trimmed order, modification and cancellation confirmations
     */
    ORDER_CONFIRMATION_TRIMMED_MESSAGE_20075((short) 20075),

    /**
     * Trimmed trade confirmation
     */
    TRADE_CONFIRMATION_TRIMMED_MESSAGE((short) 20222),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20401((short) 20401),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20403((short) 20403),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20405((short) 20405),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20407((short) 20407),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20409((short) 20409),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20411((short) 20411),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20413((short) 20413),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20415((short) 20415),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20417((short) 20417),

    /**
     * Carries a general message broadcast to the trading terminals; BCAST_MKT_ORD_RSTRCTN_MSG (6532) is sent in this structure when the preopen market order entry restriction period begins
     */
    BROADCAST_JOURNAL_VCT_MESSAGE_6501((short) 6501),

    /**
     * Carries a general message broadcast to the trading terminals; BCAST_MKT_ORD_RSTRCTN_MSG (6532) is sent in this structure when the preopen market order entry restriction period begins
     */
    BROADCAST_JOURNAL_VCT_MESSAGE_6532((short) 6532),

    /**
     * Carries the open price of a security once it opens
     */
    SECURITY_OPEN_PRICE_MESSAGE((short) 6013),

    /**
     * Broadcasts a change to the security master, and periodically the securities changed during the day
     */
    SECURITY_MASTER_CHANGE_MESSAGE_7305((short) 7305),

    /**
     * Broadcasts a change to the security master, and periodically the securities changed during the day
     */
    SECURITY_MASTER_CHANGE_MESSAGE_7340((short) 7340),

    /**
     * Broadcasts a change to the instrument master
     */
    INSTRUMENT_MASTER_CHANGE_MESSAGE((short) 7324),

    /**
     * Broadcasts a change to the participant master
     */
    PARTICIPANT_MASTER_CHANGE_MESSAGE((short) 7306),

    /**
     * Broadcasts the status of securities across markets, and in pre open
     */
    SECURITY_STATUS_CHANGE_MESSAGE_7320((short) 7320),

    /**
     * Broadcasts the status of securities across markets, and in pre open
     */
    SECURITY_STATUS_CHANGE_MESSAGE_7210((short) 7210),

    /**
     * Broadcasts the order book of a contract, order by order and aggregated by price
     */
    MARKET_BY_ORDER_AND_MARKET_BY_PRICE_MESSAGE((short) 7200),

    /**
     * Broadcasts the price aggregated order book for two contracts
     */
    ONLY_MARKET_BY_PRICE_MESSAGE((short) 7208),

    /**
     * Broadcasts the price aggregated order book for two contracts with wider quantity fields
     */
    ENHANCED_ONLY_MARKET_BY_PRICE_MESSAGE((short) 17208),

    /**
     * Broadcasts the last trade of each contract as a ticker
     */
    TICKER_AND_MARKET_INDEX_MESSAGE((short) 7202),

    /**
     * Broadcasts the ticker with wider open interest fields
     */
    ENHANCED_TICKER_AND_MARKET_INDEX_MESSAGE((short) 17202),

    /**
     * Broadcasts the market watch for four contracts in rotation
     */
    MARKET_WATCH_ROUND_ROBIN_MESSAGE((short) 7201),

    /**
     * Broadcasts the market watch for five contracts in rotation
     */
    ENHANCED_MARKET_WATCH_ROUND_ROBIN_MESSAGE((short) 17201),

    /**
     * Broadcasts the value of each market index
     */
    INDICES_MESSAGE((short) 7207),

    /**
     * Broadcasts the value of each industry index
     */
    INDUSTRY_INDEX_UPDATE_MESSAGE((short) 7203),

    /**
     * Broadcasts the price aggregated book of a spread combination
     */
    SPREAD_MARKET_BY_PRICE_DELTA_MESSAGE((short) 7211),

    /**
     * Broadcasts the spread book with wider volume fields
     */
    ENHANCED_SPREAD_MARKET_BY_PRICE_DELTA_MESSAGE((short) 17211),

    /**
     * Broadcasts the open interest of each asset
     */
    ASSET_OPEN_INTEREST_MESSAGE((short) 7130),

    /**
     * Broadcasts the open interest of each asset with a wider field
     */
    ENHANCED_ASSET_OPEN_INTEREST_MESSAGE((short) 17130),

    /**
     * Broadcasts the execution price bands for a set of contracts
     */
    LIMIT_PRICE_PROTECTION_RANGE_MESSAGE((short) 7220),

    /**
     * Broadcasts the call auction reference price for a set of contracts
     */
    CAS_REFERENCE_PRICE_MESSAGE((short) 7338),

    /**
     * Broadcast when a broker's turnover limit is exceeded or the broker is reactivated
     */
    TURNOVER_EXCEEDED_MESSAGE_9010((short) 9010),

    /**
     * Broadcast when a broker's turnover limit is exceeded or the broker is reactivated
     */
    TURNOVER_EXCEEDED_MESSAGE_9011((short) 9011),

    /**
     * Broadcast when a market opens, closes, enters post close, pre opens or ends pre open. Transaction Code names which
     */
    MARKET_STATUS_MESSAGE_6511((short) 6511),

    /**
     * Broadcast when a market opens, closes, enters post close, pre opens or ends pre open. Transaction Code names which
     */
    MARKET_STATUS_MESSAGE_6521((short) 6521),

    /**
     * Broadcast when a market opens, closes, enters post close, pre opens or ends pre open. Transaction Code names which
     */
    MARKET_STATUS_MESSAGE_6522((short) 6522),

    /**
     * Broadcast when a market opens, closes, enters post close, pre opens or ends pre open. Transaction Code names which
     */
    MARKET_STATUS_MESSAGE_6531((short) 6531),

    /**
     * Broadcast when a market opens, closes, enters post close, pre opens or ends pre open. Transaction Code names which
     */
    MARKET_STATUS_MESSAGE_6571((short) 6571),

    /**
     * Pulse sent when there has been no data on the broadcast circuit for a stipulated period, carrying no body beyond the header
     */
    CIRCUIT_CHECK_MESSAGE((short) 6541),

    /**
     * Broadcasts a change to the spread combination master, and periodically the combinations changed during the day
     */
    SPREAD_COMBINATION_MASTER_CHANGE_MESSAGE_7309((short) 7309),

    /**
     * Broadcasts a change to the spread combination master, and periodically the combinations changed during the day
     */
    SPREAD_COMBINATION_MASTER_CHANGE_MESSAGE_7341((short) 7341),

    /**
     * Broadcast when a global operating parameter or the status of a market changes
     */
    SYSTEM_INFORMATION_BROADCAST_MESSAGE((short) 7206),

    /**
     * Logs a trader on to the trading system
     */
    SIGN_ON_REQUEST_IN_MESSAGE_2300((short) 2300),

    /**
     * Logs a trader on to the trading system
     */
    SIGN_ON_REQUEST_IN_MESSAGE_5584((short) 5584),

    /**
     * Confirms that the trader has been signed on
     */
    SIGN_ON_REQUEST_OUT_MESSAGE_2301((short) 2301),

    /**
     * Confirms that the trader has been signed on
     */
    SIGN_ON_REQUEST_OUT_MESSAGE_5585((short) 5585),

    /**
     * Breaks the virtual circuit between the host and the front end
     */
    SIGN_OFF_REQUEST_OUT_MESSAGE((short) 2321),

    /**
     * Requests the system information of the trading system
     */
    SYSTEM_INFORMATION_IN_MESSAGE((short) 1600),

    /**
     * Carries the system information of the trading system
     */
    SYSTEM_INFORMATION_OUT_MESSAGE_1601((short) 1601),

    /**
     * Carries the system information of the trading system
     */
    SYSTEM_INFORMATION_OUT_MESSAGE_7321((short) 7321),

    /**
     * Asks the gateway router which gateway server to connect to
     */
    GATEWAY_ROUTER_REQUEST_MESSAGE((short) 2400),

    /**
     * Returns the allocated gateway server and the keys used to encrypt the session
     */
    GATEWAY_ROUTER_RESPONSE_MESSAGE((short) 2401),

    /**
     * Breaks the virtual circuit between the front end and the host
     */
    SIGN_OFF_REQUEST_IN_MESSAGE((short) 2320),

    /**
     * Requests the local database download of contracts and participants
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
     * Requests the message download for one stream
     */
    DOWNLOAD_REQUEST_MESSAGE((short) 7000),

    /**
     * Carries one local database record wrapped in an inner header
     */
    UPDATE_LOCAL_DATABASE_DATA_MESSAGE((short) 7304),

    /**
     * Opens the message download for a stream
     */
    HEADER_RECORD_MESSAGE((short) 7011),

    /**
     * Carries one downloaded message wrapped in a second message header
     */
    MESSAGE_RECORD_MESSAGE((short) 7021),

    /**
     * Signals the message download is complete for a stream
     */
    TRAILER_RECORD_MESSAGE((short) 7031),

    /**
     * Order entry request, carried in the shared order entry structure
     */
    ORDER_ENTRY_REQUEST_MESSAGE((short) 2000),

    /**
     * Order modification request, carried in the shared order entry structure
     */
    ORDER_MODIFICATION_REQUEST_MESSAGE((short) 2040),

    /**
     * Order cancellation request, carried in the shared order entry structure
     */
    ORDER_CANCELLATION_REQUEST_MESSAGE((short) 2070),

    /**
     * Order entry confirmation, carried in the shared order entry structure
     */
    ORDER_CONFIRMATION_MESSAGE((short) 2073),

    /**
     * Order modification confirmation, carried in the shared order entry structure
     */
    ORDER_MODIFICATION_CONFIRMATION_MESSAGE((short) 2074),

    /**
     * Price confirmation, modification and cancellation rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2012((short) 2012),

    /**
     * Price confirmation, modification and cancellation rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2042((short) 2042),

    /**
     * Price confirmation, modification and cancellation rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2072((short) 2072),

    /**
     * Price confirmation, modification and cancellation rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2170((short) 2170),

    /**
     * Price confirmation, modification and cancellation rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2231((short) 2231),

    /**
     * Price confirmation, modification and cancellation rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_9002((short) 9002),

    /**
     * Price confirmation, modification and cancellation rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2008((short) 2008),

    /**
     * Price confirmation, modification and cancellation rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2009((short) 2009),

    /**
     * Price confirmation, modification and cancellation rejections, freeze, order error and batch cancellation, all carried in the shared order entry structure. Transaction Code in the header names the response
     */
    ORDER_RESPONSE_MESSAGE_2076((short) 2076),

    /**
     * Cancels all of a trader's orders, or all on one contract, carried in the shared order entry structure
     */
    KILL_SWITCH_REQUEST_MESSAGE((short) 2062),

    /**
     * Modifies the price of a live order, and its acknowledgement
     */
    PRICE_MODIFICATION_MESSAGE_2013((short) 2013),

    /**
     * Modifies the price of a live order, and its acknowledgement
     */
    PRICE_MODIFICATION_MESSAGE_20406((short) 20406),

    /**
     * Trade modification and cancellation requests in the shared trade structure, which the exchange also answers in (TRADE_CANCEL_OUT 5441, TRADE_ERROR 2223). Transaction Code in the header names the operation
     */
    TRADE_INQUIRY_MESSAGE_5445((short) 5445),

    /**
     * Trade modification and cancellation requests in the shared trade structure, which the exchange also answers in (TRADE_CANCEL_OUT 5441, TRADE_ERROR 2223). Transaction Code in the header names the operation
     */
    TRADE_INQUIRY_MESSAGE_5440((short) 5440),

    /**
     * Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation
     */
    SPREAD_ORDER_ENTRY_MESSAGE_2100((short) 2100),

    /**
     * Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation
     */
    SPREAD_ORDER_ENTRY_MESSAGE_2102((short) 2102),

    /**
     * Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation
     */
    SPREAD_ORDER_ENTRY_MESSAGE_2104((short) 2104),

    /**
     * Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation
     */
    SPREAD_ORDER_ENTRY_MESSAGE_2106((short) 2106),

    /**
     * Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation
     */
    SPREAD_ORDER_ENTRY_MESSAGE_2118((short) 2118),

    /**
     * Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation
     */
    SPREAD_ORDER_ENTRY_MESSAGE_20408((short) 20408),

    /**
     * Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation
     */
    SPREAD_ORDER_ENTRY_MESSAGE_20410((short) 20410),

    /**
     * Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation
     */
    SPREAD_ORDER_ENTRY_MESSAGE_20412((short) 20412),

    /**
     * Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation
     */
    SPREAD_ORDER_ENTRY_MESSAGE_20414((short) 20414),

    /**
     * Spread and 2L and 3L order entry, modification and cancellation requests, carried in the shared spread structure. Transaction Code in the header names the operation
     */
    SPREAD_ORDER_ENTRY_MESSAGE_20416((short) 20416),

    /**
     * Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2124((short) 2124),

    /**
     * Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2125((short) 2125),

    /**
     * Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2126((short) 2126),

    /**
     * Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2127((short) 2127),

    /**
     * Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2130((short) 2130),

    /**
     * Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2131((short) 2131),

    /**
     * Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2132((short) 2132),

    /**
     * Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2133((short) 2133),

    /**
     * Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2136((short) 2136),

    /**
     * Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2154((short) 2154),

    /**
     * Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2155((short) 2155),

    /**
     * Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_2156((short) 2156),

    /**
     * Spread and 2L and 3L order confirmations, cancellation and modification confirmations and rejections, errors and batch cancellation, all carried in the shared spread structure. Transaction Code in the header names the response
     */
    SPREAD_ORDER_RESPONSE_MESSAGE_9004((short) 9004),

    /**
     * Trade confirmation, stop loss trigger notification, and trade cancellation and modification confirmations and rejections. Transaction Code in the header names the operation
     */
    TRADE_CONFIRMATION_MESSAGE_2222((short) 2222),

    /**
     * Trade confirmation, stop loss trigger notification, and trade cancellation and modification confirmations and rejections. Transaction Code in the header names the operation
     */
    TRADE_CONFIRMATION_MESSAGE_2212((short) 2212),

    /**
     * Trade confirmation, stop loss trigger notification, and trade cancellation and modification confirmations and rejections. Transaction Code in the header names the operation
     */
    TRADE_CONFIRMATION_MESSAGE_2282((short) 2282),

    /**
     * Trade confirmation, stop loss trigger notification, and trade cancellation and modification confirmations and rejections. Transaction Code in the header names the operation
     */
    TRADE_CONFIRMATION_MESSAGE_2286((short) 2286),

    /**
     * Trade confirmation, stop loss trigger notification, and trade cancellation and modification confirmations and rejections. Transaction Code in the header names the operation
     */
    TRADE_CONFIRMATION_MESSAGE_2287((short) 2287),

    /**
     * Trade confirmation, stop loss trigger notification, and trade cancellation and modification confirmations and rejections. Transaction Code in the header names the operation
     */
    TRADE_CONFIRMATION_MESSAGE_2288((short) 2288),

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
     * Interactive message sent to the trader from Nse Control
     */
    CONTROL_MESSAGE_TO_TRADER_MESSAGE((short) 5295),

    /**
     * Bhavcopy header, market statistics records or trailer. Message Type selects which
     */
    MARKET_STATISTICS_REPORT_MESSAGE((short) 1833),

    /**
     * Enhanced bhavcopy market statistics records
     */
    ENHANCED_MARKET_STATISTICS_REPORT_MESSAGE((short) 11833),

    /**
     * Bhavcopy market index report
     */
    MARKET_INDEX_REPORT_MESSAGE((short) 1836),

    /**
     * Bhavcopy industry index report
     */
    INDUSTRY_INDEX_REPORT_MESSAGE((short) 1837),

    /**
     * Bhavcopy sector index report
     */
    SECTOR_INDEX_REPORT_MESSAGE((short) 1838),

    /**
     * Spread bhavcopy header, spread statistics records or trailer. Message Type selects which
     */
    SPREAD_BHAVCOPY_MESSAGE((short) 1862),

    /**
     * Carries the values of a global index
     */
    GLOBAL_INDICES_MESSAGE((short) 7732),

    /**
     * Carries the values of a global contract
     */
    GLOBAL_CONTRACTS_MESSAGE((short) 7733),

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
     * Signs the box off the gateway server
     */
    BOX_SIGN_OFF_MESSAGE((short) 20322),

    /**
     * Signals the start or end of an outage on one or all matching engine streams
     */
    CONTINGENCY_BROADCAST_MESSAGE((short) 5294),

    /**
     * Sets the buy and sell value limits for a branch
     */
    BRANCH_ORDER_VALUE_LIMIT_UPDATE_MESSAGE((short) 5716),

    /**
     * Sets the buy and sell order value limits for a user
     */
    USER_ORDER_VALUE_LIMIT_UPDATE_MESSAGE((short) 5730),

    /**
     * Sets the order quantity and value limits for a user
     */
    NORMAL_ORDER_LIMIT_UPDATE_MESSAGE_5732((short) 5732),

    /**
     * Sets the order quantity and value limits for a user
     */
    NORMAL_ORDER_LIMIT_UPDATE_MESSAGE_5771((short) 5771),

    /**
     * Requests a reset of the user password
     */
    RESET_USER_PASSWORD_MESSAGE((short) 5740),

    /**
     * Changes the collateral status of a user
     */
    COLLATERAL_USER_STATUS_CHANGE_REQUEST_MESSAGE((short) 5744),

    /**
     * Confirms the collateral status change
     */
    COLLATERAL_USER_STATUS_CHANGE_RESPONSE_MESSAGE((short) 5745),

    /**
     * Changes whether a user may modify or cancel trades
     */
    USER_TRADE_MODIFY_CANCEL_STATUS_CHANGE_REQUEST_MESSAGE((short) 5738),

    /**
     * Confirms the trade modify and cancel permission change
     */
    USER_TRADE_MODIFY_CANCEL_STATUS_CHANGE_RESPONSE_MESSAGE((short) 5739),

    /**
     * Requests that a locked user address be unlocked
     */
    USER_ADDRESS_UNLOCK_REQUEST_MESSAGE((short) 5427),

    /**
     * Confirms that the unlock request was received
     */
    USER_ADDRESS_UNLOCK_CONFIRM_MESSAGE((short) 5428),

    /**
     * Approves the unlock of a user address
     */
    USER_ADDRESS_UNLOCK_APPROVE_MESSAGE_5483((short) 5483),

    /**
     * Approves the unlock of a user address
     */
    USER_ADDRESS_UNLOCK_APPROVE_MESSAGE_5484((short) 5484),

    /**
     * Confirms or rejects a give up of a trade to another trading member. Transaction Code in the header names which
     */
    GIVEUP_CONFIRMATION_MESSAGE_4506((short) 4506),

    /**
     * Confirms or rejects a give up of a trade to another trading member. Transaction Code in the header names which
     */
    GIVEUP_CONFIRMATION_MESSAGE_4507((short) 4507),

    /**
     * Confirms an order cancellation. Message Length selects the ordinary or the two and three leg layout
     */
    ORDER_CANCELLATION_CONFIRMATION_MESSAGE((short) 2075),

    /**
     * Requests the exchange defined portfolios updated since a time
     */
    EXCHANGE_PORTFOLIO_REQUEST_MESSAGE((short) 1775),

    /**
     * Exchange defined portfolios, up to fifteen a packet
     */
    EXCHANGE_PORTFOLIO_RESPONSE_MESSAGE((short) 1776),

    /**
     * Describes an error returned for a request
     */
    ERROR_RESPONSE_MESSAGE((short) 2302),

    /**
     * Confirms the buy and sell value limits set for a branch
     */
    BRANCH_ORDER_VALUE_LIMIT_UPDATE_RESPONSE_MESSAGE((short) 5717),

    /**
     * Confirms a reset of the user password
     */
    RESET_USER_PASSWORD_RESPONSE_MESSAGE((short) 5741),

    /**
     * Returns a request sent with a message length the host does not expect
     */
    INVALID_MESSAGE_LENGTH_RESPONSE_MESSAGE((short) 2322);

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
