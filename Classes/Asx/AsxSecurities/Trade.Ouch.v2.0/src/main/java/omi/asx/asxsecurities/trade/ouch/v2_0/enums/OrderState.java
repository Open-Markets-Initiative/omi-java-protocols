package omi.asx.asxsecurities.trade.ouch.v2_0.enums;

import java.util.Optional;

/**
 * Current state of the order.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderState {

    /**
     * On book
     */
    ON_BOOK((short) 1, "On book"),

    /**
     * Not on book
     */
    NOT_ON_BOOK((short) 2, "Not on book"),

    /**
     * OUCH ownership lost
     */
    OUCH_OWNERSHIP_LOST((short) 99, "OUCH ownership lost");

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
            case 99 -> Optional.of(OUCH_OWNERSHIP_LOST);
            default -> Optional.empty();
        };
    }
}
