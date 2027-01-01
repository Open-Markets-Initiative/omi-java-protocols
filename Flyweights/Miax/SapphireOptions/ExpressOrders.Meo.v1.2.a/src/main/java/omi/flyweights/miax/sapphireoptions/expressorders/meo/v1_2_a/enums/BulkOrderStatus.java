package omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_2_a.enums;

/**
 * Bulk order status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BulkOrderStatus {

    /**
     * Bulk Liquidity Block Is Valid
     */
    BULK_LIQUIDITY_BLOCK_IS_VALID(' '),

    /**
     * Invalid Bulk Liquidity Block
     */
    INVALID_BULK_LIQUIDITY_BLOCK('R'),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z');

    private static final BulkOrderStatus[] BY_WIRE = new BulkOrderStatus[256];

    static {
        for (BulkOrderStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BulkOrderStatus(char wire) {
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
    public static BulkOrderStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
