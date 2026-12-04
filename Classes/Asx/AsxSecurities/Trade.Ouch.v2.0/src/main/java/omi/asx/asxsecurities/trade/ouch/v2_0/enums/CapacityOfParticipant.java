package omi.asx.asxsecurities.trade.ouch.v2_0.enums;

import java.util.Optional;

/**
 * Capacity of the participant.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CapacityOfParticipant {

    /**
     * Agency
     */
    AGENCY('A', "Agency"),

    /**
     * Principal
     */
    PRINCIPAL('P', "Principal"),

    /**
     * Mixed Agency and Principal
     */
    MIXED_AGENCY_AND_PRINCIPAL('M', "Mixed Agency and Principal");

    private final char wire;

    private final String description;

    CapacityOfParticipant(char wire, String description) {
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
    public static Optional<CapacityOfParticipant> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(AGENCY);
            case 'P' -> Optional.of(PRINCIPAL);
            case 'M' -> Optional.of(MIXED_AGENCY_AND_PRINCIPAL);
            default -> Optional.empty();
        };
    }
}
