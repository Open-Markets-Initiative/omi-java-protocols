package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * 0: N/A(Common Stock) 1: Old Preferred Stock 2: New Preferred Stock 9: Other types of Stocks.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OtherStockTypeCode {

    /**
     * N/A(Common Stock)
     */
    COMMON_STOCK('0', "N/A(Common Stock)"),

    /**
     * Old Preferred Stock
     */
    OLD_PREFERRED_STOCK('1', "Old Preferred Stock"),

    /**
     * New Preferred Stock
     */
    NEW_PREFERRED_STOCK('2', "New Preferred Stock"),

    /**
     * Other Types Of Stocks
     */
    OTHER_TYPES_OF_STOCKS('9', "Other Types Of Stocks");

    private final char wire;

    private final String description;

    OtherStockTypeCode(char wire, String description) {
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
    public static Optional<OtherStockTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(COMMON_STOCK);
            case '1' -> Optional.of(OLD_PREFERRED_STOCK);
            case '2' -> Optional.of(NEW_PREFERRED_STOCK);
            case '9' -> Optional.of(OTHER_TYPES_OF_STOCKS);
            default -> Optional.empty();
        };
    }
}
