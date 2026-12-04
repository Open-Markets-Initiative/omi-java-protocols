package omi.gpw.wse.marketinformation.xdp.v6_8.enums;

import java.util.Optional;

/**
 * The field defines whether: -the NOP value being sent is a value calculated during the quotation based on the incoming TRANSACTION messages – and thus an estimated value -the NOP value being sent is the last on a given day -the value being sent is a verified value
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpenPositionIndicator {

    /**
     * Open Position During The Quotation Phase
     */
    OPEN_POSITION_DURING_THE_QUOTATION_PHASE('0', "Open Position During The Quotation Phase"),

    /**
     * Open Position After The End Of The Trading Session
     */
    OPEN_POSITION_AFTER_THE_END_OF_THE_TRADING_SESSION('3', "Open Position After The End Of The Trading Session"),

    /**
     * Open Position Before The Start Of The Trading Session Verified Data From The Previous Day
     */
    OPEN_POSITION_BEFORE_THE_START_OF_THE_TRADING_SESSION_VERIFIED_DATA_FROM_THE_PREVIOUS_DAY('5', "Open Position Before The Start Of The Trading Session Verified Data From The Previous Day");

    private final char wire;

    private final String description;

    OpenPositionIndicator(char wire, String description) {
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
    public static Optional<OpenPositionIndicator> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(OPEN_POSITION_DURING_THE_QUOTATION_PHASE);
            case '3' -> Optional.of(OPEN_POSITION_AFTER_THE_END_OF_THE_TRADING_SESSION);
            case '5' -> Optional.of(OPEN_POSITION_BEFORE_THE_START_OF_THE_TRADING_SESSION_VERIFIED_DATA_FROM_THE_PREVIOUS_DAY);
            default -> Optional.empty();
        };
    }
}
