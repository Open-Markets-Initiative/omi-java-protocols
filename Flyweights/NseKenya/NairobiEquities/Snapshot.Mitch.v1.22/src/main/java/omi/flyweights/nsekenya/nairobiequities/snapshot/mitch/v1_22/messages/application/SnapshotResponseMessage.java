package omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application;

import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.enums.SnapshotStatus;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.enums.SnapshotType;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.types.Codec;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.types.Flyweight;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.types.Message;

/**
 * Represents the SnapshotResponseMessage message from the Snapshot protocol.
 *
 * <p>
 * Used by the server to respond to a snapshot request on the Snapshot channel.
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
    public static final int BYTE_LENGTH = 14;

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
     * Where {@link #snapshotType()} starts, from the message's start.
     */
    public static final int SNAPSHOT_TYPE_OFFSET = 9;

    /**
     * Where {@link #requestId()} starts, from the message's start.
     */
    public static final int REQUEST_ID_OFFSET = 10;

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
     * Sequence number from which client can build the order book.
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of orders that will be transmitted in the snapshot. This will be zero if Order Book is empty or Status is not "A". Ignore if Snapshot Type is not Order Book (0).
     *
     * @return the value
     */
    public long orderCount() {
        return Codec.getIntLE(buffer, offset + ORDER_COUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Status of the snapshot request. The document names this field Status.
     *
     * @return the value, or null when the protocol declares none for {@link #snapshotStatusRaw()}
     */
    public SnapshotStatus snapshotStatus() {
        return SnapshotStatus.get(snapshotStatusRaw());
    }

    /**
     * Status of the snapshot request. The document names this field Status.
     *
     * @return the value as it was sent
     */
    public char snapshotStatusRaw() {
        return (char) (buffer.getByte(offset + SNAPSHOT_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Type of snapshot being requested.
     *
     * @return the value, or null when the protocol declares none for {@link #snapshotTypeRaw()}
     */
    public SnapshotType snapshotType() {
        return SnapshotType.get(snapshotTypeRaw());
    }

    /**
     * Type of snapshot being requested.
     *
     * @return the value as it was sent
     */
    public short snapshotTypeRaw() {
        return (short) (buffer.getByte(offset + SNAPSHOT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Optional identifier of the request.
     *
     * @return the value
     */
    public long requestId() {
        return Codec.getIntLE(buffer, offset + REQUEST_ID_OFFSET) & 0xFFFFFFFFL;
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
        SnapshotType snapshotType = snapshotType();
        if (snapshotType == null) {
            builder.append(", snapshotType=").append(snapshotTypeRaw());
        }
        else {
            builder.append(", snapshotType=").append(snapshotType.name());
        }
        builder.append(", requestId=").append(requestId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
