package omi.flyweights.finra.finraorf.tdds.dfi.v2_1.messages.application;

import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.types.Codec;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.types.Flyweight;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.types.Message;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.types.TextView;

/**
 * Represents the GeneralAdministrativeMessage message from the Tdds protocol.
 *
 * <p>
 * A variable length, free-form text message format will be used on an as-needed basis
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class GeneralAdministrativeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "General Administrative Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 33;

    /**
     * Where {@link #tradeIdentifier()} starts, from the message's start.
     */
    public static final int TRADE_IDENTIFIER_OFFSET = 0;

    /**
     * Where {@link #marketCenterOriginatorId()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_ORIGINATOR_ID_OFFSET = 8;

    /**
     * Where {@link #year()} starts, from the message's start.
     */
    public static final int YEAR_OFFSET = 10;

    /**
     * Where {@link #month()} starts, from the message's start.
     */
    public static final int MONTH_OFFSET = 14;

    /**
     * Where {@link #day()} starts, from the message's start.
     */
    public static final int DAY_OFFSET = 16;

    /**
     * Where {@link #hour()} starts, from the message's start.
     */
    public static final int HOUR_OFFSET = 18;

    /**
     * Where {@link #minute()} starts, from the message's start.
     */
    public static final int MINUTE_OFFSET = 20;

    /**
     * Where {@link #second()} starts, from the message's start.
     */
    public static final int SECOND_OFFSET = 22;

    /**
     * Where {@link #fractionalSecond()} starts, from the message's start.
     */
    public static final int FRACTIONAL_SECOND_OFFSET = 24;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 33;

    private final TextView tradeIdentifierView = new TextView(8, (byte) ' ', false, true);

    private final TextView marketCenterOriginatorIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView textView = new TextView(0, (byte) ' ', false, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public GeneralAdministrativeMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it, and {@link #text()}.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        long given = (long) end - offset;
        return (int) (given < length ? length : given);
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
    public long year() {
        return Codec.getDigits(buffer, offset + YEAR_OFFSET, 4);
    }

    /**
     * The month the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long month() {
        return Codec.getDigits(buffer, offset + MONTH_OFFSET, 2);
    }

    /**
     * The day of the month the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long day() {
        return Codec.getDigits(buffer, offset + DAY_OFFSET, 2);
    }

    /**
     * The hour of the day the transaction occurred in military time
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long hour() {
        return Codec.getDigits(buffer, offset + HOUR_OFFSET, 2);
    }

    /**
     * The minute of the hour the transaction occurred.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long minute() {
        return Codec.getDigits(buffer, offset + MINUTE_OFFSET, 2);
    }

    /**
     * The second of the minute the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long second() {
        return Codec.getDigits(buffer, offset + SECOND_OFFSET, 2);
    }

    /**
     * The smallest unit of seconds, up to nanoseconds, the transaction occurred.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long fractionalSecond() {
        return Codec.getDigits(buffer, offset + FRACTIONAL_SECOND_OFFSET, 9);
    }

    /**
     * Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView text() {
        return textView.wrap(buffer, offset + TEXT_OFFSET, byteLength() - TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradeIdentifier=").append(tradeIdentifier());
        builder.append(", marketCenterOriginatorId=").append(marketCenterOriginatorId());
        builder.append(", year=");
        Codec.appendText(builder, buffer, offset + YEAR_OFFSET, 4);
        builder.append(", month=");
        Codec.appendText(builder, buffer, offset + MONTH_OFFSET, 2);
        builder.append(", day=");
        Codec.appendText(builder, buffer, offset + DAY_OFFSET, 2);
        builder.append(", hour=");
        Codec.appendText(builder, buffer, offset + HOUR_OFFSET, 2);
        builder.append(", minute=");
        Codec.appendText(builder, buffer, offset + MINUTE_OFFSET, 2);
        builder.append(", second=");
        Codec.appendText(builder, buffer, offset + SECOND_OFFSET, 2);
        builder.append(", fractionalSecond=");
        Codec.appendText(builder, buffer, offset + FRACTIONAL_SECOND_OFFSET, 9);
        builder.append(", text=").append(text());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
