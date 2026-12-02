package omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.enums;

/**
 * Defines the TemplateId values.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * Negotiate
     */
    NEGOTIATE(200),

    /**
     * NegotiationReject
     */
    NEGOTIATION_REJECT(201),

    /**
     * NegotiationResponse
     */
    NEGOTIATION_RESPONSE(202),

    /**
     * Terminate
     */
    TERMINATE(203),

    /**
     * MarketDataRequest
     */
    MARKET_DATA_REQUEST(205),

    /**
     * RequestAck
     */
    REQUEST_ACK(206),

    /**
     * RequestReject
     */
    REQUEST_REJECT(207),

    /**
     * SecurityListRequest
     */
    SECURITY_LIST_REQUEST(208),

    /**
     * SecurityStatusRequest
     */
    SECURITY_STATUS_REQUEST(209),

    /**
     * SubscriberHeartbeat
     */
    SUBSCRIBER_HEARTBEAT(210);

    private static final TemplateId[] VALUES = values();

    private final int wire;

    TemplateId(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TemplateId get(int wire) {
        for (TemplateId value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
