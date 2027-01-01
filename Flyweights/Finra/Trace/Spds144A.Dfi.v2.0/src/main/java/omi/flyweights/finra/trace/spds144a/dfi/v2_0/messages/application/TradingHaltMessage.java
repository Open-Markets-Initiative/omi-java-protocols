package omi.flyweights.finra.trace.spds144a.dfi.v2_0.messages.application;

import omi.flyweights.finra.trace.spds144a.dfi.v2_0.enums.Action;
import omi.flyweights.finra.trace.spds144a.dfi.v2_0.enums.MarketCenterOriginatorId;
import omi.flyweights.finra.trace.spds144a.dfi.v2_0.types.Codec;
import omi.flyweights.finra.trace.spds144a.dfi.v2_0.types.Flyweight;
import omi.flyweights.finra.trace.spds144a.dfi.v2_0.types.Message;
import omi.flyweights.finra.trace.spds144a.dfi.v2_0.types.TextView;

/**
 * Represents the TradingHaltMessage message from the Spds144A protocol.
 *
 * <p>
 * Disseminated when a trading halt is instituted or removed for a security
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingHaltMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Halt Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 111;

    /**
     * Where {@link #tradeIdentifier()} starts, from the message's start.
     */
    public static final int TRADE_IDENTIFIER_OFFSET = 0;

    /**
     * Where {@link #marketCenterOriginatorId()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_ORIGINATOR_ID_OFFSET = 7;

    /**
     * Where {@link #datetimeYear()} starts, from the message's start.
     */
    public static final int DATETIME_YEAR_OFFSET = 8;

    /**
     * Where {@link #datetimeMonth()} starts, from the message's start.
     */
    public static final int DATETIME_MONTH_OFFSET = 12;

    /**
     * Where {@link #datetimeDay()} starts, from the message's start.
     */
    public static final int DATETIME_DAY_OFFSET = 14;

    /**
     * Where {@link #datetimeHour()} starts, from the message's start.
     */
    public static final int DATETIME_HOUR_OFFSET = 16;

    /**
     * Where {@link #datetimeMinute()} starts, from the message's start.
     */
    public static final int DATETIME_MINUTE_OFFSET = 18;

    /**
     * Where {@link #datetimeSecond()} starts, from the message's start.
     */
    public static final int DATETIME_SECOND_OFFSET = 20;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 22;

    /**
     * Where {@link #cusip()} starts, from the message's start.
     */
    public static final int CUSIP_OFFSET = 36;

    /**
     * Where {@link #bsym()} starts, from the message's start.
     */
    public static final int BSYM_OFFSET = 45;

    /**
     * Where {@link #subProductType()} starts, from the message's start.
     */
    public static final int SUB_PRODUCT_TYPE_OFFSET = 57;

    /**
     * Where {@link #issuer()} starts, from the message's start.
     */
    public static final int ISSUER_OFFSET = 62;

    /**
     * Where {@link #action()} starts, from the message's start.
     */
    public static final int ACTION_OFFSET = 92;

    /**
     * Where {@link #actionDatetimeYear()} starts, from the message's start.
     */
    public static final int ACTION_DATETIME_YEAR_OFFSET = 93;

    /**
     * Where {@link #actionDatetimeMonth()} starts, from the message's start.
     */
    public static final int ACTION_DATETIME_MONTH_OFFSET = 97;

    /**
     * Where {@link #actionDatetimeDay()} starts, from the message's start.
     */
    public static final int ACTION_DATETIME_DAY_OFFSET = 99;

    /**
     * Where {@link #actionDatetimeHour()} starts, from the message's start.
     */
    public static final int ACTION_DATETIME_HOUR_OFFSET = 101;

    /**
     * Where {@link #actionDatetimeMinute()} starts, from the message's start.
     */
    public static final int ACTION_DATETIME_MINUTE_OFFSET = 103;

    /**
     * Where {@link #actionDatetimeSecond()} starts, from the message's start.
     */
    public static final int ACTION_DATETIME_SECOND_OFFSET = 105;

    /**
     * Where {@link #haltReason()} starts, from the message's start.
     */
    public static final int HALT_REASON_OFFSET = 107;

    private final TextView symbolView = new TextView(14, (byte) ' ', false, true);

    private final TextView cusipView = new TextView(9, (byte) ' ', false, true);

    private final TextView bsymView = new TextView(12, (byte) ' ', false, true);

    private final TextView subProductTypeView = new TextView(5, (byte) ' ', false, true);

    private final TextView issuerView = new TextView(30, (byte) ' ', false, true);

    private final TextView haltReasonView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingHaltMessage() {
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
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long tradeIdentifier() {
        return Codec.getDigits(buffer, offset + TRADE_IDENTIFIER_OFFSET, 7);
    }

    /**
     * Indicates the market center or exchange that originated the message
     *
     * @return the value, or null when the protocol declares none for {@link #marketCenterOriginatorIdRaw()}
     */
    public MarketCenterOriginatorId marketCenterOriginatorId() {
        return MarketCenterOriginatorId.get(marketCenterOriginatorIdRaw());
    }

    /**
     * Indicates the market center or exchange that originated the message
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
     * The minute of the hour the transaction occurred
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
     * The security symbol assigned by Finra for Trace trade reporting purposes
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * The universal identifier for the specific security assigned by Standard and Poor's Cusip Service Bureau
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cusip() {
        return cusipView.wrap(buffer, offset + CUSIP_OFFSET);
    }

    /**
     * The Bloomberg identifier for the specific security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bsym() {
        return bsymView.wrap(buffer, offset + BSYM_OFFSET);
    }

    /**
     * Identifies the type of securitized product security traded
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView subProductType() {
        return subProductTypeView.wrap(buffer, offset + SUB_PRODUCT_TYPE_OFFSET);
    }

    /**
     * Identifies the type of securitized product security traded
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long subProductTypeRaw() {
        return Codec.getUnsigned5BE(buffer, offset + SUB_PRODUCT_TYPE_OFFSET);
    }

    /**
     * The name of the entity that issued the security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issuer() {
        return issuerView.wrap(buffer, offset + ISSUER_OFFSET);
    }

    /**
     * Describes what event is happening on the specific security
     *
     * @return the value, or null when the protocol declares none for {@link #actionRaw()}
     */
    public Action action() {
        return Action.get(actionRaw());
    }

    /**
     * Describes what event is happening on the specific security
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
     * The minute of the hour the transaction occurred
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
     * Describes the specific reason for a halt being placed on a security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView haltReason() {
        return haltReasonView.wrap(buffer, offset + HALT_REASON_OFFSET);
    }

    /**
     * Describes the specific reason for a halt being placed on a security
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long haltReasonRaw() {
        return (Codec.getIntBE(buffer, offset + HALT_REASON_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradeIdentifier=");
        Codec.appendText(builder, buffer, offset + TRADE_IDENTIFIER_OFFSET, 7);
        MarketCenterOriginatorId marketCenterOriginatorId = marketCenterOriginatorId();
        if (marketCenterOriginatorId == null) {
            builder.append(", marketCenterOriginatorId=").append(marketCenterOriginatorIdRaw());
        }
        else {
            builder.append(", marketCenterOriginatorId=").append(marketCenterOriginatorId.name());
        }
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
        builder.append(", symbol=").append(symbol());
        builder.append(", cusip=").append(cusip());
        builder.append(", bsym=").append(bsym());
        builder.append(", subProductType=").append(subProductType());
        builder.append(", issuer=").append(issuer());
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
        builder.append(", haltReason=").append(haltReason());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
