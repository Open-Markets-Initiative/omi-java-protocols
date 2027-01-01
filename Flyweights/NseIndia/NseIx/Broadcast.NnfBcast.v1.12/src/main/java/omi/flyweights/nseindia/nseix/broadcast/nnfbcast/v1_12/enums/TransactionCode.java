package omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.enums;

/**
 * Type of broadcast message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionCode {

    /**
     * Carries a general message broadcast to the trading terminals
     */
    BROADCAST_JOURNAL_VCT_MESSAGE((short) 6501),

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
     * Broadcasts a change to a participant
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
     * Broadcast when a broker's turnover limit is about to exceed or has exceeded, or when the broker is reactivated
     */
    TURNOVER_EXCEEDED_MESSAGE_9010((short) 9010),

    /**
     * Broadcast when a broker's turnover limit is about to exceed or has exceeded, or when the broker is reactivated
     */
    TURNOVER_EXCEEDED_MESSAGE_9011((short) 9011),

    /**
     * Broadcast when a market opens, closes, enters or leaves pre open or enters or leaves pre close. Transaction Code names which
     */
    MARKET_STATUS_MESSAGE_6511((short) 6511),

    /**
     * Broadcast when a market opens, closes, enters or leaves pre open or enters or leaves pre close. Transaction Code names which
     */
    MARKET_STATUS_MESSAGE_6521((short) 6521),

    /**
     * Broadcast when a market opens, closes, enters or leaves pre open or enters or leaves pre close. Transaction Code names which
     */
    MARKET_STATUS_MESSAGE_6522((short) 6522),

    /**
     * Broadcast when a market opens, closes, enters or leaves pre open or enters or leaves pre close. Transaction Code names which
     */
    MARKET_STATUS_MESSAGE_6531((short) 6531),

    /**
     * Broadcast when a market opens, closes, enters or leaves pre open or enters or leaves pre close. Transaction Code names which
     */
    MARKET_STATUS_MESSAGE_6551((short) 6551),

    /**
     * Broadcast when a market opens, closes, enters or leaves pre open or enters or leaves pre close. Transaction Code names which
     */
    MARKET_STATUS_MESSAGE_6571((short) 6571),

    /**
     * Broadcasts the last trade of each contract as a ticker
     */
    TICKER_AND_MARKET_INDEX_MESSAGE((short) 7202),

    /**
     * Broadcasts the best buy and sell orders and prices of a contract
     */
    MARKET_BY_ORDER_AND_MARKET_BY_PRICE_MESSAGE((short) 7200),

    /**
     * Broadcasts the best buy and sell prices for two contracts, and periodically for the contracts active during the day
     */
    ONLY_MARKET_BY_PRICE_MESSAGE_7208((short) 7208),

    /**
     * Broadcasts the best buy and sell prices for two contracts, and periodically for the contracts active during the day
     */
    ONLY_MARKET_BY_PRICE_MESSAGE_7343((short) 7343),

    /**
     * Broadcasts the market watch for five contracts in rotation
     */
    MARKET_WATCH_ROUND_ROBIN_MESSAGE((short) 7201),

    /**
     * Broadcasts the price details of an asset
     */
    CURRENCY_ASSETS_MESSAGE((short) 7213),

    /**
     * Broadcasts the five best buy and sell prices of an interest rate asset
     */
    INTEREST_RATE_ASSETS_MESSAGE((short) 7214),

    /**
     * Pulse sent when there has been no data on the broadcast circuit for a stipulated period, carrying no body beyond the header
     */
    CIRCUIT_CHECK_MESSAGE((short) 6541),

    /**
     * Broadcasts the best buy and sell prices of a spread combination
     */
    SPREAD_MARKET_BY_PRICE_DELTA_MESSAGE((short) 7211),

    /**
     * Broadcasts the open interest of each underlying asset
     */
    ASSET_OPEN_INTEREST_MESSAGE((short) 7130),

    /**
     * Broadcast when the interest rates or volatility of an asset change
     */
    ASSET_INTEREST_RATE_CHANGE_MESSAGE((short) 6503),

    /**
     * Broadcasts the trade execution bands for a set of contracts, periodically, and for negotiated large trades. Transaction Code names which
     */
    TRADE_EXECUTION_RANGE_MESSAGE_7220((short) 7220),

    /**
     * Broadcasts the trade execution bands for a set of contracts, periodically, and for negotiated large trades. Transaction Code names which
     */
    TRADE_EXECUTION_RANGE_MESSAGE_7221((short) 7221),

    /**
     * Broadcasts the trade execution bands for a set of contracts, periodically, and for negotiated large trades. Transaction Code names which
     */
    TRADE_EXECUTION_RANGE_MESSAGE_7342((short) 7342),

    /**
     * Broadcasts the market by aggregate figures for the exchange defined quantity or value points of a contract. Transaction Code names which
     */
    MARKET_BY_AGGREGATE_DELTA_MESSAGE_7215((short) 7215),

    /**
     * Broadcasts the market by aggregate figures for the exchange defined quantity or value points of a contract. Transaction Code names which
     */
    MARKET_BY_AGGREGATE_DELTA_MESSAGE_7216((short) 7216),

    /**
     * Broadcasts a change to the spread combination master, and periodically the combinations changed during the day
     */
    SPREAD_COMBINATION_MASTER_CHANGE_MESSAGE_7309((short) 7309),

    /**
     * Broadcasts a change to the spread combination master, and periodically the combinations changed during the day
     */
    SPREAD_COMBINATION_MASTER_CHANGE_MESSAGE_7341((short) 7341);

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
