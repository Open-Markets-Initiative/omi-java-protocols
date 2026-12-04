package omi.binance.binancespot.marketdata.sbe.v1_0.enums;

import java.util.Optional;

/**
 * Template id of the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * TradesStreamEventMessage
     */
    TRADES_STREAM_EVENT_MESSAGE(10000, "TradesStreamEventMessage"),

    /**
     * BestBidAskStreamEventMessage
     */
    BEST_BID_ASK_STREAM_EVENT_MESSAGE(10001, "BestBidAskStreamEventMessage"),

    /**
     * DepthSnapshotStreamEventMessage
     */
    DEPTH_SNAPSHOT_STREAM_EVENT_MESSAGE(10002, "DepthSnapshotStreamEventMessage"),

    /**
     * DepthDiffStreamEventMessage
     */
    DEPTH_DIFF_STREAM_EVENT_MESSAGE(10003, "DepthDiffStreamEventMessage");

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
            case 10000 -> Optional.of(TRADES_STREAM_EVENT_MESSAGE);
            case 10001 -> Optional.of(BEST_BID_ASK_STREAM_EVENT_MESSAGE);
            case 10002 -> Optional.of(DEPTH_SNAPSHOT_STREAM_EVENT_MESSAGE);
            case 10003 -> Optional.of(DEPTH_DIFF_STREAM_EVENT_MESSAGE);
            default -> Optional.empty();
        };
    }
}
