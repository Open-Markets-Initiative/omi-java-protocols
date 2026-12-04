package omi.blueoceanats.blueequities.memo.sbe.v1_14.enums;

import java.util.Optional;

/**
 * Identifies the type or role of the Party Id specified
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PartyRole {

    /**
     * ExecutingFirm
     */
    EXECUTING_FIRM((short) 1, "ExecutingFirm");

    private final short wire;

    private final String description;

    PartyRole(short wire, String description) {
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
    public static Optional<PartyRole> fromWire(short wire) {
        return wire == 1 ? Optional.of(EXECUTING_FIRM) : Optional.empty();
    }
}
