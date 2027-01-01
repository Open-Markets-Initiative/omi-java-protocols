package omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.messages.application;

import omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.enums.QuoteLiquidity;
import omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.enums.QuoteType;
import omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.types.Codec;
import omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.types.Flyweight;
import omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.types.Message;
import omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.types.TextView;

/**
 * Represents the ApaPreTradeMessage message from the Relaxed protocol.
 *
 * <p>
 * Transmitted whenever a quote is reported to the Ids subsystem by the Athex Apa service, for the Athex Apa pre trade transparency service
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ApaPreTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Apa Pre Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 699;

    /**
     * Where {@link #reportStatus()} starts, from the message's start.
     */
    public static final int REPORT_STATUS_OFFSET = 0;

    /**
     * Where {@link #quoteType()} starts, from the message's start.
     */
    public static final int QUOTE_TYPE_OFFSET = 4;

    /**
     * Where {@link #quoteId()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OFFSET = 5;

    /**
     * Where {@link #eventTime()} starts, from the message's start.
     */
    public static final int EVENT_TIME_OFFSET = 57;

    /**
     * Where {@link #quoteLiquidity()} starts, from the message's start.
     */
    public static final int QUOTE_LIQUIDITY_OFFSET = 77;

    /**
     * Where {@link #venueMic()} starts, from the message's start.
     */
    public static final int VENUE_MIC_OFFSET = 78;

    /**
     * Where {@link #submittingEntityIdentificationCode()} starts, from the message's start.
     */
    public static final int SUBMITTING_ENTITY_IDENTIFICATION_CODE_OFFSET = 82;

    /**
     * Where {@link #priceNotation()} starts, from the message's start.
     */
    public static final int PRICE_NOTATION_OFFSET = 102;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 106;

    /**
     * Where {@link #priceCurrency()} starts, from the message's start.
     */
    public static final int PRICE_CURRENCY_OFFSET = 124;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 127;

    /**
     * Where {@link #quantityCurrency()} starts, from the message's start.
     */
    public static final int QUANTITY_CURRENCY_OFFSET = 145;

    /**
     * Where {@link #notationOfTheQuantityInMeasurementUnit()} starts, from the message's start.
     */
    public static final int NOTATION_OF_THE_QUANTITY_IN_MEASUREMENT_UNIT_OFFSET = 148;

    /**
     * Where {@link #quantityInMeasurementUnit()} starts, from the message's start.
     */
    public static final int QUANTITY_IN_MEASUREMENT_UNIT_OFFSET = 173;

    /**
     * Where {@link #notionalAmount()} starts, from the message's start.
     */
    public static final int NOTIONAL_AMOUNT_OFFSET = 191;

    /**
     * Where {@link #notionalCurrency()} starts, from the message's start.
     */
    public static final int NOTIONAL_CURRENCY_OFFSET = 209;

    /**
     * Where {@link #instrumentIdType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_TYPE_OFFSET = 212;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 216;

    /**
     * Where {@link #instrumentFullName()} starts, from the message's start.
     */
    public static final int INSTRUMENT_FULL_NAME_OFFSET = 228;

    /**
     * Where {@link #instrumentClassification()} starts, from the message's start.
     */
    public static final int INSTRUMENT_CLASSIFICATION_OFFSET = 578;

    /**
     * Where {@link #priceMultiplier()} starts, from the message's start.
     */
    public static final int PRICE_MULTIPLIER_OFFSET = 584;

    /**
     * Where {@link #underlyingInstrumentCode()} starts, from the message's start.
     */
    public static final int UNDERLYING_INSTRUMENT_CODE_OFFSET = 602;

    /**
     * Where {@link #underlyingIndexName()} starts, from the message's start.
     */
    public static final int UNDERLYING_INDEX_NAME_OFFSET = 614;

    /**
     * Where {@link #termOfTheUnderlyingIndex()} starts, from the message's start.
     */
    public static final int TERM_OF_THE_UNDERLYING_INDEX_OFFSET = 639;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 646;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 650;

    /**
     * Where {@link #strikePriceCurrency()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_CURRENCY_OFFSET = 668;

    /**
     * Where {@link #strikePriceNotation()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_NOTATION_OFFSET = 671;

    /**
     * Where {@link #optionExerciseStyle()} starts, from the message's start.
     */
    public static final int OPTION_EXERCISE_STYLE_OFFSET = 675;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 679;

    /**
     * Where {@link #expiryDate()} starts, from the message's start.
     */
    public static final int EXPIRY_DATE_OFFSET = 687;

    /**
     * Where {@link #deliveryType()} starts, from the message's start.
     */
    public static final int DELIVERY_TYPE_OFFSET = 695;

    private final TextView reportStatusView = new TextView(4, (byte) ' ', false, true);

    private final TextView quoteIdView = new TextView(52, (byte) ' ', false, true);

    private final TextView venueMicView = new TextView(4, (byte) ' ', false, true);

    private final TextView submittingEntityIdentificationCodeView = new TextView(20, (byte) ' ', false, true);

    private final TextView priceNotationView = new TextView(4, (byte) ' ', false, true);

    private final TextView priceView = new TextView(18, (byte) '0', true, false);

    private final TextView priceCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView quantityView = new TextView(18, (byte) '0', true, false);

    private final TextView quantityCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView notationOfTheQuantityInMeasurementUnitView = new TextView(25, (byte) ' ', false, true);

    private final TextView quantityInMeasurementUnitView = new TextView(18, (byte) '0', true, false);

    private final TextView notionalAmountView = new TextView(18, (byte) '0', true, false);

    private final TextView notionalCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView instrumentIdTypeView = new TextView(4, (byte) ' ', false, true);

    private final TextView instrumentIdView = new TextView(12, (byte) ' ', false, true);

    private final TextView instrumentFullNameView = new TextView(350, (byte) ' ', false, true);

    private final TextView instrumentClassificationView = new TextView(6, (byte) ' ', false, true);

    private final TextView priceMultiplierView = new TextView(18, (byte) '0', true, false);

    private final TextView underlyingInstrumentCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView underlyingIndexNameView = new TextView(25, (byte) ' ', false, true);

    private final TextView termOfTheUnderlyingIndexView = new TextView(7, (byte) ' ', false, true);

    private final TextView optionTypeView = new TextView(4, (byte) ' ', false, true);

    private final TextView strikePriceView = new TextView(18, (byte) '0', true, false);

    private final TextView strikePriceCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView strikePriceNotationView = new TextView(4, (byte) ' ', false, true);

    private final TextView optionExerciseStyleView = new TextView(4, (byte) ' ', false, true);

    private final TextView deliveryTypeView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ApaPreTradeMessage() {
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
     * Whether the report is new or a cancellation
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reportStatus() {
        return reportStatusView.wrap(buffer, offset + REPORT_STATUS_OFFSET);
    }

    /**
     * Whether the report is new or a cancellation
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reportStatusRaw() {
        return (Codec.getIntBE(buffer, offset + REPORT_STATUS_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Which side of the market the quote is
     *
     * @return the value, or null when the protocol declares none for {@link #quoteTypeRaw()}
     */
    public QuoteType quoteType() {
        return QuoteType.get(quoteTypeRaw());
    }

    /**
     * Which side of the market the quote is
     *
     * @return the value as it was sent
     */
    public char quoteTypeRaw() {
        return (char) (buffer.getByte(offset + QUOTE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Unique sequential number generated internally by the Member based on Instrument ID, Mic, currency and Lei
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteId() {
        return quoteIdView.wrap(buffer, offset + QUOTE_ID_OFFSET);
    }

    /**
     * Time the event was processed, expressed as Utc, which may be prior to the current trading date
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long eventTime() {
        return Codec.getClock(buffer, offset + EVENT_TIME_OFFSET, 20, "yyyyooddhhiissffffff");
    }

    /**
     * Whether the market for the instrument is liquid
     *
     * @return the value, or null when the protocol declares none for {@link #quoteLiquidityRaw()}
     */
    public QuoteLiquidity quoteLiquidity() {
        return QuoteLiquidity.get(quoteLiquidityRaw());
    }

    /**
     * Whether the market for the instrument is liquid
     *
     * @return the value as it was sent
     */
    public char quoteLiquidityRaw() {
        return (char) (buffer.getByte(offset + QUOTE_LIQUIDITY_OFFSET) & 0xFF);
    }

    /**
     * Market Identification Code of the Market the instrument belongs to, as Iso 10383 defines it
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView venueMic() {
        return venueMicView.wrap(buffer, offset + VENUE_MIC_OFFSET);
    }

    /**
     * Market Identification Code of the Market the instrument belongs to, as Iso 10383 defines it
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long venueMicRaw() {
        return (Codec.getIntBE(buffer, offset + VENUE_MIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Legal entity identifier of the quote submitting entity, as Iso 17442 defines it
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView submittingEntityIdentificationCode() {
        return submittingEntityIdentificationCodeView.wrap(buffer, offset + SUBMITTING_ENTITY_IDENTIFICATION_CODE_OFFSET);
    }

    /**
     * How the price is expressed
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceNotation() {
        return priceNotationView.wrap(buffer, offset + PRICE_NOTATION_OFFSET);
    }

    /**
     * How the price is expressed
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long priceNotationRaw() {
        return (Codec.getIntBE(buffer, offset + PRICE_NOTATION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Eighteen digits of which thirteen may be fraction digits when the price is a monetary value, ten when it is a percentage or a yield, and seventeen when it is basis points
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView price() {
        return priceView.wrap(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Currency the price is expressed in. Conditionally required.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceCurrency() {
        return priceCurrencyView.wrap(buffer, offset + PRICE_CURRENCY_OFFSET);
    }

    /**
     * Currency the price is expressed in. Conditionally required.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long priceCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + PRICE_CURRENCY_OFFSET);
    }

    /**
     * Seventeen fraction digits when the quantity is a number of units, and five when it is a monetary or nominal value
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quantity() {
        return quantityView.wrap(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * Currency the quantity is expressed in, and spaces when the Quantity expresses units. Conditionally required.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quantityCurrency() {
        return quantityCurrencyView.wrap(buffer, offset + QUANTITY_CURRENCY_OFFSET);
    }

    /**
     * Currency the quantity is expressed in, and spaces when the Quantity expresses units. Conditionally required.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long quantityCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + QUANTITY_CURRENCY_OFFSET);
    }

    /**
     * TOCD for tons of carbon dioxide equivalent, or free text otherwise Conditionally required.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView notationOfTheQuantityInMeasurementUnit() {
        return notationOfTheQuantityInMeasurementUnitView.wrap(buffer, offset + NOTATION_OF_THE_QUANTITY_IN_MEASUREMENT_UNIT_OFFSET);
    }

    /**
     * Quantity expressed in the measurement unit. Conditionally required.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quantityInMeasurementUnit() {
        return quantityInMeasurementUnitView.wrap(buffer, offset + QUANTITY_IN_MEASUREMENT_UNIT_OFFSET);
    }

    /**
     * Notional amount of the trade. Conditionally required.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView notionalAmount() {
        return notionalAmountView.wrap(buffer, offset + NOTIONAL_AMOUNT_OFFSET);
    }

    /**
     * Currency the notional amount is expressed in. Conditionally required.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView notionalCurrency() {
        return notionalCurrencyView.wrap(buffer, offset + NOTIONAL_CURRENCY_OFFSET);
    }

    /**
     * Currency the notional amount is expressed in. Conditionally required.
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
     * Whether an Isin is available for the instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentIdType() {
        return instrumentIdTypeView.wrap(buffer, offset + INSTRUMENT_ID_TYPE_OFFSET);
    }

    /**
     * Whether an Isin is available for the instrument
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentIdTypeRaw() {
        return (Codec.getIntBE(buffer, offset + INSTRUMENT_ID_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Isin code of the instrument, as Iso 6166 defines it. Conditionally required.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentId() {
        return instrumentIdView.wrap(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * Full name of the instrument. Conditionally required.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentFullName() {
        return instrumentFullNameView.wrap(buffer, offset + INSTRUMENT_FULL_NAME_OFFSET);
    }

    /**
     * Iso 10962 Cfi code of the instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentClassification() {
        return instrumentClassificationView.wrap(buffer, offset + INSTRUMENT_CLASSIFICATION_OFFSET);
    }

    /**
     * Iso 10962 Cfi code of the instrument
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentClassificationRaw() {
        return Codec.getUnsigned6BE(buffer, offset + INSTRUMENT_CLASSIFICATION_OFFSET);
    }

    /**
     * Price multiplier of the instrument. Conditionally required.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceMultiplier() {
        return priceMultiplierView.wrap(buffer, offset + PRICE_MULTIPLIER_OFFSET);
    }

    /**
     * Isin code of the underlying instrument. Conditionally required.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingInstrumentCode() {
        return underlyingInstrumentCodeView.wrap(buffer, offset + UNDERLYING_INSTRUMENT_CODE_OFFSET);
    }

    /**
     * One of the index codes of section 5.1, or free text when the index name is not in that list Conditionally required.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingIndexName() {
        return underlyingIndexNameView.wrap(buffer, offset + UNDERLYING_INDEX_NAME_OFFSET);
    }

    /**
     * Three digits of term followed by its unit, DAYS, WEEK, MNTH or YEAR Conditionally required.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView termOfTheUnderlyingIndex() {
        return termOfTheUnderlyingIndexView.wrap(buffer, offset + TERM_OF_THE_UNDERLYING_INDEX_OFFSET);
    }

    /**
     * Three digits of term followed by its unit, DAYS, WEEK, MNTH or YEAR Conditionally required.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long termOfTheUnderlyingIndexRaw() {
        return Codec.getUnsigned7BE(buffer, offset + TERM_OF_THE_UNDERLYING_INDEX_OFFSET);
    }

    /**
     * Whether the option is a put or a call. Conditionally required.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView optionType() {
        return optionTypeView.wrap(buffer, offset + OPTION_TYPE_OFFSET);
    }

    /**
     * Whether the option is a put or a call. Conditionally required.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long optionTypeRaw() {
        return (Codec.getIntBE(buffer, offset + OPTION_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Thirteen fraction digits when the price is a monetary value, ten when it is a percentage or a yield, and seventeen when it is basis points Conditionally required.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView strikePrice() {
        return strikePriceView.wrap(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Currency the strike price is expressed in. Conditionally required.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView strikePriceCurrency() {
        return strikePriceCurrencyView.wrap(buffer, offset + STRIKE_PRICE_CURRENCY_OFFSET);
    }

    /**
     * Currency the strike price is expressed in. Conditionally required.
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
     * How the strike price is expressed. Conditionally required.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView strikePriceNotation() {
        return strikePriceNotationView.wrap(buffer, offset + STRIKE_PRICE_NOTATION_OFFSET);
    }

    /**
     * How the strike price is expressed. Conditionally required.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long strikePriceNotationRaw() {
        return (Codec.getIntBE(buffer, offset + STRIKE_PRICE_NOTATION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Exercise style of the option. Conditionally required.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView optionExerciseStyle() {
        return optionExerciseStyleView.wrap(buffer, offset + OPTION_EXERCISE_STYLE_OFFSET);
    }

    /**
     * Exercise style of the option. Conditionally required.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long optionExerciseStyleRaw() {
        return (Codec.getIntBE(buffer, offset + OPTION_EXERCISE_STYLE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Maturity date of the instrument. Conditionally required.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long maturityDate() {
        return Codec.getClock(buffer, offset + MATURITY_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Expiry date of the instrument. Conditionally required.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long expiryDate() {
        return Codec.getClock(buffer, offset + EXPIRY_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * How the instrument settles. Conditionally required.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView deliveryType() {
        return deliveryTypeView.wrap(buffer, offset + DELIVERY_TYPE_OFFSET);
    }

    /**
     * How the instrument settles. Conditionally required.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long deliveryTypeRaw() {
        return (Codec.getIntBE(buffer, offset + DELIVERY_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reportStatus=").append(reportStatus());
        QuoteType quoteType = quoteType();
        if (quoteType == null) {
            builder.append(", quoteType=").append(quoteTypeRaw());
        }
        else {
            builder.append(", quoteType=").append(quoteType.name());
        }
        builder.append(", quoteId=").append(quoteId());
        builder.append(", eventTime=");
        Codec.appendText(builder, buffer, offset + EVENT_TIME_OFFSET, 20);
        QuoteLiquidity quoteLiquidity = quoteLiquidity();
        if (quoteLiquidity == null) {
            builder.append(", quoteLiquidity=").append(quoteLiquidityRaw());
        }
        else {
            builder.append(", quoteLiquidity=").append(quoteLiquidity.name());
        }
        builder.append(", venueMic=").append(venueMic());
        builder.append(", submittingEntityIdentificationCode=").append(submittingEntityIdentificationCode());
        builder.append(", priceNotation=").append(priceNotation());
        builder.append(", price=").append(price());
        builder.append(", priceCurrency=").append(priceCurrency());
        builder.append(", quantity=").append(quantity());
        builder.append(", quantityCurrency=").append(quantityCurrency());
        builder.append(", notationOfTheQuantityInMeasurementUnit=").append(notationOfTheQuantityInMeasurementUnit());
        builder.append(", quantityInMeasurementUnit=").append(quantityInMeasurementUnit());
        builder.append(", notionalAmount=").append(notionalAmount());
        builder.append(", notionalCurrency=").append(notionalCurrency());
        builder.append(", instrumentIdType=").append(instrumentIdType());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", instrumentFullName=").append(instrumentFullName());
        builder.append(", instrumentClassification=").append(instrumentClassification());
        builder.append(", priceMultiplier=").append(priceMultiplier());
        builder.append(", underlyingInstrumentCode=").append(underlyingInstrumentCode());
        builder.append(", underlyingIndexName=").append(underlyingIndexName());
        builder.append(", termOfTheUnderlyingIndex=").append(termOfTheUnderlyingIndex());
        builder.append(", optionType=").append(optionType());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", strikePriceCurrency=").append(strikePriceCurrency());
        builder.append(", strikePriceNotation=").append(strikePriceNotation());
        builder.append(", optionExerciseStyle=").append(optionExerciseStyle());
        builder.append(", maturityDate=");
        Codec.appendText(builder, buffer, offset + MATURITY_DATE_OFFSET, 8);
        builder.append(", expiryDate=");
        Codec.appendText(builder, buffer, offset + EXPIRY_DATE_OFFSET, 8);
        builder.append(", deliveryType=").append(deliveryType());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
