package omi.memx.memxequities.memo.sbe.v1_1.enums;

import java.util.Optional;

/**
 * Defines the replenishment size behavior for a reserve order. This should be MEMO SBE v1.12 COPYRIGHT MEMX LLC 2023. ALL RIGHTS RESERVED. 26 Field Offset Length Type Tag Ref Num Req'd Description null for a fully displayed order.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DisplayMethod {

    /**
     * Initial
     */
    INITIAL((short) 1, "Initial"),

    /**
     * Random
     */
    RANDOM((short) 2, "Random"),

    /**
     * Undisclosed
     */
    UNDISCLOSED((short) 3, "Undisclosed"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue"),

    /**
     * DisplayMethod
     */
    NO_VALUE((short) 255, "DisplayMethod");

    private final short wire;

    private final String description;

    DisplayMethod(short wire, String description) {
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
    public static Optional<DisplayMethod> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(INITIAL);
            case 2 -> Optional.of(RANDOM);
            case 3 -> Optional.of(UNDISCLOSED);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
