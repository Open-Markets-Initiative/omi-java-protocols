package omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.enums;

import java.util.Optional;

/**
 * Subscription for unsolicited order priority update and repricing acknowledgements
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderPriorityUpdateAckSubscription {

    /**
     * No unsolicited order priority update or repricing acknowledgements
     */
    NOT_SUBSCRIBED((short) 0, "No unsolicited order priority update or repricing acknowledgements"),

    /**
     * Receive unsolicited order priority update acknowledgements
     */
    ORDER_PRIORITY_UPDATE_ONLY((short) 1, "Receive unsolicited order priority update acknowledgements"),

    /**
     * Receive unsolicited order priority update and repricing acknowledgements
     */
    ORDER_PRIORITY_UPDATE_AND_REPRICING((short) 2, "Receive unsolicited order priority update and repricing acknowledgements");

    private final short wire;

    private final String description;

    OrderPriorityUpdateAckSubscription(short wire, String description) {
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
    public static Optional<OrderPriorityUpdateAckSubscription> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NOT_SUBSCRIBED);
            case 1 -> Optional.of(ORDER_PRIORITY_UPDATE_ONLY);
            case 2 -> Optional.of(ORDER_PRIORITY_UPDATE_AND_REPRICING);
            default -> Optional.empty();
        };
    }
}
