package omi.bmv.bmvmarketdata.product17.intra.v1_1.enums;

import java.util.Optional;

/**
 * See the table of Instrument Status Catalog on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentStatus {

    /**
     * Cancellation Of Offers
     */
    CANCELLATION_OF_OFFERS('C', "Cancellation Of Offers"),

    /**
     * Opening Auction
     */
    OPENING_AUCTION('A', "Opening Auction"),

    /**
     * Pre Opening
     */
    PRE_OPENING('P', "Pre Opening"),

    /**
     * Being Allocated
     */
    BEING_ALLOCATED('E', "Being Allocated"),

    /**
     * Auction Allocated
     */
    AUCTION_ALLOCATED('G', "Auction Allocated"),

    /**
     * Auction Ended
     */
    AUCTION_ENDED('T', "Auction Ended"),

    /**
     * Continuous Trading
     */
    CONTINUOUS_TRADING('N', "Continuous Trading"),

    /**
     * Breaking Auction Parameters
     */
    BREAKING_AUCTION_PARAMETERS('K', "Breaking Auction Parameters"),

    /**
     * Continuous Auction Due To Stop Operating More Than 20 Working Days
     */
    CONTINUOUS_AUCTION_DUE_TO_STOP_OPERATING_MORE_THAN_20_WORKING_DAYS('M', "Continuous Auction Due To Stop Operating More Than 20 Working Days"),

    /**
     * Cleaving Auction
     */
    CLEAVING_AUCTION('U', "Cleaving Auction"),

    /**
     * Suspended Series
     */
    SUSPENDED_SERIES('O', "Suspended Series"),

    /**
     * Suspended Quotation
     */
    SUSPENDED_QUOTATION('V', "Suspended Quotation"),

    /**
     * Auction For Breach
     */
    AUCTION_FOR_BREACH('L', "Auction For Breach"),

    /**
     * Withdrawal Of Orders On Continuous Auction
     */
    WITHDRAWAL_OF_ORDERS_ON_CONTINUOUS_AUCTION('I', "Withdrawal Of Orders On Continuous Auction"),

    /**
     * Withdrawal Of Order On Intraday Auction
     */
    WITHDRAWAL_OF_ORDER_ON_INTRADAY_AUCTION('B', "Withdrawal Of Order On Intraday Auction"),

    /**
     * News Pending
     */
    NEWS_PENDING('W', "News Pending"),

    /**
     * Settlement Auction
     */
    SETTLEMENT_AUCTION('X', "Settlement Auction"),

    /**
     * Extraordinary Settlement Auction
     */
    EXTRAORDINARY_SETTLEMENT_AUCTION('Y', "Extraordinary Settlement Auction"),

    /**
     * Auction Total Of Ck Des
     */
    AUCTION_TOTAL_OF_CK_DES('R', "Auction Total Of Ck Des");

    private final char wire;

    private final String description;

    InstrumentStatus(char wire, String description) {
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
    public static Optional<InstrumentStatus> fromWire(char wire) {
        return switch (wire) {
            case 'C' -> Optional.of(CANCELLATION_OF_OFFERS);
            case 'A' -> Optional.of(OPENING_AUCTION);
            case 'P' -> Optional.of(PRE_OPENING);
            case 'E' -> Optional.of(BEING_ALLOCATED);
            case 'G' -> Optional.of(AUCTION_ALLOCATED);
            case 'T' -> Optional.of(AUCTION_ENDED);
            case 'N' -> Optional.of(CONTINUOUS_TRADING);
            case 'K' -> Optional.of(BREAKING_AUCTION_PARAMETERS);
            case 'M' -> Optional.of(CONTINUOUS_AUCTION_DUE_TO_STOP_OPERATING_MORE_THAN_20_WORKING_DAYS);
            case 'U' -> Optional.of(CLEAVING_AUCTION);
            case 'O' -> Optional.of(SUSPENDED_SERIES);
            case 'V' -> Optional.of(SUSPENDED_QUOTATION);
            case 'L' -> Optional.of(AUCTION_FOR_BREACH);
            case 'I' -> Optional.of(WITHDRAWAL_OF_ORDERS_ON_CONTINUOUS_AUCTION);
            case 'B' -> Optional.of(WITHDRAWAL_OF_ORDER_ON_INTRADAY_AUCTION);
            case 'W' -> Optional.of(NEWS_PENDING);
            case 'X' -> Optional.of(SETTLEMENT_AUCTION);
            case 'Y' -> Optional.of(EXTRAORDINARY_SETTLEMENT_AUCTION);
            case 'R' -> Optional.of(AUCTION_TOTAL_OF_CK_DES);
            default -> Optional.empty();
        };
    }
}
