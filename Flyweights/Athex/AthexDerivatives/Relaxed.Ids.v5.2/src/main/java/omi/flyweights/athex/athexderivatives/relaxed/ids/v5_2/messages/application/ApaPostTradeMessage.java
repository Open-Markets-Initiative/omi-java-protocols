package omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.messages.application;

import omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.enums.Coaf;
import omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.enums.Datf;
import omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.enums.DeferralIndicator;
import omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.enums.Fula;
import omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.enums.Fulf;
import omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.enums.Fulj;
import omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.enums.Fulv;
import omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.enums.Fwaf;
import omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.enums.Idaf;
import omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.enums.Lmtf;
import omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.enums.TradeIdIndicator;
import omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.enums.TransactionToBeCleared;
import omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.enums.Volo;
import omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.enums.Volw;
import omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.types.Codec;
import omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.types.Flyweight;
import omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.types.Message;
import omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.types.TextView;

/**
 * Represents the ApaPostTradeMessage message from the Relaxed protocol.
 *
 * <p>
 * Transmitted whenever a trade is reported to the Ids subsystem, for the Athex Apa post trade transparency service required by Mifid II
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ApaPostTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Apa Post Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 699;

    /**
     * Where {@link #reportStatus()} starts, from the message's start.
     */
    public static final int REPORT_STATUS_OFFSET = 0;

    /**
     * Where {@link #tradingDateAndTime()} starts, from the message's start.
     */
    public static final int TRADING_DATE_AND_TIME_OFFSET = 4;

    /**
     * Where {@link #tradeIdIndicator()} starts, from the message's start.
     */
    public static final int TRADE_ID_INDICATOR_OFFSET = 24;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 25;

    /**
     * Where {@link #venue()} starts, from the message's start.
     */
    public static final int VENUE_OFFSET = 77;

    /**
     * Where {@link #transactionToBeCleared()} starts, from the message's start.
     */
    public static final int TRANSACTION_TO_BE_CLEARED_OFFSET = 81;

    /**
     * Where {@link #priceNotation()} starts, from the message's start.
     */
    public static final int PRICE_NOTATION_OFFSET = 82;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 86;

    /**
     * Where {@link #priceCurrency()} starts, from the message's start.
     */
    public static final int PRICE_CURRENCY_OFFSET = 104;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 107;

    /**
     * Where {@link #quantityCurrency()} starts, from the message's start.
     */
    public static final int QUANTITY_CURRENCY_OFFSET = 125;

    /**
     * Where {@link #notationOfTheQuantityInMeasurementUnit()} starts, from the message's start.
     */
    public static final int NOTATION_OF_THE_QUANTITY_IN_MEASUREMENT_UNIT_OFFSET = 128;

    /**
     * Where {@link #quantityInMeasurementUnit()} starts, from the message's start.
     */
    public static final int QUANTITY_IN_MEASUREMENT_UNIT_OFFSET = 153;

    /**
     * Where {@link #notionalAmount()} starts, from the message's start.
     */
    public static final int NOTIONAL_AMOUNT_OFFSET = 171;

    /**
     * Where {@link #notionalCurrency()} starts, from the message's start.
     */
    public static final int NOTIONAL_CURRENCY_OFFSET = 189;

    /**
     * Where {@link #instrumentIdType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_TYPE_OFFSET = 192;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 196;

    /**
     * Where {@link #instrumentFullName()} starts, from the message's start.
     */
    public static final int INSTRUMENT_FULL_NAME_OFFSET = 208;

    /**
     * Where {@link #instrumentClassification()} starts, from the message's start.
     */
    public static final int INSTRUMENT_CLASSIFICATION_OFFSET = 558;

    /**
     * Where {@link #priceMultiplier()} starts, from the message's start.
     */
    public static final int PRICE_MULTIPLIER_OFFSET = 564;

    /**
     * Where {@link #underlyingInstrumentCode()} starts, from the message's start.
     */
    public static final int UNDERLYING_INSTRUMENT_CODE_OFFSET = 582;

    /**
     * Where {@link #underlyingIndexName()} starts, from the message's start.
     */
    public static final int UNDERLYING_INDEX_NAME_OFFSET = 594;

    /**
     * Where {@link #termOfTheUnderlyingIndex()} starts, from the message's start.
     */
    public static final int TERM_OF_THE_UNDERLYING_INDEX_OFFSET = 619;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 626;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 630;

    /**
     * Where {@link #strikePriceCurrency()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_CURRENCY_OFFSET = 648;

    /**
     * Where {@link #strikePriceNotation()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_NOTATION_OFFSET = 651;

    /**
     * Where {@link #optionExerciseStyle()} starts, from the message's start.
     */
    public static final int OPTION_EXERCISE_STYLE_OFFSET = 655;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 659;

    /**
     * Where {@link #expiryDate()} starts, from the message's start.
     */
    public static final int EXPIRY_DATE_OFFSET = 667;

    /**
     * Where {@link #deliveryType()} starts, from the message's start.
     */
    public static final int DELIVERY_TYPE_OFFSET = 675;

    /**
     * Where {@link #typeEmissionAllowance()} starts, from the message's start.
     */
    public static final int TYPE_EMISSION_ALLOWANCE_OFFSET = 679;

    /**
     * Where {@link #otcPostTradeIndicator()} starts, from the message's start.
     */
    public static final int OTC_POST_TRADE_INDICATOR_OFFSET = 683;

    /**
     * Where {@link #deferralIndicator()} starts, from the message's start.
     */
    public static final int DEFERRAL_INDICATOR_OFFSET = 687;

    /**
     * Where {@link #lmtf()} starts, from the message's start.
     */
    public static final int LMTF_OFFSET = 688;

    /**
     * Where {@link #fulf()} starts, from the message's start.
     */
    public static final int FULF_OFFSET = 689;

    /**
     * Where {@link #datf()} starts, from the message's start.
     */
    public static final int DATF_OFFSET = 690;

    /**
     * Where {@link #fula()} starts, from the message's start.
     */
    public static final int FULA_OFFSET = 691;

    /**
     * Where {@link #volo()} starts, from the message's start.
     */
    public static final int VOLO_OFFSET = 692;

    /**
     * Where {@link #fulv()} starts, from the message's start.
     */
    public static final int FULV_OFFSET = 693;

    /**
     * Where {@link #fwaf()} starts, from the message's start.
     */
    public static final int FWAF_OFFSET = 694;

    /**
     * Where {@link #fulj()} starts, from the message's start.
     */
    public static final int FULJ_OFFSET = 695;

    /**
     * Where {@link #idaf()} starts, from the message's start.
     */
    public static final int IDAF_OFFSET = 696;

    /**
     * Where {@link #volw()} starts, from the message's start.
     */
    public static final int VOLW_OFFSET = 697;

    /**
     * Where {@link #coaf()} starts, from the message's start.
     */
    public static final int COAF_OFFSET = 698;

    private final TextView reportStatusView = new TextView(4, (byte) ' ', false, true);

    private final TextView tradeIdView = new TextView(52, (byte) ' ', false, true);

    private final TextView venueView = new TextView(4, (byte) ' ', false, true);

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

    private final TextView typeEmissionAllowanceView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ApaPostTradeMessage() {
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
     * Date and time of the trade, expressed as Utc, which may be prior to the current trading date
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long tradingDateAndTime() {
        return Codec.getClock(buffer, offset + TRADING_DATE_AND_TIME_OFFSET, 20, "yyyyooddhhiissffffff");
    }

    /**
     * Which system assigned the Trade ID
     *
     * @return the value, or null when the protocol declares none for {@link #tradeIdIndicatorRaw()}
     */
    public TradeIdIndicator tradeIdIndicator() {
        return TradeIdIndicator.get(tradeIdIndicatorRaw());
    }

    /**
     * Which system assigned the Trade ID
     *
     * @return the value as it was sent
     */
    public char tradeIdIndicatorRaw() {
        return (char) (buffer.getByte(offset + TRADE_ID_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Identifier of the trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeId() {
        return tradeIdView.wrap(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * Market Identification Code of the Market the instrument belongs to, XOFF for over the counter or SINT for a systematic internaliser
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView venue() {
        return venueView.wrap(buffer, offset + VENUE_OFFSET);
    }

    /**
     * Market Identification Code of the Market the instrument belongs to, XOFF for over the counter or SINT for a systematic internaliser
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long venueRaw() {
        return (Codec.getIntBE(buffer, offset + VENUE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Whether the transaction is to be cleared
     *
     * @return the value, or null when the protocol declares none for {@link #transactionToBeClearedRaw()}
     */
    public TransactionToBeCleared transactionToBeCleared() {
        return TransactionToBeCleared.get(transactionToBeClearedRaw());
    }

    /**
     * Whether the transaction is to be cleared
     *
     * @return the value as it was sent
     */
    public char transactionToBeClearedRaw() {
        return (char) (buffer.getByte(offset + TRANSACTION_TO_BE_CLEARED_OFFSET) & 0xFF);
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

    /**
     * Type of the emission allowance. Conditionally required.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView typeEmissionAllowance() {
        return typeEmissionAllowanceView.wrap(buffer, offset + TYPE_EMISSION_ALLOWANCE_OFFSET);
    }

    /**
     * Type of the emission allowance. Conditionally required.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long typeEmissionAllowanceRaw() {
        return (Codec.getIntBE(buffer, offset + TYPE_EMISSION_ALLOWANCE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Bitmap of one or more flags: bit 1 BENC benchmark, bit 2 ACTX agency cross, bit 3 LRGS large in scale, bit 4 ILQD illiquid instrument, bit 5 SIZE above specified size, bit 6 CANC cancellations, bit 7 AMND amendments, bit 8 SDIV special dividend, bit 9 RPRI price improvement, bit 10 DUPL duplicative, bit 11 TNCP not contributing to price discovery process, bit 12 TPAC package, bit 13 XFPH exchange for physical Conditionally required.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long otcPostTradeIndicator() {
        return Codec.getDigits(buffer, offset + OTC_POST_TRADE_INDICATOR_OFFSET, 4);
    }

    /**
     * Whether publication of the trade is deferred
     *
     * @return the value, or null when the protocol declares none for {@link #deferralIndicatorRaw()}
     */
    public DeferralIndicator deferralIndicator() {
        return DeferralIndicator.get(deferralIndicatorRaw());
    }

    /**
     * Whether publication of the trade is deferred
     *
     * @return the value as it was sent
     */
    public char deferralIndicatorRaw() {
        return (char) (buffer.getByte(offset + DEFERRAL_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Mifid II deferral flag LMTF
     *
     * @return the value, or null when the protocol declares none for {@link #lmtfRaw()}
     */
    public Lmtf lmtf() {
        return Lmtf.get(lmtfRaw());
    }

    /**
     * Mifid II deferral flag LMTF
     *
     * @return the value as it was sent
     */
    public char lmtfRaw() {
        return (char) (buffer.getByte(offset + LMTF_OFFSET) & 0xFF);
    }

    /**
     * Mifid II deferral flag FULF
     *
     * @return the value, or null when the protocol declares none for {@link #fulfRaw()}
     */
    public Fulf fulf() {
        return Fulf.get(fulfRaw());
    }

    /**
     * Mifid II deferral flag FULF
     *
     * @return the value as it was sent
     */
    public char fulfRaw() {
        return (char) (buffer.getByte(offset + FULF_OFFSET) & 0xFF);
    }

    /**
     * Mifid II deferral flag DATF
     *
     * @return the value, or null when the protocol declares none for {@link #datfRaw()}
     */
    public Datf datf() {
        return Datf.get(datfRaw());
    }

    /**
     * Mifid II deferral flag DATF
     *
     * @return the value as it was sent
     */
    public char datfRaw() {
        return (char) (buffer.getByte(offset + DATF_OFFSET) & 0xFF);
    }

    /**
     * Mifid II deferral flag FULA
     *
     * @return the value, or null when the protocol declares none for {@link #fulaRaw()}
     */
    public Fula fula() {
        return Fula.get(fulaRaw());
    }

    /**
     * Mifid II deferral flag FULA
     *
     * @return the value as it was sent
     */
    public char fulaRaw() {
        return (char) (buffer.getByte(offset + FULA_OFFSET) & 0xFF);
    }

    /**
     * Mifid II deferral flag VOLO
     *
     * @return the value, or null when the protocol declares none for {@link #voloRaw()}
     */
    public Volo volo() {
        return Volo.get(voloRaw());
    }

    /**
     * Mifid II deferral flag VOLO
     *
     * @return the value as it was sent
     */
    public char voloRaw() {
        return (char) (buffer.getByte(offset + VOLO_OFFSET) & 0xFF);
    }

    /**
     * Mifid II deferral flag FULV
     *
     * @return the value, or null when the protocol declares none for {@link #fulvRaw()}
     */
    public Fulv fulv() {
        return Fulv.get(fulvRaw());
    }

    /**
     * Mifid II deferral flag FULV
     *
     * @return the value as it was sent
     */
    public char fulvRaw() {
        return (char) (buffer.getByte(offset + FULV_OFFSET) & 0xFF);
    }

    /**
     * Mifid II deferral flag FWAF
     *
     * @return the value, or null when the protocol declares none for {@link #fwafRaw()}
     */
    public Fwaf fwaf() {
        return Fwaf.get(fwafRaw());
    }

    /**
     * Mifid II deferral flag FWAF
     *
     * @return the value as it was sent
     */
    public char fwafRaw() {
        return (char) (buffer.getByte(offset + FWAF_OFFSET) & 0xFF);
    }

    /**
     * Mifid II deferral flag FULJ
     *
     * @return the value, or null when the protocol declares none for {@link #fuljRaw()}
     */
    public Fulj fulj() {
        return Fulj.get(fuljRaw());
    }

    /**
     * Mifid II deferral flag FULJ
     *
     * @return the value as it was sent
     */
    public char fuljRaw() {
        return (char) (buffer.getByte(offset + FULJ_OFFSET) & 0xFF);
    }

    /**
     * Mifid II deferral flag IDAF
     *
     * @return the value, or null when the protocol declares none for {@link #idafRaw()}
     */
    public Idaf idaf() {
        return Idaf.get(idafRaw());
    }

    /**
     * Mifid II deferral flag IDAF
     *
     * @return the value as it was sent
     */
    public char idafRaw() {
        return (char) (buffer.getByte(offset + IDAF_OFFSET) & 0xFF);
    }

    /**
     * Mifid II deferral flag VOLW
     *
     * @return the value, or null when the protocol declares none for {@link #volwRaw()}
     */
    public Volw volw() {
        return Volw.get(volwRaw());
    }

    /**
     * Mifid II deferral flag VOLW
     *
     * @return the value as it was sent
     */
    public char volwRaw() {
        return (char) (buffer.getByte(offset + VOLW_OFFSET) & 0xFF);
    }

    /**
     * Mifid II deferral flag COAF
     *
     * @return the value, or null when the protocol declares none for {@link #coafRaw()}
     */
    public Coaf coaf() {
        return Coaf.get(coafRaw());
    }

    /**
     * Mifid II deferral flag COAF
     *
     * @return the value as it was sent
     */
    public char coafRaw() {
        return (char) (buffer.getByte(offset + COAF_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reportStatus=").append(reportStatus());
        builder.append(", tradingDateAndTime=");
        Codec.appendText(builder, buffer, offset + TRADING_DATE_AND_TIME_OFFSET, 20);
        TradeIdIndicator tradeIdIndicator = tradeIdIndicator();
        if (tradeIdIndicator == null) {
            builder.append(", tradeIdIndicator=").append(tradeIdIndicatorRaw());
        }
        else {
            builder.append(", tradeIdIndicator=").append(tradeIdIndicator.name());
        }
        builder.append(", tradeId=").append(tradeId());
        builder.append(", venue=").append(venue());
        TransactionToBeCleared transactionToBeCleared = transactionToBeCleared();
        if (transactionToBeCleared == null) {
            builder.append(", transactionToBeCleared=").append(transactionToBeClearedRaw());
        }
        else {
            builder.append(", transactionToBeCleared=").append(transactionToBeCleared.name());
        }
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
        builder.append(", typeEmissionAllowance=").append(typeEmissionAllowance());
        builder.append(", otcPostTradeIndicator=");
        Codec.appendText(builder, buffer, offset + OTC_POST_TRADE_INDICATOR_OFFSET, 4);
        DeferralIndicator deferralIndicator = deferralIndicator();
        if (deferralIndicator == null) {
            builder.append(", deferralIndicator=").append(deferralIndicatorRaw());
        }
        else {
            builder.append(", deferralIndicator=").append(deferralIndicator.name());
        }
        Lmtf lmtf = lmtf();
        if (lmtf == null) {
            builder.append(", lmtf=").append(lmtfRaw());
        }
        else {
            builder.append(", lmtf=").append(lmtf.name());
        }
        Fulf fulf = fulf();
        if (fulf == null) {
            builder.append(", fulf=").append(fulfRaw());
        }
        else {
            builder.append(", fulf=").append(fulf.name());
        }
        Datf datf = datf();
        if (datf == null) {
            builder.append(", datf=").append(datfRaw());
        }
        else {
            builder.append(", datf=").append(datf.name());
        }
        Fula fula = fula();
        if (fula == null) {
            builder.append(", fula=").append(fulaRaw());
        }
        else {
            builder.append(", fula=").append(fula.name());
        }
        Volo volo = volo();
        if (volo == null) {
            builder.append(", volo=").append(voloRaw());
        }
        else {
            builder.append(", volo=").append(volo.name());
        }
        Fulv fulv = fulv();
        if (fulv == null) {
            builder.append(", fulv=").append(fulvRaw());
        }
        else {
            builder.append(", fulv=").append(fulv.name());
        }
        Fwaf fwaf = fwaf();
        if (fwaf == null) {
            builder.append(", fwaf=").append(fwafRaw());
        }
        else {
            builder.append(", fwaf=").append(fwaf.name());
        }
        Fulj fulj = fulj();
        if (fulj == null) {
            builder.append(", fulj=").append(fuljRaw());
        }
        else {
            builder.append(", fulj=").append(fulj.name());
        }
        Idaf idaf = idaf();
        if (idaf == null) {
            builder.append(", idaf=").append(idafRaw());
        }
        else {
            builder.append(", idaf=").append(idaf.name());
        }
        Volw volw = volw();
        if (volw == null) {
            builder.append(", volw=").append(volwRaw());
        }
        else {
            builder.append(", volw=").append(volw.name());
        }
        Coaf coaf = coaf();
        if (coaf == null) {
            builder.append(", coaf=").append(coafRaw());
        }
        else {
            builder.append(", coaf=").append(coaf.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
