package omi.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

import java.util.Optional;

/**
 * ExDestination
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExDestination {

    /**
     * None
     */
    NONE((short) 101, "None"),

    /**
     * RMO
     */
    RMO((short) 102, "RMO"),

    /**
     * SEF
     */
    SEF((short) 103, "SEF"),

    /**
     * MTF
     */
    MTF((short) 104, "MTF"),

    /**
     * Local
     */
    LOCAL((short) 105, "Local");

    private final short wire;

    private final String description;

    ExDestination(short wire, String description) {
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
    public static Optional<ExDestination> fromWire(short wire) {
        return switch (wire) {
            case 101 -> Optional.of(NONE);
            case 102 -> Optional.of(RMO);
            case 103 -> Optional.of(SEF);
            case 104 -> Optional.of(MTF);
            case 105 -> Optional.of(LOCAL);
            default -> Optional.empty();
        };
    }
}
