package omi.gpw.wse.quotes.xdp.v6_8.enums;

import java.util.Optional;

/**
 * IOI trade type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeType {

    /**
     * Block Trade
     */
    BLOCK_TRADE('O', "Block Trade"),

    /**
     * Biso Trade
     */
    BISO_TRADE('S', "Biso Trade");

    private final char wire;

    private final String description;

    TradeType(char wire, String description) {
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
    public static Optional<TradeType> fromWire(char wire) {
        return switch (wire) {
            case 'O' -> Optional.of(BLOCK_TRADE);
            case 'S' -> Optional.of(BISO_TRADE);
            default -> Optional.empty();
        };
    }
}
