package omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.messages.application;

import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.enums.SnapshotStatus;
import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.types.Codec;
import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.types.Flyweight;
import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.types.Message;

/**
 * Represents the SnapshotResponseMessage message from the Level2Recovery protocol.
 *
 * <p>
 * Used by the server to accept or reject a snapshot request.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SnapshotResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Snapshot Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #orderCount()} starts, from the message's start.
     */
    public static final int ORDER_COUNT_OFFSET = 4;

    /**
     * Where {@link #snapshotStatus()} starts, from the message's start.
     */
    public static final int SNAPSHOT_STATUS_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SnapshotResponseMessage() {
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
     * Sequence number from which client can build the order book, only required for instrument level requests.
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field will always be populated with 0.
     *
     * @return the value
     */
    public long orderCount() {
        return Codec.getIntLE(buffer, offset + ORDER_COUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Status of the snapshot request.
     *
     * @return the value, or null when the protocol declares none for {@link #snapshotStatusRaw()}
     */
    public SnapshotStatus snapshotStatus() {
        return SnapshotStatus.get(snapshotStatusRaw());
    }

    /**
     * Status of the snapshot request.
     *
     * @return the value as it was sent
     */
    public char snapshotStatusRaw() {
        return (char) (buffer.getByte(offset + SNAPSHOT_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", orderCount=").append(orderCount());
        SnapshotStatus snapshotStatus = snapshotStatus();
        if (snapshotStatus == null) {
            builder.append(", snapshotStatus=").append(snapshotStatusRaw());
        }
        else {
            builder.append(", snapshotStatus=").append(snapshotStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
