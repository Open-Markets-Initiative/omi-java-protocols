package omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application;

import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.types.Codec;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.types.Flyweight;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.types.Message;

/**
 * Represents the TimeReferenceMessage message from the Top protocol.
 *
 * <p>
 * The Time Reference message is used to provide a midnight reference point for recipients of the feed. It is sent whenever the system starts up and when the system crosses a midnight boundary. All subsequent Timestamp values will use the last Midnight Reference until another Time Reference message is received. The Timestamp field will contain the offset from the Trade Date of the Time Reference message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TimeReferenceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Time Reference Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #midnightReference()} starts, from the message's start.
     */
    public static final int MIDNIGHT_REFERENCE_OFFSET = 8;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 18;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 28;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TimeReferenceMessage() {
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
     * Time of top of book update; milliseconds since midnight, Eastern time
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long timestamp() {
        return Codec.getDigits(buffer, offset + TIMESTAMP_OFFSET, 8);
    }

    /**
     * Midnight Eastern Time reference time for subsequent Timestamp values, expressed as number of whole seconds since the Epoch (Midnight January 1, 1970 UTC).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long midnightReference() {
        return Codec.getDigits(buffer, offset + MIDNIGHT_REFERENCE_OFFSET, 10);
    }

    /**
     * Number of whole seconds elapsed since the start of the current Eastern Time calendar day, derived by converting the current Eastern wall clock time (HH:MM:SS) to seconds.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long time() {
        return Codec.getDigits(buffer, offset + TIME_OFFSET, 10);
    }

    /**
     * Current Trade Date as represented by YYYYMMDD
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long tradeDate() {
        return Codec.getClock(buffer, offset + TRADE_DATE_OFFSET, 8, "yyyyoodd");
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=");
        Codec.appendText(builder, buffer, offset + TIMESTAMP_OFFSET, 8);
        builder.append(", midnightReference=");
        Codec.appendText(builder, buffer, offset + MIDNIGHT_REFERENCE_OFFSET, 10);
        builder.append(", time=");
        Codec.appendText(builder, buffer, offset + TIME_OFFSET, 10);
        builder.append(", tradeDate=");
        Codec.appendText(builder, buffer, offset + TRADE_DATE_OFFSET, 8);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
