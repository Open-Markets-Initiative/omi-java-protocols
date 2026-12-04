package omi.finra.finraotc.bbds.dfi.v2018_1a.enums;

import java.util.Optional;

/**
 * The Inside Appendage Indicator field indicates how the Inside quote for the OTCBB issue is impacted by the current Market Participant update
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InsideAppendageIndicator {

    /**
     * No change to Inside Quote
     */
    NO_CHANGE_TO_INSIDE_QUOTE('1', "No change to Inside Quote"),

    /**
     * No Inside exists
     */
    NO_INSIDE_EXISTS('2', "No Inside exists"),

    /**
     * Inside Quote Appendage is attached
     */
    INSIDE_QUOTE_APPENDAGE_IS_ATTACHED('3', "Inside Quote Appendage is attached");

    private final char wire;

    private final String description;

    InsideAppendageIndicator(char wire, String description) {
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
    public static Optional<InsideAppendageIndicator> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(NO_CHANGE_TO_INSIDE_QUOTE);
            case '2' -> Optional.of(NO_INSIDE_EXISTS);
            case '3' -> Optional.of(INSIDE_QUOTE_APPENDAGE_IS_ATTACHED);
            default -> Optional.empty();
        };
    }
}
