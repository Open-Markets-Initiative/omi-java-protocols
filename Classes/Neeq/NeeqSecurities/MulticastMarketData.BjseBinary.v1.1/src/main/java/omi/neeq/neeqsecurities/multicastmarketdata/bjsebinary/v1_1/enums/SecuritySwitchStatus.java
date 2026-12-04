package omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.enums;

import java.util.Optional;

/**
 * Switch status
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum SecuritySwitchStatus {

    /**
     * No
     */
    NO(0, "No"),

    /**
     * Yes
     */
    YES(1, "Yes");

    private final int wire;

    private final String description;

    SecuritySwitchStatus(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<SecuritySwitchStatus> fromWire(int wire) {
        return switch (wire) {
            case 0 -> Optional.of(NO);
            case 1 -> Optional.of(YES);
            default -> Optional.empty();
        };
    }
}
