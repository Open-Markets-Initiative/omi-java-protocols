package omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.enums;

import java.util.Optional;

/**
 * Type Of Crosses Originating From A Participating Organization Between Managed Accounts That Have The Same Manager
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CrossType {

    /**
     * Internal
     */
    INTERNAL('I', "Internal"),

    /**
     * Basis
     */
    BASIS('B', "Basis"),

    /**
     * Contingent
     */
    CONTINGENT('C', "Contingent"),

    /**
     * Derivative Related
     */
    DERIVATIVE_RELATED('D', "Derivative Related"),

    /**
     * Regular
     */
    REGULAR('R', "Regular"),

    /**
     * Special Trading Session
     */
    SPECIAL_TRADING_SESSION('S', "Special Trading Session"),

    /**
     * Volume Weighted Average Price
     */
    VOLUME_WEIGHTED_AVERAGE_PRICE('V', "Volume Weighted Average Price"),

    /**
     * Default Trade Was Not A Cross
     */
    DEFAULT_TRADE_WAS_NOT_A_CROSS(' ', "Default Trade Was Not A Cross");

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
            case 'I' -> Optional.of(INTERNAL);
            case 'B' -> Optional.of(BASIS);
            case 'C' -> Optional.of(CONTINGENT);
            case 'D' -> Optional.of(DERIVATIVE_RELATED);
            case 'R' -> Optional.of(REGULAR);
            case 'S' -> Optional.of(SPECIAL_TRADING_SESSION);
            case 'V' -> Optional.of(VOLUME_WEIGHTED_AVERAGE_PRICE);
            case ' ' -> Optional.of(DEFAULT_TRADE_WAS_NOT_A_CROSS);
            default -> Optional.empty();
        };
    }
}
