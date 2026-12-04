package omi.memx.memxoptions.memo.sbe.v1_10_a.enums;

import java.util.Optional;

/**
 * Defines the frequency of a MEMO for Options - SBE - v1.10 COPYRIGHT MEMX LLC 2025. ALL RIGHTS RESERVED. 38 Field Offset Length Type Tag Ref Num Req'd Description reprice. If this tag is not sent then the order will not be repriced.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RepriceFrequency {

    /**
     * SingleReprice
     */
    SINGLE_REPRICE((short) 0, "SingleReprice"),

    /**
     * ContinuousReprice
     */
    CONTINUOUS_REPRICE((short) 1, "ContinuousReprice"),

    /**
     * None
     */
    NONE((short) 2, "None"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue"),

    /**
     * RepriceFrequency
     */
    NO_VALUE((short) 255, "RepriceFrequency");

    private final short wire;

    private final String description;

    RepriceFrequency(short wire, String description) {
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
    public static Optional<RepriceFrequency> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(SINGLE_REPRICE);
            case 1 -> Optional.of(CONTINUOUS_REPRICE);
            case 2 -> Optional.of(NONE);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
