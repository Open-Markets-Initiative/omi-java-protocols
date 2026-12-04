package omi.hkex.hkexsecurities.combinedretrans.omd.v1_46.enums;

import java.util.Optional;

/**
 * Flag indicating if there are more broker numbers in the queue.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BqMoreFlag {

    /**
     * More Broker Numbers Exist In The Queue
     */
    MORE_BROKER_NUMBERS_EXIST_IN_THE_QUEUE('Y', "More Broker Numbers Exist In The Queue"),

    /**
     * No More Exist
     */
    NO_MORE_EXIST('N', "No More Exist");

    private final char wire;

    private final String description;

    BqMoreFlag(char wire, String description) {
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
    public static Optional<BqMoreFlag> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(MORE_BROKER_NUMBERS_EXIST_IN_THE_QUEUE);
            case 'N' -> Optional.of(NO_MORE_EXIST);
            default -> Optional.empty();
        };
    }
}
