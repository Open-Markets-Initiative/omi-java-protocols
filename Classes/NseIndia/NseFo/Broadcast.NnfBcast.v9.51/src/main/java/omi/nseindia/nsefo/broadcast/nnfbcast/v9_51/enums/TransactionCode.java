package omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.enums;

import java.util.Optional;

/**
 * Type of broadcast message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionCode {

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
    SYSTEM_INFORMATION_BROADCAST_MESSAGE((short) 7206, "Broadcast when a global operating parameter or the status of a market changes");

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
            default -> Optional.empty();
        };
    }
}
