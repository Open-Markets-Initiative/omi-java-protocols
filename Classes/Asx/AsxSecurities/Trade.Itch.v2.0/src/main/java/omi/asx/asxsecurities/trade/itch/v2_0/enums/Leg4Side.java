package omi.asx.asxsecurities.trade.itch.v2_0.enums;

import java.util.Optional;

/**
 * Leg 4, Side value
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Leg4Side {

    /**
     * Buy leg
     */
    BUY_LEG('B', "Buy leg"),

    /**
     * Sell leg
     */
    SELL_LEG('C', "Sell leg"),

    /**
     * No leg 4 present
     */
    NOT_DEFINED('?', "No leg 4 present");

    private final char wire;

    private final String description;

    Leg4Side(char wire, String description) {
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
    public static Optional<Leg4Side> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(BUY_LEG);
            case 'C' -> Optional.of(SELL_LEG);
            case '?' -> Optional.of(NOT_DEFINED);
            default -> Optional.empty();
        };
    }
}
