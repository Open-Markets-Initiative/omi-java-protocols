package omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.enums;

import java.util.Optional;

/**
 * Complex Option Type F = One leg is a futures leg
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ComplexInstrumentType {

    /**
     * One Leg Is A Futures Leg
     */
    ONE_LEG_IS_A_FUTURES_LEG('F', "One Leg Is A Futures Leg");

    private final char wire;

    private final String description;

    ComplexInstrumentType(char wire, String description) {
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
    public static Optional<ComplexInstrumentType> fromWire(char wire) {
        return wire == 'F' ? Optional.of(ONE_LEG_IS_A_FUTURES_LEG) : Optional.empty();
    }
}
