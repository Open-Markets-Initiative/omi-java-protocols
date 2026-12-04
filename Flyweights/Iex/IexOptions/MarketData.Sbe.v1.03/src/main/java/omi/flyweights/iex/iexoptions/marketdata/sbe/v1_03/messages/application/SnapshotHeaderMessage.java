package omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.messages.application;

import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.types.Codec;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.types.Flyweight;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.types.Message;

/**
 * Represents the SnapshotHeaderMessage message from the MarketData protocol.
 *
 * <p>
 * SnapshotHeaderMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SnapshotHeaderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Snapshot Header Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #snapshotId()} starts, from the message's start.
     */
    public static final int SNAPSHOT_ID_OFFSET = 0;

    /**
     * Where {@link #currentPacketNumber()} starts, from the message's start.
     */
    public static final int CURRENT_PACKET_NUMBER_OFFSET = 4;

    /**
     * Where {@link #totalPacketCount()} starts, from the message's start.
     */
    public static final int TOTAL_PACKET_COUNT_OFFSET = 8;

    /**
     * Where {@link #asOfSequenceNumber()} starts, from the message's start.
     */
    public static final int AS_OF_SEQUENCE_NUMBER_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SnapshotHeaderMessage() {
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
     * snapshotId
     *
     * @return the value
     */
    public long snapshotId() {
        return Codec.getIntLE(buffer, offset + SNAPSHOT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * currentPacketNumber
     *
     * @return the value
     */
    public long currentPacketNumber() {
        return Codec.getIntLE(buffer, offset + CURRENT_PACKET_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * totalPacketCount
     *
     * @return the value
     */
    public long totalPacketCount() {
        return Codec.getIntLE(buffer, offset + TOTAL_PACKET_COUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * asOfSequenceNumber
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long asOfSequenceNumber() {
        return Codec.getLongLE(buffer, offset + AS_OF_SEQUENCE_NUMBER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("snapshotId=").append(snapshotId());
        builder.append(", currentPacketNumber=").append(currentPacketNumber());
        builder.append(", totalPacketCount=").append(totalPacketCount());
        builder.append(", asOfSequenceNumber=").append(Long.toUnsignedString(asOfSequenceNumber()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
