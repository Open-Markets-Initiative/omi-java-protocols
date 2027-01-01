package omi.miax.sapphireoptions.expressorders.meo.v1_3_a.enums;

import java.util.Optional;

/**
 * Bulk order status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BulkOrderStatus {

    /**
     * Bulk Liquidity Block Is Valid
     */
    BULK_LIQUIDITY_BLOCK_IS_VALID(' ', "Bulk Liquidity Block Is Valid"),

    /**
     * Invalid Bulk Liquidity Block
     */
    INVALID_BULK_LIQUIDITY_BLOCK('R', "Invalid Bulk Liquidity Block"),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z', "Undefined Error");

    private final char wire;

    private final String description;

    BulkOrderStatus(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<BulkOrderStatus> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(BULK_LIQUIDITY_BLOCK_IS_VALID);
            case 'R' -> Optional.of(INVALID_BULK_LIQUIDITY_BLOCK);
            case 'Z' -> Optional.of(UNDEFINED_ERROR);
            default -> Optional.empty();
        };
    }
}
