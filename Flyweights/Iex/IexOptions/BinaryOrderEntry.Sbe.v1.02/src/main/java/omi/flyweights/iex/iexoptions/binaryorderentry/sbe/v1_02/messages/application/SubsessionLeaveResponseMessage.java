package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.messages.application;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums.Reason;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Codec;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Flyweight;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Message;

/**
 * Represents the SubsessionLeaveResponseMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * SubsessionLeaveResponseMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SubsessionLeaveResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Subsession Leave Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #subsessionId()} starts, from the message's start.
     */
    public static final int SUBSESSION_ID_OFFSET = 0;

    /**
     * Where {@link #reason()} starts, from the message's start.
     */
    public static final int REASON_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SubsessionLeaveResponseMessage() {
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
     * reason
     *
     * @return the value, or null when the protocol declares none for {@link #reasonRaw()}
     */
    public Reason reason() {
        return Reason.get(reasonRaw());
    }

    /**
     * reason
     *
     * @return the value as it was sent
     */
    public short reasonRaw() {
        return (short) (buffer.getByte(offset + REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("subsessionId=").append(Long.toUnsignedString(subsessionId()));
        Reason reason = reason();
        if (reason == null) {
            builder.append(", reason=").append(reasonRaw());
        }
        else {
            builder.append(", reason=").append(reason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
