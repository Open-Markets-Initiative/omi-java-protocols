package omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application;

import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums.Action;
import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums.DataType;
import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Codec;
import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Flyweight;
import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Message;

/**
 * Represents the RequestDataRetrievalMessage message from the MarketData protocol.
 *
 * <p>
 * Allows users to request data from the system.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RequestDataRetrievalMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Request Data Retrieval Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #dataType()} starts, from the message's start.
     */
    public static final int DATA_TYPE_OFFSET = 0;

    /**
     * Where {@link #lastPieceOfChunk()} starts, from the message's start.
     */
    public static final int LAST_PIECE_OF_CHUNK_OFFSET = 2;

    /**
     * Where {@link #reRequest()} starts, from the message's start.
     */
    public static final int RE_REQUEST_OFFSET = 3;

    /**
     * Where {@link #action()} starts, from the message's start.
     */
    public static final int ACTION_OFFSET = 4;

    /**
     * Where {@link #specificRecord()} starts, from the message's start.
     */
    public static final int SPECIFIC_RECORD_OFFSET = 8;

    /**
     * Where {@link #year()} starts, from the message's start.
     */
    public static final int YEAR_OFFSET = 12;

    /**
     * Where {@link #month()} starts, from the message's start.
     */
    public static final int MONTH_OFFSET = 16;

    /**
     * Where {@link #day()} starts, from the message's start.
     */
    public static final int DAY_OFFSET = 20;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RequestDataRetrievalMessage() {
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
     * File identifier requested.
     *
     * @return the value, or null when the protocol declares none for {@link #dataTypeRaw()}
     */
    public DataType dataType() {
        return DataType.get(dataTypeRaw());
    }

    /**
     * File identifier requested.
     *
     * @return the value as it was sent
     */
    public short dataTypeRaw() {
        return (short) (buffer.getByte(offset + DATA_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Not used for request.
     *
     * @return the value
     */
    public short lastPieceOfChunk() {
        return (short) (buffer.getByte(offset + LAST_PIECE_OF_CHUNK_OFFSET) & 0xFF);
    }

    /**
     * Indicates if this is a re-request for data.
     *
     * @return the value
     */
    public short reRequest() {
        return (short) (buffer.getByte(offset + RE_REQUEST_OFFSET) & 0xFF);
    }

    /**
     * Not used for request.
     *
     * @return the value, or null when the protocol declares none for {@link #actionRaw()}
     */
    public Action action() {
        return Action.get(actionRaw());
    }

    /**
     * Not used for request.
     *
     * @return the value as it was sent
     */
    public int actionRaw() {
        return Codec.getIntLE(buffer, offset + ACTION_OFFSET);
    }

    /**
     * Allows the download of a specific record sequence number and onwards.
     *
     * @return the value
     */
    public int specificRecord() {
        return Codec.getIntLE(buffer, offset + SPECIFIC_RECORD_OFFSET);
    }

    /**
     * Year
     *
     * @return the value
     */
    public int year() {
        return Codec.getIntLE(buffer, offset + YEAR_OFFSET);
    }

    /**
     * Month
     *
     * @return the value
     */
    public int month() {
        return Codec.getIntLE(buffer, offset + MONTH_OFFSET);
    }

    /**
     * Day
     *
     * @return the value
     */
    public int day() {
        return Codec.getIntLE(buffer, offset + DAY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        DataType dataType = dataType();
        if (dataType == null) {
            builder.append("dataType=").append(dataTypeRaw());
        }
        else {
            builder.append("dataType=").append(dataType.name());
        }
        builder.append(", lastPieceOfChunk=").append(lastPieceOfChunk());
        builder.append(", reRequest=").append(reRequest());
        Action action = action();
        if (action == null) {
            builder.append(", action=").append(actionRaw());
        }
        else {
            builder.append(", action=").append(action.name());
        }
        builder.append(", specificRecord=").append(specificRecord());
        builder.append(", year=").append(year());
        builder.append(", month=").append(month());
        builder.append(", day=").append(day());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
