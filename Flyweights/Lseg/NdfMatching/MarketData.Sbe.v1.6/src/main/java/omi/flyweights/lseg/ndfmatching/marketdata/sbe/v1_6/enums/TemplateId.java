package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

/**
 * Identifier of the message type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * NegotiateMessage
     */
    NEGOTIATE_MESSAGE(500),

    /**
     * EstablishMessage
     */
    ESTABLISH_MESSAGE(501),

    /**
     * SessionRejectMessage
     */
    SESSION_REJECT_MESSAGE(502),

    /**
     * TerminateMessage
     */
    TERMINATE_MESSAGE(503),

    /**
     * HeartbeatMessage
     */
    HEARTBEAT_MESSAGE(504),

    /**
     * TopicMessage
     */
    TOPIC_MESSAGE(510),

    /**
     * ContextMessage
     */
    CONTEXT_MESSAGE(511),

    /**
     * FinishedSendingMessage
     */
    FINISHED_SENDING_MESSAGE(512),

    /**
     * SecurityDefinitionRequestMessage
     */
    SECURITY_DEFINITION_REQUEST_MESSAGE(2),

    /**
     * MarketDataRequestMessage
     */
    MARKET_DATA_REQUEST_MESSAGE(3),

    /**
     * MarketDataRequestRejectionMessage
     */
    MARKET_DATA_REQUEST_REJECTION_MESSAGE(6),

    /**
     * SecurityDefinitionMessage
     */
    SECURITY_DEFINITION_MESSAGE(7),

    /**
     * MarketDataSnapshotFullRefreshMessage
     */
    MARKET_DATA_SNAPSHOT_FULL_REFRESH_MESSAGE(8),

    /**
     * MarketDataIncrementalRefreshMessage
     */
    MARKET_DATA_INCREMENTAL_REFRESH_MESSAGE(9),

    /**
     * SecurityStatusMessage
     */
    SECURITY_STATUS_MESSAGE(10),

    /**
     * EndOfConflationMessage
     */
    END_OF_CONFLATION_MESSAGE(11),

    /**
     * EncryptedWrapMessage
     */
    ENCRYPTED_WRAP_MESSAGE(12);

    private static final TemplateId[] VALUES = values();

    private final int wire;

    TemplateId(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TemplateId get(int wire) {
        for (TemplateId value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
