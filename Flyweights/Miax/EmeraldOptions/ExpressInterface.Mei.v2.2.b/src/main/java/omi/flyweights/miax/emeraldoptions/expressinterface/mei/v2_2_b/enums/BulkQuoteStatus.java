package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_b.enums;

/**
 * Bulk Quote Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BulkQuoteStatus {

    /**
     * Bulk Quote Block Is Valid
     */
    BULK_QUOTE_BLOCK_IS_VALID(' '),

    /**
     * Invalid Bulk Quote Block
     */
    INVALID_BULK_QUOTE_BLOCK('R'),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z');

    private static final BulkQuoteStatus[] BY_WIRE = new BulkQuoteStatus[256];

    static {
        for (BulkQuoteStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BulkQuoteStatus(char wire) {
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
    public static BulkQuoteStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
