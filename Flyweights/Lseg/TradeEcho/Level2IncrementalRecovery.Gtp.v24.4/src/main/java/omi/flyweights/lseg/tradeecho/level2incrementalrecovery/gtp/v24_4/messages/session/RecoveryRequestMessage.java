package omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v24_4.messages.session;

import omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v24_4.enums.RecoveryType;
import omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v24_4.enums.RequestLevel;
import omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v24_4.enums.RequestOrderBookType;
import omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v24_4.enums.SourceVenue;
import omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v24_4.types.Codec;
import omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v24_4.types.Flyweight;
import omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v24_4.types.Message;
import omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v24_4.types.TextView;

/**
 * Represents the RecoveryRequestMessage message from the Level2IncrementalRecovery protocol.
 *
 * <p>
 * Used by the client to request data on the recovery channel.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RecoveryRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Recovery Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 27;

    /**
     * Where {@link #requestLevel()} starts, from the message's start.
     */
    public static final int REQUEST_LEVEL_OFFSET = 0;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 1;

    /**
     * Where {@link #groupId()} starts, from the message's start.
     */
    public static final int GROUP_ID_OFFSET = 9;

    /**
     * Where {@link #requestOrderBookType()} starts, from the message's start.
     */
    public static final int REQUEST_ORDER_BOOK_TYPE_OFFSET = 15;

    /**
     * Where {@link #sourceVenue()} starts, from the message's start.
     */
    public static final int SOURCE_VENUE_OFFSET = 16;

    /**
     * Where {@link #recoveryType()} starts, from the message's start.
     */
    public static final int RECOVERY_TYPE_OFFSET = 18;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 19;

    /**
     * Where {@link #requestId()} starts, from the message's start.
     */
    public static final int REQUEST_ID_OFFSET = 23;

    private final TextView groupIdView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RecoveryRequestMessage() {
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
     * Defines the level of the request.
     *
     * @return the value, or null when the protocol declares none for {@link #requestLevelRaw()}
     */
    public RequestLevel requestLevel() {
        return RequestLevel.get(requestLevelRaw());
    }

    /**
     * Defines the level of the request.
     *
     * @return the value as it was sent
     */
    public short requestLevelRaw() {
        return (short) (buffer.getByte(offset + REQUEST_LEVEL_OFFSET) & 0xFF);
    }

    /**
     * GTP Instrument identifier if Request Level is 0. Blank if not.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long instrument() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Group/Segment ID if Request Level is 1. Blank if not.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView groupId() {
        return groupIdView.wrap(buffer, offset + GROUP_ID_OFFSET);
    }

    /**
     * Group/Segment ID if Request Level is 1. Blank if not.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + GROUP_ID_OFFSET);
    }

    /**
     * Only considered if the Request Level is 0. If specified, only data related to the specified order book type is provided. If not specified, data for all available book types for the instrument are provided. For Recovery Type = 3 (Statistics) this has to be set to '0' = All.
     *
     * @return the value, or null when the protocol declares none for {@link #requestOrderBookTypeRaw()}
     */
    public RequestOrderBookType requestOrderBookType() {
        return RequestOrderBookType.get(requestOrderBookTypeRaw());
    }

    /**
     * Only considered if the Request Level is 0. If specified, only data related to the specified order book type is provided. If not specified, data for all available book types for the instrument are provided. For Recovery Type = 3 (Statistics) this has to be set to '0' = All.
     *
     * @return the value as it was sent
     */
    public short requestOrderBookTypeRaw() {
        return (short) (buffer.getByte(offset + REQUEST_ORDER_BOOK_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Venue from which market data is received for the instrument.
     *
     * @return the value, or null when the protocol declares none for {@link #sourceVenueRaw()}
     */
    public SourceVenue sourceVenue() {
        return SourceVenue.get(sourceVenueRaw());
    }

    /**
     * Venue from which market data is received for the instrument.
     *
     * @return the value as it was sent
     */
    public int sourceVenueRaw() {
        return Codec.getShortLE(buffer, offset + SOURCE_VENUE_OFFSET) & 0xFFFF;
    }

    /**
     * The type of messages to be replayed.
     *
     * @return the value, or null when the protocol declares none for {@link #recoveryTypeRaw()}
     */
    public RecoveryType recoveryType() {
        return RecoveryType.get(recoveryTypeRaw());
    }

    /**
     * The type of messages to be replayed.
     *
     * @return the value as it was sent
     */
    public short recoveryTypeRaw() {
        return (short) (buffer.getByte(offset + RECOVERY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Only valid if Recovery Type = 2 (Trades). If specified, the trades reported with an equal or higher sequence number will be sent.
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The value set in this will be echoed back in the corresponding Recovery Response and Recovery Complete. The system will not validate uniqueness of the set value.
     *
     * @return the value
     */
    public long requestId() {
        return Codec.getIntLE(buffer, offset + REQUEST_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        RequestLevel requestLevel = requestLevel();
        if (requestLevel == null) {
            builder.append("requestLevel=").append(requestLevelRaw());
        }
        else {
            builder.append("requestLevel=").append(requestLevel.name());
        }
        builder.append(", instrument=").append(Long.toUnsignedString(instrument()));
        builder.append(", groupId=").append(groupId());
        RequestOrderBookType requestOrderBookType = requestOrderBookType();
        if (requestOrderBookType == null) {
            builder.append(", requestOrderBookType=").append(requestOrderBookTypeRaw());
        }
        else {
            builder.append(", requestOrderBookType=").append(requestOrderBookType.name());
        }
        SourceVenue sourceVenue = sourceVenue();
        if (sourceVenue == null) {
            builder.append(", sourceVenue=").append(sourceVenueRaw());
        }
        else {
            builder.append(", sourceVenue=").append(sourceVenue.name());
        }
        RecoveryType recoveryType = recoveryType();
        if (recoveryType == null) {
            builder.append(", recoveryType=").append(recoveryTypeRaw());
        }
        else {
            builder.append(", recoveryType=").append(recoveryType.name());
        }
        builder.append(", sequenceNumber=").append(sequenceNumber());
        builder.append(", requestId=").append(requestId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
