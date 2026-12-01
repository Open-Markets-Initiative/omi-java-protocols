package omi.nasdaq.ntxoptions.depthofmarket.itch.v1_3.enums;

import java.util.Optional;

/**
 * The BX auction session for which the message is being generated.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CrossType {

    /**
     * BX Opening/Reopening Auction
     */
    BX_OPENING_REOPENING('O', "BX Opening/Reopening Auction"),

    /**
     * BX Opening/Reopening Auction
     */
    PRICE_IMPROVEMENT_PRISM_AUCTION('P', "BX Opening/Reopening Auction");

    private final char wire;

    private final String description;

    CrossType(char wire, String description) {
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
    public static Optional<CrossType> fromWire(char wire) {
        return switch (wire) {
            case 'O' -> Optional.of(BX_OPENING_REOPENING);
            case 'P' -> Optional.of(PRICE_IMPROVEMENT_PRISM_AUCTION);
            default -> Optional.empty();
        };
    }
}
