package omi.okx.okxdigital.private_.sbe.v1_0.enums;

import java.util.Optional;

/**
 * Template id of the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * OrdersChannelEventMessage
     */
    ORDERS_CHANNEL_EVENT_MESSAGE(1100, "OrdersChannelEventMessage"),

    /**
     * FillsChannelEventMessage
     */
    FILLS_CHANNEL_EVENT_MESSAGE(1101, "FillsChannelEventMessage");

    private final int wire;

    private final String description;

    TemplateId(int wire, String description) {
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
    public static Optional<TemplateId> fromWire(int wire) {
        return switch (wire) {
            case 1100 -> Optional.of(ORDERS_CHANNEL_EVENT_MESSAGE);
            case 1101 -> Optional.of(FILLS_CHANNEL_EVENT_MESSAGE);
            default -> Optional.empty();
        };
    }
}
