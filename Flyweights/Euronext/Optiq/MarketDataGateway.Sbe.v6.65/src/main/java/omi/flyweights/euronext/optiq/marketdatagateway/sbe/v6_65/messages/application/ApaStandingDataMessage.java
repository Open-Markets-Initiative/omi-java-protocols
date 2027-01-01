package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_65.messages.application;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_65.enums.ExerStyle;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_65.enums.OptionType;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_65.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_65.types.Flyweight;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_65.types.Message;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_65.types.TextView;

/**
 * Represents the ApaStandingDataMessage message from the MarketDataGateway protocol.
 *
 * <p>
 * APAStandingDataMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ApaStandingDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Apa Standing Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 217;

    /**
     * Where {@link #mdSeqNumOptional()} starts, from the message's start.
     */
    public static final int MD_SEQ_NUM_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #rebroadcastIndicator()} starts, from the message's start.
     */
    public static final int REBROADCAST_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #mifidInstrumentIdType()} starts, from the message's start.
     */
    public static final int MIFID_INSTRUMENT_ID_TYPE_OFFSET = 9;

    /**
     * Where {@link #mifidInstrumentId()} starts, from the message's start.
     */
    public static final int MIFID_INSTRUMENT_ID_OFFSET = 13;

    /**
     * Where {@link #fullInstrumentName()} starts, from the message's start.
     */
    public static final int FULL_INSTRUMENT_NAME_OFFSET = 25;

    /**
     * Where {@link #cfiOptional()} starts, from the message's start.
     */
    public static final int CFI_OPTIONAL_OFFSET = 127;

    /**
     * Where {@link #notionalCurrency()} starts, from the message's start.
     */
    public static final int NOTIONAL_CURRENCY_OFFSET = 133;

    /**
     * Where {@link #secondNotionalCurrency()} starts, from the message's start.
     */
    public static final int SECOND_NOTIONAL_CURRENCY_OFFSET = 136;

    /**
     * Where {@link #priceMultiplier()} starts, from the message's start.
     */
    public static final int PRICE_MULTIPLIER_OFFSET = 139;

    /**
     * Where {@link #priceMultiplierDecimals()} starts, from the message's start.
     */
    public static final int PRICE_MULTIPLIER_DECIMALS_OFFSET = 143;

    /**
     * Where {@link #underlyingIsinCode()} starts, from the message's start.
     */
    public static final int UNDERLYING_ISIN_CODE_OFFSET = 144;

    /**
     * Where {@link #underlyingIndexName()} starts, from the message's start.
     */
    public static final int UNDERLYING_INDEX_NAME_OFFSET = 156;

    /**
     * Where {@link #underlyingIndexTerm()} starts, from the message's start.
     */
    public static final int UNDERLYING_INDEX_TERM_OFFSET = 181;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 189;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 190;

    /**
     * Where {@link #strikePriceDecimals()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_DECIMALS_OFFSET = 198;

    /**
     * Where {@link #exerStyle()} starts, from the message's start.
     */
    public static final int EXER_STYLE_OFFSET = 199;

    /**
     * Where {@link #maturityDateOptional()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OPTIONAL_OFFSET = 200;

    /**
     * Where {@link #expiryDate()} starts, from the message's start.
     */
    public static final int EXPIRY_DATE_OFFSET = 208;

    /**
     * Where {@link #settlementMethod()} starts, from the message's start.
     */
    public static final int SETTLEMENT_METHOD_OFFSET = 216;

    private final TextView mifidInstrumentIdTypeView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView mifidInstrumentIdView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView fullInstrumentNameView = new TextView(102, (byte) '\u0000', false, true);

    private final TextView cfiOptionalView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView notionalCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView secondNotionalCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView underlyingIsinCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView underlyingIndexNameView = new TextView(25, (byte) '\u0000', false, true);

    private final TextView underlyingIndexTermView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ApaStandingDataMessage() {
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
     * mDSeqNum
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mdSeqNumOptional() {
        return Codec.getLongLE(buffer, offset + MD_SEQ_NUM_OPTIONAL_OFFSET);
    }

    /**
     * rebroadcastIndicator
     *
     * @return the value
     */
    public short rebroadcastIndicator() {
        return (short) (buffer.getByte(offset + REBROADCAST_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * mifidInstrumentIdType
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidInstrumentIdType() {
        return mifidInstrumentIdTypeView.wrap(buffer, offset + MIFID_INSTRUMENT_ID_TYPE_OFFSET);
    }

    /**
     * mifidInstrumentIdType
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mifidInstrumentIdTypeRaw() {
        return (Codec.getIntBE(buffer, offset + MIFID_INSTRUMENT_ID_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * mifidInstrumentID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidInstrumentId() {
        return mifidInstrumentIdView.wrap(buffer, offset + MIFID_INSTRUMENT_ID_OFFSET);
    }

    /**
     * fullInstrumentName
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fullInstrumentName() {
        return fullInstrumentNameView.wrap(buffer, offset + FULL_INSTRUMENT_NAME_OFFSET);
    }

    /**
     * cFI
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cfiOptional() {
        return cfiOptionalView.wrap(buffer, offset + CFI_OPTIONAL_OFFSET);
    }

    /**
     * cFI
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long cfiOptionalRaw() {
        return Codec.getUnsigned6BE(buffer, offset + CFI_OPTIONAL_OFFSET);
    }

    /**
     * notionalCurrency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView notionalCurrency() {
        return notionalCurrencyView.wrap(buffer, offset + NOTIONAL_CURRENCY_OFFSET);
    }

    /**
     * notionalCurrency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long notionalCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + NOTIONAL_CURRENCY_OFFSET);
    }

    /**
     * secondNotionalCurrency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView secondNotionalCurrency() {
        return secondNotionalCurrencyView.wrap(buffer, offset + SECOND_NOTIONAL_CURRENCY_OFFSET);
    }

    /**
     * secondNotionalCurrency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long secondNotionalCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + SECOND_NOTIONAL_CURRENCY_OFFSET);
    }

    /**
     * priceMultiplier
     *
     * @return the value
     */
    public long priceMultiplier() {
        return Codec.getIntLE(buffer, offset + PRICE_MULTIPLIER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * priceMultiplierDecimals
     *
     * @return the value
     */
    public short priceMultiplierDecimals() {
        return (short) (buffer.getByte(offset + PRICE_MULTIPLIER_DECIMALS_OFFSET) & 0xFF);
    }

    /**
     * underlyingISINCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingIsinCode() {
        return underlyingIsinCodeView.wrap(buffer, offset + UNDERLYING_ISIN_CODE_OFFSET);
    }

    /**
     * underlyingIndexName
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingIndexName() {
        return underlyingIndexNameView.wrap(buffer, offset + UNDERLYING_INDEX_NAME_OFFSET);
    }

    /**
     * underlyingIndexTerm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingIndexTerm() {
        return underlyingIndexTermView.wrap(buffer, offset + UNDERLYING_INDEX_TERM_OFFSET);
    }

    /**
     * underlyingIndexTerm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingIndexTermRaw() {
        return Codec.getLongBE(buffer, offset + UNDERLYING_INDEX_TERM_OFFSET);
    }

    /**
     * optionType
     *
     * @return the value, or null when the protocol declares none for {@link #optionTypeRaw()}
     */
    public OptionType optionType() {
        return OptionType.get(optionTypeRaw());
    }

    /**
     * optionType
     *
     * @return the value as it was sent
     */
    public short optionTypeRaw() {
        return (short) (buffer.getByte(offset + OPTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * strikePrice
     *
     * @return the value
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * strikePriceDecimals
     *
     * @return the value
     */
    public short strikePriceDecimals() {
        return (short) (buffer.getByte(offset + STRIKE_PRICE_DECIMALS_OFFSET) & 0xFF);
    }

    /**
     * exerStyle
     *
     * @return the value, or null when the protocol declares none for {@link #exerStyleRaw()}
     */
    public ExerStyle exerStyle() {
        return ExerStyle.get(exerStyleRaw());
    }

    /**
     * exerStyle
     *
     * @return the value as it was sent
     */
    public short exerStyleRaw() {
        return (short) (buffer.getByte(offset + EXER_STYLE_OFFSET) & 0xFF);
    }

    /**
     * maturityDate
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long maturityDateOptional() {
        return Codec.getClock(buffer, offset + MATURITY_DATE_OPTIONAL_OFFSET, 8, "yyyyoodd");
    }

    /**
     * expiryDate
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long expiryDate() {
        return Codec.getClock(buffer, offset + EXPIRY_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * settlementMethod
     *
     * @return the character
     */
    public char settlementMethod() {
        return (char) (buffer.getByte(offset + SETTLEMENT_METHOD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mdSeqNumOptional=").append(Long.toUnsignedString(mdSeqNumOptional()));
        builder.append(", rebroadcastIndicator=").append(rebroadcastIndicator());
        builder.append(", mifidInstrumentIdType=").append(mifidInstrumentIdType());
        builder.append(", mifidInstrumentId=").append(mifidInstrumentId());
        builder.append(", fullInstrumentName=").append(fullInstrumentName());
        builder.append(", cfiOptional=").append(cfiOptional());
        builder.append(", notionalCurrency=").append(notionalCurrency());
        builder.append(", secondNotionalCurrency=").append(secondNotionalCurrency());
        builder.append(", priceMultiplier=").append(priceMultiplier());
        builder.append(", priceMultiplierDecimals=").append(priceMultiplierDecimals());
        builder.append(", underlyingIsinCode=").append(underlyingIsinCode());
        builder.append(", underlyingIndexName=").append(underlyingIndexName());
        builder.append(", underlyingIndexTerm=").append(underlyingIndexTerm());
        OptionType optionType = optionType();
        if (optionType == null) {
            builder.append(", optionType=").append(optionTypeRaw());
        }
        else {
            builder.append(", optionType=").append(optionType.name());
        }
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", strikePriceDecimals=").append(strikePriceDecimals());
        ExerStyle exerStyle = exerStyle();
        if (exerStyle == null) {
            builder.append(", exerStyle=").append(exerStyleRaw());
        }
        else {
            builder.append(", exerStyle=").append(exerStyle.name());
        }
        builder.append(", maturityDateOptional=");
        Codec.appendText(builder, buffer, offset + MATURITY_DATE_OPTIONAL_OFFSET, 8);
        builder.append(", expiryDate=");
        Codec.appendText(builder, buffer, offset + EXPIRY_DATE_OFFSET, 8);
        builder.append(", settlementMethod=").append(settlementMethod());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
