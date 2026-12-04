package omi.nasdaq.utdf.output.utp.v4_1_a.enums;

import java.util.Optional;

/**
 * LULD Price Band Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LuldPriceBandIndicator {

    /**
     * Opening Update Us Market Hours
     */
    OPENING_UPDATE_US_MARKET_HOURS('A', "Opening Update Us Market Hours"),

    /**
     * Intra Day Update Us Market Hours
     */
    INTRA_DAY_UPDATE_US_MARKET_HOURS('B', "Intra Day Update Us Market Hours"),

    /**
     * Restated Value
     */
    RESTATED_VALUE('C', "Restated Value"),

    /**
     * Suspended During Trading Halt Or Trading Pause
     */
    SUSPENDED_DURING_TRADING_HALT_OR_TRADING_PAUSE('D', "Suspended During Trading Halt Or Trading Pause"),

    /**
     * Re Opening Update Us Market Hours
     */
    RE_OPENING_UPDATE_US_MARKET_HOURS('E', "Re Opening Update Us Market Hours"),

    /**
     * Outside Price Band Rule Hours
     */
    OUTSIDE_PRICE_BAND_RULE_HOURS('F', "Outside Price Band Rule Hours"),

    /**
     * Extended Operational Hours Initial Update Value
     */
    EXTENDED_OPERATIONAL_HOURS_INITIAL_UPDATE_VALUE('G', "Extended Operational Hours Initial Update Value"),

    /**
     * Extended Operational Hours Zeroing Value
     */
    EXTENDED_OPERATIONAL_HOURS_ZEROING_VALUE('H', "Extended Operational Hours Zeroing Value"),

    /**
     * None Provided
     */
    NONE_PROVIDED(' ', "None Provided");

    private final char wire;

    private final String description;

    LuldPriceBandIndicator(char wire, String description) {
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
    public static Optional<LuldPriceBandIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(OPENING_UPDATE_US_MARKET_HOURS);
            case 'B' -> Optional.of(INTRA_DAY_UPDATE_US_MARKET_HOURS);
            case 'C' -> Optional.of(RESTATED_VALUE);
            case 'D' -> Optional.of(SUSPENDED_DURING_TRADING_HALT_OR_TRADING_PAUSE);
            case 'E' -> Optional.of(RE_OPENING_UPDATE_US_MARKET_HOURS);
            case 'F' -> Optional.of(OUTSIDE_PRICE_BAND_RULE_HOURS);
            case 'G' -> Optional.of(EXTENDED_OPERATIONAL_HOURS_INITIAL_UPDATE_VALUE);
            case 'H' -> Optional.of(EXTENDED_OPERATIONAL_HOURS_ZEROING_VALUE);
            case ' ' -> Optional.of(NONE_PROVIDED);
            default -> Optional.empty();
        };
    }
}
