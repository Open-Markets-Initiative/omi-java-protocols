package omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.messages.application;

import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.ExpiryMonthCode;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.MaximumThresholdPriceFractionIndicator;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.MinimumThresholdPriceFractionIndicator;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.OptionType;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.StrikePriceFractionIndicator;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.TickIncrementFractionIndicator;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.TypeOfInstrument;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.TypeOfOptions;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.TypeOfUnderlying;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.Codec;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.Flyweight;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.Message;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.TextView;

/**
 * Represents the OptionInstrumentKeysMessage message from the SolaUnicast protocol.
 *
 * <p>
 * Option Instrument Keys
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionInstrumentKeysMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Option Instrument Keys Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 108;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 0;

    /**
     * Where {@link #rootSymbol()} starts, from the message's start.
     */
    public static final int ROOT_SYMBOL_OFFSET = 1;

    /**
     * Where {@link #expiryMonthCode()} starts, from the message's start.
     */
    public static final int EXPIRY_MONTH_CODE_OFFSET = 7;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 9;

    /**
     * Where {@link #strikePriceFractionIndicator()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_FRACTION_INDICATOR_OFFSET = 16;

    /**
     * Where {@link #expiryYear()} starts, from the message's start.
     */
    public static final int EXPIRY_YEAR_OFFSET = 17;

    /**
     * Where {@link #expiryDay()} starts, from the message's start.
     */
    public static final int EXPIRY_DAY_OFFSET = 19;

    /**
     * Where {@link #strikePriceCurrency()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_CURRENCY_OFFSET = 21;

    /**
     * Where {@link #maximumNumberOfContractsPerOrder()} starts, from the message's start.
     */
    public static final int MAXIMUM_NUMBER_OF_CONTRACTS_PER_ORDER_OFFSET = 24;

    /**
     * The codes the last character of {@link #maximumNumberOfContractsPerOrder()} may be, each raising the digits before it by a power of ten.
     */
    public static final String MAXIMUM_NUMBER_OF_CONTRACTS_PER_ORDER_CODES = "CDEFGHIJ";

    /**
     * The power of ten each of MAXIMUM_NUMBER_OF_CONTRACTS_PER_ORDER_CODES raises the digits before it by.
     */
    private static final long[] MAXIMUM_NUMBER_OF_CONTRACTS_PER_ORDER_SCALES = {100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L};

    /**
     * Where {@link #minimumNumberOfContractsPerOrder()} starts, from the message's start.
     */
    public static final int MINIMUM_NUMBER_OF_CONTRACTS_PER_ORDER_OFFSET = 30;

    /**
     * The codes the last character of {@link #minimumNumberOfContractsPerOrder()} may be, each raising the digits before it by a power of ten.
     */
    public static final String MINIMUM_NUMBER_OF_CONTRACTS_PER_ORDER_CODES = "CDEFGHIJ";

    /**
     * The power of ten each of MINIMUM_NUMBER_OF_CONTRACTS_PER_ORDER_CODES raises the digits before it by.
     */
    private static final long[] MINIMUM_NUMBER_OF_CONTRACTS_PER_ORDER_SCALES = {100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L};

    /**
     * Where {@link #maximumThresholdPrice()} starts, from the message's start.
     */
    public static final int MAXIMUM_THRESHOLD_PRICE_OFFSET = 36;

    /**
     * The codes the last character of {@link #maximumThresholdPrice()} may be, each raising the digits before it by a power of ten.
     */
    public static final String MAXIMUM_THRESHOLD_PRICE_CODES = "CDEFGHIJ";

    /**
     * The power of ten each of MAXIMUM_THRESHOLD_PRICE_CODES raises the digits before it by.
     */
    private static final long[] MAXIMUM_THRESHOLD_PRICE_SCALES = {100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L};

    /**
     * Where {@link #maximumThresholdPriceFractionIndicator()} starts, from the message's start.
     */
    public static final int MAXIMUM_THRESHOLD_PRICE_FRACTION_INDICATOR_OFFSET = 42;

    /**
     * Where {@link #minimumThresholdPrice()} starts, from the message's start.
     */
    public static final int MINIMUM_THRESHOLD_PRICE_OFFSET = 43;

    /**
     * The codes the last character of {@link #minimumThresholdPrice()} may be, each raising the digits before it by a power of ten.
     */
    public static final String MINIMUM_THRESHOLD_PRICE_CODES = "CDEFGHIJ";

    /**
     * The power of ten each of MINIMUM_THRESHOLD_PRICE_CODES raises the digits before it by.
     */
    private static final long[] MINIMUM_THRESHOLD_PRICE_SCALES = {100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L};

    /**
     * Where {@link #minimumThresholdPriceFractionIndicator()} starts, from the message's start.
     */
    public static final int MINIMUM_THRESHOLD_PRICE_FRACTION_INDICATOR_OFFSET = 49;

    /**
     * Where {@link #tickIncrement()} starts, from the message's start.
     */
    public static final int TICK_INCREMENT_OFFSET = 50;

    /**
     * Where {@link #tickIncrementFractionIndicator()} starts, from the message's start.
     */
    public static final int TICK_INCREMENT_FRACTION_INDICATOR_OFFSET = 56;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 57;

    /**
     * Where {@link #typeOfInstrument()} starts, from the message's start.
     */
    public static final int TYPE_OF_INSTRUMENT_OFFSET = 58;

    /**
     * Where {@link #typeOfUnderlying()} starts, from the message's start.
     */
    public static final int TYPE_OF_UNDERLYING_OFFSET = 59;

    /**
     * Where {@link #groupInstrument()} starts, from the message's start.
     */
    public static final int GROUP_INSTRUMENT_OFFSET = 60;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 62;

    /**
     * Where {@link #instrumentExternalCode()} starts, from the message's start.
     */
    public static final int INSTRUMENT_EXTERNAL_CODE_OFFSET = 66;

    /**
     * Where {@link #typeOfMarket()} starts, from the message's start.
     */
    public static final int TYPE_OF_MARKET_OFFSET = 96;

    /**
     * Where {@link #typeOfOptions()} starts, from the message's start.
     */
    public static final int TYPE_OF_OPTIONS_OFFSET = 97;

    /**
     * Where {@link #underlyingSymbolRoot()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_ROOT_OFFSET = 98;

    private final TextView rootSymbolView = new TextView(6, (byte) ' ', false, true);

    private final TextView strikePriceCurrencyView = new TextView(3, (byte) '0', true, false);

    private final TextView groupInstrumentView = new TextView(2, (byte) '0', true, false);

    private final TextView instrumentView = new TextView(4, (byte) '0', true, false);

    private final TextView instrumentExternalCodeView = new TextView(30, (byte) ' ', false, true);

    private final TextView underlyingSymbolRootView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionInstrumentKeysMessage() {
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
     * Q by default
     *
     * @return the character
     */
    public char exchangeId() {
        return (char) (buffer.getByte(offset + EXCHANGE_ID_OFFSET) & 0xFF);
    }

    /**
     * Root of the instrument group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootSymbol() {
        return rootSymbolView.wrap(buffer, offset + ROOT_SYMBOL_OFFSET);
    }

    /**
     * Root of the instrument group
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootSymbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + ROOT_SYMBOL_OFFSET);
    }

    /**
     * Delivery month for the contract
     *
     * @return the value, or null when the protocol declares none for {@link #expiryMonthCodeRaw()}
     */
    public ExpiryMonthCode expiryMonthCode() {
        return ExpiryMonthCode.get(expiryMonthCodeRaw());
    }

    /**
     * Delivery month for the contract
     *
     * @return the value as it was sent
     */
    public char expiryMonthCodeRaw() {
        return (char) (buffer.getByte(offset + EXPIRY_MONTH_CODE_OFFSET) & 0xFF);
    }

    /**
     * Strike Price of the option in full
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long strikePrice() {
        return Codec.getDigits(buffer, offset + STRIKE_PRICE_OFFSET, 7);
    }

    /**
     * Defines the number of decimal places or fraction positions
     *
     * @return the value, or null when the protocol declares none for {@link #strikePriceFractionIndicatorRaw()}
     */
    public StrikePriceFractionIndicator strikePriceFractionIndicator() {
        return StrikePriceFractionIndicator.get(strikePriceFractionIndicatorRaw());
    }

    /**
     * Defines the number of decimal places or fraction positions
     *
     * @return the value as it was sent
     */
    public char strikePriceFractionIndicatorRaw() {
        return (char) (buffer.getByte(offset + STRIKE_PRICE_FRACTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Expiration year of the leg of the Complex Order Instrument expiring first. Format is YY.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long expiryYear() {
        return Codec.getDigits(buffer, offset + EXPIRY_YEAR_OFFSET, 2);
    }

    /**
     * Expiry day of the leg of the Complex Order Instrument expiring first
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long expiryDay() {
        return Codec.getDigits(buffer, offset + EXPIRY_DAY_OFFSET, 2);
    }

    /**
     * Currency used for the Option Strike Price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView strikePriceCurrency() {
        return strikePriceCurrencyView.wrap(buffer, offset + STRIKE_PRICE_CURRENCY_OFFSET);
    }

    /**
     * Currency used for the Option Strike Price
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long strikePriceCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + STRIKE_PRICE_CURRENCY_OFFSET);
    }

    /**
     * Maximum authorized number of contract per order
     *
     * @return the number the characters spell, raised by the power of ten a code ending them states, or -1 when they are blank, not digits, or end in no code
     */
    public long maximumNumberOfContractsPerOrder() {
        return Codec.getIndicated(buffer, offset + MAXIMUM_NUMBER_OF_CONTRACTS_PER_ORDER_OFFSET, 6, MAXIMUM_NUMBER_OF_CONTRACTS_PER_ORDER_CODES, MAXIMUM_NUMBER_OF_CONTRACTS_PER_ORDER_SCALES);
    }

    /**
     * Minimum authorized number of contract per order
     *
     * @return the number the characters spell, raised by the power of ten a code ending them states, or -1 when they are blank, not digits, or end in no code
     */
    public long minimumNumberOfContractsPerOrder() {
        return Codec.getIndicated(buffer, offset + MINIMUM_NUMBER_OF_CONTRACTS_PER_ORDER_OFFSET, 6, MINIMUM_NUMBER_OF_CONTRACTS_PER_ORDER_CODES, MINIMUM_NUMBER_OF_CONTRACTS_PER_ORDER_SCALES);
    }

    /**
     * Maximum threshold price authorized for an option contract
     *
     * @return the number the characters spell, raised by the power of ten a code ending them states, or -1 when they are blank, not digits, or end in no code
     */
    public long maximumThresholdPrice() {
        return Codec.getIndicated(buffer, offset + MAXIMUM_THRESHOLD_PRICE_OFFSET, 6, MAXIMUM_THRESHOLD_PRICE_CODES, MAXIMUM_THRESHOLD_PRICE_SCALES);
    }

    /**
     * Defines number of decimal places or fraction positions
     *
     * @return the value, or null when the protocol declares none for {@link #maximumThresholdPriceFractionIndicatorRaw()}
     */
    public MaximumThresholdPriceFractionIndicator maximumThresholdPriceFractionIndicator() {
        return MaximumThresholdPriceFractionIndicator.get(maximumThresholdPriceFractionIndicatorRaw());
    }

    /**
     * Defines number of decimal places or fraction positions
     *
     * @return the value as it was sent
     */
    public char maximumThresholdPriceFractionIndicatorRaw() {
        return (char) (buffer.getByte(offset + MAXIMUM_THRESHOLD_PRICE_FRACTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Minimum threshold price authorized for an option contract
     *
     * @return the number the characters spell, raised by the power of ten a code ending them states, or -1 when they are blank, not digits, or end in no code
     */
    public long minimumThresholdPrice() {
        return Codec.getIndicated(buffer, offset + MINIMUM_THRESHOLD_PRICE_OFFSET, 6, MINIMUM_THRESHOLD_PRICE_CODES, MINIMUM_THRESHOLD_PRICE_SCALES);
    }

    /**
     * Defines number of decimal places or fraction positions
     *
     * @return the value, or null when the protocol declares none for {@link #minimumThresholdPriceFractionIndicatorRaw()}
     */
    public MinimumThresholdPriceFractionIndicator minimumThresholdPriceFractionIndicator() {
        return MinimumThresholdPriceFractionIndicator.get(minimumThresholdPriceFractionIndicatorRaw());
    }

    /**
     * Defines number of decimal places or fraction positions
     *
     * @return the value as it was sent
     */
    public char minimumThresholdPriceFractionIndicatorRaw() {
        return (char) (buffer.getByte(offset + MINIMUM_THRESHOLD_PRICE_FRACTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Precision with which the price of an order limit can be expressed
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long tickIncrement() {
        return Codec.getDigits(buffer, offset + TICK_INCREMENT_OFFSET, 6);
    }

    /**
     * Defines number of decimal places or fraction positions
     *
     * @return the value, or null when the protocol declares none for {@link #tickIncrementFractionIndicatorRaw()}
     */
    public TickIncrementFractionIndicator tickIncrementFractionIndicator() {
        return TickIncrementFractionIndicator.get(tickIncrementFractionIndicatorRaw());
    }

    /**
     * Defines number of decimal places or fraction positions
     *
     * @return the value as it was sent
     */
    public char tickIncrementFractionIndicatorRaw() {
        return (char) (buffer.getByte(offset + TICK_INCREMENT_FRACTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Type of option
     *
     * @return the value, or null when the protocol declares none for {@link #optionTypeRaw()}
     */
    public OptionType optionType() {
        return OptionType.get(optionTypeRaw());
    }

    /**
     * Type of option
     *
     * @return the value as it was sent
     */
    public char optionTypeRaw() {
        return (char) (buffer.getByte(offset + OPTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Type Of Instrument
     *
     * @return the value, or null when the protocol declares none for {@link #typeOfInstrumentRaw()}
     */
    public TypeOfInstrument typeOfInstrument() {
        return TypeOfInstrument.get(typeOfInstrumentRaw());
    }

    /**
     * Type Of Instrument
     *
     * @return the value as it was sent
     */
    public char typeOfInstrumentRaw() {
        return (char) (buffer.getByte(offset + TYPE_OF_INSTRUMENT_OFFSET) & 0xFF);
    }

    /**
     * Type Of Underlying
     *
     * @return the value, or null when the protocol declares none for {@link #typeOfUnderlyingRaw()}
     */
    public TypeOfUnderlying typeOfUnderlying() {
        return TypeOfUnderlying.get(typeOfUnderlyingRaw());
    }

    /**
     * Type Of Underlying
     *
     * @return the value as it was sent
     */
    public char typeOfUnderlyingRaw() {
        return (char) (buffer.getByte(offset + TYPE_OF_UNDERLYING_OFFSET) & 0xFF);
    }

    /**
     * Group of the instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView groupInstrument() {
        return groupInstrumentView.wrap(buffer, offset + GROUP_INSTRUMENT_OFFSET);
    }

    /**
     * Group of the instrument
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupInstrumentRaw() {
        return (Codec.getShortBE(buffer, offset + GROUP_INSTRUMENT_OFFSET) & 0xFFFFL);
    }

    /**
     * Instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrument() {
        return instrumentView.wrap(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Instrument
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentRaw() {
        return (Codec.getIntBE(buffer, offset + INSTRUMENT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * External identifier used by traders when entering an order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentExternalCode() {
        return instrumentExternalCodeView.wrap(buffer, offset + INSTRUMENT_EXTERNAL_CODE_OFFSET);
    }

    /**
     * Type Of Market
     *
     * @return the character
     */
    public char typeOfMarket() {
        return (char) (buffer.getByte(offset + TYPE_OF_MARKET_OFFSET) & 0xFF);
    }

    /**
     * Type Of Options
     *
     * @return the value, or null when the protocol declares none for {@link #typeOfOptionsRaw()}
     */
    public TypeOfOptions typeOfOptions() {
        return TypeOfOptions.get(typeOfOptionsRaw());
    }

    /**
     * Type Of Options
     *
     * @return the value as it was sent
     */
    public char typeOfOptionsRaw() {
        return (char) (buffer.getByte(offset + TYPE_OF_OPTIONS_OFFSET) & 0xFF);
    }

    /**
     * Symbol root for the underlying security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbolRoot() {
        return underlyingSymbolRootView.wrap(buffer, offset + UNDERLYING_SYMBOL_ROOT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("exchangeId=").append(exchangeId());
        builder.append(", rootSymbol=").append(rootSymbol());
        ExpiryMonthCode expiryMonthCode = expiryMonthCode();
        if (expiryMonthCode == null) {
            builder.append(", expiryMonthCode=").append(expiryMonthCodeRaw());
        }
        else {
            builder.append(", expiryMonthCode=").append(expiryMonthCode.name());
        }
        builder.append(", strikePrice=");
        Codec.appendText(builder, buffer, offset + STRIKE_PRICE_OFFSET, 7);
        StrikePriceFractionIndicator strikePriceFractionIndicator = strikePriceFractionIndicator();
        if (strikePriceFractionIndicator == null) {
            builder.append(", strikePriceFractionIndicator=").append(strikePriceFractionIndicatorRaw());
        }
        else {
            builder.append(", strikePriceFractionIndicator=").append(strikePriceFractionIndicator.name());
        }
        builder.append(", expiryYear=");
        Codec.appendText(builder, buffer, offset + EXPIRY_YEAR_OFFSET, 2);
        builder.append(", expiryDay=");
        Codec.appendText(builder, buffer, offset + EXPIRY_DAY_OFFSET, 2);
        builder.append(", strikePriceCurrency=").append(strikePriceCurrency());
        builder.append(", maximumNumberOfContractsPerOrder=");
        Codec.appendText(builder, buffer, offset + MAXIMUM_NUMBER_OF_CONTRACTS_PER_ORDER_OFFSET, 6);
        builder.append(", minimumNumberOfContractsPerOrder=");
        Codec.appendText(builder, buffer, offset + MINIMUM_NUMBER_OF_CONTRACTS_PER_ORDER_OFFSET, 6);
        builder.append(", maximumThresholdPrice=");
        Codec.appendText(builder, buffer, offset + MAXIMUM_THRESHOLD_PRICE_OFFSET, 6);
        MaximumThresholdPriceFractionIndicator maximumThresholdPriceFractionIndicator = maximumThresholdPriceFractionIndicator();
        if (maximumThresholdPriceFractionIndicator == null) {
            builder.append(", maximumThresholdPriceFractionIndicator=").append(maximumThresholdPriceFractionIndicatorRaw());
        }
        else {
            builder.append(", maximumThresholdPriceFractionIndicator=").append(maximumThresholdPriceFractionIndicator.name());
        }
        builder.append(", minimumThresholdPrice=");
        Codec.appendText(builder, buffer, offset + MINIMUM_THRESHOLD_PRICE_OFFSET, 6);
        MinimumThresholdPriceFractionIndicator minimumThresholdPriceFractionIndicator = minimumThresholdPriceFractionIndicator();
        if (minimumThresholdPriceFractionIndicator == null) {
            builder.append(", minimumThresholdPriceFractionIndicator=").append(minimumThresholdPriceFractionIndicatorRaw());
        }
        else {
            builder.append(", minimumThresholdPriceFractionIndicator=").append(minimumThresholdPriceFractionIndicator.name());
        }
        builder.append(", tickIncrement=");
        Codec.appendText(builder, buffer, offset + TICK_INCREMENT_OFFSET, 6);
        TickIncrementFractionIndicator tickIncrementFractionIndicator = tickIncrementFractionIndicator();
        if (tickIncrementFractionIndicator == null) {
            builder.append(", tickIncrementFractionIndicator=").append(tickIncrementFractionIndicatorRaw());
        }
        else {
            builder.append(", tickIncrementFractionIndicator=").append(tickIncrementFractionIndicator.name());
        }
        OptionType optionType = optionType();
        if (optionType == null) {
            builder.append(", optionType=").append(optionTypeRaw());
        }
        else {
            builder.append(", optionType=").append(optionType.name());
        }
        TypeOfInstrument typeOfInstrument = typeOfInstrument();
        if (typeOfInstrument == null) {
            builder.append(", typeOfInstrument=").append(typeOfInstrumentRaw());
        }
        else {
            builder.append(", typeOfInstrument=").append(typeOfInstrument.name());
        }
        TypeOfUnderlying typeOfUnderlying = typeOfUnderlying();
        if (typeOfUnderlying == null) {
            builder.append(", typeOfUnderlying=").append(typeOfUnderlyingRaw());
        }
        else {
            builder.append(", typeOfUnderlying=").append(typeOfUnderlying.name());
        }
        builder.append(", groupInstrument=").append(groupInstrument());
        builder.append(", instrument=").append(instrument());
        builder.append(", instrumentExternalCode=").append(instrumentExternalCode());
        builder.append(", typeOfMarket=").append(typeOfMarket());
        TypeOfOptions typeOfOptions = typeOfOptions();
        if (typeOfOptions == null) {
            builder.append(", typeOfOptions=").append(typeOfOptionsRaw());
        }
        else {
            builder.append(", typeOfOptions=").append(typeOfOptions.name());
        }
        builder.append(", underlyingSymbolRoot=").append(underlyingSymbolRoot());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
