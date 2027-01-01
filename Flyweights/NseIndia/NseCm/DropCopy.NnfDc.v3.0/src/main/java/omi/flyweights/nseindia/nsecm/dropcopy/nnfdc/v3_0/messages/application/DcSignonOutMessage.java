package omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.messages.application;

import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.types.Codec;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.types.Flyweight;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.types.Message;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.types.TextView;

/**
 * Represents the DcSignonOutMessage message from the DropCopy protocol.
 *
 * <p>
 * Confirms the logon, or terminates the connection when Error Code is set
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DcSignonOutMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Dc Signon Out Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #userId()} starts, from the message's start.
     */
    public static final int USER_ID_OFFSET = 0;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 4;

    /**
     * Where {@link #concurrentLoginId()} starts, from the message's start.
     */
    public static final int CONCURRENT_LOGIN_ID_OFFSET = 10;

    private final TextView partitionIdView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DcSignonOutMessage() {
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
     * User Id of the user
     *
     * @return the value
     */
    public int userId() {
        return Codec.getIntBE(buffer, offset + USER_ID_OFFSET);
    }

    /**
     * Partition or stream the packet is sent from
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partitionId() {
        return partitionIdView.wrap(buffer, offset + PARTITION_ID_OFFSET);
    }

    /**
     * Partition or stream the packet is sent from
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partitionIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + PARTITION_ID_OFFSET);
    }

    /**
     * Concurrent login number of the user for which the user has logged in
     *
     * @return the value
     */
    public short concurrentLoginId() {
        return Codec.getShortBE(buffer, offset + CONCURRENT_LOGIN_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("userId=").append(userId());
        builder.append(", partitionId=").append(partitionId());
        builder.append(", concurrentLoginId=").append(concurrentLoginId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
