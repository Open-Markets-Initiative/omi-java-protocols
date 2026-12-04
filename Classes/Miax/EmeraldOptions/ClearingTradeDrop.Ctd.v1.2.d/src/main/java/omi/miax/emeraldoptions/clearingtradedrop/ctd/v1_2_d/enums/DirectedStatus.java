package omi.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_d.enums;

import java.util.Optional;

/**
 * Status of directed order flow.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DirectedStatus {

    /**
     * Directed: Directed to DLMM assigned to Underlying
     */
    DIRECTED_TO_DLMM_ASSIGNED_TO_UNDERLYING('E', "Directed: Directed to DLMM assigned to Underlying"),

    /**
     * Directed: Directed to DLMM not assigned to Underlying
     */
    DIRECTED_TO_DLMM_NOT_ASSIGNED_TO_UNDERLYING('U', "Directed: Directed to DLMM not assigned to Underlying"),

    /**
     * Not Directed: Non-directed Order (NDO)
     */
    NON_DIRECTED_ORDER('N', "Not Directed: Non-directed Order (NDO)"),

    /**
     * Not Directed: DFC invalid
     */
    DFC_INVALID('X', "Not Directed: DFC invalid"),

    /**
     * Not Directed: Not directed due to Order origin (Origin not Priority Customer)
     */
    NOT_DIRECTED_DUE_TO_ORDER_ORIGIN('I', "Not Directed: Not directed due to Order origin (Origin not Priority Customer)");

    private final char wire;

    private final String description;

    DirectedStatus(char wire, String description) {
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
    public static Optional<DirectedStatus> fromWire(char wire) {
        return switch (wire) {
            case 'E' -> Optional.of(DIRECTED_TO_DLMM_ASSIGNED_TO_UNDERLYING);
            case 'U' -> Optional.of(DIRECTED_TO_DLMM_NOT_ASSIGNED_TO_UNDERLYING);
            case 'N' -> Optional.of(NON_DIRECTED_ORDER);
            case 'X' -> Optional.of(DFC_INVALID);
            case 'I' -> Optional.of(NOT_DIRECTED_DUE_TO_ORDER_ORIGIN);
            default -> Optional.empty();
        };
    }
}
