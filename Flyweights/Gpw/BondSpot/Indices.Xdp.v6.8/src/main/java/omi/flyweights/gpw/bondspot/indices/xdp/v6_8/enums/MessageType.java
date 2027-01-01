package omi.flyweights.gpw.bondspot.indices.xdp.v6_8.enums;

/**
 * The type of this message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * The real time index message handles the real-time characteristics of an index
     */
    REAL_TIME_INDEX_MESSAGE(546),

    /**
     * The index summary message provides a summary of the data calculated in a stock index for a given day
     */
    INDEX_SUMMARY_MESSAGE(547),

    /**
     * Index portfolio
     */
    INDEX_PORTFOLIO_MESSAGE(548);

    private static final MessageType[] VALUES = values();

    private final int wire;

    MessageType(int wire) {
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
    public static MessageType get(int wire) {
        for (MessageType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
