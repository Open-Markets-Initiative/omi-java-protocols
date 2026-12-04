package omi.flyweights.miax.miaxoptions.expressinterface.mei.v2_10_a.enums;

/**
 * Cancel Reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelReason {

    /**
     * Cancel For Unexecuted Part Of Simplecomplex E Quote
     */
    CANCEL_FOR_UNEXECUTED_PART_OF_SIMPLECOMPLEX_E_QUOTE('S'),

    /**
     * Cancel for quote unused in Opening, Reopening or Closing For backward compatibility with MEI App Protocol versions less than 2.10, a “W” Cancel Reason code will also be used to indicate an existing quote cancelation due to a replacement quote reject.
     */
    CANCEL_FOR_QUOTE_UNUSED_IN_OPENING_REOPENING_OR_CLOSING_FOR_BACKWARD_COMPATIBILITY_WITH_MEI_APP_PROTOCOL_VERSIONS_LESS_THAN_210AW_CANCEL_REASON_CODE_WILL_ALSO_BE_USED_TO_INDICATE_AN_EXISTING_QUOTE_CANCELATION_DUE_TO_A_REPLACEMENT_QUOTE_REJECT('W'),

    /**
     * Cancel Of Resting Simple Quote Crossed By Opposite Side Quote Of Same Mpid
     */
    CANCEL_OF_RESTING_SIMPLE_QUOTE_CROSSED_BY_OPPOSITE_SIDE_QUOTE_OF_SAME_MPID('C'),

    /**
     * Complex Strategy leg has wide MBBO. Only applicable to Complex eQuotes.
     */
    COMPLEX_STRATEGY_LEG_HAS_WIDE_MBBO_ONLY_APPLICABLE_TO_COMPLEX_E_QUOTES('K'),

    /**
     * Complex Strategy leg has PRIME Auction. Only applicable to Complex eQuotes
     */
    COMPLEX_STRATEGY_LEG_HAS_PRIME_AUCTION('L'),

    /**
     * Complex Strategy leg has Route Timer. Only applicable to Complex eQuotes.
     */
    COMPLEX_STRATEGY_LEG_HAS_ROUTE_TIMER('M'),

    /**
     * Complex Strategy leg has Liquidity Refresh Timer. Only applicable to Complex eQuotes.
     */
    COMPLEX_STRATEGY_LEG_HAS_LIQUIDITY_REFRESH_TIMER('N'),

    /**
     * Complex Strategy Auction in progress. Only applicable to Complex eQuotes.
     */
    COMPLEX_STRATEGY_AUCTION_IN_PROGRESS('J'),

    /**
     * Complex Strategy leg has Liquidity Exposure Timer. Only applicable to Complex eQuotes
     */
    COMPLEX_STRATEGY_LEG_HAS_LIQUIDITY_EXPOSURE_TIMER('R'),

    /**
     * Strategy is not open for trading. Only applicable to IOC Complex eQuotes.
     */
    STRATEGY_IS_NOT_OPEN_FOR_TRADING('Q'),

    /**
     * Canceled due to Single Side Liquidity Protection trigger.
     */
    CANCELED_DUE_TO_SINGLE_SIDE_LIQUIDITY_PROTECTION_TRIGGER('B'),

    /**
     * Reserved
     */
    RESERVED('P'),

    /**
     * Resting Quote Canceled Due To Replacement Quote Reject
     */
    RESTING_QUOTE_CANCELED_DUE_TO_REPLACEMENT_QUOTE_REJECT('A'),

    /**
     * Downgraded For Older Version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*');

    private static final CancelReason[] BY_WIRE = new CancelReason[256];

    static {
        for (CancelReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CancelReason(char wire) {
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
    public static CancelReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
