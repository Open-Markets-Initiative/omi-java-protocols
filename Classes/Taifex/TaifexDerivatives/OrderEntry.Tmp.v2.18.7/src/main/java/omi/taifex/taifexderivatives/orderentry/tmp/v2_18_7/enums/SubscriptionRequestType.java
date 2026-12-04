package omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums;

import java.util.Optional;

/**
 * Status subscription type.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SubscriptionRequestType {

    /**
     * Current Status
     */
    CURRENT_STATUS((short) 0, "Current Status"),

    /**
     * Current Plus Subsequent Changes
     */
    CURRENT_PLUS_SUBSEQUENT_CHANGES((short) 1, "Current Plus Subsequent Changes"),

    /**
     * Cancel Status Subscription
     */
    CANCEL_STATUS_SUBSCRIPTION((short) 2, "Cancel Status Subscription");

    private final short wire;

    private final String description;

    SubscriptionRequestType(short wire, String description) {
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
    public static Optional<SubscriptionRequestType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(CURRENT_STATUS);
            case 1 -> Optional.of(CURRENT_PLUS_SUBSEQUENT_CHANGES);
            case 2 -> Optional.of(CANCEL_STATUS_SUBSCRIPTION);
            default -> Optional.empty();
        };
    }
}
