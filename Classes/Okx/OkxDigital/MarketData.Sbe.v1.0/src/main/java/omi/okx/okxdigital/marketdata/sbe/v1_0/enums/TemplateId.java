package omi.okx.okxdigital.marketdata.sbe.v1_0.enums;

import java.util.Optional;

/**
 * Template id of the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * BboTbtChannelEventMessage
     */
    BBO_TBT_CHANNEL_EVENT_MESSAGE(1000, "BboTbtChannelEventMessage"),

    /**
     * BooksL2TbtChannelEventMessage
     */
    BOOKS_L2_TBT_CHANNEL_EVENT_MESSAGE(1001, "BooksL2TbtChannelEventMessage"),

    /**
     * BooksL2TbtExponentUpdateEventMessage
     */
    BOOKS_L2_TBT_EXPONENT_UPDATE_EVENT_MESSAGE(1002, "BooksL2TbtExponentUpdateEventMessage"),

    /**
     * BooksL2TbtElpChannelEventMessage
     */
    BOOKS_L2_TBT_ELP_CHANNEL_EVENT_MESSAGE(1003, "BooksL2TbtElpChannelEventMessage"),

    /**
     * BooksL2TbtElpExponentUpdateEventMessage
     */
    BOOKS_L2_TBT_ELP_EXPONENT_UPDATE_EVENT_MESSAGE(1004, "BooksL2TbtElpExponentUpdateEventMessage"),

    /**
     * TradesChannelEventMessage
     */
    TRADES_CHANNEL_EVENT_MESSAGE(1005, "TradesChannelEventMessage"),

    /**
     * SnapshotDepthResponseEventMessage
     */
    SNAPSHOT_DEPTH_RESPONSE_EVENT_MESSAGE(1006, "SnapshotDepthResponseEventMessage");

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
            case 1000 -> Optional.of(BBO_TBT_CHANNEL_EVENT_MESSAGE);
            case 1001 -> Optional.of(BOOKS_L2_TBT_CHANNEL_EVENT_MESSAGE);
            case 1002 -> Optional.of(BOOKS_L2_TBT_EXPONENT_UPDATE_EVENT_MESSAGE);
            case 1003 -> Optional.of(BOOKS_L2_TBT_ELP_CHANNEL_EVENT_MESSAGE);
            case 1004 -> Optional.of(BOOKS_L2_TBT_ELP_EXPONENT_UPDATE_EVENT_MESSAGE);
            case 1005 -> Optional.of(TRADES_CHANNEL_EVENT_MESSAGE);
            case 1006 -> Optional.of(SNAPSHOT_DEPTH_RESPONSE_EVENT_MESSAGE);
            default -> Optional.empty();
        };
    }
}
