package omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application;

import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.enums.ExpiryMonth;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.enums.OptionType;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.Codec;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.Flyweight;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.Message;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.TextView;

/**
 * Represents the OptionsSymbolDirectoryMessage message from the Ntp protocol.
 *
 * <p>
 * The Options Symbol Directory message describes options and warrants contracts.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionsSymbolDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Options Symbol Directory Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 219;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 4;

    /**
     * Where {@link #tradeableInstrumentId()} starts, from the message's start.
     */
    public static final int TRADEABLE_INSTRUMENT_ID_OFFSET = 6;

    /**
     * Where {@link #symbolName()} starts, from the message's start.
     */
    public static final int SYMBOL_NAME_OFFSET = 10;

    /**
     * Where {@link #longName()} starts, from the message's start.
     */
    public static final int LONG_NAME_OFFSET = 42;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 102;

    /**
     * Where {@link #exchange()} starts, from the message's start.
     */
    public static final int EXCHANGE_OFFSET = 114;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 120;

    /**
     * Where {@link #cfiCode()} starts, from the message's start.
     */
    public static final int CFI_CODE_OFFSET = 126;

    /**
     * Where {@link #expiryYear()} starts, from the message's start.
     */
    public static final int EXPIRY_YEAR_OFFSET = 132;

    /**
     * Where {@link #expiryMonth()} starts, from the message's start.
     */
    public static final int EXPIRY_MONTH_OFFSET = 134;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 135;

    /**
     * Where {@link #strike()} starts, from the message's start.
     */
    public static final int STRIKE_OFFSET = 136;

    /**
     * The decimal places of {@link #strike()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_DECIMALS = 2;

    /**
     * Where {@link #underlyingTradeableInstrumentId()} starts, from the message's start.
     */
    public static final int UNDERLYING_TRADEABLE_INSTRUMENT_ID_OFFSET = 144;

    /**
     * Where {@link #priceDisplayDecimals()} starts, from the message's start.
     */
    public static final int PRICE_DISPLAY_DECIMALS_OFFSET = 148;

    /**
     * Where {@link #priceFractionalDenominator()} starts, from the message's start.
     */
    public static final int PRICE_FRACTIONAL_DENOMINATOR_OFFSET = 149;

    /**
     * Where {@link #priceMinimumTick()} starts, from the message's start.
     */
    public static final int PRICE_MINIMUM_TICK_OFFSET = 153;

    /**
     * Where {@link #strikePriceDecimalPosition()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_DECIMAL_POSITION_OFFSET = 157;

    /**
     * Where {@link #strikePriceFractionalDenominator()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_FRACTIONAL_DENOMINATOR_OFFSET = 158;

    /**
     * Where {@link #strikePriceMinimumTick()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_MINIMUM_TICK_OFFSET = 162;

    /**
     * Where {@link #lastTradingDate()} starts, from the message's start.
     */
    public static final int LAST_TRADING_DATE_OFFSET = 166;

    /**
     * Where {@link #priorDaySettlement()} starts, from the message's start.
     */
    public static final int PRIOR_DAY_SETTLEMENT_OFFSET = 170;

    /**
     * The decimal places of {@link #priorDaySettlement()}: its raw integer is the value times ten to this power.
     */
    public static final int PRIOR_DAY_SETTLEMENT_DECIMALS = 2;

    /**
     * Where {@link #volatility()} starts, from the message's start.
     */
    public static final int VOLATILITY_OFFSET = 178;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 186;

    /**
     * Where {@link #lotSizeOrFaceValue()} starts, from the message's start.
     */
    public static final int LOT_SIZE_OR_FACE_VALUE_OFFSET = 189;

    /**
     * Where {@link #maturityValue()} starts, from the message's start.
     */
    public static final int MATURITY_VALUE_OFFSET = 197;

    /**
     * Where {@link #couponRate()} starts, from the message's start.
     */
    public static final int COUPON_RATE_OFFSET = 198;

    /**
     * Where {@link #paymentsPerYear()} starts, from the message's start.
     */
    public static final int PAYMENTS_PER_YEAR_OFFSET = 200;

    /**
     * Where {@link #blockLotSize()} starts, from the message's start.
     */
    public static final int BLOCK_LOT_SIZE_OFFSET = 201;

    /**
     * Where {@link #expiryDate()} starts, from the message's start.
     */
    public static final int EXPIRY_DATE_OFFSET = 205;

    /**
     * Where {@link #basisOfQuotation()} starts, from the message's start.
     */
    public static final int BASIS_OF_QUOTATION_OFFSET = 209;

    private final TextView symbolNameView = new TextView(32, (byte) ' ', false, true);

    private final TextView longNameView = new TextView(60, (byte) ' ', false, true);

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView exchangeView = new TextView(6, (byte) ' ', false, true);

    private final TextView instrumentView = new TextView(6, (byte) ' ', false, true);

    private final TextView cfiCodeView = new TextView(6, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView basisOfQuotationView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionsSymbolDirectoryMessage() {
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
     * Nanoseconds portion of the Nanoseconds, accurate to 1,000 nanoseconds.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Date. Represented as number of days since 1 January 1970.
     *
     * @return the value
     */
    public int tradeDate() {
        return Codec.getShortBE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Identifier of the Order Book.
     *
     * @return the value
     */
    public long tradeableInstrumentId() {
        return Codec.getIntBE(buffer, offset + TRADEABLE_INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique tradable instrument name.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolName() {
        return symbolNameView.wrap(buffer, offset + SYMBOL_NAME_OFFSET);
    }

    /**
     * Additional instrument series information.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView longName() {
        return longNameView.wrap(buffer, offset + LONG_NAME_OFFSET);
    }

    /**
     * Reserved for future use.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * Denotes the exchange identifier of the contract
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView exchange() {
        return exchangeView.wrap(buffer, offset + EXCHANGE_OFFSET);
    }

    /**
     * Denotes the exchange identifier of the contract
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long exchangeRaw() {
        return Codec.getUnsigned6BE(buffer, offset + EXCHANGE_OFFSET);
    }

    /**
     * Denotes the instrument identifier of the contract.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrument() {
        return instrumentView.wrap(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Denotes the instrument identifier of the contract.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentRaw() {
        return Codec.getUnsigned6BE(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Indicates the type of security using ISO 10962 standard, CFI code values.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cfiCode() {
        return cfiCodeView.wrap(buffer, offset + CFI_CODE_OFFSET);
    }

    /**
     * Indicates the type of security using ISO 10962 standard, CFI code values.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long cfiCodeRaw() {
        return Codec.getUnsigned6BE(buffer, offset + CFI_CODE_OFFSET);
    }

    /**
     * Year of expiry (YYYY) for futures contract types, zero otherwise.
     *
     * @return the value
     */
    public int expiryYear() {
        return Codec.getShortBE(buffer, offset + EXPIRY_YEAR_OFFSET) & 0xFFFF;
    }

    /**
     * Month of expiry for futures contract types, zero otherwise.
     *
     * @return the value, or null when the protocol declares none for {@link #expiryMonthRaw()}
     */
    public ExpiryMonth expiryMonth() {
        return ExpiryMonth.get(expiryMonthRaw());
    }

    /**
     * Month of expiry for futures contract types, zero otherwise.
     *
     * @return the value as it was sent
     */
    public short expiryMonthRaw() {
        return (short) (buffer.getByte(offset + EXPIRY_MONTH_OFFSET) & 0xFF);
    }

    /**
     * Indicates the type of option
     *
     * @return the value, or null when the protocol declares none for {@link #optionTypeRaw()}
     */
    public OptionType optionType() {
        return OptionType.get(optionTypeRaw());
    }

    /**
     * Indicates the type of option
     *
     * @return the value as it was sent
     */
    public char optionTypeRaw() {
        return (char) (buffer.getByte(offset + OPTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Strike price of contract. Divide by the Strike Price Fractional Denominator to determine the floating point value.
     *
     * @return the raw integer, the value times ten to the power of STRIKE_DECIMALS
     */
    public long strike() {
        return Codec.getLongBE(buffer, offset + STRIKE_OFFSET);
    }

    /**
     * Identifier of the Underlying Tradeable Instrument (can be zero if underlying not defined).
     *
     * @return the value
     */
    public long underlyingTradeableInstrumentId() {
        return Codec.getIntBE(buffer, offset + UNDERLYING_TRADEABLE_INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Suggested number of decimals to display the price at.
     *
     * @return the value
     */
    public short priceDisplayDecimals() {
        return (short) (buffer.getByte(offset + PRICE_DISPLAY_DECIMALS_OFFSET) & 0xFF);
    }

    /**
     * Denominator of the price to yield the floating point price.
     *
     * @return the value
     */
    public long priceFractionalDenominator() {
        return Codec.getIntBE(buffer, offset + PRICE_FRACTIONAL_DENOMINATOR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Minimum tick size. Divide by the Price Fractional Denominator to determine the floating point value.
     *
     * @return the value
     */
    public long priceMinimumTick() {
        return Codec.getIntBE(buffer, offset + PRICE_MINIMUM_TICK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of decimals to display the strike price.
     *
     * @return the value
     */
    public short strikePriceDecimalPosition() {
        return (short) (buffer.getByte(offset + STRIKE_PRICE_DECIMAL_POSITION_OFFSET) & 0xFF);
    }

    /**
     * Denominator of the Strike Price to yield the floating point strike price.
     *
     * @return the value
     */
    public long strikePriceFractionalDenominator() {
        return Codec.getIntBE(buffer, offset + STRIKE_PRICE_FRACTIONAL_DENOMINATOR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Minimum tick size for the Strike Price. Divide by the Strike Price Fractional Denominator to determine the floating point value.
     *
     * @return the value
     */
    public long strikePriceMinimumTick() {
        return Codec.getIntBE(buffer, offset + STRIKE_PRICE_MINIMUM_TICK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Last Trading Day as specified in the ASX 24 Contract Specifications. Reported in Unix Time (number of seconds since 00:00 1 January 1970 GMT). Convert to AEST/ADST as appropriate to determine the date.
     *
     * @return the value
     */
    public long lastTradingDate() {
        return Codec.getIntBE(buffer, offset + LAST_TRADING_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Prior Day Settlement price. Divide by the Price Fractional Denominator to determine the floating point value.
     *
     * @return the raw integer, the value times ten to the power of PRIOR_DAY_SETTLEMENT_DECIMALS
     */
    public long priorDaySettlement() {
        return Codec.getLongBE(buffer, offset + PRIOR_DAY_SETTLEMENT_OFFSET);
    }

    /**
     * Volatility for an option contract.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long volatility() {
        return Codec.getLongBE(buffer, offset + VOLATILITY_OFFSET);
    }

    /**
     * Currency of contract.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Currency of contract.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * The Contract Unit as specified in the ASX 24 Contract Specifications.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lotSizeOrFaceValue() {
        return Codec.getLongBE(buffer, offset + LOT_SIZE_OR_FACE_VALUE_OFFSET);
    }

    /**
     * The number of days or years to maturity for bills or bonds as specified in the ASX 24 Contract Specifications.
     *
     * @return the value
     */
    public short maturityValue() {
        return (short) (buffer.getByte(offset + MATURITY_VALUE_OFFSET) & 0xFF);
    }

    /**
     * The coupon percentage rate for bonds.
     *
     * @return the value
     */
    public int couponRate() {
        return Codec.getShortBE(buffer, offset + COUPON_RATE_OFFSET) & 0xFFFF;
    }

    /**
     * Number of payments per year for bonds.
     *
     * @return the value
     */
    public short paymentsPerYear() {
        return (short) (buffer.getByte(offset + PAYMENTS_PER_YEAR_OFFSET) & 0xFF);
    }

    /**
     * Indicates the number of lots that represent a block lot for the order book.
     *
     * @return the value
     */
    public long blockLotSize() {
        return Codec.getIntBE(buffer, offset + BLOCK_LOT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Settlement Date as specified in the ASX 24 Contract Specifications. Reported in Unix Time (number of seconds since 00:00 1 January 1970 GMT). Convert to AEST/ADST as appropriate to determine the date.
     *
     * @return the value
     */
    public long expiryDate() {
        return Codec.getIntBE(buffer, offset + EXPIRY_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Blank filled. Not available for ASX 24 products.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView basisOfQuotation() {
        return basisOfQuotationView.wrap(buffer, offset + BASIS_OF_QUOTATION_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", tradeableInstrumentId=").append(tradeableInstrumentId());
        builder.append(", symbolName=").append(symbolName());
        builder.append(", longName=").append(longName());
        builder.append(", isin=").append(isin());
        builder.append(", exchange=").append(exchange());
        builder.append(", instrument=").append(instrument());
        builder.append(", cfiCode=").append(cfiCode());
        builder.append(", expiryYear=").append(expiryYear());
        ExpiryMonth expiryMonth = expiryMonth();
        if (expiryMonth == null) {
            builder.append(", expiryMonth=").append(expiryMonthRaw());
        }
        else {
            builder.append(", expiryMonth=").append(expiryMonth.name());
        }
        OptionType optionType = optionType();
        if (optionType == null) {
            builder.append(", optionType=").append(optionTypeRaw());
        }
        else {
            builder.append(", optionType=").append(optionType.name());
        }
        builder.append(", strike=").append(strike());
        builder.append(", underlyingTradeableInstrumentId=").append(underlyingTradeableInstrumentId());
        builder.append(", priceDisplayDecimals=").append(priceDisplayDecimals());
        builder.append(", priceFractionalDenominator=").append(priceFractionalDenominator());
        builder.append(", priceMinimumTick=").append(priceMinimumTick());
        builder.append(", strikePriceDecimalPosition=").append(strikePriceDecimalPosition());
        builder.append(", strikePriceFractionalDenominator=").append(strikePriceFractionalDenominator());
        builder.append(", strikePriceMinimumTick=").append(strikePriceMinimumTick());
        builder.append(", lastTradingDate=").append(lastTradingDate());
        builder.append(", priorDaySettlement=").append(priorDaySettlement());
        builder.append(", volatility=").append(Long.toUnsignedString(volatility()));
        builder.append(", currency=").append(currency());
        builder.append(", lotSizeOrFaceValue=").append(Long.toUnsignedString(lotSizeOrFaceValue()));
        builder.append(", maturityValue=").append(maturityValue());
        builder.append(", couponRate=").append(couponRate());
        builder.append(", paymentsPerYear=").append(paymentsPerYear());
        builder.append(", blockLotSize=").append(blockLotSize());
        builder.append(", expiryDate=").append(expiryDate());
        builder.append(", basisOfQuotation=").append(basisOfQuotation());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
