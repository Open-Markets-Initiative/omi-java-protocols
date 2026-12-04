package omi.nasdaq.utp.input.utp.v4_0_a.enums;

import java.util.Optional;

/**
 * Present SIP State (N=Before SOD, S=After SOD, E=After EOD)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SipState {

    /**
     * Before Start Of Day Sod
     */
    BEFORE_START_OF_DAY_SOD('N', "Before Start Of Day Sod"),

    /**
     * After Start Of Day Sod Before End Of Day Eod
     */
    AFTER_START_OF_DAY_SOD_BEFORE_END_OF_DAY_EOD('S', "After Start Of Day Sod Before End Of Day Eod"),

    /**
     * After End Of Day Eod
     */
    AFTER_END_OF_DAY_EOD('E', "After End Of Day Eod");

    private final char wire;

    private final String description;

    SipState(char wire, String description) {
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
    public static Optional<SipState> fromWire(char wire) {
        return switch (wire) {
            case 'N' -> Optional.of(BEFORE_START_OF_DAY_SOD);
            case 'S' -> Optional.of(AFTER_START_OF_DAY_SOD_BEFORE_END_OF_DAY_EOD);
            case 'E' -> Optional.of(AFTER_END_OF_DAY_EOD);
            default -> Optional.empty();
        };
    }
}
