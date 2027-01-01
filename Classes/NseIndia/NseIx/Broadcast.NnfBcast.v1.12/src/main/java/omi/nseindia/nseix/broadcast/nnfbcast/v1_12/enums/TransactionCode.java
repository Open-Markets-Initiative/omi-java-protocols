package omi.nseindia.nseix.broadcast.nnfbcast.v1_12.enums;

import java.util.Optional;

/**
 * Type of broadcast message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionCode {

    /**
     * Carries a general message broadcast to the trading terminals
     */
    BROADCAST_JOURNAL_VCT_MESSAGE((short) 6501, "Carries a general message broadcast to the trading terminals"),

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
     * Broadcasts a change to a participant
     */
    PARTICIPANT_MASTER_CHANGE_MESSAGE((short) 7306, "Broadcasts a change to a participant"),

    /**
     * Broadcasts the status of securities across markets, and in pre open
     */
    SECURITY_STATUS_CHANGE_MESSAGE_7320((short) 7320, "Broadcasts the status of securities across markets, and in pre open"),

    /**
     * Broadcasts the status of securities across markets, and in pre open
     */
    SECURITY_STATUS_CHANGE_MESSAGE_7210((short) 7210, "Broadcasts the status of securities across markets, and in pre open"),

    /**
     * Broadcast when a broker's turnover limit is about to exceed or has exceeded, or when the broker is reactivated
     */
    TURNOVER_EXCEEDED_MESSAGE_9010((short) 9010, "Broadcast when a broker's turnover limit is about to exceed or has exceeded, or when the broker is reactivated"),

    /**
     * Broadcast when a broker's turnover limit is about to exceed or has exceeded, or when the broker is reactivated
     */
    TURNOVER_EXCEEDED_MESSAGE_9011((short) 9011, "Broadcast when a broker's turnover limit is about to exceed or has exceeded, or when the broker is reactivated"),

    /**
     * Broadcast when a market opens, closes, enters or leaves pre open or enters or leaves pre close. Transaction Code names which
     */
    MARKET_STATUS_MESSAGE_6511((short) 6511, "Broadcast when a market opens, closes, enters or leaves pre open or enters or leaves pre close. Transaction Code names which"),

    /**
     * Broadcast when a market opens, closes, enters or leaves pre open or enters or leaves pre close. Transaction Code names which
     */
    MARKET_STATUS_MESSAGE_6521((short) 6521, "Broadcast when a market opens, closes, enters or leaves pre open or enters or leaves pre close. Transaction Code names which"),

    /**
     * Broadcast when a market opens, closes, enters or leaves pre open or enters or leaves pre close. Transaction Code names which
     */
    MARKET_STATUS_MESSAGE_6522((short) 6522, "Broadcast when a market opens, closes, enters or leaves pre open or enters or leaves pre close. Transaction Code names which"),

    /**
     * Broadcast when a market opens, closes, enters or leaves pre open or enters or leaves pre close. Transaction Code names which
     */
    MARKET_STATUS_MESSAGE_6531((short) 6531, "Broadcast when a market opens, closes, enters or leaves pre open or enters or leaves pre close. Transaction Code names which"),

    /**
     * Broadcast when a market opens, closes, enters or leaves pre open or enters or leaves pre close. Transaction Code names which
     */
    MARKET_STATUS_MESSAGE_6551((short) 6551, "Broadcast when a market opens, closes, enters or leaves pre open or enters or leaves pre close. Transaction Code names which"),

    /**
     * Broadcast when a market opens, closes, enters or leaves pre open or enters or leaves pre close. Transaction Code names which
     */
    MARKET_STATUS_MESSAGE_6571((short) 6571, "Broadcast when a market opens, closes, enters or leaves pre open or enters or leaves pre close. Transaction Code names which"),

    /**
     * Broadcasts the last trade of each contract as a ticker
     */
    TICKER_AND_MARKET_INDEX_MESSAGE((short) 7202, "Broadcasts the last trade of each contract as a ticker"),

    /**
     * Broadcasts the best buy and sell orders and prices of a contract
     */
    MARKET_BY_ORDER_AND_MARKET_BY_PRICE_MESSAGE((short) 7200, "Broadcasts the best buy and sell orders and prices of a contract"),

    /**
     * Broadcasts the best buy and sell prices for two contracts, and periodically for the contracts active during the day
     */
    ONLY_MARKET_BY_PRICE_MESSAGE_7208((short) 7208, "Broadcasts the best buy and sell prices for two contracts, and periodically for the contracts active during the day"),

    /**
     * Broadcasts the best buy and sell prices for two contracts, and periodically for the contracts active during the day
     */
    ONLY_MARKET_BY_PRICE_MESSAGE_7343((short) 7343, "Broadcasts the best buy and sell prices for two contracts, and periodically for the contracts active during the day"),

    /**
     * Broadcasts the market watch for five contracts in rotation
     */
    MARKET_WATCH_ROUND_ROBIN_MESSAGE((short) 7201, "Broadcasts the market watch for five contracts in rotation"),

    /**
     * Broadcasts the price details of an asset
     */
    CURRENCY_ASSETS_MESSAGE((short) 7213, "Broadcasts the price details of an asset"),

    /**
     * Broadcasts the five best buy and sell prices of an interest rate asset
     */
    INTEREST_RATE_ASSETS_MESSAGE((short) 7214, "Broadcasts the five best buy and sell prices of an interest rate asset"),

    /**
     * Pulse sent when there has been no data on the broadcast circuit for a stipulated period, carrying no body beyond the header
     */
    CIRCUIT_CHECK_MESSAGE((short) 6541, "Pulse sent when there has been no data on the broadcast circuit for a stipulated period, carrying no body beyond the header"),

    /**
     * Broadcasts the best buy and sell prices of a spread combination
     */
    SPREAD_MARKET_BY_PRICE_DELTA_MESSAGE((short) 7211, "Broadcasts the best buy and sell prices of a spread combination"),

    /**
     * Broadcasts the open interest of each underlying asset
     */
    ASSET_OPEN_INTEREST_MESSAGE((short) 7130, "Broadcasts the open interest of each underlying asset"),

    /**
     * Broadcast when the interest rates or volatility of an asset change
     */
    ASSET_INTEREST_RATE_CHANGE_MESSAGE((short) 6503, "Broadcast when the interest rates or volatility of an asset change"),

    /**
     * Broadcasts the trade execution bands for a set of contracts, periodically, and for negotiated large trades. Transaction Code names which
     */
    TRADE_EXECUTION_RANGE_MESSAGE_7220((short) 7220, "Broadcasts the trade execution bands for a set of contracts, periodically, and for negotiated large trades. Transaction Code names which"),

    /**
     * Broadcasts the trade execution bands for a set of contracts, periodically, and for negotiated large trades. Transaction Code names which
     */
    TRADE_EXECUTION_RANGE_MESSAGE_7221((short) 7221, "Broadcasts the trade execution bands for a set of contracts, periodically, and for negotiated large trades. Transaction Code names which"),

    /**
     * Broadcasts the trade execution bands for a set of contracts, periodically, and for negotiated large trades. Transaction Code names which
     */
    TRADE_EXECUTION_RANGE_MESSAGE_7342((short) 7342, "Broadcasts the trade execution bands for a set of contracts, periodically, and for negotiated large trades. Transaction Code names which"),

    /**
     * Broadcasts the market by aggregate figures for the exchange defined quantity or value points of a contract. Transaction Code names which
     */
    MARKET_BY_AGGREGATE_DELTA_MESSAGE_7215((short) 7215, "Broadcasts the market by aggregate figures for the exchange defined quantity or value points of a contract. Transaction Code names which"),

    /**
     * Broadcasts the market by aggregate figures for the exchange defined quantity or value points of a contract. Transaction Code names which
     */
    MARKET_BY_AGGREGATE_DELTA_MESSAGE_7216((short) 7216, "Broadcasts the market by aggregate figures for the exchange defined quantity or value points of a contract. Transaction Code names which"),

    /**
     * Broadcasts a change to the spread combination master, and periodically the combinations changed during the day
     */
    SPREAD_COMBINATION_MASTER_CHANGE_MESSAGE_7309((short) 7309, "Broadcasts a change to the spread combination master, and periodically the combinations changed during the day"),

    /**
     * Broadcasts a change to the spread combination master, and periodically the combinations changed during the day
     */
    SPREAD_COMBINATION_MASTER_CHANGE_MESSAGE_7341((short) 7341, "Broadcasts a change to the spread combination master, and periodically the combinations changed during the day");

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
            case 6501 -> Optional.of(BROADCAST_JOURNAL_VCT_MESSAGE);
            case 7305 -> Optional.of(SECURITY_MASTER_CHANGE_MESSAGE_7305);
            case 7340 -> Optional.of(SECURITY_MASTER_CHANGE_MESSAGE_7340);
            case 7324 -> Optional.of(INSTRUMENT_MASTER_CHANGE_MESSAGE);
            case 7306 -> Optional.of(PARTICIPANT_MASTER_CHANGE_MESSAGE);
            case 7320 -> Optional.of(SECURITY_STATUS_CHANGE_MESSAGE_7320);
            case 7210 -> Optional.of(SECURITY_STATUS_CHANGE_MESSAGE_7210);
            case 9010 -> Optional.of(TURNOVER_EXCEEDED_MESSAGE_9010);
            case 9011 -> Optional.of(TURNOVER_EXCEEDED_MESSAGE_9011);
            case 6511 -> Optional.of(MARKET_STATUS_MESSAGE_6511);
            case 6521 -> Optional.of(MARKET_STATUS_MESSAGE_6521);
            case 6522 -> Optional.of(MARKET_STATUS_MESSAGE_6522);
            case 6531 -> Optional.of(MARKET_STATUS_MESSAGE_6531);
            case 6551 -> Optional.of(MARKET_STATUS_MESSAGE_6551);
            case 6571 -> Optional.of(MARKET_STATUS_MESSAGE_6571);
            case 7202 -> Optional.of(TICKER_AND_MARKET_INDEX_MESSAGE);
            case 7200 -> Optional.of(MARKET_BY_ORDER_AND_MARKET_BY_PRICE_MESSAGE);
            case 7208 -> Optional.of(ONLY_MARKET_BY_PRICE_MESSAGE_7208);
            case 7343 -> Optional.of(ONLY_MARKET_BY_PRICE_MESSAGE_7343);
            case 7201 -> Optional.of(MARKET_WATCH_ROUND_ROBIN_MESSAGE);
            case 7213 -> Optional.of(CURRENCY_ASSETS_MESSAGE);
            case 7214 -> Optional.of(INTEREST_RATE_ASSETS_MESSAGE);
            case 6541 -> Optional.of(CIRCUIT_CHECK_MESSAGE);
            case 7211 -> Optional.of(SPREAD_MARKET_BY_PRICE_DELTA_MESSAGE);
            case 7130 -> Optional.of(ASSET_OPEN_INTEREST_MESSAGE);
            case 6503 -> Optional.of(ASSET_INTEREST_RATE_CHANGE_MESSAGE);
            case 7220 -> Optional.of(TRADE_EXECUTION_RANGE_MESSAGE_7220);
            case 7221 -> Optional.of(TRADE_EXECUTION_RANGE_MESSAGE_7221);
            case 7342 -> Optional.of(TRADE_EXECUTION_RANGE_MESSAGE_7342);
            case 7215 -> Optional.of(MARKET_BY_AGGREGATE_DELTA_MESSAGE_7215);
            case 7216 -> Optional.of(MARKET_BY_AGGREGATE_DELTA_MESSAGE_7216);
            case 7309 -> Optional.of(SPREAD_COMBINATION_MASTER_CHANGE_MESSAGE_7309);
            case 7341 -> Optional.of(SPREAD_COMBINATION_MASTER_CHANGE_MESSAGE_7341);
            default -> Optional.empty();
        };
    }
}
