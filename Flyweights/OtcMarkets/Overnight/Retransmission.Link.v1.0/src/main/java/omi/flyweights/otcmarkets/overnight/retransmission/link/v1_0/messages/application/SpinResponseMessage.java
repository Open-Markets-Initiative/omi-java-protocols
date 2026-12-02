package omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application;

import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.enums.SpinStatus;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Codec;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Flyweight;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Message;

/**
 * Represents the SpinResponseMessage message from the Retransmission protocol.
 *
 * <p>
 * "c". The server will send a Spin Response ("c") with status Start of Spin ("S"). It will then transmit Trading Session, Security, Orders or TOB, etc., followed by another Spin Response ("c") with status End of Spin ("E"). Ignore any Heartbeat messages. Spin messages are always returned to the same TCP socket from where they originated.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SpinResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Spin Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 5;

    /**
     * Where {@link #clientIdentifier()} starts, from the message's start.
     */
    public static final int CLIENT_IDENTIFIER_OFFSET = 0;

    /**
     * Where {@link #spinStatus()} starts, from the message's start.
     */
    public static final int SPIN_STATUS_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SpinResponseMessage() {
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
     * Optional client identifier.
     *
     * @return the value
     */
    public long clientIdentifier() {
        return Codec.getIntBE(buffer, offset + CLIENT_IDENTIFIER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * "S" Start of Spin or "E" End of Spin. Field renamed from "Status" in the PDF to disambiguate from sibling Status fields.
     *
     * @return the value, or null when the protocol declares none for {@link #spinStatusRaw()}
     */
    public SpinStatus spinStatus() {
        return SpinStatus.get(spinStatusRaw());
    }

    /**
     * "S" Start of Spin or "E" End of Spin. Field renamed from "Status" in the PDF to disambiguate from sibling Status fields.
     *
     * @return the value as it was sent
     */
    public short spinStatusRaw() {
        return (short) (buffer.getByte(offset + SPIN_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientIdentifier=").append(clientIdentifier());
        SpinStatus spinStatus = spinStatus();
        if (spinStatus == null) {
            builder.append(", spinStatus=").append(spinStatusRaw());
        }
        else {
            builder.append(", spinStatus=").append(spinStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
