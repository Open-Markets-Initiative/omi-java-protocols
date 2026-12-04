package omi.nasdaq.utp.input.utp.v4_0_b.enums;

import java.util.Optional;

/**
 * Trading Action Code (H/Q/T/P)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Action {

    /**
     * Trading Halt
     */
    TRADING_HALT('H', "Trading Halt"),

    /**
     * Quotation Resumption Including Revoke Emergency Market Action
     */
    QUOTATION_RESUMPTION_INCLUDING_REVOKE_EMERGENCY_MARKET_ACTION('Q', "Quotation Resumption Including Revoke Emergency Market Action"),

    /**
     * Trading Resumption
     */
    TRADING_RESUMPTION('T', "Trading Resumption"),

    /**
     * Volatility Trading Pause
     */
    VOLATILITY_TRADING_PAUSE('P', "Volatility Trading Pause"),

    /**
     * Wipeout Quote
     */
    WIPEOUT_QUOTE('W', "Wipeout Quote"),

    /**
     * Emergency Market Action Wipeout And Reject New Quotes
     */
    EMERGENCY_MARKET_ACTION_WIPEOUT_AND_REJECT_NEW_QUOTES('E', "Emergency Market Action Wipeout And Reject New Quotes"),

    /**
     * Clear Odd Lot Quotes
     */
    CLEAR_ODD_LOT_QUOTES('O', "Clear Odd Lot Quotes");

    private final char wire;

    private final String description;

    Action(char wire, String description) {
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
    public static Optional<Action> fromWire(char wire) {
        return switch (wire) {
            case 'H' -> Optional.of(TRADING_HALT);
            case 'Q' -> Optional.of(QUOTATION_RESUMPTION_INCLUDING_REVOKE_EMERGENCY_MARKET_ACTION);
            case 'T' -> Optional.of(TRADING_RESUMPTION);
            case 'P' -> Optional.of(VOLATILITY_TRADING_PAUSE);
            case 'W' -> Optional.of(WIPEOUT_QUOTE);
            case 'E' -> Optional.of(EMERGENCY_MARKET_ACTION_WIPEOUT_AND_REJECT_NEW_QUOTES);
            case 'O' -> Optional.of(CLEAR_ODD_LOT_QUOTES);
            default -> Optional.empty();
        };
    }
}
