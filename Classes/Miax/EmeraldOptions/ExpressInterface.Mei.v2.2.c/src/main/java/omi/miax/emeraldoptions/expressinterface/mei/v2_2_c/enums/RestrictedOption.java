package omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.enums;

import java.util.Optional;

/**
 * Restricted Option
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RestrictedOption {

    /**
     * Emerald Will Accept Position Closing Orders Only
     */
    EMERALD_WILL_ACCEPT_POSITION_CLOSING_ORDERS_ONLY('Y', "Emerald Will Accept Position Closing Orders Only"),

    /**
     * Emerald Will Accept Open And Close Positions
     */
    EMERALD_WILL_ACCEPT_OPEN_AND_CLOSE_POSITIONS('N', "Emerald Will Accept Open And Close Positions");

    private final char wire;

    private final String description;

    RestrictedOption(char wire, String description) {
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
    public static Optional<RestrictedOption> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(EMERALD_WILL_ACCEPT_POSITION_CLOSING_ORDERS_ONLY);
            case 'N' -> Optional.of(EMERALD_WILL_ACCEPT_OPEN_AND_CLOSE_POSITIONS);
            default -> Optional.empty();
        };
    }
}
