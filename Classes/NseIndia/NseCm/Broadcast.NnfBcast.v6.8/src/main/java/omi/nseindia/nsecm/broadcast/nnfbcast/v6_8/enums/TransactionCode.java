package omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.enums;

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
     * Sent whenever a parameter of any security is changed
     */
    SECURITY_MASTER_CHANGE_MESSAGE((short) 18720, "Sent whenever a parameter of any security is changed"),

    /**
     * Sent whenever there is any participant change
     */
    PARTICIPANT_MASTER_CHANGE_MESSAGE((short) 7306, "Sent whenever there is any participant change"),

    /**
     * Sent whenever the status of any security changes
     */
    SECURITY_STATUS_CHANGE_MESSAGE((short) 18130, "Sent whenever the status of any security changes"),

    /**
     * Sent whenever the status of any security changes during the preopen session
     */
    SECURITY_STATUS_CHANGE_PREOPEN_MESSAGE((short) 18707, "Sent whenever the status of any security changes during the preopen session"),

    /**
     * Sent when a broker turnover is about to exceed or has already exceeded the limit, deactivating the broker
     */
    TURNOVER_EXCEEDED_MESSAGE((short) 9010, "Sent when a broker turnover is about to exceed or has already exceeded the limit, deactivating the broker"),

    /**
     * Sent when a broker is reactivated after being deactivated
     */
    BROKER_REACTIVATED_MESSAGE((short) 9011, "Sent when a broker is reactivated after being deactivated"),

    /**
     * Sent whenever there is any auction related activity, including a change in the auction market by order
     */
    AUCTION_INQUIRY_MESSAGE((short) 18700, "Sent whenever there is any auction related activity, including a change in the auction market by order"),

    /**
     * Sent when the status of an auction changes
     */
    AUCTION_STATUS_CHANGE_MESSAGE((short) 6581, "Sent when the status of an auction changes"),

    /**
     * Sent when the market is preopened.
     */
    PREOPEN_SHUTDOWN_MESSAGE((short) 6531, "Sent when the market is preopened."),

    /**
     * Sent when market orders restriction starts during the preopen session.
     */
    PREOPEN_MARKET_ORDER_RESTRICTED_MESSAGE((short) 6664, "Sent when market orders restriction starts during the preopen session."),

    /**
     * Sent when the preopen period ends.
     */
    NORMAL_MARKET_PREOPEN_ENDED_MESSAGE((short) 6571, "Sent when the preopen period ends."),

    /**
     * Sent when the market is opened.
     */
    MARKET_OPEN_MESSAGE((short) 6511, "Sent when the market is opened."),

    /**
     * Sent when the normal market has closed for securities participating in the closing auction session.
     */
    CTS_CLOSE_FOR_CAS_MESSAGE((short) 6651, "Sent when the normal market has closed for securities participating in the closing auction session."),

    /**
     * Sent when the price band of securities is revised for the Closing Auction Session.
     */
    REVISED_PRICE_BAND_COMPLETED_MESSAGE((short) 6652, "Sent when the price band of securities is revised for the Closing Auction Session."),

    /**
     * Sent when the closing auction session has started.
     */
    CAS_START_MESSAGE((short) 6653, "Sent when the closing auction session has started."),

    /**
     * Sent when market orders restriction starts during the closing auction session.
     */
    MARKET_ORDER_RESTRICTED_MESSAGE((short) 6654, "Sent when market orders restriction starts during the closing auction session."),

    /**
     * Sent when the closing auction session has ended.
     */
    CAS_END_MESSAGE((short) 6655, "Sent when the closing auction session has ended."),

    /**
     * Sent when the market is closed.
     */
    MARKET_CLOSE_MESSAGE((short) 6521, "Sent when the market is closed."),

    /**
     * Sent when the closing session is opened.
     */
    CLOSING_START_MESSAGE((short) 6583, "Sent when the closing session is opened."),

    /**
     * Sent when the closing session is closed.
     */
    CLOSING_END_MESSAGE((short) 6584, "Sent when the closing session is closed."),

    /**
     * Carries a security level trading or market status change
     */
    SYMBOL_STATUS_CHANGE_ACTION_MESSAGE((short) 7764, "Carries a security level trading or market status change"),

    /**
     * Carries ticker and market index information
     */
    TICKER_AND_MARKET_INDEX_MESSAGE((short) 18703, "Carries ticker and market index information"),

    /**
     * Carries the best buy orders and the best sell orders of a security
     */
    MARKET_BY_ORDER_AND_MARKET_BY_PRICE_MESSAGE((short) 7200, "Carries the best buy orders and the best sell orders of a security"),

    /**
     * Carries the best buy and sell prices of a security without the order level detail
     */
    ONLY_MARKET_BY_PRICE_MESSAGE((short) 7208, "Carries the best buy and sell prices of a security without the order level detail"),

    /**
     * Carries the best buy and sell order, their quantities and the last trade price
     */
    MARKET_WATCH_ROUND_ROBIN_MESSAGE((short) 7201, "Carries the best buy and sell order, their quantities and the last trade price"),

    /**
     * Carries Call Auction 2 market data during the preopen session
     */
    CALL_AUCTION_MARKET_BY_PRICE_MESSAGE((short) 7214, "Carries Call Auction 2 market data during the preopen session"),

    /**
     * Carries the market watch data for the Call Auction market
     */
    CALL_AUCTION_MARKET_WATCH_MESSAGE((short) 7215, "Carries the market watch data for the Call Auction market"),

    /**
     * Carries the open price of a security when the market opens. The document states this transaction code is not sent by the exchange
     */
    SECURITY_OPEN_PRICE_MESSAGE((short) 6013, "Carries the open price of a security when the market opens. The document states this transaction code is not sent by the exchange"),

    /**
     * Pulse sent when there has been no data on the broadcast circuit for a stipulated period, carrying no body beyond the header
     */
    CIRCUIT_CHECK_MESSAGE((short) 6541, "Pulse sent when there has been no data on the broadcast circuit for a stipulated period, carrying no body beyond the header"),

    /**
     * Carries the multiple index broadcast
     */
    INDICES_MESSAGE((short) 7207, "Carries the multiple index broadcast"),

    /**
     * BCAST_INDICATIVE_CTS_INDICES: carries the indicative CTS VWAP index, computed from the constituents' volume weighted average prices during the last 30 minutes of the Continuous Trading Session
     */
    INDICATIVE_CTS_INDICES_MESSAGE((short) 8207, "BCAST_INDICATIVE_CTS_INDICES: carries the indicative CTS VWAP index, computed from the constituents' volume weighted average prices during the last 30 minutes of the Continuous Trading Session"),

    /**
     * BCAST_INDICATIVE_CAS_INDICES: carries the indicative CAS index, computed from the Indicative Equilibrium Price of CAS enabled securities during the Closing Auction Session
     */
    INDICATIVE_CAS_INDICES_MESSAGE((short) 9207, "BCAST_INDICATIVE_CAS_INDICES: carries the indicative CAS index, computed from the Indicative Equilibrium Price of CAS enabled securities during the Closing Auction Session"),

    /**
     * Carries the multiple index broadcast for India VIX
     */
    INDICES_VIX_MESSAGE((short) 7216, "Carries the multiple index broadcast for India VIX"),

    /**
     * Carries the index values of seventeen industry indices with their names
     */
    INDUSTRY_INDICES_MESSAGE((short) 7203, "Carries the index values of seventeen industry indices with their names"),

    /**
     * Carries the buyback information running on that day, broadcast every hour from market open until market close
     */
    BUY_BACK_MESSAGE((short) 18708, "Carries the buyback information running on that day, broadcast every hour from market open until market close"),

    /**
     * Carries order cancellation statistics during the Special Preopen Session order collection period
     */
    CALL_AUCTION_ORDER_CANCEL_UPDATE_MESSAGE((short) 7210, "Carries order cancellation statistics during the Special Preopen Session order collection period"),

    /**
     * Sent for CAS enabled securities at the conclusion of the continuous trading session and before the CAS session starts
     */
    CAS_REFERENCE_PRICE_MESSAGE((short) 7338, "Sent for CAS enabled securities at the conclusion of the continuous trading session and before the CAS session starts"),

    /**
     * Sent when any global operating parameter or the status of a market is changed
     */
    SYSTEM_INFORMATION_BROADCAST_MESSAGE((short) 7206, "Sent when any global operating parameter or the status of a market is changed");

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
            case 18720 -> Optional.of(SECURITY_MASTER_CHANGE_MESSAGE);
            case 7306 -> Optional.of(PARTICIPANT_MASTER_CHANGE_MESSAGE);
            case 18130 -> Optional.of(SECURITY_STATUS_CHANGE_MESSAGE);
            case 18707 -> Optional.of(SECURITY_STATUS_CHANGE_PREOPEN_MESSAGE);
            case 9010 -> Optional.of(TURNOVER_EXCEEDED_MESSAGE);
            case 9011 -> Optional.of(BROKER_REACTIVATED_MESSAGE);
            case 18700 -> Optional.of(AUCTION_INQUIRY_MESSAGE);
            case 6581 -> Optional.of(AUCTION_STATUS_CHANGE_MESSAGE);
            case 6531 -> Optional.of(PREOPEN_SHUTDOWN_MESSAGE);
            case 6664 -> Optional.of(PREOPEN_MARKET_ORDER_RESTRICTED_MESSAGE);
            case 6571 -> Optional.of(NORMAL_MARKET_PREOPEN_ENDED_MESSAGE);
            case 6511 -> Optional.of(MARKET_OPEN_MESSAGE);
            case 6651 -> Optional.of(CTS_CLOSE_FOR_CAS_MESSAGE);
            case 6652 -> Optional.of(REVISED_PRICE_BAND_COMPLETED_MESSAGE);
            case 6653 -> Optional.of(CAS_START_MESSAGE);
            case 6654 -> Optional.of(MARKET_ORDER_RESTRICTED_MESSAGE);
            case 6655 -> Optional.of(CAS_END_MESSAGE);
            case 6521 -> Optional.of(MARKET_CLOSE_MESSAGE);
            case 6583 -> Optional.of(CLOSING_START_MESSAGE);
            case 6584 -> Optional.of(CLOSING_END_MESSAGE);
            case 7764 -> Optional.of(SYMBOL_STATUS_CHANGE_ACTION_MESSAGE);
            case 18703 -> Optional.of(TICKER_AND_MARKET_INDEX_MESSAGE);
            case 7200 -> Optional.of(MARKET_BY_ORDER_AND_MARKET_BY_PRICE_MESSAGE);
            case 7208 -> Optional.of(ONLY_MARKET_BY_PRICE_MESSAGE);
            case 7201 -> Optional.of(MARKET_WATCH_ROUND_ROBIN_MESSAGE);
            case 7214 -> Optional.of(CALL_AUCTION_MARKET_BY_PRICE_MESSAGE);
            case 7215 -> Optional.of(CALL_AUCTION_MARKET_WATCH_MESSAGE);
            case 6013 -> Optional.of(SECURITY_OPEN_PRICE_MESSAGE);
            case 6541 -> Optional.of(CIRCUIT_CHECK_MESSAGE);
            case 7207 -> Optional.of(INDICES_MESSAGE);
            case 8207 -> Optional.of(INDICATIVE_CTS_INDICES_MESSAGE);
            case 9207 -> Optional.of(INDICATIVE_CAS_INDICES_MESSAGE);
            case 7216 -> Optional.of(INDICES_VIX_MESSAGE);
            case 7203 -> Optional.of(INDUSTRY_INDICES_MESSAGE);
            case 18708 -> Optional.of(BUY_BACK_MESSAGE);
            case 7210 -> Optional.of(CALL_AUCTION_ORDER_CANCEL_UPDATE_MESSAGE);
            case 7338 -> Optional.of(CAS_REFERENCE_PRICE_MESSAGE);
            case 7206 -> Optional.of(SYSTEM_INFORMATION_BROADCAST_MESSAGE);
            default -> Optional.empty();
        };
    }
}
