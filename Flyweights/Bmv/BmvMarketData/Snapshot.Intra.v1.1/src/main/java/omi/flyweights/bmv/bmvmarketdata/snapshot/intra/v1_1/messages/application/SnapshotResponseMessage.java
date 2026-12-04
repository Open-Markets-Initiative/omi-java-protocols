package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.SnapshotResponseStatus;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.SnapshotType;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;

/**
 * Represents the SnapshotResponseMessage message from the Snapshot protocol.
 *
 * <p>
 * Answers a snapshot request.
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
    public static final int BYTE_LENGTH = 6;

    /**
     * Where {@link #quantityOfMessages()} starts, from the message's start.
     */
    public static final int QUANTITY_OF_MESSAGES_OFFSET = 0;

    /**
     * Where {@link #snapshotResponseStatus()} starts, from the message's start.
     */
    public static final int SNAPSHOT_RESPONSE_STATUS_OFFSET = 4;

    /**
     * Where {@link #snapshotType()} starts, from the message's start.
     */
    public static final int SNAPSHOT_TYPE_OFFSET = 5;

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
     * Number of messages to be transmitted for the request, including instrument status and Snapshot complete messages; zero for a request not accepted
     *
     * @return the value
     */
    public int quantityOfMessages() {
        return Codec.getIntBE(buffer, offset + QUANTITY_OF_MESSAGES_OFFSET);
    }

    /**
     * Snapshot status (Document label: Status)
     *
     * @return the value, or null when the protocol declares none for {@link #snapshotResponseStatusRaw()}
     */
    public SnapshotResponseStatus snapshotResponseStatus() {
        return SnapshotResponseStatus.get(snapshotResponseStatusRaw());
    }

    /**
     * Snapshot status (Document label: Status)
     *
     * @return the value as it was sent
     */
    public char snapshotResponseStatusRaw() {
        return (char) (buffer.getByte(offset + SNAPSHOT_RESPONSE_STATUS_OFFSET) & 0xFF);
    }

    /**
     * See Snapshot Type Catalog
     *
     * @return the value, or null when the protocol declares none for {@link #snapshotTypeRaw()}
     */
    public SnapshotType snapshotType() {
        return SnapshotType.get(snapshotTypeRaw());
    }

    /**
     * See Snapshot Type Catalog
     *
     * @return the value as it was sent
     */
    public byte snapshotTypeRaw() {
        return buffer.getByte(offset + SNAPSHOT_TYPE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("quantityOfMessages=").append(quantityOfMessages());
        SnapshotResponseStatus snapshotResponseStatus = snapshotResponseStatus();
        if (snapshotResponseStatus == null) {
            builder.append(", snapshotResponseStatus=").append(snapshotResponseStatusRaw());
        }
        else {
            builder.append(", snapshotResponseStatus=").append(snapshotResponseStatus.name());
        }
        SnapshotType snapshotType = snapshotType();
        if (snapshotType == null) {
            builder.append(", snapshotType=").append(snapshotTypeRaw());
        }
        else {
            builder.append(", snapshotType=").append(snapshotType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
