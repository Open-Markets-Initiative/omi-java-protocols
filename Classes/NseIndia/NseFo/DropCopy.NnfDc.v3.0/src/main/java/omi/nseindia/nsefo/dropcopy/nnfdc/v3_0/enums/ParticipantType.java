package omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.enums;

import java.util.Optional;

/**
 * Initiator, competitor or solicitor order, applicable for the Capital Market segment only
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ParticipantType {

    /**
     * Initiator
     */
    INITIATOR('I', "Initiator"),

    /**
     * Competitor Order
     */
    COMPETITOR_ORDER('C', "Competitor Order"),

    /**
     * Solicitor Order
     */
    SOLICITOR_ORDER('S', "Solicitor Order");

    private final char wire;

    private final String description;

    ParticipantType(char wire, String description) {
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
    public static Optional<ParticipantType> fromWire(char wire) {
        return switch (wire) {
            case 'I' -> Optional.of(INITIATOR);
            case 'C' -> Optional.of(COMPETITOR_ORDER);
            case 'S' -> Optional.of(SOLICITOR_ORDER);
            default -> Optional.empty();
        };
    }
}
