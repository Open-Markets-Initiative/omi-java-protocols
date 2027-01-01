package omi.flyweights.coinbase.deribit.marketdataapi.sbe.v0_1.messages.application;

import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v0_1.enums.Status;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v0_1.enums.Type;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v0_1.types.Codec;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v0_1.types.Flyweight;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v0_1.types.Message;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v0_1.types.TextView;

/**
 * Represents the InstrumentMessage message from the MarketDataApi protocol.
 *
 * <p>
 * InstrumentMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 303;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 8;

    /**
     * Where {@link #nameField()} starts, from the message's start.
     */
    public static final int NAME_OFFSET = 72;

    /**
     * Where {@link #baseCurrency()} starts, from the message's start.
     */
    public static final int BASE_CURRENCY_OFFSET = 200;

    /**
     * Where {@link #quoteCurrency()} starts, from the message's start.
     */
    public static final int QUOTE_CURRENCY_OFFSET = 208;

    /**
     * Where {@link #baseIncrement()} starts, from the message's start.
     */
    public static final int BASE_INCREMENT_OFFSET = 216;

    /**
     * The decimal places of {@link #baseIncrement()}: its raw integer is the value times ten to this power.
     */
    public static final int BASE_INCREMENT_DECIMALS = 9;

    /**
     * Where {@link #tickSize()} starts, from the message's start.
     */
    public static final int TICK_SIZE_OFFSET = 224;

    /**
     * The decimal places of {@link #tickSize()}: its raw integer is the value times ten to this power.
     */
    public static final int TICK_SIZE_DECIMALS = 9;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 232;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 9;

    /**
     * Where {@link #largeTickSize0()} starts, from the message's start.
     */
    public static final int LARGE_TICK_SIZE_0_OFFSET = 240;

    /**
     * The decimal places of {@link #largeTickSize0()}: its raw integer is the value times ten to this power.
     */
    public static final int LARGE_TICK_SIZE_0_DECIMALS = 9;

    /**
     * Where {@link #largeTickThreshold0()} starts, from the message's start.
     */
    public static final int LARGE_TICK_THRESHOLD_0_OFFSET = 248;

    /**
     * The decimal places of {@link #largeTickThreshold0()}: its raw integer is the value times ten to this power.
     */
    public static final int LARGE_TICK_THRESHOLD_0_DECIMALS = 9;

    /**
     * Where {@link #largeTickSize1()} starts, from the message's start.
     */
    public static final int LARGE_TICK_SIZE_1_OFFSET = 256;

    /**
     * The decimal places of {@link #largeTickSize1()}: its raw integer is the value times ten to this power.
     */
    public static final int LARGE_TICK_SIZE_1_DECIMALS = 9;

    /**
     * Where {@link #largeTickThreshold1()} starts, from the message's start.
     */
    public static final int LARGE_TICK_THRESHOLD_1_OFFSET = 264;

    /**
     * The decimal places of {@link #largeTickThreshold1()}: its raw integer is the value times ten to this power.
     */
    public static final int LARGE_TICK_THRESHOLD_1_DECIMALS = 9;

    /**
     * Where {@link #creationTime()} starts, from the message's start.
     */
    public static final int CREATION_TIME_OFFSET = 272;

    /**
     * Where {@link #expiryTime()} starts, from the message's start.
     */
    public static final int EXPIRY_TIME_OFFSET = 280;

    /**
     * Where {@link #year()} starts, from the message's start.
     */
    public static final int YEAR_OFFSET = 288;

    /**
     * Where {@link #month()} starts, from the message's start.
     */
    public static final int MONTH_OFFSET = 290;

    /**
     * Where {@link #weekOfMonth()} starts, from the message's start.
     */
    public static final int WEEK_OF_MONTH_OFFSET = 292;

    /**
     * Where {@link #dayOfMonth()} starts, from the message's start.
     */
    public static final int DAY_OF_MONTH_OFFSET = 294;

    /**
     * Where {@link #flags()} starts, from the message's start.
     */
    public static final int FLAGS_OFFSET = 296;

    /**
     * Where {@link #type()} starts, from the message's start.
     */
    public static final int TYPE_OFFSET = 300;

    /**
     * Where {@link #status()} starts, from the message's start.
     */
    public static final int STATUS_OFFSET = 301;

    /**
     * Where {@link #quantityExponent()} starts, from the message's start.
     */
    public static final int QUANTITY_EXPONENT_OFFSET = 302;

    private final TextView symbolView = new TextView(64, (byte) '\u0000', false, true);

    private final TextView nameFieldView = new TextView(128, (byte) '\u0000', false, true);

    private final TextView baseCurrencyView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView quoteCurrencyView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentMessage() {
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
     * instrumentId
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nameField() {
        return nameFieldView.wrap(buffer, offset + NAME_OFFSET);
    }

    /**
     * baseCurrency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView baseCurrency() {
        return baseCurrencyView.wrap(buffer, offset + BASE_CURRENCY_OFFSET);
    }

    /**
     * baseCurrency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long baseCurrencyRaw() {
        return Codec.getLongBE(buffer, offset + BASE_CURRENCY_OFFSET);
    }

    /**
     * quoteCurrency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteCurrency() {
        return quoteCurrencyView.wrap(buffer, offset + QUOTE_CURRENCY_OFFSET);
    }

    /**
     * quoteCurrency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long quoteCurrencyRaw() {
        return Codec.getLongBE(buffer, offset + QUOTE_CURRENCY_OFFSET);
    }

    /**
     * baseIncrement
     *
     * @return the raw integer, the value times ten to the power of BASE_INCREMENT_DECIMALS
     */
    public long baseIncrement() {
        return Codec.getLongLE(buffer, offset + BASE_INCREMENT_OFFSET);
    }

    /**
     * tickSize
     *
     * @return the raw integer, the value times ten to the power of TICK_SIZE_DECIMALS
     */
    public long tickSize() {
        return Codec.getLongLE(buffer, offset + TICK_SIZE_OFFSET);
    }

    /**
     * strikePrice
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * largeTickSize0
     *
     * @return the raw integer, the value times ten to the power of LARGE_TICK_SIZE_0_DECIMALS
     */
    public long largeTickSize0() {
        return Codec.getLongLE(buffer, offset + LARGE_TICK_SIZE_0_OFFSET);
    }

    /**
     * largeTickThreshold0
     *
     * @return the raw integer, the value times ten to the power of LARGE_TICK_THRESHOLD_0_DECIMALS
     */
    public long largeTickThreshold0() {
        return Codec.getLongLE(buffer, offset + LARGE_TICK_THRESHOLD_0_OFFSET);
    }

    /**
     * largeTickSize1
     *
     * @return the raw integer, the value times ten to the power of LARGE_TICK_SIZE_1_DECIMALS
     */
    public long largeTickSize1() {
        return Codec.getLongLE(buffer, offset + LARGE_TICK_SIZE_1_OFFSET);
    }

    /**
     * largeTickThreshold1
     *
     * @return the raw integer, the value times ten to the power of LARGE_TICK_THRESHOLD_1_DECIMALS
     */
    public long largeTickThreshold1() {
        return Codec.getLongLE(buffer, offset + LARGE_TICK_THRESHOLD_1_OFFSET);
    }

    /**
     * creationTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long creationTime() {
        return Codec.getLongLE(buffer, offset + CREATION_TIME_OFFSET);
    }

    /**
     * expiryTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long expiryTime() {
        return Codec.getLongLE(buffer, offset + EXPIRY_TIME_OFFSET);
    }

    /**
     * year
     *
     * @return the value
     */
    public short year() {
        return Codec.getShortLE(buffer, offset + YEAR_OFFSET);
    }

    /**
     * month
     *
     * @return the value
     */
    public short month() {
        return Codec.getShortLE(buffer, offset + MONTH_OFFSET);
    }

    /**
     * weekOfMonth
     *
     * @return the value
     */
    public short weekOfMonth() {
        return Codec.getShortLE(buffer, offset + WEEK_OF_MONTH_OFFSET);
    }

    /**
     * dayOfMonth
     *
     * @return the value
     */
    public short dayOfMonth() {
        return Codec.getShortLE(buffer, offset + DAY_OF_MONTH_OFFSET);
    }

    /**
     * InstrumentFlags bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public int flags() {
        return Codec.getIntLE(buffer, offset + FLAGS_OFFSET);
    }

    /**
     * isReversed
     *
     * @return bit 0 of {@link #flags()}
     */
    public boolean flagsIsReversed() {
        return (flags() & 1L) != 0L;
    }

    /**
     * isPutOption
     *
     * @return bit 1 of {@link #flags()}
     */
    public boolean flagsIsPutOption() {
        return ((flags() >>> 1) & 1L) != 0L;
    }

    /**
     * isPerpetual
     *
     * @return bit 2 of {@link #flags()}
     */
    public boolean flagsIsPerpetual() {
        return ((flags() >>> 2) & 1L) != 0L;
    }

    /**
     * 29 reserved bits
     *
     * @return bits 3 through 31 of {@link #flags()}
     */
    public int flagsReserved4To() {
        return (int) ((flags() >>> 3) & 0x1FFFFFFFL);
    }

    /**
     * type
     *
     * @return the value, or null when the protocol declares none for {@link #typeRaw()}
     */
    public Type type() {
        return Type.get(typeRaw());
    }

    /**
     * type
     *
     * @return the value as it was sent
     */
    public byte typeRaw() {
        return buffer.getByte(offset + TYPE_OFFSET);
    }

    /**
     * status
     *
     * @return the value, or null when the protocol declares none for {@link #statusRaw()}
     */
    public Status status() {
        return Status.get(statusRaw());
    }

    /**
     * status
     *
     * @return the value as it was sent
     */
    public byte statusRaw() {
        return buffer.getByte(offset + STATUS_OFFSET);
    }

    /**
     * quantityExponent
     *
     * @return the value
     */
    public byte quantityExponent() {
        return buffer.getByte(offset + QUANTITY_EXPONENT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        builder.append(", symbol=").append(symbol());
        builder.append(", nameField=").append(nameField());
        builder.append(", baseCurrency=").append(baseCurrency());
        builder.append(", quoteCurrency=").append(quoteCurrency());
        builder.append(", baseIncrement=").append(baseIncrement());
        builder.append(", tickSize=").append(tickSize());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", largeTickSize0=").append(largeTickSize0());
        builder.append(", largeTickThreshold0=").append(largeTickThreshold0());
        builder.append(", largeTickSize1=").append(largeTickSize1());
        builder.append(", largeTickThreshold1=").append(largeTickThreshold1());
        builder.append(", creationTime=").append(creationTime());
        builder.append(", expiryTime=").append(expiryTime());
        builder.append(", year=").append(year());
        builder.append(", month=").append(month());
        builder.append(", weekOfMonth=").append(weekOfMonth());
        builder.append(", dayOfMonth=").append(dayOfMonth());
        builder.append(", flags=").append(flags());
        Type type = type();
        if (type == null) {
            builder.append(", type=").append(typeRaw());
        }
        else {
            builder.append(", type=").append(type.name());
        }
        Status status = status();
        if (status == null) {
            builder.append(", status=").append(statusRaw());
        }
        else {
            builder.append(", status=").append(status.name());
        }
        builder.append(", quantityExponent=").append(quantityExponent());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
