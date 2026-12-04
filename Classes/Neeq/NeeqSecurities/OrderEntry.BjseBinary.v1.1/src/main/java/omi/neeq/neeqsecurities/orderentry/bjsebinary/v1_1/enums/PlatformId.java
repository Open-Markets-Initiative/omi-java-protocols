package omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.enums;

import java.util.Optional;

/**
 * Platform number
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum PlatformId {

    /**
     * Fixed Income Platform
     */
    FIXED_INCOME_PLATFORM(2, "Fixed Income Platform");

    private final int wire;

    private final String description;

    PlatformId(int wire, String description) {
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
    public static Optional<PlatformId> fromWire(int wire) {
        return wire == 2 ? Optional.of(FIXED_INCOME_PLATFORM) : Optional.empty();
    }
}
