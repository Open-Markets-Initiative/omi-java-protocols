package omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.messages.application;

import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.enums.SecurityType;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.enums.SecurityUpdateAction;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.types.Codec;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.types.Flyweight;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.types.Message;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.types.TextView;

/**
 * Represents the SecurityDefinition message from the MarketData protocol.
 *
 * <p>
 * Instrument list and definition
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityDefinition extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Definition";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 74;

    /**
     * Where {@link #securityUpdateAction()} starts, from the message's start.
     */
    public static final int SECURITY_UPDATE_ACTION_OFFSET = 0;

    /**
     * Where {@link #lastUpdateTime()} starts, from the message's start.
     */
    public static final int LAST_UPDATE_TIME_OFFSET = 1;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 9;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 25;

    /**
     * Where {@link #securityIdSource()} starts, from the message's start.
     */
    public static final int SECURITY_ID_SOURCE_OFFSET = 29;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 30;

    /**
     * Where {@link #year()} starts, from the message's start.
     */
    public static final int YEAR_OFFSET = 31;

    /**
     * Where {@link #month()} starts, from the message's start.
     */
    public static final int MONTH_OFFSET = 33;

    /**
     * Where {@link #day()} starts, from the message's start.
     */
    public static final int DAY_OFFSET = 34;

    /**
     * Where {@link #currency1()} starts, from the message's start.
     */
    public static final int CURRENCY_1_OFFSET = 35;

    /**
     * Where {@link #currency2()} starts, from the message's start.
     */
    public static final int CURRENCY_2_OFFSET = 38;

    /**
     * Where {@link #ratePrecision()} starts, from the message's start.
     */
    public static final int RATE_PRECISION_OFFSET = 41;

    /**
     * Where {@link #leftDps()} starts, from the message's start.
     */
    public static final int LEFT_DPS_OFFSET = 42;

    /**
     * Where {@link #rightDps()} starts, from the message's start.
     */
    public static final int RIGHT_DPS_OFFSET = 43;

    /**
     * Where {@link #cls()} starts, from the message's start.
     */
    public static final int CLS_OFFSET = 44;

    /**
     * Where {@link #bookDepthPriceThreshold()} starts, from the message's start.
     */
    public static final int BOOK_DEPTH_PRICE_THRESHOLD_OFFSET = 45;

    /**
     * The decimal places of {@link #bookDepthPriceThreshold()}: its raw integer is the value times ten to this power.
     */
    public static final int BOOK_DEPTH_PRICE_THRESHOLD_DECIMALS = 9;

    /**
     * Where {@link #snapshotConflationIntervalHour()} starts, from the message's start.
     */
    public static final int SNAPSHOT_CONFLATION_INTERVAL_HOUR_OFFSET = 53;

    /**
     * Where {@link #snapshotConflationIntervalMinute()} starts, from the message's start.
     */
    public static final int SNAPSHOT_CONFLATION_INTERVAL_MINUTE_OFFSET = 54;

    /**
     * Where {@link #snapshotConflationIntervalSecond()} starts, from the message's start.
     */
    public static final int SNAPSHOT_CONFLATION_INTERVAL_SECOND_OFFSET = 55;

    /**
     * Where {@link #snapshotConflationIntervalMillisecond()} starts, from the message's start.
     */
    public static final int SNAPSHOT_CONFLATION_INTERVAL_MILLISECOND_OFFSET = 56;

    /**
     * Where {@link #incRefreshConflationIntervalHour()} starts, from the message's start.
     */
    public static final int INC_REFRESH_CONFLATION_INTERVAL_HOUR_OFFSET = 58;

    /**
     * Where {@link #incRefreshConflationIntervalMinute()} starts, from the message's start.
     */
    public static final int INC_REFRESH_CONFLATION_INTERVAL_MINUTE_OFFSET = 59;

    /**
     * Where {@link #incRefreshConflationIntervalSecond()} starts, from the message's start.
     */
    public static final int INC_REFRESH_CONFLATION_INTERVAL_SECOND_OFFSET = 60;

    /**
     * Where {@link #incRefreshConflationIntervalMillisecond()} starts, from the message's start.
     */
    public static final int INC_REFRESH_CONFLATION_INTERVAL_MILLISECOND_OFFSET = 61;

    /**
     * Where {@link #tradesFeedConflationIntervalHour()} starts, from the message's start.
     */
    public static final int TRADES_FEED_CONFLATION_INTERVAL_HOUR_OFFSET = 63;

    /**
     * Where {@link #tradesFeedConflationIntervalMinute()} starts, from the message's start.
     */
    public static final int TRADES_FEED_CONFLATION_INTERVAL_MINUTE_OFFSET = 64;

    /**
     * Where {@link #tradesFeedConflationIntervalSecond()} starts, from the message's start.
     */
    public static final int TRADES_FEED_CONFLATION_INTERVAL_SECOND_OFFSET = 65;

    /**
     * Where {@link #tradesFeedConflationIntervalMillisecond()} starts, from the message's start.
     */
    public static final int TRADES_FEED_CONFLATION_INTERVAL_MILLISECOND_OFFSET = 66;

    /**
     * Where {@link #securityDefinitionConflationIntervalHour()} starts, from the message's start.
     */
    public static final int SECURITY_DEFINITION_CONFLATION_INTERVAL_HOUR_OFFSET = 68;

    /**
     * Where {@link #securityDefinitionConflationIntervalMinute()} starts, from the message's start.
     */
    public static final int SECURITY_DEFINITION_CONFLATION_INTERVAL_MINUTE_OFFSET = 69;

    /**
     * Where {@link #securityDefinitionConflationIntervalSecond()} starts, from the message's start.
     */
    public static final int SECURITY_DEFINITION_CONFLATION_INTERVAL_SECOND_OFFSET = 70;

    /**
     * Where {@link #securityDefinitionConflationIntervalMillisecond()} starts, from the message's start.
     */
    public static final int SECURITY_DEFINITION_CONFLATION_INTERVAL_MILLISECOND_OFFSET = 71;

    /**
     * Where {@link #depthOfBook()} starts, from the message's start.
     */
    public static final int DEPTH_OF_BOOK_OFFSET = 73;

    private final TextView symbolView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView currency1View = new TextView(3, (byte) '\u0000', false, true);

    private final TextView currency2View = new TextView(3, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityDefinition() {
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
     * Security update action
     *
     * @return the value, or null when the protocol declares none for {@link #securityUpdateActionRaw()}
     */
    public SecurityUpdateAction securityUpdateAction() {
        return SecurityUpdateAction.get(securityUpdateActionRaw());
    }

    /**
     * Security update action
     *
     * @return the value as it was sent
     */
    public char securityUpdateActionRaw() {
        return (char) (buffer.getByte(offset + SECURITY_UPDATE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Date and Time of the Last Security Definition Add/Modify or Delete for the instrument
     *
     * @return nanoseconds since the Unix epoch
     */
    public long lastUpdateTime() {
        return Codec.getLongLE(buffer, offset + LAST_UPDATE_TIME_OFFSET);
    }

    /**
     * Instrument Name or Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Instrument ID
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Security ID Source
     *
     * @return the value
     */
    public short securityIdSource() {
        return (short) (buffer.getByte(offset + SECURITY_ID_SOURCE_OFFSET) & 0xFF);
    }

    /**
     * Indicates type of security
     *
     * @return the value, or null when the protocol declares none for {@link #securityTypeRaw()}
     */
    public SecurityType securityType() {
        return SecurityType.get(securityTypeRaw());
    }

    /**
     * Indicates type of security
     *
     * @return the value as it was sent
     */
    public byte securityTypeRaw() {
        return buffer.getByte(offset + SECURITY_TYPE_OFFSET);
    }

    /**
     * YYYY
     *
     * @return the value
     */
    public int year() {
        return Codec.getShortLE(buffer, offset + YEAR_OFFSET) & 0xFFFF;
    }

    /**
     * MM
     *
     * @return the value
     */
    public short month() {
        return (short) (buffer.getByte(offset + MONTH_OFFSET) & 0xFF);
    }

    /**
     * DD
     *
     * @return the value
     */
    public short day() {
        return (short) (buffer.getByte(offset + DAY_OFFSET) & 0xFF);
    }

    /**
     * Identifies currency used for price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency1() {
        return currency1View.wrap(buffer, offset + CURRENCY_1_OFFSET);
    }

    /**
     * Identifies currency used for price
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currency1Raw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_1_OFFSET);
    }

    /**
     * Identifies currency used for price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency2() {
        return currency2View.wrap(buffer, offset + CURRENCY_2_OFFSET);
    }

    /**
     * Identifies currency used for price
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currency2Raw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_2_OFFSET);
    }

    /**
     * Integer value representing the highest decimal precision used to show prevailing prices in the currency pair specified by Symbol
     *
     * @return the value
     */
    public short ratePrecision() {
        return (short) (buffer.getByte(offset + RATE_PRECISION_OFFSET) & 0xFF);
    }

    /**
     * The maximum number of permitted left decimal places
     *
     * @return the value
     */
    public short leftDps() {
        return (short) (buffer.getByte(offset + LEFT_DPS_OFFSET) & 0xFF);
    }

    /**
     * The maximum number of permitted right decimal places
     *
     * @return the value
     */
    public short rightDps() {
        return (short) (buffer.getByte(offset + RIGHT_DPS_OFFSET) & 0xFF);
    }

    /**
     * Indicates if the instrument is eligible for CLS
     *
     * @return the value
     */
    public short cls() {
        return (short) (buffer.getByte(offset + CLS_OFFSET) & 0xFF);
    }

    /**
     * The Book Depth Price Threshold for the instrument is the maximum price offset from TOB for which price updates are sent
     *
     * @return the raw integer, the value times ten to the power of BOOK_DEPTH_PRICE_THRESHOLD_DECIMALS
     */
    public long bookDepthPriceThreshold() {
        return Codec.getLongLE(buffer, offset + BOOK_DEPTH_PRICE_THRESHOLD_OFFSET);
    }

    /**
     * HH
     *
     * @return the value
     */
    public short snapshotConflationIntervalHour() {
        return (short) (buffer.getByte(offset + SNAPSHOT_CONFLATION_INTERVAL_HOUR_OFFSET) & 0xFF);
    }

    /**
     * MM
     *
     * @return the value
     */
    public short snapshotConflationIntervalMinute() {
        return (short) (buffer.getByte(offset + SNAPSHOT_CONFLATION_INTERVAL_MINUTE_OFFSET) & 0xFF);
    }

    /**
     * SS
     *
     * @return the value
     */
    public short snapshotConflationIntervalSecond() {
        return (short) (buffer.getByte(offset + SNAPSHOT_CONFLATION_INTERVAL_SECOND_OFFSET) & 0xFF);
    }

    /**
     * sss
     *
     * @return the value
     */
    public int snapshotConflationIntervalMillisecond() {
        return Codec.getShortLE(buffer, offset + SNAPSHOT_CONFLATION_INTERVAL_MILLISECOND_OFFSET) & 0xFFFF;
    }

    /**
     * HH
     *
     * @return the value
     */
    public short incRefreshConflationIntervalHour() {
        return (short) (buffer.getByte(offset + INC_REFRESH_CONFLATION_INTERVAL_HOUR_OFFSET) & 0xFF);
    }

    /**
     * MM
     *
     * @return the value
     */
    public short incRefreshConflationIntervalMinute() {
        return (short) (buffer.getByte(offset + INC_REFRESH_CONFLATION_INTERVAL_MINUTE_OFFSET) & 0xFF);
    }

    /**
     * SS
     *
     * @return the value
     */
    public short incRefreshConflationIntervalSecond() {
        return (short) (buffer.getByte(offset + INC_REFRESH_CONFLATION_INTERVAL_SECOND_OFFSET) & 0xFF);
    }

    /**
     * sss
     *
     * @return the value
     */
    public int incRefreshConflationIntervalMillisecond() {
        return Codec.getShortLE(buffer, offset + INC_REFRESH_CONFLATION_INTERVAL_MILLISECOND_OFFSET) & 0xFFFF;
    }

    /**
     * HH
     *
     * @return the value
     */
    public short tradesFeedConflationIntervalHour() {
        return (short) (buffer.getByte(offset + TRADES_FEED_CONFLATION_INTERVAL_HOUR_OFFSET) & 0xFF);
    }

    /**
     * MM
     *
     * @return the value
     */
    public short tradesFeedConflationIntervalMinute() {
        return (short) (buffer.getByte(offset + TRADES_FEED_CONFLATION_INTERVAL_MINUTE_OFFSET) & 0xFF);
    }

    /**
     * SS
     *
     * @return the value
     */
    public short tradesFeedConflationIntervalSecond() {
        return (short) (buffer.getByte(offset + TRADES_FEED_CONFLATION_INTERVAL_SECOND_OFFSET) & 0xFF);
    }

    /**
     * sss
     *
     * @return the value
     */
    public int tradesFeedConflationIntervalMillisecond() {
        return Codec.getShortLE(buffer, offset + TRADES_FEED_CONFLATION_INTERVAL_MILLISECOND_OFFSET) & 0xFFFF;
    }

    /**
     * HH
     *
     * @return the value
     */
    public short securityDefinitionConflationIntervalHour() {
        return (short) (buffer.getByte(offset + SECURITY_DEFINITION_CONFLATION_INTERVAL_HOUR_OFFSET) & 0xFF);
    }

    /**
     * MM
     *
     * @return the value
     */
    public short securityDefinitionConflationIntervalMinute() {
        return (short) (buffer.getByte(offset + SECURITY_DEFINITION_CONFLATION_INTERVAL_MINUTE_OFFSET) & 0xFF);
    }

    /**
     * SS
     *
     * @return the value
     */
    public short securityDefinitionConflationIntervalSecond() {
        return (short) (buffer.getByte(offset + SECURITY_DEFINITION_CONFLATION_INTERVAL_SECOND_OFFSET) & 0xFF);
    }

    /**
     * sss
     *
     * @return the value
     */
    public int securityDefinitionConflationIntervalMillisecond() {
        return Codec.getShortLE(buffer, offset + SECURITY_DEFINITION_CONFLATION_INTERVAL_MILLISECOND_OFFSET) & 0xFFFF;
    }

    /**
     * the number of the price levels to be displayed in the Book for the instrument
     *
     * @return the value
     */
    public short depthOfBook() {
        return (short) (buffer.getByte(offset + DEPTH_OF_BOOK_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        SecurityUpdateAction securityUpdateAction = securityUpdateAction();
        if (securityUpdateAction == null) {
            builder.append("securityUpdateAction=").append(securityUpdateActionRaw());
        }
        else {
            builder.append("securityUpdateAction=").append(securityUpdateAction.name());
        }
        builder.append(", lastUpdateTime=").append(lastUpdateTime());
        builder.append(", symbol=").append(symbol());
        builder.append(", securityId=").append(securityId());
        builder.append(", securityIdSource=").append(securityIdSource());
        SecurityType securityType = securityType();
        if (securityType == null) {
            builder.append(", securityType=").append(securityTypeRaw());
        }
        else {
            builder.append(", securityType=").append(securityType.name());
        }
        builder.append(", year=").append(year());
        builder.append(", month=").append(month());
        builder.append(", day=").append(day());
        builder.append(", currency1=").append(currency1());
        builder.append(", currency2=").append(currency2());
        builder.append(", ratePrecision=").append(ratePrecision());
        builder.append(", leftDps=").append(leftDps());
        builder.append(", rightDps=").append(rightDps());
        builder.append(", cls=").append(cls());
        builder.append(", bookDepthPriceThreshold=").append(bookDepthPriceThreshold());
        builder.append(", snapshotConflationIntervalHour=").append(snapshotConflationIntervalHour());
        builder.append(", snapshotConflationIntervalMinute=").append(snapshotConflationIntervalMinute());
        builder.append(", snapshotConflationIntervalSecond=").append(snapshotConflationIntervalSecond());
        builder.append(", snapshotConflationIntervalMillisecond=").append(snapshotConflationIntervalMillisecond());
        builder.append(", incRefreshConflationIntervalHour=").append(incRefreshConflationIntervalHour());
        builder.append(", incRefreshConflationIntervalMinute=").append(incRefreshConflationIntervalMinute());
        builder.append(", incRefreshConflationIntervalSecond=").append(incRefreshConflationIntervalSecond());
        builder.append(", incRefreshConflationIntervalMillisecond=").append(incRefreshConflationIntervalMillisecond());
        builder.append(", tradesFeedConflationIntervalHour=").append(tradesFeedConflationIntervalHour());
        builder.append(", tradesFeedConflationIntervalMinute=").append(tradesFeedConflationIntervalMinute());
        builder.append(", tradesFeedConflationIntervalSecond=").append(tradesFeedConflationIntervalSecond());
        builder.append(", tradesFeedConflationIntervalMillisecond=").append(tradesFeedConflationIntervalMillisecond());
        builder.append(", securityDefinitionConflationIntervalHour=").append(securityDefinitionConflationIntervalHour());
        builder.append(", securityDefinitionConflationIntervalMinute=").append(securityDefinitionConflationIntervalMinute());
        builder.append(", securityDefinitionConflationIntervalSecond=").append(securityDefinitionConflationIntervalSecond());
        builder.append(", securityDefinitionConflationIntervalMillisecond=").append(securityDefinitionConflationIntervalMillisecond());
        builder.append(", depthOfBook=").append(depthOfBook());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
