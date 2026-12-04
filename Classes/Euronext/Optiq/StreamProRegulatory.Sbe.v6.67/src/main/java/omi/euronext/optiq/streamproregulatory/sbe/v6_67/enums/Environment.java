package omi.euronext.optiq.streamproregulatory.sbe.v6_67.enums;

import java.util.Optional;

/**
 * environment
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Environment {

    /**
     * PROD
     */
    PROD((short) 1, "PROD"),

    /**
     * vEUA
     */
    VEUA((short) 2, "vEUA"),

    /**
     * pEUA
     */
    PEUA((short) 3, "pEUA"),

    /**
     * QAINT
     */
    QAINT((short) 4, "QAINT"),

    /**
     * environment
     */
    NO_VALUE((short) 255, "environment");

    private final short wire;

    private final String description;

    Environment(short wire, String description) {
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
    public static Optional<Environment> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(PROD);
            case 2 -> Optional.of(VEUA);
            case 3 -> Optional.of(PEUA);
            case 4 -> Optional.of(QAINT);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
