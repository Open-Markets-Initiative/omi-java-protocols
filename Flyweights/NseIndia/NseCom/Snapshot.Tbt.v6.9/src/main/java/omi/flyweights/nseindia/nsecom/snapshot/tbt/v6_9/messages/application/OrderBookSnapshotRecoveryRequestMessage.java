package omi.flyweights.nseindia.nsecom.snapshot.tbt.v6_9.messages.application;

import omi.flyweights.nseindia.nsecom.snapshot.tbt.v6_9.types.Codec;
import omi.flyweights.nseindia.nsecom.snapshot.tbt.v6_9.types.Flyweight;
import omi.flyweights.nseindia.nsecom.snapshot.tbt.v6_9.types.Message;

/**
 * Represents the OrderBookSnapshotRecoveryRequestMessage message from the Snapshot protocol.
 *
 * <p>
 * Sent to the Orderbook Snapshot Recovery Server to request the order book snapshot.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderBookSnapshotRecoveryRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Book Snapshot Recovery Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #streamId()} starts, from the message's start.
     */
    public static final int STREAM_ID_OFFSET = 0;

    /**
     * Where {@link #startSequenceNumber()} starts, from the message's start.
     */
    public static final int START_SEQUENCE_NUMBER_OFFSET = 2;

    /**
     * Where {@link #endSequenceNumber()} starts, from the message's start.
     */
    public static final int END_SEQUENCE_NUMBER_OFFSET = 6;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderBookSnapshotRecoveryRequestMessage() {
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
     * Unique Stream Reference
     *
     * @return the value
     */
    public short streamId() {
        return Codec.getShortLE(buffer, offset + STREAM_ID_OFFSET);
    }

    /**
     * The value of this field should be zero
     *
     * @return the value
     */
    public long startSequenceNumber() {
        return Codec.getIntLE(buffer, offset + START_SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The value of this field should be zero
     *
     * @return the value
     */
    public long endSequenceNumber() {
        return Codec.getIntLE(buffer, offset + END_SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("streamId=").append(streamId());
        builder.append(", startSequenceNumber=").append(startSequenceNumber());
        builder.append(", endSequenceNumber=").append(endSequenceNumber());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
