package omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums;

import java.util.Optional;

/**
 * 1 = AOTC (A), 2 = DEAL (P), 3 = MTCH (R)
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderCapacity {

    /**
     * AOTC (A)
     */
    AOTC((short) 1, "AOTC (A)"),

    /**
     * DEAL (P)
     */
    DEAL((short) 2, "DEAL (P)"),

    /**
     * MTCH (R)
     */
    MTCH((short) 3, "MTCH (R)");

    private final short wire;

    private final String description;

    OrderCapacity(short wire, String description) {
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
    public static Optional<OrderCapacity> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(AOTC);
            case 2 -> Optional.of(DEAL);
            case 3 -> Optional.of(MTCH);
            default -> Optional.empty();
        };
    }
}
