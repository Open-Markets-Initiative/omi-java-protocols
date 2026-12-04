package omi.bist.borsaistanbul.geniuminet.ouch.v2025_0206.enums;

import java.util.Optional;

/**
 * Order state
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderState {

    /**
     * On Book
     */
    ON_BOOK((short) 1, "On Book"),

    /**
     * Not On Book
     */
    NOT_ON_BOOK((short) 2, "Not On Book"),

    /**
     * Paused
     */
    PAUSED((short) 98, "Paused"),

    /**
     * Ouch Order Ownership Lost
     */
    OUCH_ORDER_OWNERSHIP_LOST((short) 99, "Ouch Order Ownership Lost");

    private final short wire;

    private final String description;

    OrderState(short wire, String description) {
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
    public static Optional<OrderState> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(ON_BOOK);
            case 2 -> Optional.of(NOT_ON_BOOK);
            case 98 -> Optional.of(PAUSED);
            case 99 -> Optional.of(OUCH_ORDER_OWNERSHIP_LOST);
            default -> Optional.empty();
        };
    }
}
