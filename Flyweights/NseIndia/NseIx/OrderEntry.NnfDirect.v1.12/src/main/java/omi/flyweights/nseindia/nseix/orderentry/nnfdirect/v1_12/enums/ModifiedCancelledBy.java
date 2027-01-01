package omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums;

/**
 * Who modified or cancelled the order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ModifiedCancelledBy {

    /**
     * Trader
     */
    TRADER('T'),

    /**
     * Branch Manager
     */
    BRANCH_MANAGER('B'),

    /**
     * Corporate Manager
     */
    CORPORATE_MANAGER('M'),

    /**
     * Unmatched pre open order cancelled by the exchange
     */
    EXCHANGE('C'),

    /**
     * No Value
     */
    NO_VALUE(' ');

    private static final ModifiedCancelledBy[] BY_WIRE = new ModifiedCancelledBy[256];

    static {
        for (ModifiedCancelledBy value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ModifiedCancelledBy(char wire) {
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
    public static ModifiedCancelledBy get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
