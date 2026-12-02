package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums;

/**
 * Trade type of the amended/cancelled trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AmendedTradeType {

    /**
     * Market
     */
    MARKET('M'),

    /**
     * Cancellation
     */
    CANCELLATION('X'),

    /**
     * Trade Amendment
     */
    TRADE_AMENDMENT('T'),

    /**
     * Block Trade
     */
    BLOCK_TRADE('H'),

    /**
     * Communicated Application
     */
    COMMUNICATED_APPLICATION('1'),

    /**
     * Authorised Application Trades
     */
    AUTHORISED_APPLICATION_TRADES('2'),

    /**
     * Authorised Application Corporate Interest
     */
    AUTHORISED_APPLICATION_CORPORATE_INTEREST('3'),

    /**
     * Authorised Application Execution Of Contracts
     */
    AUTHORISED_APPLICATION_EXECUTION_OF_CONTRACTS('4'),

    /**
     * Authorised Application Other Causes
     */
    AUTHORISED_APPLICATION_OTHER_CAUSES('5'),

    /**
     * Validation Communicated
     */
    VALIDATION_COMMUNICATED('6'),

    /**
     * Authorised validation (trades)
     */
    AUTHORISED_VALIDATION_TRADES('7'),

    /**
     * Authorised validation (corporate interest)
     */
    AUTHORISED_VALIDATION_CORPORATE_INTEREST('8'),

    /**
     * Authorised validation (execution of contracts)
     */
    AUTHORISED_VALIDATION_EXECUTION_OF_CONTRACTS('9'),

    /**
     * Authorised validation (other causes)
     */
    AUTHORISED_VALIDATION_OTHER_CAUSES('0'),

    /**
     * Transaction between members (communicated)
     */
    TRANSACTION_BETWEEN_MEMBERS_COMMUNICATED('A'),

    /**
     * Transaction between members (trades)
     */
    TRANSACTION_BETWEEN_MEMBERS_TRADES('B'),

    /**
     * Transaction between members (corporate interest)
     */
    TRANSACTION_BETWEEN_MEMBERS_CORPORATE_INTEREST('C'),

    /**
     * Transaction between members (execution of contracts)
     */
    TRANSACTION_BETWEEN_MEMBERS_EXECUTION_OF_CONTRACTS('F'),

    /**
     * Transaction between members (other causes)
     */
    TRANSACTION_BETWEEN_MEMBERS_OTHER_CAUSES('G'),

    /**
     * Application to cater for a linked position
     */
    APPLICATION_TO_CATER_FOR_A_LINKED_POSITION('I'),

    /**
     * Transaction to cater for a linked position
     */
    TRANSACTION_TO_CATER_FOR_A_LINKED_POSITION('J'),

    /**
     * Transaction of exercise of options
     */
    TRANSACTION_OF_EXERCISE_OF_OPTIONS('E'),

    /**
     * Public share bid offer type transaction
     */
    PUBLIC_SHARE_BID_OFFER_TYPE_TRANSACTION('N'),

    /**
     * Public share Ask offer type transaction
     */
    PUBLIC_SHARE_ASK_OFFER_TYPE_TRANSACTION('O'),

    /**
     * Public share subscription offer type transaction
     */
    PUBLIC_SHARE_SUBSCRIPTION_OFFER_TYPE_TRANSACTION('P'),

    /**
     * Special trades delta type
     */
    SPECIAL_TRADES_DELTA_TYPE('L'),

    /**
     * Net asset value special trade D+1
     */
    NET_ASSET_VALUE_SPECIAL_TRADE_D_PLUS_1('a'),

    /**
     * Net asset value special trade D+2
     */
    NET_ASSET_VALUE_SPECIAL_TRADE_D_PLUS_2('b'),

    /**
     * Net asset value special trade D+3
     */
    NET_ASSET_VALUE_SPECIAL_TRADE_D_PLUS_3('c'),

    /**
     * Application (without CCP)
     */
    APPLICATION_WITHOUT_CCP('D'),

    /**
     * Transaction (without CCP)
     */
    TRANSACTION_WITHOUT_CCP('K'),

    /**
     * Investment Fund D + 1
     */
    INVESTMENT_FUND_D_PLUS_1('d'),

    /**
     * Investment Fund D + 2
     */
    INVESTMENT_FUND_D_PLUS_2('e'),

    /**
     * Investment Fund D + 3
     */
    INVESTMENT_FUND_D_PLUS_3('f'),

    /**
     * VWAP
     */
    VWAP('W');

    private static final AmendedTradeType[] BY_WIRE = new AmendedTradeType[256];

    static {
        for (AmendedTradeType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AmendedTradeType(char wire) {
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
    public static AmendedTradeType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
