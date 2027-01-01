package omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.enums;

import java.util.Optional;

/**
 * Whether the security is permitted to trade
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PermittedToTrade {

    /**
     * Listed but not permitted to trade
     */
    LISTED_NOT_PERMITTED((short) 0, "Listed but not permitted to trade"),

    /**
     * Permitted to trade
     */
    PERMITTED((short) 1, "Permitted to trade");

    private final short wire;

    private final String description;

    PermittedToTrade(short wire, String description) {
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
    public static Optional<PermittedToTrade> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(LISTED_NOT_PERMITTED);
            case 1 -> Optional.of(PERMITTED);
            default -> Optional.empty();
        };
    }
}
