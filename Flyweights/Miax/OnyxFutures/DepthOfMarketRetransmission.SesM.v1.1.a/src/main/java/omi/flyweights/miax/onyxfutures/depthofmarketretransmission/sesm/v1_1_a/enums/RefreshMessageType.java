package omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_a.enums;

/**
 * Category of data being refreshed
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RefreshMessageType {

    /**
     * Refresh of all simple and complex instrument definitions
     */
    SIMPLE_COMPLEX_INSTRUMENT_DEFINITION_REFRESH('I'),

    /**
     * Refresh of the trading status of every instrument
     */
    INSTRUMENT_TRADING_STATUS_REFRESH('T'),

    /**
     * Refresh of the current system state
     */
    SYSTEM_STATE_REFRESH('S'),

    /**
     * Ordered replay of every message needed to rebuild the book
     */
    ORDER_BOOK_REFRESH('O');

    private static final RefreshMessageType[] BY_WIRE = new RefreshMessageType[256];

    static {
        for (RefreshMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RefreshMessageType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static RefreshMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
