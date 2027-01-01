package omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v3.messages.application;

import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v3.enums.DisconnectReason;
import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v3.types.Codec;
import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v3.types.Flyweight;
import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v3.types.Message;

/**
 * Represents the DisconnectMessage message from the Pricefeed protocol.
 *
 * <p>
 * Disconnect message: an order entry gateway or pricefeed may disconnect a connection at any time for the Disconnect Reasons
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DisconnectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Disconnect Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #disconnectReason()} starts, from the message's start.
     */
    public static final int DISCONNECT_REASON_OFFSET = 0;

    /**
     * Where {@link #expectedSequenceId()} starts, from the message's start.
     */
    public static final int EXPECTED_SEQUENCE_ID_OFFSET = 1;

    /**
     * Where {@link #actualSequenceId()} starts, from the message's start.
     */
    public static final int ACTUAL_SEQUENCE_ID_OFFSET = 5;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DisconnectMessage() {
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
     * See Disconnect Reason
     *
     * @return the value, or null when the protocol declares none for {@link #disconnectReasonRaw()}
     */
    public DisconnectReason disconnectReason() {
        return DisconnectReason.get(disconnectReasonRaw());
    }

    /**
     * See Disconnect Reason
     *
     * @return the value as it was sent
     */
    public short disconnectReasonRaw() {
        return (short) (buffer.getByte(offset + DISCONNECT_REASON_OFFSET) & 0xFF);
    }

    /**
     * Sequence ID expected to see next, `NULL` if not a sequence ID fault
     *
     * @return the value
     */
    public long expectedSequenceId() {
        return Codec.getIntLE(buffer, offset + EXPECTED_SEQUENCE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sequence ID actually received, `NULL` if not a sequence ID fault
     *
     * @return the value
     */
    public long actualSequenceId() {
        return Codec.getIntLE(buffer, offset + ACTUAL_SEQUENCE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        DisconnectReason disconnectReason = disconnectReason();
        if (disconnectReason == null) {
            builder.append("disconnectReason=").append(disconnectReasonRaw());
        }
        else {
            builder.append("disconnectReason=").append(disconnectReason.name());
        }
        builder.append(", expectedSequenceId=").append(expectedSequenceId());
        builder.append(", actualSequenceId=").append(actualSequenceId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
