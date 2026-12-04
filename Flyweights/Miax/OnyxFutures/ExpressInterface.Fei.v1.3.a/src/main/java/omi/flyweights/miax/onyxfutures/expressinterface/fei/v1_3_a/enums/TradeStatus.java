package omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.enums;

/**
 * Possible values:
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeStatus {

    /**
     * New Execution
     */
    NEW_EXECUTION('E'),

    /**
     * Price Size Correction
     */
    PRICE_SIZE_CORRECTION('C'),

    /**
     * Trade Cancellation (bust)
     */
    TRADE_CANCELLATION('X');

    private static final TradeStatus[] BY_WIRE = new TradeStatus[256];

    static {
        for (TradeStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeStatus(char wire) {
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
    public static TradeStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
