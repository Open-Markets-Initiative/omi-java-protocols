package omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums;

import java.util.Optional;

/**
 * C for a competitor order and S for a solicitor order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ParticipantType {

    /**
     * Competitor order
     */
    COMPETITOR('C', "Competitor order"),

    /**
     * Solicitor order
     */
    SOLICITOR('S', "Solicitor order"),

    /**
     * Initiator, which only the exchange may set
     */
    INITIATOR('I', "Initiator, which only the exchange may set");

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
            case 'C' -> Optional.of(COMPETITOR);
            case 'S' -> Optional.of(SOLICITOR);
            case 'I' -> Optional.of(INITIATOR);
            default -> Optional.empty();
        };
    }
}
