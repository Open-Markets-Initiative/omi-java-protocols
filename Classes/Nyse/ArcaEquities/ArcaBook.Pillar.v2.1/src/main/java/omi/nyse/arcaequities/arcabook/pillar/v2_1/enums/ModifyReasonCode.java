package omi.nyse.arcaequities.arcabook.pillar.v2_1.enums;

import java.util.Optional;

/**
 * Modify Reason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ModifyReasonCode {

    /**
     * Change Lost Position In Book
     */
    CHANGE_LOST_POSITION_IN_BOOK((short) 5, "Change Lost Position In Book"),

    /**
     * Routed Keep Position In Book
     */
    ROUTED_KEEP_POSITION_IN_BOOK((short) 6, "Routed Keep Position In Book"),

    /**
     * Modify Fill Keep Position
     */
    MODIFY_FILL_KEEP_POSITION((short) 7, "Modify Fill Keep Position"),

    /**
     * Default
     */
    DEFAULT((short) 0, "Default");

    private final short wire;

    private final String description;

    ModifyReasonCode(short wire, String description) {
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
    public static Optional<ModifyReasonCode> fromWire(short wire) {
        return switch (wire) {
            case 5 -> Optional.of(CHANGE_LOST_POSITION_IN_BOOK);
            case 6 -> Optional.of(ROUTED_KEEP_POSITION_IN_BOOK);
            case 7 -> Optional.of(MODIFY_FILL_KEEP_POSITION);
            case 0 -> Optional.of(DEFAULT);
            default -> Optional.empty();
        };
    }
}
