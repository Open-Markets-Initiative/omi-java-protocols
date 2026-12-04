package omi.flyweights.okx.okxdigital.marketdata.sbe.v1_0.enums;

/**
 * Template id of the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * BboTbtChannelEventMessage
     */
    BBO_TBT_CHANNEL_EVENT_MESSAGE(1000),

    /**
     * BooksL2TbtChannelEventMessage
     */
    BOOKS_L2_TBT_CHANNEL_EVENT_MESSAGE(1001),

    /**
     * BooksL2TbtExponentUpdateEventMessage
     */
    BOOKS_L2_TBT_EXPONENT_UPDATE_EVENT_MESSAGE(1002),

    /**
     * BooksL2TbtElpChannelEventMessage
     */
    BOOKS_L2_TBT_ELP_CHANNEL_EVENT_MESSAGE(1003),

    /**
     * BooksL2TbtElpExponentUpdateEventMessage
     */
    BOOKS_L2_TBT_ELP_EXPONENT_UPDATE_EVENT_MESSAGE(1004),

    /**
     * TradesChannelEventMessage
     */
    TRADES_CHANNEL_EVENT_MESSAGE(1005),

    /**
     * SnapshotDepthResponseEventMessage
     */
    SNAPSHOT_DEPTH_RESPONSE_EVENT_MESSAGE(1006);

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
