package omi.flyweights.nseindia.nsefo.broadcast.nnfbcast.v9_51.enums;

/**
 * Type of broadcast message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionCode {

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
    SYSTEM_INFORMATION_BROADCAST_MESSAGE((short) 7206);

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
