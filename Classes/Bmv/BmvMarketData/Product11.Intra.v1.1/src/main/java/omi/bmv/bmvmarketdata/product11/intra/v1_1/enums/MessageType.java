package omi.bmv.bmvmarketdata.product11.intra.v1_1.enums;

import java.util.Optional;

/**
 * Code identifying the message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * The system of events message is used to inform that an event has occurred, which needs to be of public domain.
     */
    EVENTS_SYSTEM_MESSAGE((short) 83, "The system of events message is used to inform that an event has occurred, which needs to be of public domain."),

    /**
     * This message is sent when a transaction is cancelled from the BMV system.
     */
    TRADE_CANCELLATION_MESSAGE((short) 72, "This message is sent when a transaction is cancelled from the BMV system."),

    /**
     * Contains information on any BMV accepted transaction.
     */
    CAPITAL_TRADES_MESSAGE((short) 80, "Contains information on any BMV accepted transaction."),

    /**
     * Sent whenever there is a debt or capital instrument placement.
     */
    REGISTRY_OPERATIONS_MESSAGE((short) 90, "Sent whenever there is a debt or capital instrument placement."),

    /**
     * Trade from a Public offering.
     */
    PUBLIC_OFFERINGS_MESSAGE((short) 66, "Trade from a Public offering.");

    private final short wire;

    private final String description;

    MessageType(short wire, String description) {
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
    public static Optional<MessageType> fromWire(short wire) {
        return switch (wire) {
            case 83 -> Optional.of(EVENTS_SYSTEM_MESSAGE);
            case 72 -> Optional.of(TRADE_CANCELLATION_MESSAGE);
            case 80 -> Optional.of(CAPITAL_TRADES_MESSAGE);
            case 90 -> Optional.of(REGISTRY_OPERATIONS_MESSAGE);
            case 66 -> Optional.of(PUBLIC_OFFERINGS_MESSAGE);
            default -> Optional.empty();
        };
    }
}
