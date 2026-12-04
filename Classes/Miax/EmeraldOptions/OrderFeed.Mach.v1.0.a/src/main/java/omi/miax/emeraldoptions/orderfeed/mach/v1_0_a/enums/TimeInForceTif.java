package omi.miax.emeraldoptions.orderfeed.mach.v1_0_a.enums;

import java.util.Optional;

/**
 * Specifies how long the order remains in effect.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForceTif {

    /**
     * Auction or Cancel
     */
    AOC('A', "Auction or Cancel"),

    /**
     * Good Till Canceled
     */
    GTC('G', "Good Till Canceled"),

    /**
     * Opening transaction only or Cancel
     */
    OPG('O', "Opening transaction only or Cancel"),

    /**
     * DAY
     */
    DAY('D', "DAY"),

    /**
     * Settlement Auction Only - future use
     */
    SAO('S', "Settlement Auction Only - future use");

    private final char wire;

    private final String description;

    TimeInForceTif(char wire, String description) {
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
    public static Optional<TimeInForceTif> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(AOC);
            case 'G' -> Optional.of(GTC);
            case 'O' -> Optional.of(OPG);
            case 'D' -> Optional.of(DAY);
            case 'S' -> Optional.of(SAO);
            default -> Optional.empty();
        };
    }
}
