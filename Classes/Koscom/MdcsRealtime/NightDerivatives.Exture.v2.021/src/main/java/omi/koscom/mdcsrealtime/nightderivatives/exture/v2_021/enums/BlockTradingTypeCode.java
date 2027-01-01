package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * Y: Relevant to block trading (CLASS: 3year KTB Futures, USD Futures, Euro Futures and JPY Futures) N: No relevant to block trading.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BlockTradingTypeCode {

    /**
     * Relevant to block trading (CLASS: 3year KTB Futures, USD Futures, Euro Futures and JPY Futures)
     */
    RELEVANT_TO_BLOCK_TRADING('Y', "Relevant to block trading (CLASS: 3year KTB Futures, USD Futures, Euro Futures and JPY Futures)"),

    /**
     * No relevant to block trading
     */
    NOT_RELEVANT_TO_BLOCK_TRADING('N', "No relevant to block trading");

    private final char wire;

    private final String description;

    BlockTradingTypeCode(char wire, String description) {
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
    public static Optional<BlockTradingTypeCode> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(RELEVANT_TO_BLOCK_TRADING);
            case 'N' -> Optional.of(NOT_RELEVANT_TO_BLOCK_TRADING);
            default -> Optional.empty();
        };
    }
}
