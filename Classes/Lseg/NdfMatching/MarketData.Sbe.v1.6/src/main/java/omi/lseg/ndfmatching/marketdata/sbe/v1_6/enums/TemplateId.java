package omi.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

import java.util.Optional;

/**
 * Identifier of the message type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * NegotiateMessage
     */
    NEGOTIATE_MESSAGE(500, "NegotiateMessage"),

    /**
     * EstablishMessage
     */
    ESTABLISH_MESSAGE(501, "EstablishMessage"),

    /**
     * SessionRejectMessage
     */
    SESSION_REJECT_MESSAGE(502, "SessionRejectMessage"),

    /**
     * TerminateMessage
     */
    TERMINATE_MESSAGE(503, "TerminateMessage"),

    /**
     * HeartbeatMessage
     */
    HEARTBEAT_MESSAGE(504, "HeartbeatMessage"),

    /**
     * TopicMessage
     */
    TOPIC_MESSAGE(510, "TopicMessage"),

    /**
     * ContextMessage
     */
    CONTEXT_MESSAGE(511, "ContextMessage"),

    /**
     * FinishedSendingMessage
     */
    FINISHED_SENDING_MESSAGE(512, "FinishedSendingMessage"),

    /**
     * SecurityDefinitionRequestMessage
     */
    SECURITY_DEFINITION_REQUEST_MESSAGE(2, "SecurityDefinitionRequestMessage"),

    /**
     * MarketDataRequestMessage
     */
    MARKET_DATA_REQUEST_MESSAGE(3, "MarketDataRequestMessage"),

    /**
     * MarketDataRequestRejectionMessage
     */
    MARKET_DATA_REQUEST_REJECTION_MESSAGE(6, "MarketDataRequestRejectionMessage"),

    /**
     * SecurityDefinitionMessage
     */
    SECURITY_DEFINITION_MESSAGE(7, "SecurityDefinitionMessage"),

    /**
     * MarketDataSnapshotFullRefreshMessage
     */
    MARKET_DATA_SNAPSHOT_FULL_REFRESH_MESSAGE(8, "MarketDataSnapshotFullRefreshMessage"),

    /**
     * MarketDataIncrementalRefreshMessage
     */
    MARKET_DATA_INCREMENTAL_REFRESH_MESSAGE(9, "MarketDataIncrementalRefreshMessage"),

    /**
     * SecurityStatusMessage
     */
    SECURITY_STATUS_MESSAGE(10, "SecurityStatusMessage"),

    /**
     * EndOfConflationMessage
     */
    END_OF_CONFLATION_MESSAGE(11, "EndOfConflationMessage"),

    /**
     * EncryptedWrapMessage
     */
    ENCRYPTED_WRAP_MESSAGE(12, "EncryptedWrapMessage");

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
            case 500 -> Optional.of(NEGOTIATE_MESSAGE);
            case 501 -> Optional.of(ESTABLISH_MESSAGE);
            case 502 -> Optional.of(SESSION_REJECT_MESSAGE);
            case 503 -> Optional.of(TERMINATE_MESSAGE);
            case 504 -> Optional.of(HEARTBEAT_MESSAGE);
            case 510 -> Optional.of(TOPIC_MESSAGE);
            case 511 -> Optional.of(CONTEXT_MESSAGE);
            case 512 -> Optional.of(FINISHED_SENDING_MESSAGE);
            case 2 -> Optional.of(SECURITY_DEFINITION_REQUEST_MESSAGE);
            case 3 -> Optional.of(MARKET_DATA_REQUEST_MESSAGE);
            case 6 -> Optional.of(MARKET_DATA_REQUEST_REJECTION_MESSAGE);
            case 7 -> Optional.of(SECURITY_DEFINITION_MESSAGE);
            case 8 -> Optional.of(MARKET_DATA_SNAPSHOT_FULL_REFRESH_MESSAGE);
            case 9 -> Optional.of(MARKET_DATA_INCREMENTAL_REFRESH_MESSAGE);
            case 10 -> Optional.of(SECURITY_STATUS_MESSAGE);
            case 11 -> Optional.of(END_OF_CONFLATION_MESSAGE);
            case 12 -> Optional.of(ENCRYPTED_WRAP_MESSAGE);
            default -> Optional.empty();
        };
    }
}
