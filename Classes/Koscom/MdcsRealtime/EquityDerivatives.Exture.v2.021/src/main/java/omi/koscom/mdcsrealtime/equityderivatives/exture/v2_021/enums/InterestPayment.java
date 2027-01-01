package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * 1: Issuing date 2: Redemption date.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InterestPayment {

    /**
     * Issuing Date
     */
    ISSUING_DATE('1', "Issuing Date"),

    /**
     * Redemption Date
     */
    REDEMPTION_DATE('2', "Redemption Date"),

    /**
     * Interest Payment null sentinel
     */
    NO_VALUE(' ', "Interest Payment null sentinel");

    private final char wire;

    private final String description;

    InterestPayment(char wire, String description) {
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
    public static Optional<InterestPayment> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(ISSUING_DATE);
            case '2' -> Optional.of(REDEMPTION_DATE);
            case ' ' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
