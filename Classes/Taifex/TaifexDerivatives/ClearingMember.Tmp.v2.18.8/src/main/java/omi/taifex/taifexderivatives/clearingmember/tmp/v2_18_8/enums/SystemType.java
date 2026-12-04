package omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.enums;

import java.util.Optional;

/**
 * System type, naming the market and the trading session.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SystemType {

    /**
     * Options Regular Market Hours
     */
    OPTIONS_REGULAR_MARKET_HOURS((short) 10, "Options Regular Market Hours"),

    /**
     * Futures Regular Market Hours
     */
    FUTURES_REGULAR_MARKET_HOURS((short) 20, "Futures Regular Market Hours"),

    /**
     * Options After Market Hours
     */
    OPTIONS_AFTER_MARKET_HOURS((short) 11, "Options After Market Hours"),

    /**
     * Futures After Market Hours
     */
    FUTURES_AFTER_MARKET_HOURS((short) 21, "Futures After Market Hours");

    private final short wire;

    private final String description;

    SystemType(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<SystemType> fromWire(short wire) {
        return switch (wire) {
            case 10 -> Optional.of(OPTIONS_REGULAR_MARKET_HOURS);
            case 20 -> Optional.of(FUTURES_REGULAR_MARKET_HOURS);
            case 11 -> Optional.of(OPTIONS_AFTER_MARKET_HOURS);
            case 21 -> Optional.of(FUTURES_AFTER_MARKET_HOURS);
            default -> Optional.empty();
        };
    }
}
