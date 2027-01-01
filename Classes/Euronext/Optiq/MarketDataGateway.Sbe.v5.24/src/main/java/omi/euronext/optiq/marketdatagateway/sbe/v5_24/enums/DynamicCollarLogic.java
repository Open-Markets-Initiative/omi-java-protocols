package omi.euronext.optiq.marketdatagateway.sbe.v5_24.enums;

import java.util.Optional;

/**
 * dynamicCollarLogic
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DynamicCollarLogic {

    /**
     * Not_Active
     */
    NOT_ACTIVE((short) 0, "Not_Active"),

    /**
     * No_Halt_with_Reject
     */
    NO_HALT_WITH_REJECT((short) 2, "No_Halt_with_Reject"),

    /**
     * Halt_with_Acceptation
     */
    HALT_WITH_ACCEPTATION((short) 3, "Halt_with_Acceptation"),

    /**
     * dynamicCollarLogic
     */
    NO_VALUE((short) 255, "dynamicCollarLogic");

    private final short wire;

    private final String description;

    DynamicCollarLogic(short wire, String description) {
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
    public static Optional<DynamicCollarLogic> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NOT_ACTIVE);
            case 2 -> Optional.of(NO_HALT_WITH_REJECT);
            case 3 -> Optional.of(HALT_WITH_ACCEPTATION);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
