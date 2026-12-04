package omi.miax.miaxoptions.ais.mach.v2_6_b.enums;

import java.util.Optional;

/**
 * Current Opening Condition
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpeningCondition {

    /**
     * Need Quote
     */
    NEED_QUOTE('Q', "Need Quote"),

    /**
     * Crossed Quote
     */
    CROSSED_QUOTE('C', "Crossed Quote"),

    /**
     * Crossed Away Quote
     */
    CROSSED_AWAY_QUOTE('A', "Crossed Away Quote"),

    /**
     * When Imbalance Side = 'A'
     */
    NEED_BUYERS('B', "When Imbalance Side = 'A'"),

    /**
     * When Imbalance Side = 'B'
     */
    NEED_SELLERS('S', "When Imbalance Side = 'B'"),

    /**
     * Would Open
     */
    WOULD_OPEN('O', "Would Open"),

    /**
     * Open With No Final Srp
     */
    OPEN_WITH_NO_FINAL_SRP('N', "Open With No Final Srp"),

    /**
     * Open With Final Srp
     */
    OPEN_WITH_FINAL_SRP('R', "Open With Final Srp");

    private final char wire;

    private final String description;

    OpeningCondition(char wire, String description) {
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
    public static Optional<OpeningCondition> fromWire(char wire) {
        return switch (wire) {
            case 'Q' -> Optional.of(NEED_QUOTE);
            case 'C' -> Optional.of(CROSSED_QUOTE);
            case 'A' -> Optional.of(CROSSED_AWAY_QUOTE);
            case 'B' -> Optional.of(NEED_BUYERS);
            case 'S' -> Optional.of(NEED_SELLERS);
            case 'O' -> Optional.of(WOULD_OPEN);
            case 'N' -> Optional.of(OPEN_WITH_NO_FINAL_SRP);
            case 'R' -> Optional.of(OPEN_WITH_FINAL_SRP);
            default -> Optional.empty();
        };
    }
}
