package omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.messages.application;

import omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.enums.Action;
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
 * Represents the TradingActionMessage message from the Bbds protocol.
 *
 * <p>
 * FINRA will disseminate this message to inform customers of trading actions, such as halts or trading resumptions which affect individual OTCBB or Other OTC securities
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingActionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Action Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 45;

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
     * Where {@link #datetimeYear()} starts, from the message's start.
     */
    public static final int DATETIME_YEAR_OFFSET = 12;

    /**
     * Where {@link #datetimeMonth()} starts, from the message's start.
     */
    public static final int DATETIME_MONTH_OFFSET = 14;

    /**
     * Where {@link #datetimeDay()} starts, from the message's start.
     */
    public static final int DATETIME_DAY_OFFSET = 15;

    /**
     * Where {@link #datetimeHour()} starts, from the message's start.
     */
    public static final int DATETIME_HOUR_OFFSET = 16;

    /**
     * Where {@link #datetimeMinute()} starts, from the message's start.
     */
    public static final int DATETIME_MINUTE_OFFSET = 17;

    /**
     * Where {@link #datetimeSecond()} starts, from the message's start.
     */
    public static final int DATETIME_SECOND_OFFSET = 18;

    /**
     * Where {@link #stockSymbol()} starts, from the message's start.
     */
    public static final int STOCK_SYMBOL_OFFSET = 20;

    /**
     * Where {@link #action()} starts, from the message's start.
     */
    public static final int ACTION_OFFSET = 31;

    /**
     * Where {@link #actionDatetimeYear()} starts, from the message's start.
     */
    public static final int ACTION_DATETIME_YEAR_OFFSET = 32;

    /**
     * Where {@link #actionDatetimeMonth()} starts, from the message's start.
     */
    public static final int ACTION_DATETIME_MONTH_OFFSET = 34;

    /**
     * Where {@link #actionDatetimeDay()} starts, from the message's start.
     */
    public static final int ACTION_DATETIME_DAY_OFFSET = 35;

    /**
     * Where {@link #actionDatetimeHour()} starts, from the message's start.
     */
    public static final int ACTION_DATETIME_HOUR_OFFSET = 36;

    /**
     * Where {@link #actionDatetimeMinute()} starts, from the message's start.
     */
    public static final int ACTION_DATETIME_MINUTE_OFFSET = 37;

    /**
     * Where {@link #actionDatetimeSecond()} starts, from the message's start.
     */
    public static final int ACTION_DATETIME_SECOND_OFFSET = 38;

    /**
     * Where {@link #reasonCode()} starts, from the message's start.
     */
    public static final int REASON_CODE_OFFSET = 39;

    private final TextView retransmissionRequesterView = new TextView(2, (byte) ' ', false, true);

    private final TextView stockSymbolView = new TextView(11, (byte) ' ', false, true);

    private final TextView reasonCodeView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingActionMessage() {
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
    public long datetimeYear() {
        return Codec.getDigits(buffer, offset + DATETIME_YEAR_OFFSET, 2);
    }

    /**
     * The month the transaction occurred
     *
     * @return the value, or null when the protocol declares none for {@link #datetimeMonthRaw()}
     */
    public Month datetimeMonth() {
        return Month.get(datetimeMonthRaw());
    }

    /**
     * The month the transaction occurred
     *
     * @return the value as it was sent
     */
    public short datetimeMonthRaw() {
        return (short) (buffer.getByte(offset + DATETIME_MONTH_OFFSET) & 0xFF);
    }

    /**
     * The day of the month the transaction occurred
     *
     * @return the value, or null when the protocol declares none for {@link #datetimeDayRaw()}
     */
    public Day datetimeDay() {
        return Day.get(datetimeDayRaw());
    }

    /**
     * The day of the month the transaction occurred
     *
     * @return the value as it was sent
     */
    public short datetimeDayRaw() {
        return (short) (buffer.getByte(offset + DATETIME_DAY_OFFSET) & 0xFF);
    }

    /**
     * The hour of the day the transaction occurred in military time
     *
     * @return the value, or null when the protocol declares none for {@link #datetimeHourRaw()}
     */
    public Hour datetimeHour() {
        return Hour.get(datetimeHourRaw());
    }

    /**
     * The hour of the day the transaction occurred in military time
     *
     * @return the value as it was sent
     */
    public short datetimeHourRaw() {
        return (short) (buffer.getByte(offset + DATETIME_HOUR_OFFSET) & 0xFF);
    }

    /**
     * The minute of the hour the transaction occurred.
     *
     * @return the value, or null when the protocol declares none for {@link #datetimeMinuteRaw()}
     */
    public Minute datetimeMinute() {
        return Minute.get(datetimeMinuteRaw());
    }

    /**
     * The minute of the hour the transaction occurred.
     *
     * @return the value as it was sent
     */
    public short datetimeMinuteRaw() {
        return (short) (buffer.getByte(offset + DATETIME_MINUTE_OFFSET) & 0xFF);
    }

    /**
     * The second of the minute the transaction occurred
     *
     * @return the value, or null when the protocol declares none for {@link #datetimeSecondRaw()}
     */
    public Second datetimeSecond() {
        return Second.get(datetimeSecondRaw());
    }

    /**
     * The second of the minute the transaction occurred
     *
     * @return the value as it was sent
     */
    public short datetimeSecondRaw() {
        return (short) (buffer.getByte(offset + DATETIME_SECOND_OFFSET) & 0xFF);
    }

    /**
     * This alphanumeric field indicates the issue symbol for the OTCBB security that is impacted by the FINRA Trading Action
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stockSymbol() {
        return stockSymbolView.wrap(buffer, offset + STOCK_SYMBOL_OFFSET);
    }

    /**
     * Indicates the current trading status for the stated issue
     *
     * @return the value, or null when the protocol declares none for {@link #actionRaw()}
     */
    public Action action() {
        return Action.get(actionRaw());
    }

    /**
     * Indicates the current trading status for the stated issue
     *
     * @return the value as it was sent
     */
    public char actionRaw() {
        return (char) (buffer.getByte(offset + ACTION_OFFSET) & 0xFF);
    }

    /**
     * The year the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long actionDatetimeYear() {
        return Codec.getDigits(buffer, offset + ACTION_DATETIME_YEAR_OFFSET, 2);
    }

    /**
     * The month the transaction occurred
     *
     * @return the value, or null when the protocol declares none for {@link #actionDatetimeMonthRaw()}
     */
    public Month actionDatetimeMonth() {
        return Month.get(actionDatetimeMonthRaw());
    }

    /**
     * The month the transaction occurred
     *
     * @return the value as it was sent
     */
    public short actionDatetimeMonthRaw() {
        return (short) (buffer.getByte(offset + ACTION_DATETIME_MONTH_OFFSET) & 0xFF);
    }

    /**
     * The day of the month the transaction occurred
     *
     * @return the value, or null when the protocol declares none for {@link #actionDatetimeDayRaw()}
     */
    public Day actionDatetimeDay() {
        return Day.get(actionDatetimeDayRaw());
    }

    /**
     * The day of the month the transaction occurred
     *
     * @return the value as it was sent
     */
    public short actionDatetimeDayRaw() {
        return (short) (buffer.getByte(offset + ACTION_DATETIME_DAY_OFFSET) & 0xFF);
    }

    /**
     * The hour of the day the transaction occurred in military time
     *
     * @return the value, or null when the protocol declares none for {@link #actionDatetimeHourRaw()}
     */
    public Hour actionDatetimeHour() {
        return Hour.get(actionDatetimeHourRaw());
    }

    /**
     * The hour of the day the transaction occurred in military time
     *
     * @return the value as it was sent
     */
    public short actionDatetimeHourRaw() {
        return (short) (buffer.getByte(offset + ACTION_DATETIME_HOUR_OFFSET) & 0xFF);
    }

    /**
     * The minute of the hour the transaction occurred.
     *
     * @return the value, or null when the protocol declares none for {@link #actionDatetimeMinuteRaw()}
     */
    public Minute actionDatetimeMinute() {
        return Minute.get(actionDatetimeMinuteRaw());
    }

    /**
     * The minute of the hour the transaction occurred.
     *
     * @return the value as it was sent
     */
    public short actionDatetimeMinuteRaw() {
        return (short) (buffer.getByte(offset + ACTION_DATETIME_MINUTE_OFFSET) & 0xFF);
    }

    /**
     * The second of the minute the transaction occurred
     *
     * @return the value, or null when the protocol declares none for {@link #actionDatetimeSecondRaw()}
     */
    public Second actionDatetimeSecond() {
        return Second.get(actionDatetimeSecondRaw());
    }

    /**
     * The second of the minute the transaction occurred
     *
     * @return the value as it was sent
     */
    public short actionDatetimeSecondRaw() {
        return (short) (buffer.getByte(offset + ACTION_DATETIME_SECOND_OFFSET) & 0xFF);
    }

    /**
     * The Reason Code indicates the reason for the current trading action status.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reasonCode() {
        return reasonCodeView.wrap(buffer, offset + REASON_CODE_OFFSET);
    }

    /**
     * The Reason Code indicates the reason for the current trading action status.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reasonCodeRaw() {
        return Codec.getUnsigned6BE(buffer, offset + REASON_CODE_OFFSET);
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
        builder.append(", datetimeYear=");
        Codec.appendText(builder, buffer, offset + DATETIME_YEAR_OFFSET, 2);
        Month datetimeMonth = datetimeMonth();
        if (datetimeMonth == null) {
            builder.append(", datetimeMonth=").append(datetimeMonthRaw());
        }
        else {
            builder.append(", datetimeMonth=").append(datetimeMonth.name());
        }
        Day datetimeDay = datetimeDay();
        if (datetimeDay == null) {
            builder.append(", datetimeDay=").append(datetimeDayRaw());
        }
        else {
            builder.append(", datetimeDay=").append(datetimeDay.name());
        }
        Hour datetimeHour = datetimeHour();
        if (datetimeHour == null) {
            builder.append(", datetimeHour=").append(datetimeHourRaw());
        }
        else {
            builder.append(", datetimeHour=").append(datetimeHour.name());
        }
        Minute datetimeMinute = datetimeMinute();
        if (datetimeMinute == null) {
            builder.append(", datetimeMinute=").append(datetimeMinuteRaw());
        }
        else {
            builder.append(", datetimeMinute=").append(datetimeMinute.name());
        }
        Second datetimeSecond = datetimeSecond();
        if (datetimeSecond == null) {
            builder.append(", datetimeSecond=").append(datetimeSecondRaw());
        }
        else {
            builder.append(", datetimeSecond=").append(datetimeSecond.name());
        }
        builder.append(", stockSymbol=").append(stockSymbol());
        Action action = action();
        if (action == null) {
            builder.append(", action=").append(actionRaw());
        }
        else {
            builder.append(", action=").append(action.name());
        }
        builder.append(", actionDatetimeYear=");
        Codec.appendText(builder, buffer, offset + ACTION_DATETIME_YEAR_OFFSET, 2);
        Month actionDatetimeMonth = actionDatetimeMonth();
        if (actionDatetimeMonth == null) {
            builder.append(", actionDatetimeMonth=").append(actionDatetimeMonthRaw());
        }
        else {
            builder.append(", actionDatetimeMonth=").append(actionDatetimeMonth.name());
        }
        Day actionDatetimeDay = actionDatetimeDay();
        if (actionDatetimeDay == null) {
            builder.append(", actionDatetimeDay=").append(actionDatetimeDayRaw());
        }
        else {
            builder.append(", actionDatetimeDay=").append(actionDatetimeDay.name());
        }
        Hour actionDatetimeHour = actionDatetimeHour();
        if (actionDatetimeHour == null) {
            builder.append(", actionDatetimeHour=").append(actionDatetimeHourRaw());
        }
        else {
            builder.append(", actionDatetimeHour=").append(actionDatetimeHour.name());
        }
        Minute actionDatetimeMinute = actionDatetimeMinute();
        if (actionDatetimeMinute == null) {
            builder.append(", actionDatetimeMinute=").append(actionDatetimeMinuteRaw());
        }
        else {
            builder.append(", actionDatetimeMinute=").append(actionDatetimeMinute.name());
        }
        Second actionDatetimeSecond = actionDatetimeSecond();
        if (actionDatetimeSecond == null) {
            builder.append(", actionDatetimeSecond=").append(actionDatetimeSecondRaw());
        }
        else {
            builder.append(", actionDatetimeSecond=").append(actionDatetimeSecond.name());
        }
        builder.append(", reasonCode=").append(reasonCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
