package omi.koscom.mdcsrealtime.commodities.exture.v2_021.enums;

import java.util.Optional;

/**
 * 1: Trigger of Random End in the opening single price session 2: Removal of Random End in the opening single price session 3: Trigger of Random End in the closing single price session 4: Removal of Ran.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RandomEndEventTriggerCode {

    /**
     * Trigger Of Random End In The Opening Single Price Session
     */
    TRIGGER_OF_RANDOM_END_IN_THE_OPENING_SINGLE_PRICE_SESSION('1', "Trigger Of Random End In The Opening Single Price Session"),

    /**
     * Removal Of Random End In The Opening Single Price Session
     */
    REMOVAL_OF_RANDOM_END_IN_THE_OPENING_SINGLE_PRICE_SESSION('2', "Removal Of Random End In The Opening Single Price Session"),

    /**
     * Trigger Of Random End In The Closing Single Price Session
     */
    TRIGGER_OF_RANDOM_END_IN_THE_CLOSING_SINGLE_PRICE_SESSION('3', "Trigger Of Random End In The Closing Single Price Session"),

    /**
     * Removal Of Random End In The Closing Single Price Session
     */
    REMOVAL_OF_RANDOM_END_IN_THE_CLOSING_SINGLE_PRICE_SESSION('4', "Removal Of Random End In The Closing Single Price Session"),

    /**
     * Trigger Of Random End In The Single Price In Off Hours Session
     */
    TRIGGER_OF_RANDOM_END_IN_THE_SINGLE_PRICE_IN_OFF_HOURS_SESSION('5', "Trigger Of Random End In The Single Price In Off Hours Session"),

    /**
     * Removal Of Random End In The Single Price In Off Hours Session
     */
    REMOVAL_OF_RANDOM_END_IN_THE_SINGLE_PRICE_IN_OFF_HOURS_SESSION('6', "Removal Of Random End In The Single Price In Off Hours Session");

    private final char wire;

    private final String description;

    RandomEndEventTriggerCode(char wire, String description) {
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
    public static Optional<RandomEndEventTriggerCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(TRIGGER_OF_RANDOM_END_IN_THE_OPENING_SINGLE_PRICE_SESSION);
            case '2' -> Optional.of(REMOVAL_OF_RANDOM_END_IN_THE_OPENING_SINGLE_PRICE_SESSION);
            case '3' -> Optional.of(TRIGGER_OF_RANDOM_END_IN_THE_CLOSING_SINGLE_PRICE_SESSION);
            case '4' -> Optional.of(REMOVAL_OF_RANDOM_END_IN_THE_CLOSING_SINGLE_PRICE_SESSION);
            case '5' -> Optional.of(TRIGGER_OF_RANDOM_END_IN_THE_SINGLE_PRICE_IN_OFF_HOURS_SESSION);
            case '6' -> Optional.of(REMOVAL_OF_RANDOM_END_IN_THE_SINGLE_PRICE_IN_OFF_HOURS_SESSION);
            default -> Optional.empty();
        };
    }
}
