package omi.qse.qsecash.marketdata.xdp.v2_6.enums;

import java.util.Optional;

/**
 * QATAR EXCHANGE ONLY: This field indicates the origin of the trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeOrigin {

    /**
     * Orders From The Book
     */
    ORDERS_FROM_THE_BOOK('B', "Orders From The Book"),

    /**
     * Block Trade
     */
    BLOCK_TRADE('O', "Block Trade");

    private final char wire;

    private final String description;

    TradeOrigin(char wire, String description) {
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
    public static Optional<TradeOrigin> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(ORDERS_FROM_THE_BOOK);
            case 'O' -> Optional.of(BLOCK_TRADE);
            default -> Optional.empty();
        };
    }
}
