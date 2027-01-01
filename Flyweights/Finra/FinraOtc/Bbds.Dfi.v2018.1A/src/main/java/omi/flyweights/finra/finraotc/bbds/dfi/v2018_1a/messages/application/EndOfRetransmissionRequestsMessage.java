package omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.messages.application;

import omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.enums.Day;
import omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.enums.Hour;
import omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.enums.MarketCenterOriginatorId;
import omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.enums.Minute;
import omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.enums.Month;
import omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.enums.Second;
import omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.enums.SessionIdentifier;
import omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.types.Codec;
import omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.types.Flyweight;
import omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.types.Message;
import omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.types.TextView;

/**
 * Represents the EndOfRetransmissionRequestsMessage message from the Bbds protocol.
 *
 * <p>
 * This message signals that no further retransmission requests will be honored. The End of Retransmission Requests message will be sent three times, at one-minute intervals
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EndOfRetransmissionRequestsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "End Of Retransmission Requests Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #sessionIdentifier()} starts, from the message's start.
     */
    public static final int SESSION_IDENTIFIER_OFFSET = 0;

    /**
     * Where {@link #retransmissionRequester()} starts, from the message's start.
     */
    public static final int RETRANSMISSION_REQUESTER_OFFSET = 1;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 3;

    /**
     * Where {@link #marketCenterOriginatorId()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_ORIGINATOR_ID_OFFSET = 11;

    /**
     * Where {@link #year()} starts, from the message's start.
     */
    public static final int YEAR_OFFSET = 12;

    /**
     * Where {@link #month()} starts, from the message's start.
     */
    public static final int MONTH_OFFSET = 14;

    /**
     * Where {@link #day()} starts, from the message's start.
     */
    public static final int DAY_OFFSET = 15;

    /**
     * Where {@link #hour()} starts, from the message's start.
     */
    public static final int HOUR_OFFSET = 16;

    /**
     * Where {@link #minute()} starts, from the message's start.
     */
    public static final int MINUTE_OFFSET = 17;

    /**
     * Where {@link #second()} starts, from the message's start.
     */
    public static final int SECOND_OFFSET = 18;

    private final TextView retransmissionRequesterView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EndOfRetransmissionRequestsMessage() {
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
     * This field indicates the market session of the message
     *
     * @return the value, or null when the protocol declares none for {@link #sessionIdentifierRaw()}
     */
    public SessionIdentifier sessionIdentifier() {
        return SessionIdentifier.get(sessionIdentifierRaw());
    }

    /**
     * This field indicates the market session of the message
     *
     * @return the value as it was sent
     */
    public char sessionIdentifierRaw() {
        return (char) (buffer.getByte(offset + SESSION_IDENTIFIER_OFFSET) & 0xFF);
    }

    /**
     * This field indicates if the message is an original transmission or retransmission
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView retransmissionRequester() {
        return retransmissionRequesterView.wrap(buffer, offset + RETRANSMISSION_REQUESTER_OFFSET);
    }

    /**
     * This field indicates if the message is an original transmission or retransmission
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long retransmissionRequesterRaw() {
        return (Codec.getShortBE(buffer, offset + RETRANSMISSION_REQUESTER_OFFSET) & 0xFFFFL);
    }

    /**
     * Message Sequence Number, at the beginning of each operational cycle, this number will be set to 00000000 of each data channel
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long messageSequenceNumber() {
        return Codec.getDigits(buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
    }

    /**
     * This field indicates the market center or system that originated the message that follows
     *
     * @return the value, or null when the protocol declares none for {@link #marketCenterOriginatorIdRaw()}
     */
    public MarketCenterOriginatorId marketCenterOriginatorId() {
        return MarketCenterOriginatorId.get(marketCenterOriginatorIdRaw());
    }

    /**
     * This field indicates the market center or system that originated the message that follows
     *
     * @return the value as it was sent
     */
    public char marketCenterOriginatorIdRaw() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_ORIGINATOR_ID_OFFSET) & 0xFF);
    }

    /**
     * The year the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long year() {
        return Codec.getDigits(buffer, offset + YEAR_OFFSET, 2);
    }

    /**
     * The month the transaction occurred
     *
     * @return the value, or null when the protocol declares none for {@link #monthRaw()}
     */
    public Month month() {
        return Month.get(monthRaw());
    }

    /**
     * The month the transaction occurred
     *
     * @return the value as it was sent
     */
    public short monthRaw() {
        return (short) (buffer.getByte(offset + MONTH_OFFSET) & 0xFF);
    }

    /**
     * The day of the month the transaction occurred
     *
     * @return the value, or null when the protocol declares none for {@link #dayRaw()}
     */
    public Day day() {
        return Day.get(dayRaw());
    }

    /**
     * The day of the month the transaction occurred
     *
     * @return the value as it was sent
     */
    public short dayRaw() {
        return (short) (buffer.getByte(offset + DAY_OFFSET) & 0xFF);
    }

    /**
     * The hour of the day the transaction occurred in military time
     *
     * @return the value, or null when the protocol declares none for {@link #hourRaw()}
     */
    public Hour hour() {
        return Hour.get(hourRaw());
    }

    /**
     * The hour of the day the transaction occurred in military time
     *
     * @return the value as it was sent
     */
    public short hourRaw() {
        return (short) (buffer.getByte(offset + HOUR_OFFSET) & 0xFF);
    }

    /**
     * The minute of the hour the transaction occurred.
     *
     * @return the value, or null when the protocol declares none for {@link #minuteRaw()}
     */
    public Minute minute() {
        return Minute.get(minuteRaw());
    }

    /**
     * The minute of the hour the transaction occurred.
     *
     * @return the value as it was sent
     */
    public short minuteRaw() {
        return (short) (buffer.getByte(offset + MINUTE_OFFSET) & 0xFF);
    }

    /**
     * The second of the minute the transaction occurred
     *
     * @return the value, or null when the protocol declares none for {@link #secondRaw()}
     */
    public Second second() {
        return Second.get(secondRaw());
    }

    /**
     * The second of the minute the transaction occurred
     *
     * @return the value as it was sent
     */
    public short secondRaw() {
        return (short) (buffer.getByte(offset + SECOND_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        SessionIdentifier sessionIdentifier = sessionIdentifier();
        if (sessionIdentifier == null) {
            builder.append("sessionIdentifier=").append(sessionIdentifierRaw());
        }
        else {
            builder.append("sessionIdentifier=").append(sessionIdentifier.name());
        }
        builder.append(", retransmissionRequester=").append(retransmissionRequester());
        builder.append(", messageSequenceNumber=");
        Codec.appendText(builder, buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
        MarketCenterOriginatorId marketCenterOriginatorId = marketCenterOriginatorId();
        if (marketCenterOriginatorId == null) {
            builder.append(", marketCenterOriginatorId=").append(marketCenterOriginatorIdRaw());
        }
        else {
            builder.append(", marketCenterOriginatorId=").append(marketCenterOriginatorId.name());
        }
        builder.append(", year=");
        Codec.appendText(builder, buffer, offset + YEAR_OFFSET, 2);
        Month month = month();
        if (month == null) {
            builder.append(", month=").append(monthRaw());
        }
        else {
            builder.append(", month=").append(month.name());
        }
        Day day = day();
        if (day == null) {
            builder.append(", day=").append(dayRaw());
        }
        else {
            builder.append(", day=").append(day.name());
        }
        Hour hour = hour();
        if (hour == null) {
            builder.append(", hour=").append(hourRaw());
        }
        else {
            builder.append(", hour=").append(hour.name());
        }
        Minute minute = minute();
        if (minute == null) {
            builder.append(", minute=").append(minuteRaw());
        }
        else {
            builder.append(", minute=").append(minute.name());
        }
        Second second = second();
        if (second == null) {
            builder.append(", second=").append(secondRaw());
        }
        else {
            builder.append(", second=").append(second.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
