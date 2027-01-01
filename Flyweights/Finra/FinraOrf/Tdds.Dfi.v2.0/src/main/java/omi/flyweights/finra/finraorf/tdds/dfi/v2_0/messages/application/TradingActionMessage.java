package omi.flyweights.finra.finraorf.tdds.dfi.v2_0.messages.application;

import omi.flyweights.finra.finraorf.tdds.dfi.v2_0.enums.Action;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_0.enums.SessionIdentifier;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_0.types.Codec;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_0.types.Flyweight;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_0.types.Message;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_0.types.TextView;

/**
 * Represents the TradingActionMessage message from the Tdds protocol.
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
    public static final int BYTE_LENGTH = 68;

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
    public static final int DATETIME_YEAR_OFFSET = 13;

    /**
     * Where {@link #datetimeMonth()} starts, from the message's start.
     */
    public static final int DATETIME_MONTH_OFFSET = 17;

    /**
     * Where {@link #datetimeDay()} starts, from the message's start.
     */
    public static final int DATETIME_DAY_OFFSET = 19;

    /**
     * Where {@link #datetimeHour()} starts, from the message's start.
     */
    public static final int DATETIME_HOUR_OFFSET = 21;

    /**
     * Where {@link #datetimeMinute()} starts, from the message's start.
     */
    public static final int DATETIME_MINUTE_OFFSET = 23;

    /**
     * Where {@link #datetimeSecond()} starts, from the message's start.
     */
    public static final int DATETIME_SECOND_OFFSET = 25;

    /**
     * Where {@link #datetimeMillisecond()} starts, from the message's start.
     */
    public static final int DATETIME_MILLISECOND_OFFSET = 27;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 30;

    /**
     * Where {@link #action()} starts, from the message's start.
     */
    public static final int ACTION_OFFSET = 44;

    /**
     * Where {@link #actionDatetimeYear()} starts, from the message's start.
     */
    public static final int ACTION_DATETIME_YEAR_OFFSET = 45;

    /**
     * Where {@link #actionDatetimeMonth()} starts, from the message's start.
     */
    public static final int ACTION_DATETIME_MONTH_OFFSET = 49;

    /**
     * Where {@link #actionDatetimeDay()} starts, from the message's start.
     */
    public static final int ACTION_DATETIME_DAY_OFFSET = 51;

    /**
     * Where {@link #actionDatetimeHour()} starts, from the message's start.
     */
    public static final int ACTION_DATETIME_HOUR_OFFSET = 53;

    /**
     * Where {@link #actionDatetimeMinute()} starts, from the message's start.
     */
    public static final int ACTION_DATETIME_MINUTE_OFFSET = 55;

    /**
     * Where {@link #actionDatetimeSecond()} starts, from the message's start.
     */
    public static final int ACTION_DATETIME_SECOND_OFFSET = 57;

    /**
     * Where {@link #actionDatetimeMillisecond()} starts, from the message's start.
     */
    public static final int ACTION_DATETIME_MILLISECOND_OFFSET = 59;

    /**
     * Where {@link #tradingActionReasonCode()} starts, from the message's start.
     */
    public static final int TRADING_ACTION_REASON_CODE_OFFSET = 62;

    private final TextView retransmissionRequesterView = new TextView(2, (byte) ' ', false, true);

    private final TextView marketCenterOriginatorIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView securitySymbolView = new TextView(14, (byte) ' ', false, true);

    private final TextView tradingActionReasonCodeView = new TextView(6, (byte) ' ', false, true);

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
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketCenterOriginatorId() {
        return marketCenterOriginatorIdView.wrap(buffer, offset + MARKET_CENTER_ORIGINATOR_ID_OFFSET);
    }

    /**
     * This field indicates the market center or system that originated the message that follows
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketCenterOriginatorIdRaw() {
        return (Codec.getShortBE(buffer, offset + MARKET_CENTER_ORIGINATOR_ID_OFFSET) & 0xFFFFL);
    }

    /**
     * The year the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long datetimeYear() {
        return Codec.getDigits(buffer, offset + DATETIME_YEAR_OFFSET, 4);
    }

    /**
     * The month the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long datetimeMonth() {
        return Codec.getDigits(buffer, offset + DATETIME_MONTH_OFFSET, 2);
    }

    /**
     * The day of the month the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long datetimeDay() {
        return Codec.getDigits(buffer, offset + DATETIME_DAY_OFFSET, 2);
    }

    /**
     * The hour of the day the transaction occurred in military time
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long datetimeHour() {
        return Codec.getDigits(buffer, offset + DATETIME_HOUR_OFFSET, 2);
    }

    /**
     * The minute of the hour the transaction occurred.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long datetimeMinute() {
        return Codec.getDigits(buffer, offset + DATETIME_MINUTE_OFFSET, 2);
    }

    /**
     * The second of the minute the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long datetimeSecond() {
        return Codec.getDigits(buffer, offset + DATETIME_SECOND_OFFSET, 2);
    }

    /**
     * Participant or Processor that generated the message
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long datetimeMillisecond() {
        return Codec.getDigits(buffer, offset + DATETIME_MILLISECOND_OFFSET, 3);
    }

    /**
     * This Security Symbol field indicates the security identifier assigned by FINRA for a given security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * used to relate the status of the individual security or marketplace
     *
     * @return the value, or null when the protocol declares none for {@link #actionRaw()}
     */
    public Action action() {
        return Action.get(actionRaw());
    }

    /**
     * used to relate the status of the individual security or marketplace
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
        return Codec.getDigits(buffer, offset + ACTION_DATETIME_YEAR_OFFSET, 4);
    }

    /**
     * The month the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long actionDatetimeMonth() {
        return Codec.getDigits(buffer, offset + ACTION_DATETIME_MONTH_OFFSET, 2);
    }

    /**
     * The day of the month the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long actionDatetimeDay() {
        return Codec.getDigits(buffer, offset + ACTION_DATETIME_DAY_OFFSET, 2);
    }

    /**
     * The hour of the day the transaction occurred in military time
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long actionDatetimeHour() {
        return Codec.getDigits(buffer, offset + ACTION_DATETIME_HOUR_OFFSET, 2);
    }

    /**
     * The minute of the hour the transaction occurred.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long actionDatetimeMinute() {
        return Codec.getDigits(buffer, offset + ACTION_DATETIME_MINUTE_OFFSET, 2);
    }

    /**
     * The second of the minute the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long actionDatetimeSecond() {
        return Codec.getDigits(buffer, offset + ACTION_DATETIME_SECOND_OFFSET, 2);
    }

    /**
     * Participant or Processor that generated the message
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long actionDatetimeMillisecond() {
        return Codec.getDigits(buffer, offset + ACTION_DATETIME_MILLISECOND_OFFSET, 3);
    }

    /**
     * The Reason Code indicates the reason for the current trading action status.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingActionReasonCode() {
        return tradingActionReasonCodeView.wrap(buffer, offset + TRADING_ACTION_REASON_CODE_OFFSET);
    }

    /**
     * The Reason Code indicates the reason for the current trading action status.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingActionReasonCodeRaw() {
        return Codec.getUnsigned6BE(buffer, offset + TRADING_ACTION_REASON_CODE_OFFSET);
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
        builder.append(", marketCenterOriginatorId=").append(marketCenterOriginatorId());
        builder.append(", datetimeYear=");
        Codec.appendText(builder, buffer, offset + DATETIME_YEAR_OFFSET, 4);
        builder.append(", datetimeMonth=");
        Codec.appendText(builder, buffer, offset + DATETIME_MONTH_OFFSET, 2);
        builder.append(", datetimeDay=");
        Codec.appendText(builder, buffer, offset + DATETIME_DAY_OFFSET, 2);
        builder.append(", datetimeHour=");
        Codec.appendText(builder, buffer, offset + DATETIME_HOUR_OFFSET, 2);
        builder.append(", datetimeMinute=");
        Codec.appendText(builder, buffer, offset + DATETIME_MINUTE_OFFSET, 2);
        builder.append(", datetimeSecond=");
        Codec.appendText(builder, buffer, offset + DATETIME_SECOND_OFFSET, 2);
        builder.append(", datetimeMillisecond=");
        Codec.appendText(builder, buffer, offset + DATETIME_MILLISECOND_OFFSET, 3);
        builder.append(", securitySymbol=").append(securitySymbol());
        Action action = action();
        if (action == null) {
            builder.append(", action=").append(actionRaw());
        }
        else {
            builder.append(", action=").append(action.name());
        }
        builder.append(", actionDatetimeYear=");
        Codec.appendText(builder, buffer, offset + ACTION_DATETIME_YEAR_OFFSET, 4);
        builder.append(", actionDatetimeMonth=");
        Codec.appendText(builder, buffer, offset + ACTION_DATETIME_MONTH_OFFSET, 2);
        builder.append(", actionDatetimeDay=");
        Codec.appendText(builder, buffer, offset + ACTION_DATETIME_DAY_OFFSET, 2);
        builder.append(", actionDatetimeHour=");
        Codec.appendText(builder, buffer, offset + ACTION_DATETIME_HOUR_OFFSET, 2);
        builder.append(", actionDatetimeMinute=");
        Codec.appendText(builder, buffer, offset + ACTION_DATETIME_MINUTE_OFFSET, 2);
        builder.append(", actionDatetimeSecond=");
        Codec.appendText(builder, buffer, offset + ACTION_DATETIME_SECOND_OFFSET, 2);
        builder.append(", actionDatetimeMillisecond=");
        Codec.appendText(builder, buffer, offset + ACTION_DATETIME_MILLISECOND_OFFSET, 3);
        builder.append(", tradingActionReasonCode=").append(tradingActionReasonCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
