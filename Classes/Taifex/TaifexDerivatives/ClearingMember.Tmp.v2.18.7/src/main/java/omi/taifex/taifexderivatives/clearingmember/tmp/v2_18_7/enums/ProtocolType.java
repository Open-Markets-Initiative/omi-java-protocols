package omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.enums;

import java.util.Optional;

/**
 * Source of new order data, distinguishing the protocol the order was placed over.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ProtocolType {

    /**
     * Reserved
     */
    RESERVED((short) 0, "Reserved"),

    /**
     * Tmp
     */
    TMP((short) 1, "Tmp"),

    /**
     * Fix
     */
    FIX((short) 2, "Fix");

    private final short wire;

    private final String description;

    ProtocolType(short wire, String description) {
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
    public static Optional<ProtocolType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(RESERVED);
            case 1 -> Optional.of(TMP);
            case 2 -> Optional.of(FIX);
            default -> Optional.empty();
        };
    }
}
