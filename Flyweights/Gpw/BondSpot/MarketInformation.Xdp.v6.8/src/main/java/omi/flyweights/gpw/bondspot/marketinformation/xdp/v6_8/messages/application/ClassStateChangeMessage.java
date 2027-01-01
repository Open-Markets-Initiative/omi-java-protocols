package omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.messages.application;

import omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.enums.SessionType;
import omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.enums.SystemId;
import omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.types.Codec;
import omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.types.Flyweight;
import omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.types.Message;
import omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.types.TextView;

/**
 * Represents the ClassStateChangeMessage message from the MarketInformation protocol.
 *
 * <p>
 * The Class State Change message indicates a change in the state of a class
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ClassStateChangeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Class State Change Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #sourceSeqNum()} starts, from the message's start.
     */
    public static final int SOURCE_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 4;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 8;

    /**
     * Where {@link #sourceTimeMicroSecs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_MICRO_SECS_OFFSET = 12;

    /**
     * Where {@link #instrumentGroupCode()} starts, from the message's start.
     */
    public static final int INSTRUMENT_GROUP_CODE_OFFSET = 14;

    /**
     * Where {@link #instrumentGroupState()} starts, from the message's start.
     */
    public static final int INSTRUMENT_GROUP_STATE_OFFSET = 17;

    /**
     * Where {@link #sessionType()} starts, from the message's start.
     */
    public static final int SESSION_TYPE_OFFSET = 18;

    /**
     * Where {@link #classState()} starts, from the message's start.
     */
    public static final int CLASS_STATE_OFFSET = 20;

    private final TextView instrumentGroupCodeView = new TextView(3, (byte) ' ', false, true);

    private final TextView classStateView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ClassStateChangeMessage() {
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
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the value
     */
    public long sourceSeqNum() {
        return Codec.getIntBE(buffer, offset + SOURCE_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field specifies the message generation time
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntBE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the value, or null when the protocol declares none for {@link #systemIdRaw()}
     */
    public SystemId systemId() {
        return SystemId.get(systemIdRaw());
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the value as it was sent
     */
    public long systemIdRaw() {
        return Codec.getIntBE(buffer, offset + SYSTEM_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of micro seconds
     *
     * @return the value
     */
    public int sourceTimeMicroSecs() {
        return Codec.getShortBE(buffer, offset + SOURCE_TIME_MICRO_SECS_OFFSET) & 0xFFFF;
    }

    /**
     * Class Identification
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentGroupCode() {
        return instrumentGroupCodeView.wrap(buffer, offset + INSTRUMENT_GROUP_CODE_OFFSET);
    }

    /**
     * Class Identification
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentGroupCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + INSTRUMENT_GROUP_CODE_OFFSET);
    }

    /**
     * Not used
     *
     * @return the character
     */
    public char instrumentGroupState() {
        return (char) (buffer.getByte(offset + INSTRUMENT_GROUP_STATE_OFFSET) & 0xFF);
    }

    /**
     * Market Session
     *
     * @return the value, or null when the protocol declares none for {@link #sessionTypeRaw()}
     */
    public SessionType sessionType() {
        return SessionType.get(sessionTypeRaw());
    }

    /**
     * Market Session
     *
     * @return the value as it was sent
     */
    public char sessionTypeRaw() {
        return (char) (buffer.getByte(offset + SESSION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Class status representing the current trading market phase for instruments belonging to that class and whose status is inherited
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView classState() {
        return classStateView.wrap(buffer, offset + CLASS_STATE_OFFSET);
    }

    /**
     * Class status representing the current trading market phase for instruments belonging to that class and whose status is inherited
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long classStateRaw() {
        return (Codec.getIntBE(buffer, offset + CLASS_STATE_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceSeqNum=").append(sourceSeqNum());
        builder.append(", sourceTime=").append(sourceTime());
        SystemId systemId = systemId();
        if (systemId == null) {
            builder.append(", systemId=").append(systemIdRaw());
        }
        else {
            builder.append(", systemId=").append(systemId.name());
        }
        builder.append(", sourceTimeMicroSecs=").append(sourceTimeMicroSecs());
        builder.append(", instrumentGroupCode=").append(instrumentGroupCode());
        builder.append(", instrumentGroupState=").append(instrumentGroupState());
        SessionType sessionType = sessionType();
        if (sessionType == null) {
            builder.append(", sessionType=").append(sessionTypeRaw());
        }
        else {
            builder.append(", sessionType=").append(sessionType.name());
        }
        builder.append(", classState=").append(classState());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
