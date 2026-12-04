package omi.memx.memxequities.memo.sbe.v1_9.enums;

import java.util.Optional;

/**
 * When ExecRestatementReason = 99 (Other) this field contains additional information about the restatement.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExtendedRestatementReason {

    /**
     * None
     */
    NONE((short) 0, "None"),

    /**
     * SetNBBO
     */
    SET_NBBO((short) 1, "SetNBBO"),

    /**
     * JoinedNBBO
     */
    JOINED_NBBO((short) 2, "JoinedNBBO"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue"),

    /**
     * ExtendedRestatementReason
     */
    NO_VALUE((short) 255, "ExtendedRestatementReason");

    private final short wire;

    private final String description;

    ExtendedRestatementReason(short wire, String description) {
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
    public static Optional<ExtendedRestatementReason> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NONE);
            case 1 -> Optional.of(SET_NBBO);
            case 2 -> Optional.of(JOINED_NBBO);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
