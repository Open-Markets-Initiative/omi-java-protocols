package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * To distinguish whether the base price of underlying asset is adjusted by integral multiple(open interest) or non-integral multiple(trading multipler) N: Normal O: Open interest C: Trading multiplier.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BasePriceAdjustmentTypeCode {

    /**
     * Normal
     */
    NORMAL('N', "Normal"),

    /**
     * Open Interest
     */
    OPEN_INTEREST('O', "Open Interest"),

    /**
     * Trading Multiplier
     */
    TRADING_MULTIPLIER('C', "Trading Multiplier");

    private final char wire;

    private final String description;

    BasePriceAdjustmentTypeCode(char wire, String description) {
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
    public static Optional<BasePriceAdjustmentTypeCode> fromWire(char wire) {
        return switch (wire) {
            case 'N' -> Optional.of(NORMAL);
            case 'O' -> Optional.of(OPEN_INTEREST);
            case 'C' -> Optional.of(TRADING_MULTIPLIER);
            default -> Optional.empty();
        };
    }
}
