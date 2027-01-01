package omi.memx.memxoptions.memo.sbe.v1_10_a.enums;

import java.util.Optional;

/**
 * Status of request (Accepted or Rejected)
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AllocStatus {

    /**
     * Accepted
     */
    ACCEPTED((short) 0, "Accepted"),

    /**
     * BlockLevelReject
     */
    BLOCK_LEVEL_REJECT((short) 1, "BlockLevelReject"),

    /**
     * AccountLevelReject
     */
    ACCOUNT_LEVEL_REJECT((short) 2, "AccountLevelReject"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue");

    private final short wire;

    private final String description;

    AllocStatus(short wire, String description) {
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
    public static Optional<AllocStatus> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(ACCEPTED);
            case 1 -> Optional.of(BLOCK_LEVEL_REJECT);
            case 2 -> Optional.of(ACCOUNT_LEVEL_REJECT);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
