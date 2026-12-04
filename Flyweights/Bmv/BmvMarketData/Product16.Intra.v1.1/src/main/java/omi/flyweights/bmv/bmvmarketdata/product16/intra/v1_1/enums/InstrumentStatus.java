package omi.flyweights.bmv.bmvmarketdata.product16.intra.v1_1.enums;

/**
 * See the table of Instrument Status Catalog on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentStatus {

    /**
     * Cancellation Of Offers
     */
    CANCELLATION_OF_OFFERS('C'),

    /**
     * Opening Auction
     */
    OPENING_AUCTION('A'),

    /**
     * Pre Opening
     */
    PRE_OPENING('P'),

    /**
     * Being Allocated
     */
    BEING_ALLOCATED('E'),

    /**
     * Auction Allocated
     */
    AUCTION_ALLOCATED('G'),

    /**
     * Auction Ended
     */
    AUCTION_ENDED('T'),

    /**
     * Continuous Trading
     */
    CONTINUOUS_TRADING('N'),

    /**
     * Breaking Auction Parameters
     */
    BREAKING_AUCTION_PARAMETERS('K'),

    /**
     * Continuous Auction Due To Stop Operating More Than 20 Working Days
     */
    CONTINUOUS_AUCTION_DUE_TO_STOP_OPERATING_MORE_THAN_20_WORKING_DAYS('M'),

    /**
     * Cleaving Auction
     */
    CLEAVING_AUCTION('U'),

    /**
     * Suspended Series
     */
    SUSPENDED_SERIES('O'),

    /**
     * Suspended Quotation
     */
    SUSPENDED_QUOTATION('V'),

    /**
     * Auction For Breach
     */
    AUCTION_FOR_BREACH('L'),

    /**
     * Withdrawal Of Orders On Continuous Auction
     */
    WITHDRAWAL_OF_ORDERS_ON_CONTINUOUS_AUCTION('I'),

    /**
     * Withdrawal Of Order On Intraday Auction
     */
    WITHDRAWAL_OF_ORDER_ON_INTRADAY_AUCTION('B'),

    /**
     * News Pending
     */
    NEWS_PENDING('W'),

    /**
     * Settlement Auction
     */
    SETTLEMENT_AUCTION('X'),

    /**
     * Extraordinary Settlement Auction
     */
    EXTRAORDINARY_SETTLEMENT_AUCTION('Y'),

    /**
     * Auction Total Of Ck Des
     */
    AUCTION_TOTAL_OF_CK_DES('R');

    private static final InstrumentStatus[] BY_WIRE = new InstrumentStatus[256];

    static {
        for (InstrumentStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InstrumentStatus(char wire) {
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
    public static InstrumentStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
