package omi.hkex.hkexderivatives.standardretrans.omd.v1_47.enums;

import java.util.Optional;

/**
 * Source ID for this alert message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Source {

    /**
     * Market Alerts sent through the Trading System
     */
    TRADING_SYSTEM('H', "Market Alerts sent through the Trading System"),

    /**
     * Other Market Alerts
     */
    OTHER_MARKET_ALERTS('M', "Other Market Alerts");

    private final char wire;

    private final String description;

    Source(char wire, String description) {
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
    public static Optional<Source> fromWire(char wire) {
        return switch (wire) {
            case 'H' -> Optional.of(TRADING_SYSTEM);
            case 'M' -> Optional.of(OTHER_MARKET_ALERTS);
            default -> Optional.empty();
        };
    }
}
