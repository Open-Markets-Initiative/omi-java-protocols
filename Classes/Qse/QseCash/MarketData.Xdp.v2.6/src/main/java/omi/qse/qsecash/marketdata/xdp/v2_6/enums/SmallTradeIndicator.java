package omi.qse.qsecash.marketdata.xdp.v2_6.enums;

import java.util.Optional;

/**
 * QATAR EXCHANGE ONLY: This field indicates if the trade is a small trade or not
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SmallTradeIndicator {

    /**
     * Not A Small Trade
     */
    NOT_A_SMALL_TRADE('1', "Not A Small Trade"),

    /**
     * Small Trade
     */
    SMALL_TRADE('2', "Small Trade");

    private final char wire;

    private final String description;

    SmallTradeIndicator(char wire, String description) {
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
    public static Optional<SmallTradeIndicator> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(NOT_A_SMALL_TRADE);
            case '2' -> Optional.of(SMALL_TRADE);
            default -> Optional.empty();
        };
    }
}
