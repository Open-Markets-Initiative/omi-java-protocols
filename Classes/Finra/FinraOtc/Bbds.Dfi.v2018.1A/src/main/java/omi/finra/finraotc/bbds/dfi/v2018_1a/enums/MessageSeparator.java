package omi.finra.finraotc.bbds.dfi.v2018_1a.enums;

import java.util.Optional;

/**
 * message separator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageSeparator {

    /**
     * Ends a message that is not the last message in the block
     */
    UNIT_SEPARATOR((short) 31, "Ends a message that is not the last message in the block"),

    /**
     * Ends the last message in the block
     */
    END_OF_TEXT((short) 3, "Ends the last message in the block");

    private final short wire;

    private final String description;

    MessageSeparator(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<MessageSeparator> fromWire(short wire) {
        return switch (wire) {
            case 31 -> Optional.of(UNIT_SEPARATOR);
            case 3 -> Optional.of(END_OF_TEXT);
            default -> Optional.empty();
        };
    }
}
