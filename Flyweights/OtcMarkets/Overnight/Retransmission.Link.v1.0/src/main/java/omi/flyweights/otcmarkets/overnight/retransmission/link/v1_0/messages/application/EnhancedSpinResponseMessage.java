package omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application;

import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.enums.EnhancedSpinStatus;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Codec;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Flyweight;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Message;

/**
 * Represents the EnhancedSpinResponseMessage message from the Retransmission protocol.
 *
 * <p>
 * "d". The server will send an Enhanced Spin Response ("d") with status Start of Spin ("S"). It will then transmit Trading Session, Security, Orders or TOB, etc., followed by another Enhanced Spin Response ("d") with status End of Spin ("E"). Ignore any Heartbeat messages. Spin messages are always returned to the same TCP socket from where they originated.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EnhancedSpinResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Enhanced Spin Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #clientIdentifier()} starts, from the message's start.
     */
    public static final int CLIENT_IDENTIFIER_OFFSET = 0;

    /**
     * Where {@link #enhancedSpinStatus()} starts, from the message's start.
     */
    public static final int ENHANCED_SPIN_STATUS_OFFSET = 4;

    /**
     * Where {@link #lastSeqNum()} starts, from the message's start.
     */
    public static final int LAST_SEQ_NUM_OFFSET = 5;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EnhancedSpinResponseMessage() {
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
     * @return the value, or null when the protocol declares none for {@link #enhancedSpinStatusRaw()}
     */
    public EnhancedSpinStatus enhancedSpinStatus() {
        return EnhancedSpinStatus.get(enhancedSpinStatusRaw());
    }

    /**
     * "S" Start of Spin or "E" End of Spin. Field renamed from "Status" in the PDF to disambiguate from sibling Status fields.
     *
     * @return the value as it was sent
     */
    public short enhancedSpinStatusRaw() {
        return (short) (buffer.getByte(offset + ENHANCED_SPIN_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Snapshot last sequence number to sync up with real time data. Start processing real time data from LastSeqNum + 1.
     *
     * @return the value
     */
    public long lastSeqNum() {
        return Codec.getIntBE(buffer, offset + LAST_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientIdentifier=").append(clientIdentifier());
        EnhancedSpinStatus enhancedSpinStatus = enhancedSpinStatus();
        if (enhancedSpinStatus == null) {
            builder.append(", enhancedSpinStatus=").append(enhancedSpinStatusRaw());
        }
        else {
            builder.append(", enhancedSpinStatus=").append(enhancedSpinStatus.name());
        }
        builder.append(", lastSeqNum=").append(lastSeqNum());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
