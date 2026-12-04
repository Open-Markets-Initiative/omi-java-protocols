package omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums;

/**
 * When OrdStatus = 4/8 it contains the reason for Cancellation/Reject. When OrdStatus # 4/8 it may contain additional information on the status of the order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrdRejReason2 {

    /**
     * By Trader
     */
    BY_TRADER('1'),

    /**
     * By Supervisor
     */
    BY_SUPERVISOR('3'),

    /**
     * Volume Modification Incorrect New Volume Total Volume Filled
     */
    VOLUME_MODIFICATION_INCORRECT_NEW_VOLUME_TOTAL_VOLUME_FILLED('4'),

    /**
     * Not Executed Immediately
     */
    NOT_EXECUTED_IMMEDIATELY('5'),

    /**
     * Security Not Current Or Not Tradeable For This Member
     */
    SECURITY_NOT_CURRENT_OR_NOT_TRADEABLE_FOR_THIS_MEMBER('6'),

    /**
     * By Limits
     */
    BY_LIMITS('7'),

    /**
     * Cancelled By Market Status
     */
    CANCELLED_BY_MARKET_STATUS('8'),

    /**
     * Invalid Data
     */
    INVALID_DATA('9'),

    /**
     * Price Filters
     */
    PRICE_FILTERS('B'),

    /**
     * Volume Filters
     */
    VOLUME_FILTERS('C'),

    /**
     * Clearing Member Status
     */
    CLEARING_MEMBER_STATUS('D'),

    /**
     * Disconnection Of The Client Application
     */
    DISCONNECTION_OF_THE_CLIENT_APPLICATION('E'),

    /**
     * Quote Parameters Missing
     */
    QUOTE_PARAMETERS_MISSING('F'),

    /**
     * By Permissions
     */
    BY_PERMISSIONS('G'),

    /**
     * Quote Or Cl Ord Id Incorrect
     */
    QUOTE_OR_CL_ORD_ID_INCORRECT('H'),

    /**
     * Delta Protection Number Of Contracts
     */
    DELTA_PROTECTION_NUMBER_OF_CONTRACTS('I'),

    /**
     * Delta Protection Maximum Absolute Delta
     */
    DELTA_PROTECTION_MAXIMUM_ABSOLUTE_DELTA('J'),

    /**
     * Delta Protection Máximum Accumulate Delta
     */
    DELTA_PROTECTION_MXIMUM_ACCUMULATE_DELTA('K'),

    /**
     * By Volatility Auction Filters
     */
    BY_VOLATILITY_AUCTION_FILTERS('O'),

    /**
     * Quote Cancelled By Substitution
     */
    QUOTE_CANCELLED_BY_SUBSTITUTION('Q'),

    /**
     * Not Prices For Processing The Order
     */
    NOT_PRICES_FOR_PROCESSING_THE_ORDER('W'),

    /**
     * By End Of Validity Of The Order
     */
    BY_END_OF_VALIDITY_OF_THE_ORDER('X'),

    /**
     * Other
     */
    OTHER('Z'),

    /**
     * By Minimum Trading Volume
     */
    BY_MINIMUM_TRADING_VOLUME('b'),

    /**
     * Price Not According To The Size Typology
     */
    PRICE_NOT_ACCORDING_TO_THE_SIZE_TYPOLOGY('c'),

    /**
     * The Order Volumemust Be A Multiple Of The Trading Lot Size
     */
    THE_ORDER_VOLUMEMUST_BE_A_MULTIPLE_OF_THE_TRADING_LOT_SIZE('d'),

    /**
     * Order Rejected For Triggering Auction
     */
    ORDER_REJECTED_FOR_TRIGGERING_AUCTION('e'),

    /**
     * Incorrect Price Or Triggered Price
     */
    INCORRECT_PRICE_OR_TRIGGERED_PRICE('g'),

    /**
     * Incorrect Volume
     */
    INCORRECT_VOLUME('h'),

    /**
     * Incorrect Date
     */
    INCORRECT_DATE('i'),

    /**
     * By Contract Status
     */
    BY_CONTRACT_STATUS('k'),

    /**
     * By Intraday Futures Trading Limit
     */
    BY_INTRADAY_FUTURES_TRADING_LIMIT('l'),

    /**
     * Kill Button
     */
    KILL_BUTTON('m'),

    /**
     * By Hft Filter Limit Maximum Number Of Contracts Matched
     */
    BY_HFT_FILTER_LIMIT_MAXIMUM_NUMBER_OF_CONTRACTS_MATCHED('n'),

    /**
     * By Self Match Prevention
     */
    BY_SELF_MATCH_PREVENTION('o'),

    /**
     * Auction Price Order Cancelled At The End Of The Auction
     */
    AUCTION_PRICE_ORDER_CANCELLED_AT_THE_END_OF_THE_AUCTION('p'),

    /**
     * Invalid Ork Fields
     */
    INVALID_ORK_FIELDS('x'),

    /**
     * Priority change due to change in price
     */
    PRIORITY_CHANGE_DUE_TO_CHANGE_IN_PRICE('L'),

    /**
     * Priority change due to volume increase
     */
    PRIORITY_CHANGE_DUE_TO_VOLUME_INCREASE('M'),

    /**
     * Priority change due to new Client/Account/Capacity
     */
    PRIORITY_CHANGE_DUE_TO_NEW_CLIENT_ACCOUNT_CAPACITY('N'),

    /**
     * Priority change due to both price change and volume increase
     */
    PRIORITY_CHANGE_DUE_TO_BOTH_PRICE_CHANGE_AND_VOLUME_INCREASE('P'),

    /**
     * Priority change due to both price and client/account
     */
    PRIORITY_CHANGE_DUE_TO_BOTH_PRICE_AND_CLIENT_ACCOUNT('R'),

    /**
     * Priority change due to both volume increase and client/account
     */
    PRIORITY_CHANGE_DUE_TO_BOTH_VOLUME_INCREASE_AND_CLIENT_ACCOUNT('S'),

    /**
     * Modification without priority change
     */
    MODIFICATION_WITHOUT_PRIORITY_CHANGE('T'),

    /**
     * Stop order triggered, at-the-close order activation
     */
    STOP_ORDER_TRIGGERED_AT_THE_CLOSE_ORDER_ACTIVATION('U'),

    /**
     * Not a member of pit
     */
    NOT_A_MEMBER_OF_PIT('V'),

    /**
     * New volume shown
     */
    NEW_VOLUME_SHOWN('Y'),

    /**
     * Not executed due to exceded Volume Cap
     */
    NOT_EXECUTED_DUE_TO_EXCEDED_VOLUME_CAP('q');

    private static final OrdRejReason2[] BY_WIRE = new OrdRejReason2[256];

    static {
        for (OrdRejReason2 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrdRejReason2(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static OrdRejReason2 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
