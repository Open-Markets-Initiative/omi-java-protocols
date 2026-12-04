package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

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
     * Block Trade
     */
    BLOCK_TRADE('K'),

    /**
     * Cancellation
     */
    CANCELLATION('X'),

    /**
     * Trade Amendment
     */
    TRADE_AMENDMENT('T'),

    /**
     * Application
     */
    APPLICATION('Q'),

    /**
     * Block Trade With Settlement Date Equal To Session Date
     */
    BLOCK_TRADE_WITH_SETTLEMENT_DATE_EQUAL_TO_SESSION_DATE('A'),

    /**
     * Application With Settlement Date Equal To Session Date
     */
    APPLICATION_WITH_SETTLEMENT_DATE_EQUAL_TO_SESSION_DATE('B'),

    /**
     * Repo Block Trade
     */
    REPO_BLOCK_TRADE('C'),

    /**
     * Repo Application
     */
    REPO_APPLICATION('D'),

    /**
     * Repo Block Trade With Start Date Equal To Session Date
     */
    REPO_BLOCK_TRADE_WITH_START_DATE_EQUAL_TO_SESSION_DATE('E'),

    /**
     * Repo Application With Start Date Equal To Session Date
     */
    REPO_APPLICATION_WITH_START_DATE_EQUAL_TO_SESSION_DATE('F'),

    /**
     * Rfq
     */
    RFQ('3');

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
