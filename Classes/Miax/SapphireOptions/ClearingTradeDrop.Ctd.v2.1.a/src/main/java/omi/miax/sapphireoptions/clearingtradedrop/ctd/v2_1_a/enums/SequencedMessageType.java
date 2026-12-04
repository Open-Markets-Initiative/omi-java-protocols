package omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

import java.util.Optional;

/**
 * Message type of the application message the sequenced data packet carries
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * This message format is used to notify firms of the state changes of the system. Firms can use notifications as triggers in their system to ensure electronic synchronization of systems.
     */
    SYSTEM_STATE('S', "This message format is used to notify firms of the state changes of the system. Firms can use notifications as triggers in their system to ensure electronic synchronization of systems."),

    /**
     * This is the message format that will be used to disseminate all Sapphire trade related content for entitled parties. Sapphire sends trades, trade corrections and trade cancels using this message. This is a sequenced message.
     */
    TRADE_MESSAGE('T', "This is the message format that will be used to disseminate all Sapphire trade related content for entitled parties. Sapphire sends trades, trade corrections and trade cancels using this message. This is a sequenced message."),

    /**
     * Firms configured to use Risk Protection Monitoring will receive User Notification communicating the status of Risk checks. Field Event Type is used to determine the reason for the notification. The following message will be used to disseminate all Sapphire Risk Protection Monitor (RPM) related notifications. Sequenced and UnSequenced Pkt based on Event Type: solicited event types (T, R, W, D, A, P, U) are Sequenced messages at the SesM protocol level and recoverable; unsolicited (S) are Unsequenced and not recoverable.
     */
    RISK_NOTIFICATION_MESSAGE('R', "Firms configured to use Risk Protection Monitoring will receive User Notification communicating the status of Risk checks. Field Event Type is used to determine the reason for the notification. The following message will be used to disseminate all Sapphire Risk Protection Monitor (RPM) related notifications. Sequenced and UnSequenced Pkt based on Event Type: solicited event types (T, R, W, D, A, P, U) are Sequenced messages at the SesM protocol level and recoverable; unsolicited (S) are Unsequenced and not recoverable.");

    private final char wire;

    private final String description;

    SequencedMessageType(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<SequencedMessageType> fromWire(char wire) {
        return switch (wire) {
            case 'S' -> Optional.of(SYSTEM_STATE);
            case 'T' -> Optional.of(TRADE_MESSAGE);
            case 'R' -> Optional.of(RISK_NOTIFICATION_MESSAGE);
            default -> Optional.empty();
        };
    }
}
