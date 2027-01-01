package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * In case of trigger and conditional trigger(2) of random end in single price session, random end will be triggered if price requirements defined in the random end rules are met. ##Code Values## 0: No t.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RandomEndTriggerCode {

    /**
     * No Trigger
     */
    NO_TRIGGER('0', "No Trigger"),

    /**
     * Trigger
     */
    TRIGGER('1', "Trigger"),

    /**
     * Conditional Trigger (depending on price requirements)
     */
    CONDITIONAL_TRIGGER('2', "Conditional Trigger (depending on price requirements)");

    private final char wire;

    private final String description;

    RandomEndTriggerCode(char wire, String description) {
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
    public static Optional<RandomEndTriggerCode> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NO_TRIGGER);
            case '1' -> Optional.of(TRIGGER);
            case '2' -> Optional.of(CONDITIONAL_TRIGGER);
            default -> Optional.empty();
        };
    }
}
