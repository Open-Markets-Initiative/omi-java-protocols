package omi.miax.emeraldoptions.expressinterface.mei.v2_2_a.enums;

import java.util.Optional;

/**
 * Cancel Reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelReason {

    /**
     * Cancel For Unexecuted Part Of Simplecomplex E Quote
     */
    CANCEL_FOR_UNEXECUTED_PART_OF_SIMPLECOMPLEX_E_QUOTE('S', "Cancel For Unexecuted Part Of Simplecomplex E Quote"),

    /**
     * Cancel for quote unused in Opening, Reopening or Closing. Also used when Cancel Reason is “A” but MEI App Protocol is older than MEI2.2
     */
    CANCEL_FOR_QUOTE_UNUSED_IN_OPENING_REOPENING_OR_CLOSING('W', "Cancel for quote unused in Opening, Reopening or Closing. Also used when Cancel Reason is \u201CA\u201D but MEI App Protocol is older than MEI2.2"),

    /**
     * Cancel Of Resting Simple Quote Crossed By Opposite Side Quote Of Same Mpid
     */
    CANCEL_OF_RESTING_SIMPLE_QUOTE_CROSSED_BY_OPPOSITE_SIDE_QUOTE_OF_SAME_MPID('C', "Cancel Of Resting Simple Quote Crossed By Opposite Side Quote Of Same Mpid"),

    /**
     * Complex Strategy leg has wide MBBO. Only applicable to Complex eQuotes.
     */
    COMPLEX_STRATEGY_LEG_HAS_WIDE_MBBO_ONLY_APPLICABLE_TO_COMPLEX_E_QUOTES('K', "Complex Strategy leg has wide MBBO. Only applicable to Complex eQuotes."),

    /**
     * Complex Strategy leg has PRIME Auction. Only applicable to Complex eQuotes
     */
    COMPLEX_STRATEGY_LEG_HAS_PRIME_AUCTION('L', "Complex Strategy leg has PRIME Auction. Only applicable to Complex eQuotes"),

    /**
     * Complex Strategy leg has Route Timer. Only applicable to Complex eQuotes.
     */
    COMPLEX_STRATEGY_LEG_HAS_ROUTE_TIMER('M', "Complex Strategy leg has Route Timer. Only applicable to Complex eQuotes."),

    /**
     * Complex Strategy leg has Liquidity Refresh Timer. Only applicable to Complex eQuotes.
     */
    COMPLEX_STRATEGY_LEG_HAS_LIQUIDITY_REFRESH_TIMER('N', "Complex Strategy leg has Liquidity Refresh Timer. Only applicable to Complex eQuotes."),

    /**
     * Complex Strategy Auction in progress. Only applicable to Complex eQuotes.
     */
    COMPLEX_STRATEGY_AUCTION_IN_PROGRESS('J', "Complex Strategy Auction in progress. Only applicable to Complex eQuotes."),

    /**
     * Complex Strategy leg has Liquidity Exposure Timer. Only applicable to Complex eQuotes
     */
    COMPLEX_STRATEGY_LEG_HAS_LIQUIDITY_EXPOSURE_TIMER('R', "Complex Strategy leg has Liquidity Exposure Timer. Only applicable to Complex eQuotes"),

    /**
     * Strategy is not open for trading. Only applicable to IOC Complex eQuotes.
     */
    STRATEGY_IS_NOT_OPEN_FOR_TRADING('Q', "Strategy is not open for trading. Only applicable to IOC Complex eQuotes."),

    /**
     * Canceled due to Single Side Liquidity Protection trigger.
     */
    CANCELED_DUE_TO_SINGLE_SIDE_LIQUIDITY_PROTECTION_TRIGGER('B', "Canceled due to Single Side Liquidity Protection trigger."),

    /**
     * Post Only Canceled Due To Locking Or Crossing Managed Interest On The Opposite Side
     */
    POST_ONLY_CANCELED_DUE_TO_LOCKING_OR_CROSSING_MANAGED_INTEREST_ON_THE_OPPOSITE_SIDE('P', "Post Only Canceled Due To Locking Or Crossing Managed Interest On The Opposite Side"),

    /**
     * Resting Quote Canceled Due To Replacement Quote Reject
     */
    RESTING_QUOTE_CANCELED_DUE_TO_REPLACEMENT_QUOTE_REJECT('A', "Resting Quote Canceled Due To Replacement Quote Reject"),

    /**
     * Downgraded For Older Version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*', "Downgraded For Older Version");

    private final char wire;

    private final String description;

    CancelReason(char wire, String description) {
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
    public static Optional<CancelReason> fromWire(char wire) {
        return switch (wire) {
            case 'S' -> Optional.of(CANCEL_FOR_UNEXECUTED_PART_OF_SIMPLECOMPLEX_E_QUOTE);
            case 'W' -> Optional.of(CANCEL_FOR_QUOTE_UNUSED_IN_OPENING_REOPENING_OR_CLOSING);
            case 'C' -> Optional.of(CANCEL_OF_RESTING_SIMPLE_QUOTE_CROSSED_BY_OPPOSITE_SIDE_QUOTE_OF_SAME_MPID);
            case 'K' -> Optional.of(COMPLEX_STRATEGY_LEG_HAS_WIDE_MBBO_ONLY_APPLICABLE_TO_COMPLEX_E_QUOTES);
            case 'L' -> Optional.of(COMPLEX_STRATEGY_LEG_HAS_PRIME_AUCTION);
            case 'M' -> Optional.of(COMPLEX_STRATEGY_LEG_HAS_ROUTE_TIMER);
            case 'N' -> Optional.of(COMPLEX_STRATEGY_LEG_HAS_LIQUIDITY_REFRESH_TIMER);
            case 'J' -> Optional.of(COMPLEX_STRATEGY_AUCTION_IN_PROGRESS);
            case 'R' -> Optional.of(COMPLEX_STRATEGY_LEG_HAS_LIQUIDITY_EXPOSURE_TIMER);
            case 'Q' -> Optional.of(STRATEGY_IS_NOT_OPEN_FOR_TRADING);
            case 'B' -> Optional.of(CANCELED_DUE_TO_SINGLE_SIDE_LIQUIDITY_PROTECTION_TRIGGER);
            case 'P' -> Optional.of(POST_ONLY_CANCELED_DUE_TO_LOCKING_OR_CROSSING_MANAGED_INTEREST_ON_THE_OPPOSITE_SIDE);
            case 'A' -> Optional.of(RESTING_QUOTE_CANCELED_DUE_TO_REPLACEMENT_QUOTE_REJECT);
            case '*' -> Optional.of(DOWNGRADED_FOR_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
