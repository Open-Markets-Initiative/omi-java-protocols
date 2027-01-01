package omi.bitnomial.bitnomialexchange.pricefeed.btp.v3.enums;

import java.util.Optional;

/**
 * Taker side: `B` = bid, `A` = ask
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TakerSide {

    /**
     * bid
     */
    BID('B', "bid"),

    /**
     * ask
     */
    ASK('A', "ask");

    private final char wire;

    private final String description;

    TakerSide(char wire, String description) {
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
    public static Optional<TakerSide> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(BID);
            case 'A' -> Optional.of(ASK);
            default -> Optional.empty();
        };
    }
}
