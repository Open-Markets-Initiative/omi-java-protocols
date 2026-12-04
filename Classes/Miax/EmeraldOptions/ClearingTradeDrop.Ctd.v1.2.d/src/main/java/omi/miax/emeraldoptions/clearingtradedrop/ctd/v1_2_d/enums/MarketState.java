package omi.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_d.enums;

import java.util.Optional;

/**
 * Simple Market State
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketState {

    /**
     * Free Trading
     */
    FREE_TRADING('T', "Free Trading"),

    /**
     * Auction
     */
    AUCTION('A', "Auction"),

    /**
     * Halted
     */
    HALTED('H', "Halted"),

    /**
     * Non Tradable
     */
    NON_TRADABLE('N', "Non Tradable"),

    /**
     * ‘ ‘ (space) = Not applicable (for eg: not applicable for manual trades or for stock leg)
     */
    NOT_APPLICABLE(' ', "\u2018 \u2018 (space) = Not applicable (for eg: not applicable for manual trades or for stock leg)");

    private final char wire;

    private final String description;

    MarketState(char wire, String description) {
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
    public static Optional<MarketState> fromWire(char wire) {
        return switch (wire) {
            case 'T' -> Optional.of(FREE_TRADING);
            case 'A' -> Optional.of(AUCTION);
            case 'H' -> Optional.of(HALTED);
            case 'N' -> Optional.of(NON_TRADABLE);
            case ' ' -> Optional.of(NOT_APPLICABLE);
            default -> Optional.empty();
        };
    }
}
