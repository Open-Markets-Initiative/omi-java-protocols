package omi.flyweights.nyse.arcaoptions.deepfeed.xdp.v1_3_a.messages.application;

import omi.flyweights.nyse.arcaoptions.deepfeed.xdp.v1_3_a.enums.SecurityStatus;
import omi.flyweights.nyse.arcaoptions.deepfeed.xdp.v1_3_a.types.Codec;
import omi.flyweights.nyse.arcaoptions.deepfeed.xdp.v1_3_a.types.Flyweight;
import omi.flyweights.nyse.arcaoptions.deepfeed.xdp.v1_3_a.types.Message;

/**
 * Represents the UnderlyingStatusMessage message from the DeepFeed protocol.
 *
 * <p>
 * The Underlying Status message is used to inform the subscribers of changes in the status of an Underlying symbol.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UnderlyingStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Underlying Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 0;

    /**
     * Where {@link #sourceTimeNs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_NS_OFFSET = 4;

    /**
     * Where {@link #underlyingIndex()} starts, from the message's start.
     */
    public static final int UNDERLYING_INDEX_OFFSET = 8;

    /**
     * Where {@link #underlyingSeqNum()} starts, from the message's start.
     */
    public static final int UNDERLYING_SEQ_NUM_OFFSET = 12;

    /**
     * Where {@link #securityStatus()} starts, from the message's start.
     */
    public static final int SECURITY_STATUS_OFFSET = 16;

    /**
     * Where {@link #haltCondition()} starts, from the message's start.
     */
    public static final int HALT_CONDITION_OFFSET = 17;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UnderlyingStatusMessage() {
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
     * The time when this msg was generated in the order book, in seconds since Jan 1, 1970 00:00:00 UTC.
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The nanosecond offset from the SourceTime.
     *
     * @return the value
     */
    public long sourceTimeNs() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_NS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID of the symbol in the Series Index message
     *
     * @return the value
     */
    public long underlyingIndex() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sequence number of messages for the underlying symbol.
     *
     * @return the value
     */
    public long underlyingSeqNum() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * SecurityStatus value
     *
     * @return the value, or null when the protocol declares none for {@link #securityStatusRaw()}
     */
    public SecurityStatus securityStatus() {
        return SecurityStatus.get(securityStatusRaw());
    }

    /**
     * SecurityStatus value
     *
     * @return the value as it was sent
     */
    public char securityStatusRaw() {
        return (char) (buffer.getByte(offset + SECURITY_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Not applicable
     *
     * @return the character
     */
    public char haltCondition() {
        return (char) (buffer.getByte(offset + HALT_CONDITION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTime=").append(sourceTime());
        builder.append(", sourceTimeNs=").append(sourceTimeNs());
        builder.append(", underlyingIndex=").append(underlyingIndex());
        builder.append(", underlyingSeqNum=").append(underlyingSeqNum());
        SecurityStatus securityStatus = securityStatus();
        if (securityStatus == null) {
            builder.append(", securityStatus=").append(securityStatusRaw());
        }
        else {
            builder.append(", securityStatus=").append(securityStatus.name());
        }
        builder.append(", haltCondition=").append(haltCondition());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
