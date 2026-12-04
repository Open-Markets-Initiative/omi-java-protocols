package omi.gpw.bondspot.orderbook.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Indicates the side of the order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Side {

    /**
     * Buy
     */
    BUY('1', "Buy"),

    /**
     * Sell
     */
    SELL('2', "Sell"),

    /**
     * Sell Short Equivalent To Value 2 Sell Optional For Exchange Members And Not Monitored By The Wse
     */
    SELL_SHORT_EQUIVALENT_TO_VALUE_2_SELL_OPTIONAL_FOR_EXCHANGE_MEMBERS_AND_NOT_MONITORED_BY_THE_WSE('5', "Sell Short Equivalent To Value 2 Sell Optional For Exchange Members And Not Monitored By The Wse");

    private final char wire;

    private final String description;

    Side(char wire, String description) {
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
    public static Optional<Side> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(BUY);
            case '2' -> Optional.of(SELL);
            case '5' -> Optional.of(SELL_SHORT_EQUIVALENT_TO_VALUE_2_SELL_OPTIONAL_FOR_EXCHANGE_MEMBERS_AND_NOT_MONITORED_BY_THE_WSE);
            default -> Optional.empty();
        };
    }
}
