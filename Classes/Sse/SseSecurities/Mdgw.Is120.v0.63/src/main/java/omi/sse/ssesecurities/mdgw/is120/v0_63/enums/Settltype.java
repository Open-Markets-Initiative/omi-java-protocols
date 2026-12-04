package omi.sse.ssesecurities.mdgw.is120.v0_63.enums;

import java.util.Optional;

/**
 * Settlement method
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Settltype {

    /**
     * Net settlement
     */
    NET_SETTLEMENT((short) 1, "Net settlement"),

    /**
     * RTGS
     */
    RTGS((short) 2, "RTGS");

    private final short wire;

    private final String description;

    Settltype(short wire, String description) {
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
    public static Optional<Settltype> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(NET_SETTLEMENT);
            case 2 -> Optional.of(RTGS);
            default -> Optional.empty();
        };
    }
}
