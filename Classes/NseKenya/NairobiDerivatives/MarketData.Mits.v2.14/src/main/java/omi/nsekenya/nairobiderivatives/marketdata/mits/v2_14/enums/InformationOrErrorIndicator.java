package omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums;

import java.util.Optional;

/**
 * 0 - information message, 1 - error message.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InformationOrErrorIndicator {

    /**
     * Information Message
     */
    INFORMATION_MESSAGE((short) 0, "Information Message"),

    /**
     * Error Message
     */
    ERROR_MESSAGE((short) 1, "Error Message");

    private final short wire;

    private final String description;

    InformationOrErrorIndicator(short wire, String description) {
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
    public static Optional<InformationOrErrorIndicator> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(INFORMATION_MESSAGE);
            case 1 -> Optional.of(ERROR_MESSAGE);
            default -> Optional.empty();
        };
    }
}
