package omi.flyweights.jpx.tseequities.marketbyorder.flex.v1_1.enums;

/**
 * First byte of the Tcp packet identifying the packet type used as dispatch key
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PacketType {

    /**
     * Tcp login request selecting retransmission, sent by the user. One of the two Packet Type codes the document gives the 18 byte Login Request.
     */
    LOGIN_REQUEST_RETRANSMISSION_MESSAGE('R'),

    /**
     * Tcp login request selecting snapshot, sent by the user. Same layout as the retransmission request; Number of System Reboots, Sequence Number and Requested Message Count are all set to 0.
     */
    LOGIN_REQUEST_SNAPSHOT_MESSAGE('L'),

    /**
     * Tcp login response accepting the request. Result Code carries A.
     */
    LOGIN_RESULT_ACCEPTED_MESSAGE('A'),

    /**
     * Tcp login response rejecting the request. Same layout as the accepted response; Result Code carries the reason the request failed.
     */
    LOGIN_RESULT_REJECTED_MESSAGE('J'),

    /**
     * Tcp message response carrying tag data including their packet headers in response to a retransmission or snapshot request.
     */
    MESSAGE_RESPONSE_MESSAGE('S'),

    /**
     * Tcp end of message marker terminating a retransmission or snapshot session.
     */
    END_OF_MESSAGE_MESSAGE('G');

    private static final PacketType[] BY_WIRE = new PacketType[256];

    static {
        for (PacketType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PacketType(char wire) {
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
    public static PacketType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
