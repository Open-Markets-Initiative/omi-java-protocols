package omi.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

import java.util.Optional;

/**
 * MessageType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Negotiate
     */
    NEGOTIATE('N', "Negotiate"),

    /**
     * NegotiationResponse
     */
    NEGOTIATION_RESPONSE('O', "NegotiationResponse"),

    /**
     * NegotiationReject
     */
    NEGOTIATION_REJECT('P', "NegotiationReject"),

    /**
     * Establish
     */
    ESTABLISH('E', "Establish"),

    /**
     * EstablishmentAck
     */
    ESTABLISHMENT_ACK('F', "EstablishmentAck"),

    /**
     * EstablishmentReject
     */
    ESTABLISHMENT_REJECT('G', "EstablishmentReject"),

    /**
     * Terminate
     */
    TERMINATE('T', "Terminate"),

    /**
     * UnsequencedHeartbeat
     */
    UNSEQUENCED_HEARTBEAT('H', "UnsequencedHeartbeat"),

    /**
     * Topic
     */
    TOPIC('A', "Topic"),

    /**
     * Context
     */
    CONTEXT('C', "Context"),

    /**
     * FinishedSending
     */
    FINISHED_SENDING('B', "FinishedSending");

    private final char wire;

    private final String description;

    MessageType(char wire, String description) {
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
    public static Optional<MessageType> fromWire(char wire) {
        return switch (wire) {
            case 'N' -> Optional.of(NEGOTIATE);
            case 'O' -> Optional.of(NEGOTIATION_RESPONSE);
            case 'P' -> Optional.of(NEGOTIATION_REJECT);
            case 'E' -> Optional.of(ESTABLISH);
            case 'F' -> Optional.of(ESTABLISHMENT_ACK);
            case 'G' -> Optional.of(ESTABLISHMENT_REJECT);
            case 'T' -> Optional.of(TERMINATE);
            case 'H' -> Optional.of(UNSEQUENCED_HEARTBEAT);
            case 'A' -> Optional.of(TOPIC);
            case 'C' -> Optional.of(CONTEXT);
            case 'B' -> Optional.of(FINISHED_SENDING);
            default -> Optional.empty();
        };
    }
}
