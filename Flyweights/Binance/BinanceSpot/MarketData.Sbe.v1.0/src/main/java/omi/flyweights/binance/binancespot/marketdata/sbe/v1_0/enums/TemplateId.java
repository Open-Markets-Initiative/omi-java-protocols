package omi.flyweights.binance.binancespot.marketdata.sbe.v1_0.enums;

/**
 * Template id of the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * TradesStreamEventMessage
     */
    TRADES_STREAM_EVENT_MESSAGE(10000),

    /**
     * BestBidAskStreamEventMessage
     */
    BEST_BID_ASK_STREAM_EVENT_MESSAGE(10001),

    /**
     * DepthSnapshotStreamEventMessage
     */
    DEPTH_SNAPSHOT_STREAM_EVENT_MESSAGE(10002),

    /**
     * DepthDiffStreamEventMessage
     */
    DEPTH_DIFF_STREAM_EVENT_MESSAGE(10003);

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
