package omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application;

import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Flyweight;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Message;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.TextView;

/**
 * Represents the UpdateLocalDatabaseDataMessage message from the OrderEntry protocol.
 *
 * <p>
 * Sent as UPDATE_LOCALDB_DATA, wrapping a security master, security status or participant master record
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UpdateLocalDatabaseDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Update Local Database Data Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 0;

    /**
     * Where {@link #data()} starts, from the message's start.
     */
    public static final int DATA_OFFSET = 0;

    private final TextView dataView = new TextView(0, (byte) ' ', false, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UpdateLocalDatabaseDataMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it, and {@link #data()}.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        long given = (long) end - offset;
        return (int) (given < length ? length : given);
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * The wrapped message: an inner header naming the record, then its data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView data() {
        return dataView.wrap(buffer, offset + DATA_OFFSET, byteLength() - DATA_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("data=").append(data());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
