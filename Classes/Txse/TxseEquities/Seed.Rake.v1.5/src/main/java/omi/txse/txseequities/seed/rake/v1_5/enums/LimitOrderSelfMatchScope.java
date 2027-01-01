package omi.txse.txseequities.seed.rake.v1_5.enums;

import java.util.Optional;

/**
 * Enum LimitOrderSelfMatchScope. Determines the scope for self-match prevention.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum LimitOrderSelfMatchScope {

    /**
     * Match prevention applies to all orders from the same Member.
     */
    BY_MEMBER((byte) 0, "Match prevention applies to all orders from the same Member."),

    /**
     * Match prevention applies to orders from the same Member with the same MPID.
     */
    BY_MPID((byte) 1, "Match prevention applies to orders from the same Member with the same MPID."),

    /**
     * Match prevention applies to orders from the same Member within the same Member Group.
     */
    BY_MEMBER_GROUP((byte) 2, "Match prevention applies to orders from the same Member within the same Member Group."),

    /**
     * Match prevention applies to orders from the same Member with the same MPID and Member Group.
     */
    BY_MPID_AND_MEMBER_GROUP((byte) 3, "Match prevention applies to orders from the same Member with the same MPID and Member Group.");

    private final byte wire;

    private final String description;

    LimitOrderSelfMatchScope(byte wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public byte wire() {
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
    public static Optional<LimitOrderSelfMatchScope> fromWire(byte wire) {
        return switch (wire) {
            case 0 -> Optional.of(BY_MEMBER);
            case 1 -> Optional.of(BY_MPID);
            case 2 -> Optional.of(BY_MEMBER_GROUP);
            case 3 -> Optional.of(BY_MPID_AND_MEMBER_GROUP);
            default -> Optional.empty();
        };
    }
}
