package omi.flyweights.lme.lmeselect.nonelectronicrefdatasnapshot.lmesource.v4_18.messages.application;

import omi.flyweights.lme.lmeselect.nonelectronicrefdatasnapshot.lmesource.v4_18.enums.ContractType;
import omi.flyweights.lme.lmeselect.nonelectronicrefdatasnapshot.lmesource.v4_18.enums.InstrumentType;
import omi.flyweights.lme.lmeselect.nonelectronicrefdatasnapshot.lmesource.v4_18.enums.OptionType;
import omi.flyweights.lme.lmeselect.nonelectronicrefdatasnapshot.lmesource.v4_18.enums.PromptType;
import omi.flyweights.lme.lmeselect.nonelectronicrefdatasnapshot.lmesource.v4_18.enums.TradeAtReference;
import omi.flyweights.lme.lmeselect.nonelectronicrefdatasnapshot.lmesource.v4_18.groups.DefinitionLegsEntry;
import omi.flyweights.lme.lmeselect.nonelectronicrefdatasnapshot.lmesource.v4_18.groups.DefinitionLegsList;
import omi.flyweights.lme.lmeselect.nonelectronicrefdatasnapshot.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.nonelectronicrefdatasnapshot.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.nonelectronicrefdatasnapshot.lmesource.v4_18.types.Message;
import omi.flyweights.lme.lmeselect.nonelectronicrefdatasnapshot.lmesource.v4_18.types.TextView;

/**
 * Represents the TradableInstrumentDefinitionMessage message from the NonElectronicRefDataSnapshot protocol.
 *
 * <p>
 * Describes an individual outright, strategy or Trade at Reference tradable instrument on the Ring or Inter Office venue. An option tradable instrument is published only once on the day of creation and is published at the start of day on the next business day.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradableInstrumentDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Tradable Instrument Definition Message";

    /**
     * The least length of the message in bytes, with no Definition Legs entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 134;

    /**
     * Where {@link #tradableInstrumentId()} starts, from the message's start.
     */
    public static final int TRADABLE_INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 8;

    /**
     * Where {@link #tradingVenue()} starts, from the message's start.
     */
    public static final int TRADING_VENUE_OFFSET = 16;

    /**
     * Where {@link #businessDaysToExpiry()} starts, from the message's start.
     */
    public static final int BUSINESS_DAYS_TO_EXPIRY_OFFSET = 18;

    /**
     * Where {@link #lastTradingDate()} starts, from the message's start.
     */
    public static final int LAST_TRADING_DATE_OFFSET = 22;

    /**
     * Where {@link #tickSizeId()} starts, from the message's start.
     */
    public static final int TICK_SIZE_ID_OFFSET = 26;

    /**
     * Where {@link #contractCode()} starts, from the message's start.
     */
    public static final int CONTRACT_CODE_OFFSET = 30;

    /**
     * Where {@link #contractType()} starts, from the message's start.
     */
    public static final int CONTRACT_TYPE_OFFSET = 42;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 43;

    /**
     * Where {@link #tradingCurrency()} starts, from the message's start.
     */
    public static final int TRADING_CURRENCY_OFFSET = 44;

    /**
     * Where {@link #marketCode()} starts, from the message's start.
     */
    public static final int MARKET_CODE_OFFSET = 47;

    /**
     * Where {@link #marketSegmentCode()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_CODE_OFFSET = 51;

    /**
     * Where {@link #productCode()} starts, from the message's start.
     */
    public static final int PRODUCT_CODE_OFFSET = 63;

    /**
     * Where {@link #underlyingTradableInstrumentId()} starts, from the message's start.
     */
    public static final int UNDERLYING_TRADABLE_INSTRUMENT_ID_OFFSET = 65;

    /**
     * Where {@link #settlementDate()} starts, from the message's start.
     */
    public static final int SETTLEMENT_DATE_OFFSET = 73;

    /**
     * Where {@link #expiryDate()} starts, from the message's start.
     */
    public static final int EXPIRY_DATE_OFFSET = 77;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 81;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 82;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #cfiCode()} starts, from the message's start.
     */
    public static final int CFI_CODE_OFFSET = 90;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 96;

    /**
     * Where {@link #tradeAtReference()} starts, from the message's start.
     */
    public static final int TRADE_AT_REFERENCE_OFFSET = 108;

    /**
     * Where {@link #priceCode()} starts, from the message's start.
     */
    public static final int PRICE_CODE_OFFSET = 109;

    /**
     * Where {@link #promptDateLabel()} starts, from the message's start.
     */
    public static final int PROMPT_DATE_LABEL_OFFSET = 111;

    /**
     * Where {@link #promptType()} starts, from the message's start.
     */
    public static final int PROMPT_TYPE_OFFSET = 117;

    /**
     * Where {@link #optionStrikeRelativePosition()} starts, from the message's start.
     */
    public static final int OPTION_STRIKE_RELATIVE_POSITION_OFFSET = 118;

    /**
     * Where {@link #strategyTypeCode()} starts, from the message's start.
     */
    public static final int STRATEGY_TYPE_CODE_OFFSET = 122;

    /**
     * Where {@link #remainingRecords()} starts, from the message's start.
     */
    public static final int REMAINING_RECORDS_OFFSET = 126;

    /**
     * Where {@link #recordCount()} starts, from the message's start.
     */
    public static final int RECORD_COUNT_OFFSET = 128;

    /**
     * Where {@link #strategyLegCount()} starts, from the message's start.
     */
    public static final int STRATEGY_LEG_COUNT_OFFSET = 130;

    /**
     * Where {@link #definitionLegs()} starts, from the message's start.
     */
    public static final int DEFINITION_LEGS_OFFSET = 134;

    private final TextView tradingVenueView = new TextView(2, (byte) ' ', false, true);

    private final TextView contractCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView tradingCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView marketCodeView = new TextView(4, (byte) ' ', false, true);

    private final TextView marketSegmentCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView productCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView cfiCodeView = new TextView(6, (byte) ' ', false, true);

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView priceCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView promptDateLabelView = new TextView(6, (byte) ' ', false, true);

    private final DefinitionLegsList definitionLegsList = new DefinitionLegsList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradableInstrumentDefinitionMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Definition Legs entries as {@link #recordCount()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = DEFINITION_LEGS_OFFSET + (long) recordCount() * DefinitionLegsEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Tradable instrument ID.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradableInstrumentId() {
        return Codec.getLongLE(buffer, offset + TRADABLE_INSTRUMENT_ID_OFFSET);
    }

    /**
     * Unique Instrument Identifier.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long instrumentId() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * Trading venue.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingVenue() {
        return tradingVenueView.wrap(buffer, offset + TRADING_VENUE_OFFSET);
    }

    /**
     * Trading venue.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingVenueRaw() {
        return (Codec.getShortBE(buffer, offset + TRADING_VENUE_OFFSET) & 0xFFFFL);
    }

    /**
     * Numeric indicator of the number of Business Days to Expiry used as a measure of how far the instrument is down the curve. Null if Contract Type is Option.
     *
     * @return the value
     */
    public long businessDaysToExpiry() {
        return Codec.getIntLE(buffer, offset + BUSINESS_DAYS_TO_EXPIRY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Last Trading Date, as YYYYMMDD.
     *
     * @return the value
     */
    public long lastTradingDate() {
        return Codec.getIntLE(buffer, offset + LAST_TRADING_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Tick Size ID.
     *
     * @return the value
     */
    public long tickSizeId() {
        return Codec.getIntLE(buffer, offset + TICK_SIZE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Contract to which the instrument belongs.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contractCode() {
        return contractCodeView.wrap(buffer, offset + CONTRACT_CODE_OFFSET);
    }

    /**
     * Constant contract type.
     *
     * @return the value, or null when the protocol declares none for {@link #contractTypeRaw()}
     */
    public ContractType contractType() {
        return ContractType.get(contractTypeRaw());
    }

    /**
     * Constant contract type.
     *
     * @return the value as it was sent
     */
    public char contractTypeRaw() {
        return (char) (buffer.getByte(offset + CONTRACT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Instrument Type.
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentTypeRaw()}
     */
    public InstrumentType instrumentType() {
        return InstrumentType.get(instrumentTypeRaw());
    }

    /**
     * Instrument Type.
     *
     * @return the value as it was sent
     */
    public char instrumentTypeRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The currency code according to ISO 4217.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingCurrency() {
        return tradingCurrencyView.wrap(buffer, offset + TRADING_CURRENCY_OFFSET);
    }

    /**
     * The currency code according to ISO 4217.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + TRADING_CURRENCY_OFFSET);
    }

    /**
     * Market Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketCode() {
        return marketCodeView.wrap(buffer, offset + MARKET_CODE_OFFSET);
    }

    /**
     * Market Code.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketCodeRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_CODE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * A string identifier for the individual market segment to which the tradable instrument belongs.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketSegmentCode() {
        return marketSegmentCodeView.wrap(buffer, offset + MARKET_SEGMENT_CODE_OFFSET);
    }

    /**
     * Product code. This identifies the metal.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productCode() {
        return productCodeView.wrap(buffer, offset + PRODUCT_CODE_OFFSET);
    }

    /**
     * Product code. This identifies the metal.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long productCodeRaw() {
        return (Codec.getShortBE(buffer, offset + PRODUCT_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Underlying Tradable Instrument ID. Null when no underlying Tradable Instrument exists or the Tradable Instrument is a strategy.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long underlyingTradableInstrumentId() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_TRADABLE_INSTRUMENT_ID_OFFSET);
    }

    /**
     * Settlement Date, as YYYYMMDD. Null for a rolling prompt or strategy.
     *
     * @return the value
     */
    public long settlementDate() {
        return Codec.getIntLE(buffer, offset + SETTLEMENT_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Expiry date, as YYYYMMDD.
     *
     * @return the value
     */
    public long expiryDate() {
        return Codec.getIntLE(buffer, offset + EXPIRY_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Call or Put. Space if Contract Type is Future.
     *
     * @return the value, or null when the protocol declares none for {@link #optionTypeRaw()}
     */
    public OptionType optionType() {
        return OptionType.get(optionTypeRaw());
    }

    /**
     * Call or Put. Space if Contract Type is Future.
     *
     * @return the value as it was sent
     */
    public char optionTypeRaw() {
        return (char) (buffer.getByte(offset + OPTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Option Exercise Price, in implicit six decimal place format. Null for futures.
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * The instrument classification according to ISO 10962.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cfiCode() {
        return cfiCodeView.wrap(buffer, offset + CFI_CODE_OFFSET);
    }

    /**
     * The instrument classification according to ISO 10962.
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
     * ISIN Code. Not applicable if the Instrument belongs to an algorithmic test contract.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * A flag to indicate that the instrument is a TaS or TaR type.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeAtReferenceRaw()}
     */
    public TradeAtReference tradeAtReference() {
        return TradeAtReference.get(tradeAtReferenceRaw());
    }

    /**
     * A flag to indicate that the instrument is a TaS or TaR type.
     *
     * @return the value as it was sent
     */
    public short tradeAtReferenceRaw() {
        return (short) (buffer.getByte(offset + TRADE_AT_REFERENCE_OFFSET) & 0xFF);
    }

    /**
     * The price code that specifies the type of TaS or TaR instrument. Not applicable for non Trade at Reference tradable instruments.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceCode() {
        return priceCodeView.wrap(buffer, offset + PRICE_CODE_OFFSET);
    }

    /**
     * The price code that specifies the type of TaS or TaR instrument. Not applicable for non Trade at Reference tradable instruments.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long priceCodeRaw() {
        return (Codec.getShortBE(buffer, offset + PRICE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Prompt Date Label. Not applicable for a strategy.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView promptDateLabel() {
        return promptDateLabelView.wrap(buffer, offset + PROMPT_DATE_LABEL_OFFSET);
    }

    /**
     * Prompt Date Label. Not applicable for a strategy.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long promptDateLabelRaw() {
        return Codec.getUnsigned6BE(buffer, offset + PROMPT_DATE_LABEL_OFFSET);
    }

    /**
     * Identifies whether the prompt is a single or a rolling prompt. Not applicable for a strategy.
     *
     * @return the value, or null when the protocol declares none for {@link #promptTypeRaw()}
     */
    public PromptType promptType() {
        return PromptType.get(promptTypeRaw());
    }

    /**
     * Identifies whether the prompt is a single or a rolling prompt. Not applicable for a strategy.
     *
     * @return the value as it was sent
     */
    public char promptTypeRaw() {
        return (char) (buffer.getByte(offset + PROMPT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * ATM Strike is zero, ITM relative positions are positive and OTM positions are negative. Null if Contract Type is Future or Instrument Type is Strategy.
     *
     * @return the value
     */
    public long optionStrikeRelativePosition() {
        return Codec.getIntLE(buffer, offset + OPTION_STRIKE_RELATIVE_POSITION_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Strategy Type. Null for an outright.
     *
     * @return the value
     */
    public long strategyTypeCode() {
        return Codec.getIntLE(buffer, offset + STRATEGY_TYPE_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of remaining records to be published. When the value of RemainingRecords equals RecordCount this is the last message.
     *
     * @return the value
     */
    public int remainingRecords() {
        return Codec.getShortLE(buffer, offset + REMAINING_RECORDS_OFFSET) & 0xFFFF;
    }

    /**
     * The number of records in this message.
     *
     * @return the value
     */
    public int recordCount() {
        return Codec.getShortLE(buffer, offset + RECORD_COUNT_OFFSET) & 0xFFFF;
    }

    /**
     * Number of strategy legs.
     *
     * @return the value
     */
    public long strategyLegCount() {
        return Codec.getIntLE(buffer, offset + STRATEGY_LEG_COUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * One strategy leg record of a tradable instrument definition, counted by RecordCount rather than by StrategyLegCount: the specification's length formula gives the repeat as the value of Record Count, StrategyLegCount being the number of legs the whole strategy has
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #recordCount()} counts
     */
    public DefinitionLegsList definitionLegs() {
        return definitionLegsList.wrap(buffer, offset + DEFINITION_LEGS_OFFSET, recordCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradableInstrumentId=").append(Long.toUnsignedString(tradableInstrumentId()));
        builder.append(", instrumentId=").append(Long.toUnsignedString(instrumentId()));
        builder.append(", tradingVenue=").append(tradingVenue());
        builder.append(", businessDaysToExpiry=").append(businessDaysToExpiry());
        builder.append(", lastTradingDate=").append(lastTradingDate());
        builder.append(", tickSizeId=").append(tickSizeId());
        builder.append(", contractCode=").append(contractCode());
        ContractType contractType = contractType();
        if (contractType == null) {
            builder.append(", contractType=").append(contractTypeRaw());
        }
        else {
            builder.append(", contractType=").append(contractType.name());
        }
        InstrumentType instrumentType = instrumentType();
        if (instrumentType == null) {
            builder.append(", instrumentType=").append(instrumentTypeRaw());
        }
        else {
            builder.append(", instrumentType=").append(instrumentType.name());
        }
        builder.append(", tradingCurrency=").append(tradingCurrency());
        builder.append(", marketCode=").append(marketCode());
        builder.append(", marketSegmentCode=").append(marketSegmentCode());
        builder.append(", productCode=").append(productCode());
        builder.append(", underlyingTradableInstrumentId=").append(Long.toUnsignedString(underlyingTradableInstrumentId()));
        builder.append(", settlementDate=").append(settlementDate());
        builder.append(", expiryDate=").append(expiryDate());
        OptionType optionType = optionType();
        if (optionType == null) {
            builder.append(", optionType=").append(optionTypeRaw());
        }
        else {
            builder.append(", optionType=").append(optionType.name());
        }
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", cfiCode=").append(cfiCode());
        builder.append(", isin=").append(isin());
        TradeAtReference tradeAtReference = tradeAtReference();
        if (tradeAtReference == null) {
            builder.append(", tradeAtReference=").append(tradeAtReferenceRaw());
        }
        else {
            builder.append(", tradeAtReference=").append(tradeAtReference.name());
        }
        builder.append(", priceCode=").append(priceCode());
        builder.append(", promptDateLabel=").append(promptDateLabel());
        PromptType promptType = promptType();
        if (promptType == null) {
            builder.append(", promptType=").append(promptTypeRaw());
        }
        else {
            builder.append(", promptType=").append(promptType.name());
        }
        builder.append(", optionStrikeRelativePosition=").append(optionStrikeRelativePosition());
        builder.append(", strategyTypeCode=").append(strategyTypeCode());
        builder.append(", remainingRecords=").append(remainingRecords());
        builder.append(", recordCount=").append(recordCount());
        builder.append(", strategyLegCount=").append(strategyLegCount());
        builder.append(", definitionLegs=[");
        DefinitionLegsList entries = definitionLegs();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
