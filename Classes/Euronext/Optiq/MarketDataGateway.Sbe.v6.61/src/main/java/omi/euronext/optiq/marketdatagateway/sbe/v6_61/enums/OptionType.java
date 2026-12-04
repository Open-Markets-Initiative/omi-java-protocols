package omi.euronext.optiq.marketdatagateway.sbe.v6_61.enums;

import java.util.Optional;

/**
 * optionType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OptionType {

    /**
     * Call
     */
    CALL((short) 1, "Call"),

    /**
     * Put
     */
    PUT((short) 2, "Put"),

    /**
     * Other
     */
    OTHER((short) 3, "Other"),

    /**
     * optionType
     */
    NO_VALUE((short) 255, "optionType");

    private final short wire;

    private final String description;

    OptionType(short wire, String description) {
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
    public static Optional<OptionType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(CALL);
            case 2 -> Optional.of(PUT);
            case 3 -> Optional.of(OTHER);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
