package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

/**
 * MessageType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Negotiate
     */
    NEGOTIATE('N'),

    /**
     * NegotiationResponse
     */
    NEGOTIATION_RESPONSE('O'),

    /**
     * NegotiationReject
     */
    NEGOTIATION_REJECT('P'),

    /**
     * Establish
     */
    ESTABLISH('E'),

    /**
     * EstablishmentAck
     */
    ESTABLISHMENT_ACK('F'),

    /**
     * EstablishmentReject
     */
    ESTABLISHMENT_REJECT('G'),

    /**
     * Terminate
     */
    TERMINATE('T'),

    /**
     * UnsequencedHeartbeat
     */
    UNSEQUENCED_HEARTBEAT('H'),

    /**
     * Topic
     */
    TOPIC('A'),

    /**
     * Context
     */
    CONTEXT('C'),

    /**
     * FinishedSending
     */
    FINISHED_SENDING('B');

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MessageType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
