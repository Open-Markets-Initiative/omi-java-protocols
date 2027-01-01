package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application;

import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums.SessionType;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Codec;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Flyweight;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Message;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.TextView;

/**
 * Represents the SessionTimetableMessage message from the MarketData protocol.
 *
 * <p>
 * A Session Timetable message gives the timetable of the trading session for a group of instruments.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SessionTimetableMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Session Timetable Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 80;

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
     * Where {@link #sessionType()} starts, from the message's start.
     */
    public static final int SESSION_TYPE_OFFSET = 17;

    /**
     * Where {@link #timePreOpening1()} starts, from the message's start.
     */
    public static final int TIME_PRE_OPENING_1_OFFSET = 18;

    /**
     * Where {@link #timeOpening1()} starts, from the message's start.
     */
    public static final int TIME_OPENING_1_OFFSET = 24;

    /**
     * Where {@link #timeClosing1()} starts, from the message's start.
     */
    public static final int TIME_CLOSING_1_OFFSET = 30;

    /**
     * Where {@link #timePreOpening2()} starts, from the message's start.
     */
    public static final int TIME_PRE_OPENING_2_OFFSET = 36;

    /**
     * Where {@link #timeOpening2()} starts, from the message's start.
     */
    public static final int TIME_OPENING_2_OFFSET = 42;

    /**
     * Where {@link #timeClosing2()} starts, from the message's start.
     */
    public static final int TIME_CLOSING_2_OFFSET = 48;

    /**
     * Where {@link #timePreOpening3()} starts, from the message's start.
     */
    public static final int TIME_PRE_OPENING_3_OFFSET = 54;

    /**
     * Where {@link #timeOpening3()} starts, from the message's start.
     */
    public static final int TIME_OPENING_3_OFFSET = 60;

    /**
     * Where {@link #timeClosing3()} starts, from the message's start.
     */
    public static final int TIME_CLOSING_3_OFFSET = 66;

    /**
     * Where {@link #eodTime()} starts, from the message's start.
     */
    public static final int EOD_TIME_OFFSET = 72;

    private final TextView instrumentGroupCodeView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView timePreOpening1View = new TextView(6, (byte) '\u0000', false, true);

    private final TextView timeOpening1View = new TextView(6, (byte) '\u0000', false, true);

    private final TextView timeClosing1View = new TextView(6, (byte) '\u0000', false, true);

    private final TextView timePreOpening2View = new TextView(6, (byte) '\u0000', false, true);

    private final TextView timeOpening2View = new TextView(6, (byte) '\u0000', false, true);

    private final TextView timeClosing2View = new TextView(6, (byte) '\u0000', false, true);

    private final TextView timePreOpening3View = new TextView(6, (byte) '\u0000', false, true);

    private final TextView timeOpening3View = new TextView(6, (byte) '\u0000', false, true);

    private final TextView timeClosing3View = new TextView(6, (byte) '\u0000', false, true);

    private final TextView eodTimeView = new TextView(6, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SessionTimetableMessage() {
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
     * @return the value
     */
    public long systemId() {
        return Codec.getIntBE(buffer, offset + SYSTEM_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of micro seconds to be combined with SourceTime
     *
     * @return the value
     */
    public int sourceTimeMicroSecs() {
        return Codec.getShortBE(buffer, offset + SOURCE_TIME_MICRO_SECS_OFFSET) & 0xFFFF;
    }

    /**
     * Instrument Group / Class Identification
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentGroupCode() {
        return instrumentGroupCodeView.wrap(buffer, offset + INSTRUMENT_GROUP_CODE_OFFSET);
    }

    /**
     * Instrument Group / Class Identification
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
     * Indicates the pre-opening time of the Class / Instrument Group for the session
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView timePreOpening1() {
        return timePreOpening1View.wrap(buffer, offset + TIME_PRE_OPENING_1_OFFSET);
    }

    /**
     * Indicates the pre-opening time of the Class / Instrument Group for the session
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long timePreOpening1Raw() {
        return Codec.getUnsigned6BE(buffer, offset + TIME_PRE_OPENING_1_OFFSET);
    }

    /**
     * Indicates the opening time of the Class / Instrument Group for the session
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView timeOpening1() {
        return timeOpening1View.wrap(buffer, offset + TIME_OPENING_1_OFFSET);
    }

    /**
     * Indicates the opening time of the Class / Instrument Group for the session
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long timeOpening1Raw() {
        return Codec.getUnsigned6BE(buffer, offset + TIME_OPENING_1_OFFSET);
    }

    /**
     * Indicates the closing time of the Class / Instrument Group for the session nd
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView timeClosing1() {
        return timeClosing1View.wrap(buffer, offset + TIME_CLOSING_1_OFFSET);
    }

    /**
     * Indicates the closing time of the Class / Instrument Group for the session nd
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long timeClosing1Raw() {
        return Codec.getUnsigned6BE(buffer, offset + TIME_CLOSING_1_OFFSET);
    }

    /**
     * Indicates, if applicable, the pre-opening time of 2 auction nd
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView timePreOpening2() {
        return timePreOpening2View.wrap(buffer, offset + TIME_PRE_OPENING_2_OFFSET);
    }

    /**
     * Indicates, if applicable, the pre-opening time of 2 auction nd
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long timePreOpening2Raw() {
        return Codec.getUnsigned6BE(buffer, offset + TIME_PRE_OPENING_2_OFFSET);
    }

    /**
     * Indicates, if applicable, the opening time of 2 auction nd
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView timeOpening2() {
        return timeOpening2View.wrap(buffer, offset + TIME_OPENING_2_OFFSET);
    }

    /**
     * Indicates, if applicable, the opening time of 2 auction nd
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long timeOpening2Raw() {
        return Codec.getUnsigned6BE(buffer, offset + TIME_OPENING_2_OFFSET);
    }

    /**
     * Indicates, if applicable, the closing time of 2 auction rd
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView timeClosing2() {
        return timeClosing2View.wrap(buffer, offset + TIME_CLOSING_2_OFFSET);
    }

    /**
     * Indicates, if applicable, the closing time of 2 auction rd
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long timeClosing2Raw() {
        return Codec.getUnsigned6BE(buffer, offset + TIME_CLOSING_2_OFFSET);
    }

    /**
     * Indicates, if applicable, the pre-opening time of 3 auction rd
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView timePreOpening3() {
        return timePreOpening3View.wrap(buffer, offset + TIME_PRE_OPENING_3_OFFSET);
    }

    /**
     * Indicates, if applicable, the pre-opening time of 3 auction rd
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long timePreOpening3Raw() {
        return Codec.getUnsigned6BE(buffer, offset + TIME_PRE_OPENING_3_OFFSET);
    }

    /**
     * Indicates, if applicable, the opening time of 3 auction rd
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView timeOpening3() {
        return timeOpening3View.wrap(buffer, offset + TIME_OPENING_3_OFFSET);
    }

    /**
     * Indicates, if applicable, the opening time of 3 auction rd
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long timeOpening3Raw() {
        return Codec.getUnsigned6BE(buffer, offset + TIME_OPENING_3_OFFSET);
    }

    /**
     * Indicates, if applicable, the closing time of 3 auction
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView timeClosing3() {
        return timeClosing3View.wrap(buffer, offset + TIME_CLOSING_3_OFFSET);
    }

    /**
     * Indicates, if applicable, the closing time of 3 auction
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long timeClosing3Raw() {
        return Codec.getUnsigned6BE(buffer, offset + TIME_CLOSING_3_OFFSET);
    }

    /**
     * Time of End of day inquiry / Late Monitoring
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView eodTime() {
        return eodTimeView.wrap(buffer, offset + EOD_TIME_OFFSET);
    }

    /**
     * Time of End of day inquiry / Late Monitoring
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long eodTimeRaw() {
        return Codec.getUnsigned6BE(buffer, offset + EOD_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceSeqNum=").append(sourceSeqNum());
        builder.append(", sourceTime=").append(sourceTime());
        builder.append(", systemId=").append(systemId());
        builder.append(", sourceTimeMicroSecs=").append(sourceTimeMicroSecs());
        builder.append(", instrumentGroupCode=").append(instrumentGroupCode());
        SessionType sessionType = sessionType();
        if (sessionType == null) {
            builder.append(", sessionType=").append(sessionTypeRaw());
        }
        else {
            builder.append(", sessionType=").append(sessionType.name());
        }
        builder.append(", timePreOpening1=").append(timePreOpening1());
        builder.append(", timeOpening1=").append(timeOpening1());
        builder.append(", timeClosing1=").append(timeClosing1());
        builder.append(", timePreOpening2=").append(timePreOpening2());
        builder.append(", timeOpening2=").append(timeOpening2());
        builder.append(", timeClosing2=").append(timeClosing2());
        builder.append(", timePreOpening3=").append(timePreOpening3());
        builder.append(", timeOpening3=").append(timeOpening3());
        builder.append(", timeClosing3=").append(timeClosing3());
        builder.append(", eodTime=").append(eodTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
