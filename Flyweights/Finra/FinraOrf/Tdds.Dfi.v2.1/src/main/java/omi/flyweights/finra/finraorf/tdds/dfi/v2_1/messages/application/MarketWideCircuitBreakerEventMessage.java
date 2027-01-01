package omi.flyweights.finra.finraorf.tdds.dfi.v2_1.messages.application;

import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.enums.Action;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.types.Codec;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.types.Flyweight;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.types.Message;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.types.TextView;

/**
 * Represents the MarketWideCircuitBreakerEventMessage message from the Tdds protocol.
 *
 * <p>
 * FINRA will disseminate this message to inform customers of an extraordinary market event trading action or a market wide circuit breaker event which will affect all security symbols for either OTCBB, Other OTC or both OTCBB and Other OTC market places
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketWideCircuitBreakerEventMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Wide Circuit Breaker Event Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 63;

    /**
     * Where {@link #tradeIdentifier()} starts, from the message's start.
     */
    public static final int TRADE_IDENTIFIER_OFFSET = 0;

    /**
     * Where {@link #marketCenterOriginatorId()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_ORIGINATOR_ID_OFFSET = 8;

    /**
     * Where {@link #datetimeYear()} starts, from the message's start.
     */
    public static final int DATETIME_YEAR_OFFSET = 10;

    /**
     * Where {@link #datetimeMonth()} starts, from the message's start.
     */
    public static final int DATETIME_MONTH_OFFSET = 14;

    /**
     * Where {@link #datetimeDay()} starts, from the message's start.
     */
    public static final int DATETIME_DAY_OFFSET = 16;

    /**
     * Where {@link #datetimeHour()} starts, from the message's start.
     */
    public static final int DATETIME_HOUR_OFFSET = 18;

    /**
     * Where {@link #datetimeMinute()} starts, from the message's start.
     */
    public static final int DATETIME_MINUTE_OFFSET = 20;

    /**
     * Where {@link #datetimeSecond()} starts, from the message's start.
     */
    public static final int DATETIME_SECOND_OFFSET = 22;

    /**
     * Where {@link #datetimeFractionalSecond()} starts, from the message's start.
     */
    public static final int DATETIME_FRACTIONAL_SECOND_OFFSET = 24;

    /**
     * Where {@link #action()} starts, from the message's start.
     */
    public static final int ACTION_OFFSET = 33;

    /**
     * Where {@link #actionDatetimeYear()} starts, from the message's start.
     */
    public static final int ACTION_DATETIME_YEAR_OFFSET = 34;

    /**
     * Where {@link #actionDatetimeMonth()} starts, from the message's start.
     */
    public static final int ACTION_DATETIME_MONTH_OFFSET = 38;

    /**
     * Where {@link #actionDatetimeDay()} starts, from the message's start.
     */
    public static final int ACTION_DATETIME_DAY_OFFSET = 40;

    /**
     * Where {@link #actionDatetimeHour()} starts, from the message's start.
     */
    public static final int ACTION_DATETIME_HOUR_OFFSET = 42;

    /**
     * Where {@link #actionDatetimeMinute()} starts, from the message's start.
     */
    public static final int ACTION_DATETIME_MINUTE_OFFSET = 44;

    /**
     * Where {@link #actionDatetimeSecond()} starts, from the message's start.
     */
    public static final int ACTION_DATETIME_SECOND_OFFSET = 46;

    /**
     * Where {@link #actionDatetimeFractionalSecond()} starts, from the message's start.
     */
    public static final int ACTION_DATETIME_FRACTIONAL_SECOND_OFFSET = 48;

    /**
     * Where {@link #marketWideCircuitBreakerReasonCode()} starts, from the message's start.
     */
    public static final int MARKET_WIDE_CIRCUIT_BREAKER_REASON_CODE_OFFSET = 57;

    private final TextView tradeIdentifierView = new TextView(8, (byte) ' ', false, true);

    private final TextView marketCenterOriginatorIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView marketWideCircuitBreakerReasonCodeView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketWideCircuitBreakerEventMessage() {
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
     * An identifier for tracking trades
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeIdentifier() {
        return tradeIdentifierView.wrap(buffer, offset + TRADE_IDENTIFIER_OFFSET);
    }

    /**
     * An identifier for tracking trades
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradeIdentifierRaw() {
        return Codec.getLongBE(buffer, offset + TRADE_IDENTIFIER_OFFSET);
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
     * The smallest unit of seconds, up to nanoseconds, the transaction occurred.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long datetimeFractionalSecond() {
        return Codec.getDigits(buffer, offset + DATETIME_FRACTIONAL_SECOND_OFFSET, 9);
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
     * The smallest unit of seconds, up to nanoseconds, the transaction occurred.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long actionDatetimeFractionalSecond() {
        return Codec.getDigits(buffer, offset + ACTION_DATETIME_FRACTIONAL_SECOND_OFFSET, 9);
    }

    /**
     * The Reason Code indicates the reason for the current trading action status.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketWideCircuitBreakerReasonCode() {
        return marketWideCircuitBreakerReasonCodeView.wrap(buffer, offset + MARKET_WIDE_CIRCUIT_BREAKER_REASON_CODE_OFFSET);
    }

    /**
     * The Reason Code indicates the reason for the current trading action status.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketWideCircuitBreakerReasonCodeRaw() {
        return Codec.getUnsigned6BE(buffer, offset + MARKET_WIDE_CIRCUIT_BREAKER_REASON_CODE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradeIdentifier=").append(tradeIdentifier());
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
        builder.append(", datetimeFractionalSecond=");
        Codec.appendText(builder, buffer, offset + DATETIME_FRACTIONAL_SECOND_OFFSET, 9);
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
        builder.append(", actionDatetimeFractionalSecond=");
        Codec.appendText(builder, buffer, offset + ACTION_DATETIME_FRACTIONAL_SECOND_OFFSET, 9);
        builder.append(", marketWideCircuitBreakerReasonCode=").append(marketWideCircuitBreakerReasonCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
