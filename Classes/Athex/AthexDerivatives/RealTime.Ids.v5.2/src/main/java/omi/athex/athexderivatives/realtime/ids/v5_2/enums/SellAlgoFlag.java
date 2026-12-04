package omi.athex.athexderivatives.realtime.ids.v5_2.enums;

import java.util.Optional;

/**
 * Algorithmic transaction flag of the sell side. Y is flag on and any other value is flag off
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SellAlgoFlag {

    /**
     * Flag On
     */
    FLAG_ON('Y', "Flag On");

    private final char wire;

    private final String description;

    SellAlgoFlag(char wire, String description) {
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
    public static Optional<SellAlgoFlag> fromWire(char wire) {
        return wire == 'Y' ? Optional.of(FLAG_ON) : Optional.empty();
    }
}
