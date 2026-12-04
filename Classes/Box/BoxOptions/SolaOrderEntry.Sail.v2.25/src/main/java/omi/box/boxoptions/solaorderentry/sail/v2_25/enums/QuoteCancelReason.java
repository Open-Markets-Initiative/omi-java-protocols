package omi.box.boxoptions.solaorderentry.sail.v2_25.enums;

import java.util.Optional;

/**
 * Identifies the type of quote cancellation A: Cancelled by the Trader D: MMP – Percent Of Quote has been reached E: Maximum Triggers Protection Limit Exceeded G: Cancelled By Supervisor I: Eliminated on Disconnect L: Traded Activity Protection Limit Exceeded M: Cancelled by the BOX Market Operations Center (MOC) O: Eliminated Due To Drill Through Protection P: MMP - Max number of trades has been reached Q: Quotes Cancelled R: MMP - Max value has been reached S: Cancelled by the System T: MMP - Max Volume has been reached N: MMP - Max Delta Volume has been reached V: MMP - Max Delta Value has been reached W: Cancel Pending
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteCancelReason {

    /**
     * Cancelled By The Trader
     */
    CANCELLED_BY_THE_TRADER('A', "Cancelled By The Trader"),

    /**
     * Mmp Percent Of Quote Has Been Reached
     */
    MMP_PERCENT_OF_QUOTE_HAS_BEEN_REACHED('D', "Mmp Percent Of Quote Has Been Reached"),

    /**
     * Maximum Triggers Protection Limit Exceeded
     */
    MAXIMUM_TRIGGERS_PROTECTION_LIMIT_EXCEEDED('E', "Maximum Triggers Protection Limit Exceeded"),

    /**
     * Cancelled By Supervisor
     */
    CANCELLED_BY_SUPERVISOR('G', "Cancelled By Supervisor"),

    /**
     * Eliminated On Disconnect
     */
    ELIMINATED_ON_DISCONNECT('I', "Eliminated On Disconnect"),

    /**
     * Traded Activity Protection Limit Exceeded
     */
    TRADED_ACTIVITY_PROTECTION_LIMIT_EXCEEDED('L', "Traded Activity Protection Limit Exceeded"),

    /**
     * Cancelled By The Box Market Operations Center Moc
     */
    CANCELLED_BY_THE_BOX_MARKET_OPERATIONS_CENTER_MOC('M', "Cancelled By The Box Market Operations Center Moc"),

    /**
     * Eliminated Due To Drill Through Protection
     */
    ELIMINATED_DUE_TO_DRILL_THROUGH_PROTECTION('O', "Eliminated Due To Drill Through Protection"),

    /**
     * Mmp Max Number Of Trades Has Been Reached
     */
    MMP_MAX_NUMBER_OF_TRADES_HAS_BEEN_REACHED('P', "Mmp Max Number Of Trades Has Been Reached"),

    /**
     * Quotes Cancelled
     */
    QUOTES_CANCELLED('Q', "Quotes Cancelled"),

    /**
     * Mmp Max Value Has Been Reached
     */
    MMP_MAX_VALUE_HAS_BEEN_REACHED('R', "Mmp Max Value Has Been Reached"),

    /**
     * Cancelled By The System
     */
    CANCELLED_BY_THE_SYSTEM('S', "Cancelled By The System"),

    /**
     * Mmp Max Volume Has Been Reached
     */
    MMP_MAX_VOLUME_HAS_BEEN_REACHED('T', "Mmp Max Volume Has Been Reached"),

    /**
     * Mmp Max Delta Volume Has Been Reached
     */
    MMP_MAX_DELTA_VOLUME_HAS_BEEN_REACHED('N', "Mmp Max Delta Volume Has Been Reached"),

    /**
     * Mmp Max Delta Value Has Been Reached
     */
    MMP_MAX_DELTA_VALUE_HAS_BEEN_REACHED('V', "Mmp Max Delta Value Has Been Reached"),

    /**
     * Cancel Pending
     */
    CANCEL_PENDING('W', "Cancel Pending");

    private final char wire;

    private final String description;

    QuoteCancelReason(char wire, String description) {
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
    public static Optional<QuoteCancelReason> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(CANCELLED_BY_THE_TRADER);
            case 'D' -> Optional.of(MMP_PERCENT_OF_QUOTE_HAS_BEEN_REACHED);
            case 'E' -> Optional.of(MAXIMUM_TRIGGERS_PROTECTION_LIMIT_EXCEEDED);
            case 'G' -> Optional.of(CANCELLED_BY_SUPERVISOR);
            case 'I' -> Optional.of(ELIMINATED_ON_DISCONNECT);
            case 'L' -> Optional.of(TRADED_ACTIVITY_PROTECTION_LIMIT_EXCEEDED);
            case 'M' -> Optional.of(CANCELLED_BY_THE_BOX_MARKET_OPERATIONS_CENTER_MOC);
            case 'O' -> Optional.of(ELIMINATED_DUE_TO_DRILL_THROUGH_PROTECTION);
            case 'P' -> Optional.of(MMP_MAX_NUMBER_OF_TRADES_HAS_BEEN_REACHED);
            case 'Q' -> Optional.of(QUOTES_CANCELLED);
            case 'R' -> Optional.of(MMP_MAX_VALUE_HAS_BEEN_REACHED);
            case 'S' -> Optional.of(CANCELLED_BY_THE_SYSTEM);
            case 'T' -> Optional.of(MMP_MAX_VOLUME_HAS_BEEN_REACHED);
            case 'N' -> Optional.of(MMP_MAX_DELTA_VOLUME_HAS_BEEN_REACHED);
            case 'V' -> Optional.of(MMP_MAX_DELTA_VALUE_HAS_BEEN_REACHED);
            case 'W' -> Optional.of(CANCEL_PENDING);
            default -> Optional.empty();
        };
    }
}
