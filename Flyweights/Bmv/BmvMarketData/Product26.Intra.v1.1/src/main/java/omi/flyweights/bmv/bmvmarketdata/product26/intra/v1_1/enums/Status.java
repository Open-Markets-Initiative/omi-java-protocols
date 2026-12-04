package omi.flyweights.bmv.bmvmarketdata.product26.intra.v1_1.enums;

/**
 * New status of the instrument. See Catalogue of status changes. on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Status {

    /**
     * Bids Cancellation
     */
    BIDS_CANCELLATION('C'),

    /**
     * Opening Bidding Session
     */
    OPENING_BIDDING_SESSION('A'),

    /**
     * Pre Opening
     */
    PRE_OPENING('P'),

    /**
     * In Allotment
     */
    IN_ALLOTMENT('E'),

    /**
     * Assigned Bidding Session
     */
    ASSIGNED_BIDDING_SESSION('G'),

    /**
     * BMV: Ended Bidding Session; BIVA: Active instrument
     */
    ENDED_BIDDING_SESSION('T'),

    /**
     * Ongoing Trading
     */
    ONGOING_TRADING('N'),

    /**
     * Bidding Session Due To Parameters Breaking
     */
    BIDDING_SESSION_DUE_TO_PARAMETERS_BREAKING('K'),

    /**
     * Ongoing Bidding Session Due To Operations Ceasing For More Than 20 Business Days
     */
    ONGOING_BIDDING_SESSION_DUE_TO_OPERATIONS_CEASING_FOR_MORE_THAN_20_BUSINESS_DAYS('M'),

    /**
     * Demerger (Spin Off) Bidding Session
     */
    DEMERGER_BIDDING_SESSION('U'),

    /**
     * Suspended Series
     */
    SUSPENDED_SERIES('O'),

    /**
     * BMV: Suspended Listing; BIVA: Suspended instrument
     */
    SUSPENDED_LISTING('V'),

    /**
     * Bidding Session Due To Breach
     */
    BIDDING_SESSION_DUE_TO_BREACH('L'),

    /**
     * Withdrawal Of Orders In An Ongoing Bidding Session
     */
    WITHDRAWAL_OF_ORDERS_IN_AN_ONGOING_BIDDING_SESSION('I'),

    /**
     * Withdrawal Of Orders In Intraday Bidding Session
     */
    WITHDRAWAL_OF_ORDERS_IN_INTRADAY_BIDDING_SESSION('B'),

    /**
     * Awaitng News
     */
    AWAITING_NEWS('W'),

    /**
     * Settlement Bidding Session
     */
    SETTLEMENT_BIDDING_SESSION('X'),

    /**
     * Extraordinary Settlement Bidding Session
     */
    EXTRAORDINARY_SETTLEMENT_BIDDING_SESSION('Y'),

    /**
     * Ckdes Total Bidding Session
     */
    CKDES_TOTAL_BIDDING_SESSION('R');

    private static final Status[] BY_WIRE = new Status[256];

    static {
        for (Status value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Status(char wire) {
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
    public static Status get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
