package omi.hkex.hkexderivatives.fulltickrefresh.omd.v2_4.enums;

import java.util.Optional;

/**
 * The actual status of the instrument at start of the day
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InstrumentStatusCode {

    /**
     * Active
     */
    ACTIVE((short) 1, "Active"),

    /**
     * Suspended
     */
    SUSPENDED((short) 2, "Suspended"),

    /**
     * Delisted
     */
    DELISTED((short) 4, "Delisted");

    private final short wire;

    private final String description;

    InstrumentStatusCode(short wire, String description) {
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
    public static Optional<InstrumentStatusCode> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(ACTIVE);
            case 2 -> Optional.of(SUSPENDED);
            case 4 -> Optional.of(DELISTED);
            default -> Optional.empty();
        };
    }
}
