package omi.gpw.wse.marketinformation.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Code indicating the event that caused a change in the instrument state
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ActionAffectingState {

    /**
     * Trading On The Instrument At The Opening Sent Before O
     */
    TRADING_ON_THE_INSTRUMENT_AT_THE_OPENING_SENT_BEFORE_O('C', "Trading On The Instrument At The Opening Sent Before O"),

    /**
     * Cancelled Programmed Opening
     */
    CANCELLED_PROGRAMMED_OPENING('D', "Cancelled Programmed Opening"),

    /**
     * Instrument Halted Independently From Its Class
     */
    INSTRUMENT_HALTED_INDEPENDENTLY_FROM_ITS_CLASS('M', "Instrument Halted Independently From Its Class"),

    /**
     * Instrument Is Being Initialized Beginning Of The Trading Day
     */
    INSTRUMENT_IS_BEING_INITIALIZED_BEGINNING_OF_THE_TRADING_DAY('N', "Instrument Is Being Initialized Beginning Of The Trading Day"),

    /**
     * Instrument Opened
     */
    INSTRUMENT_OPENED('O', "Instrument Opened"),

    /**
     * Deferred Programmed Opening
     */
    DEFERRED_PROGRAMMED_OPENING('P', "Deferred Programmed Opening"),

    /**
     * Automatic Halting At The Class Auction
     */
    AUTOMATIC_HALTING_AT_THE_CLASS_AUCTION('R', "Automatic Halting At The Class Auction"),

    /**
     * Beginning Of A One Side Only Period
     */
    BEGINNING_OF_A_ONE_SIDE_ONLY_PERIOD('Y', "Beginning Of A One Side Only Period"),

    /**
     * End Of A One Side Only Period
     */
    END_OF_A_ONE_SIDE_ONLY_PERIOD('Z', "End Of A One Side Only Period");

    private final char wire;

    private final String description;

    ActionAffectingState(char wire, String description) {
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
    public static Optional<ActionAffectingState> fromWire(char wire) {
        return switch (wire) {
            case 'C' -> Optional.of(TRADING_ON_THE_INSTRUMENT_AT_THE_OPENING_SENT_BEFORE_O);
            case 'D' -> Optional.of(CANCELLED_PROGRAMMED_OPENING);
            case 'M' -> Optional.of(INSTRUMENT_HALTED_INDEPENDENTLY_FROM_ITS_CLASS);
            case 'N' -> Optional.of(INSTRUMENT_IS_BEING_INITIALIZED_BEGINNING_OF_THE_TRADING_DAY);
            case 'O' -> Optional.of(INSTRUMENT_OPENED);
            case 'P' -> Optional.of(DEFERRED_PROGRAMMED_OPENING);
            case 'R' -> Optional.of(AUTOMATIC_HALTING_AT_THE_CLASS_AUCTION);
            case 'Y' -> Optional.of(BEGINNING_OF_A_ONE_SIDE_ONLY_PERIOD);
            case 'Z' -> Optional.of(END_OF_A_ONE_SIDE_ONLY_PERIOD);
            default -> Optional.empty();
        };
    }
}
