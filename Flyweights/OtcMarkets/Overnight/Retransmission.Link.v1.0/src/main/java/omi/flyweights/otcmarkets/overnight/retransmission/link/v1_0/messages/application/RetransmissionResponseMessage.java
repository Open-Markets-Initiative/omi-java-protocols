package omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application;

import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.enums.RetransmissionStatus;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Codec;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Flyweight;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Message;

/**
 * Represents the RetransmissionResponseMessage message from the Retransmission protocol.
 *
 * <p>
 * "b". Response to a Retransmission Request. The replay server sends a heartbeat message every second. If the server replay response to a request takes too much time, then it is up to the client to either wait for a few heartbeats, or arbitrary time, then disconnect and send another replay request.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RetransmissionResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Retransmission Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #startSequence()} starts, from the message's start.
     */
    public static final int START_SEQUENCE_OFFSET = 0;

    /**
     * Where {@link #numberOfMessages()} starts, from the message's start.
     */
    public static final int NUMBER_OF_MESSAGES_OFFSET = 4;

    /**
     * Where {@link #retransmissionStatus()} starts, from the message's start.
     */
    public static final int RETRANSMISSION_STATUS_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RetransmissionResponseMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Start sequence number.
     *
     * @return the value
     */
    public long startSequence() {
        return Codec.getIntBE(buffer, offset + START_SEQUENCE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of messages requested. -1 to indicate all messages up to date.
     *
     * @return the value
     */
    public long numberOfMessages() {
        return Codec.getIntBE(buffer, offset + NUMBER_OF_MESSAGES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * "Y" - retransmission will follow as requested. "N" - request ignored. Field renamed from "Status" in the PDF to disambiguate from sibling Status fields.
     *
     * @return the value, or null when the protocol declares none for {@link #retransmissionStatusRaw()}
     */
    public RetransmissionStatus retransmissionStatus() {
        return RetransmissionStatus.get(retransmissionStatusRaw());
    }

    /**
     * "Y" - retransmission will follow as requested. "N" - request ignored. Field renamed from "Status" in the PDF to disambiguate from sibling Status fields.
     *
     * @return the value as it was sent
     */
    public short retransmissionStatusRaw() {
        return (short) (buffer.getByte(offset + RETRANSMISSION_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("startSequence=").append(startSequence());
        builder.append(", numberOfMessages=").append(numberOfMessages());
        RetransmissionStatus retransmissionStatus = retransmissionStatus();
        if (retransmissionStatus == null) {
            builder.append(", retransmissionStatus=").append(retransmissionStatusRaw());
        }
        else {
            builder.append(", retransmissionStatus=").append(retransmissionStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
