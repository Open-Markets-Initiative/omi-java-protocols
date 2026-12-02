package omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.enums;

/**
 * The type of this message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MsgType {

    /**
     * Sent to reset the sequence number at start of day and in response to failures. The message carries its own valid sequence number in the header.
     */
    SEQUENCE_NUMBER_RESET_MESSAGE(1),

    /**
     * Sent to subscribers connected to the Tcp retransmission server to show the connection is still alive. There is no message body.
     */
    HEARTBEAT_MESSAGE(2),

    /**
     * Sent when the requested messages cannot be retransmitted.
     */
    MESSAGE_UNAVAILABLE_MESSAGE(5),

    /**
     * Sent in response to a Refresh Quote Request, and automatically when there are intraday symbol additions. The same body as a Quote message with the symbol and Cusip appended.
     */
    REFRESH_QUOTE_MESSAGE(23),

    /**
     * Maps a symbol index to its bond symbol and Cusip.
     */
    SYMBOL_INDEX_MAPPING_MESSAGE(26),

    /**
     * The L1 top of book quote for a bond.
     */
    QUOTE_MESSAGE(141);

    private static final MsgType[] VALUES = values();

    private final int wire;

    MsgType(int wire) {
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
    public static MsgType get(int wire) {
        for (MsgType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
