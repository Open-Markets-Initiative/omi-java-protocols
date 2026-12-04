package omi.bmv.bmvmarketdata.product26.intra.v1_1.enums;

import java.util.Optional;

/**
 * New status of the instrument. See Catalogue of status changes. on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Status {

    /**
     * Bids Cancellation
     */
    BIDS_CANCELLATION('C', "Bids Cancellation"),

    /**
     * Opening Bidding Session
     */
    OPENING_BIDDING_SESSION('A', "Opening Bidding Session"),

    /**
     * Pre Opening
     */
    PRE_OPENING('P', "Pre Opening"),

    /**
     * In Allotment
     */
    IN_ALLOTMENT('E', "In Allotment"),

    /**
     * Assigned Bidding Session
     */
    ASSIGNED_BIDDING_SESSION('G', "Assigned Bidding Session"),

    /**
     * BMV: Ended Bidding Session; BIVA: Active instrument
     */
    ENDED_BIDDING_SESSION('T', "BMV: Ended Bidding Session; BIVA: Active instrument"),

    /**
     * Ongoing Trading
     */
    ONGOING_TRADING('N', "Ongoing Trading"),

    /**
     * Bidding Session Due To Parameters Breaking
     */
    BIDDING_SESSION_DUE_TO_PARAMETERS_BREAKING('K', "Bidding Session Due To Parameters Breaking"),

    /**
     * Ongoing Bidding Session Due To Operations Ceasing For More Than 20 Business Days
     */
    ONGOING_BIDDING_SESSION_DUE_TO_OPERATIONS_CEASING_FOR_MORE_THAN_20_BUSINESS_DAYS('M', "Ongoing Bidding Session Due To Operations Ceasing For More Than 20 Business Days"),

    /**
     * Demerger (Spin Off) Bidding Session
     */
    DEMERGER_BIDDING_SESSION('U', "Demerger (Spin Off) Bidding Session"),

    /**
     * Suspended Series
     */
    SUSPENDED_SERIES('O', "Suspended Series"),

    /**
     * BMV: Suspended Listing; BIVA: Suspended instrument
     */
    SUSPENDED_LISTING('V', "BMV: Suspended Listing; BIVA: Suspended instrument"),

    /**
     * Bidding Session Due To Breach
     */
    BIDDING_SESSION_DUE_TO_BREACH('L', "Bidding Session Due To Breach"),

    /**
     * Withdrawal Of Orders In An Ongoing Bidding Session
     */
    WITHDRAWAL_OF_ORDERS_IN_AN_ONGOING_BIDDING_SESSION('I', "Withdrawal Of Orders In An Ongoing Bidding Session"),

    /**
     * Withdrawal Of Orders In Intraday Bidding Session
     */
    WITHDRAWAL_OF_ORDERS_IN_INTRADAY_BIDDING_SESSION('B', "Withdrawal Of Orders In Intraday Bidding Session"),

    /**
     * Awaitng News
     */
    AWAITING_NEWS('W', "Awaitng News"),

    /**
     * Settlement Bidding Session
     */
    SETTLEMENT_BIDDING_SESSION('X', "Settlement Bidding Session"),

    /**
     * Extraordinary Settlement Bidding Session
     */
    EXTRAORDINARY_SETTLEMENT_BIDDING_SESSION('Y', "Extraordinary Settlement Bidding Session"),

    /**
     * Ckdes Total Bidding Session
     */
    CKDES_TOTAL_BIDDING_SESSION('R', "Ckdes Total Bidding Session");

    private final char wire;

    private final String description;

    Status(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<Status> fromWire(char wire) {
        return switch (wire) {
            case 'C' -> Optional.of(BIDS_CANCELLATION);
            case 'A' -> Optional.of(OPENING_BIDDING_SESSION);
            case 'P' -> Optional.of(PRE_OPENING);
            case 'E' -> Optional.of(IN_ALLOTMENT);
            case 'G' -> Optional.of(ASSIGNED_BIDDING_SESSION);
            case 'T' -> Optional.of(ENDED_BIDDING_SESSION);
            case 'N' -> Optional.of(ONGOING_TRADING);
            case 'K' -> Optional.of(BIDDING_SESSION_DUE_TO_PARAMETERS_BREAKING);
            case 'M' -> Optional.of(ONGOING_BIDDING_SESSION_DUE_TO_OPERATIONS_CEASING_FOR_MORE_THAN_20_BUSINESS_DAYS);
            case 'U' -> Optional.of(DEMERGER_BIDDING_SESSION);
            case 'O' -> Optional.of(SUSPENDED_SERIES);
            case 'V' -> Optional.of(SUSPENDED_LISTING);
            case 'L' -> Optional.of(BIDDING_SESSION_DUE_TO_BREACH);
            case 'I' -> Optional.of(WITHDRAWAL_OF_ORDERS_IN_AN_ONGOING_BIDDING_SESSION);
            case 'B' -> Optional.of(WITHDRAWAL_OF_ORDERS_IN_INTRADAY_BIDDING_SESSION);
            case 'W' -> Optional.of(AWAITING_NEWS);
            case 'X' -> Optional.of(SETTLEMENT_BIDDING_SESSION);
            case 'Y' -> Optional.of(EXTRAORDINARY_SETTLEMENT_BIDDING_SESSION);
            case 'R' -> Optional.of(CKDES_TOTAL_BIDDING_SESSION);
            default -> Optional.empty();
        };
    }
}
