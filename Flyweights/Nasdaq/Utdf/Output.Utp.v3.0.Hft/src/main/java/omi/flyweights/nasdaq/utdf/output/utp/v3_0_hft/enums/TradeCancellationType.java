package omi.flyweights.nasdaq.utdf.output.utp.v3_0_hft.enums;

/**
 * Trade Cancellation Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCancellationType {

    /**
     * Cancel
     */
    CANCEL('C'),

    /**
     * Error
     */
    ERROR('E');

    private static final TradeCancellationType[] BY_WIRE = new TradeCancellationType[256];

    static {
        for (TradeCancellationType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeCancellationType(char wire) {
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
    public static TradeCancellationType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
