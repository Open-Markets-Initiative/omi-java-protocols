package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.CalendarExceptionType;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Message;

/**
 * Represents the CalendarException message from the SnapshotFullDepth protocol.
 *
 * <p>
 * Upcoming calendar day exception
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CalendarException extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Calendar Exception";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #calendarId()} starts, from the message's start.
     */
    public static final int CALENDAR_ID_OFFSET = 0;

    /**
     * Where {@link #calendarExceptionDate()} starts, from the message's start.
     */
    public static final int CALENDAR_EXCEPTION_DATE_OFFSET = 4;

    /**
     * Where {@link #calendarExceptionType()} starts, from the message's start.
     */
    public static final int CALENDAR_EXCEPTION_TYPE_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CalendarException() {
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
     * Calendar ID
     *
     * @return the value
     */
    public long calendarId() {
        return Codec.getIntLE(buffer, offset + CALENDAR_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Calendar exception date
     *
     * @return the value
     */
    public long calendarExceptionDate() {
        return Codec.getIntLE(buffer, offset + CALENDAR_EXCEPTION_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Calendar exception type
     *
     * @return the value, or null when the protocol declares none for {@link #calendarExceptionTypeRaw()}
     */
    public CalendarExceptionType calendarExceptionType() {
        return CalendarExceptionType.get(calendarExceptionTypeRaw());
    }

    /**
     * Calendar exception type
     *
     * @return the value as it was sent
     */
    public short calendarExceptionTypeRaw() {
        return (short) (buffer.getByte(offset + CALENDAR_EXCEPTION_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("calendarId=").append(calendarId());
        builder.append(", calendarExceptionDate=").append(calendarExceptionDate());
        CalendarExceptionType calendarExceptionType = calendarExceptionType();
        if (calendarExceptionType == null) {
            builder.append(", calendarExceptionType=").append(calendarExceptionTypeRaw());
        }
        else {
            builder.append(", calendarExceptionType=").append(calendarExceptionType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
