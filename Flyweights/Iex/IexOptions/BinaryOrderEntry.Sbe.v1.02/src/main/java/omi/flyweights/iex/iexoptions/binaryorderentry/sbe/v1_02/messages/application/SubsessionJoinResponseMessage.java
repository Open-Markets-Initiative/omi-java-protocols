package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.messages.application;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums.Status;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Codec;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Flyweight;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Message;

/**
 * Represents the SubsessionJoinResponseMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * SubsessionJoinResponseMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SubsessionJoinResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Subsession Join Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #subsessionId()} starts, from the message's start.
     */
    public static final int SUBSESSION_ID_OFFSET = 0;

    /**
     * Where {@link #status()} starts, from the message's start.
     */
    public static final int STATUS_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SubsessionJoinResponseMessage() {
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
     * subsessionId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long subsessionId() {
        return Codec.getLongLE(buffer, offset + SUBSESSION_ID_OFFSET);
    }

    /**
     * status
     *
     * @return the value, or null when the protocol declares none for {@link #statusRaw()}
     */
    public Status status() {
        return Status.get(statusRaw());
    }

    /**
     * status
     *
     * @return the value as it was sent
     */
    public short statusRaw() {
        return (short) (buffer.getByte(offset + STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("subsessionId=").append(Long.toUnsignedString(subsessionId()));
        Status status = status();
        if (status == null) {
            builder.append(", status=").append(statusRaw());
        }
        else {
            builder.append(", status=").append(status.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
