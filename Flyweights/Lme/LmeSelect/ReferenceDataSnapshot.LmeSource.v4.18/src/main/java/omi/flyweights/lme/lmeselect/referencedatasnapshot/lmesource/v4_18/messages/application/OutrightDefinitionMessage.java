package omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.messages.application;

import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.enums.ContractType;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.enums.ExerciseStyle;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.enums.LotSizeType;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.enums.OptionType;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.enums.PromptType;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.enums.SettlementPricingMethod;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.enums.SettlementType;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.enums.UnderlyingType;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.types.Message;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.types.TextView;

/**
 * Represents the OutrightDefinitionMessage message from the ReferenceDataSnapshot protocol.
 *
 * <p>
 * Describes individual outright tradable instruments available from LMEsource.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OutrightDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Outright Definition Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 121;

    /**
     * Where {@link #tradingVenue()} starts, from the message's start.
     */
    public static final int TRADING_VENUE_OFFSET = 0;

    /**
     * Where {@link #tradableInstrumentId()} starts, from the message's start.
     */
    public static final int TRADABLE_INSTRUMENT_ID_OFFSET = 2;

    /**
     * Where {@link #mergedTradableInstrumentId()} starts, from the message's start.
     */
    public static final int MERGED_TRADABLE_INSTRUMENT_ID_OFFSET = 10;

    /**
     * Where {@link #linkedTradableInstrumentId()} starts, from the message's start.
     */
    public static final int LINKED_TRADABLE_INSTRUMENT_ID_OFFSET = 18;

    /**
     * Where {@link #productCode()} starts, from the message's start.
     */
    public static final int PRODUCT_CODE_OFFSET = 26;

    /**
     * Where {@link #contractType()} starts, from the message's start.
     */
    public static final int CONTRACT_TYPE_OFFSET = 28;

    /**
     * Where {@link #tradingCurrency()} starts, from the message's start.
     */
    public static final int TRADING_CURRENCY_OFFSET = 29;

    /**
     * Where {@link #contractCode()} starts, from the message's start.
     */
    public static final int CONTRACT_CODE_OFFSET = 32;

    /**
     * Where {@link #expiryDate()} starts, from the message's start.
     */
    public static final int EXPIRY_DATE_OFFSET = 44;

    /**
     * Where {@link #promptType()} starts, from the message's start.
     */
    public static final int PROMPT_TYPE_OFFSET = 48;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 49;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 57;

    /**
     * Where {@link #exerciseStyle()} starts, from the message's start.
     */
    public static final int EXERCISE_STYLE_OFFSET = 58;

    /**
     * Where {@link #promptDateLabel()} starts, from the message's start.
     */
    public static final int PROMPT_DATE_LABEL_OFFSET = 59;

    /**
     * Where {@link #priceCode()} starts, from the message's start.
     */
    public static final int PRICE_CODE_OFFSET = 65;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 67;

    /**
     * Where {@link #cfiCode()} starts, from the message's start.
     */
    public static final int CFI_CODE_OFFSET = 79;

    /**
     * Where {@link #marketCode()} starts, from the message's start.
     */
    public static final int MARKET_CODE_OFFSET = 85;

    /**
     * Where {@link #marketSegmentCode()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_CODE_OFFSET = 89;

    /**
     * Where {@link #tickSizeId()} starts, from the message's start.
     */
    public static final int TICK_SIZE_ID_OFFSET = 101;

    /**
     * Where {@link #lotSize()} starts, from the message's start.
     */
    public static final int LOT_SIZE_OFFSET = 105;

    /**
     * Where {@link #lotSizeType()} starts, from the message's start.
     */
    public static final int LOT_SIZE_TYPE_OFFSET = 113;

    /**
     * Where {@link #lastTradingDate()} starts, from the message's start.
     */
    public static final int LAST_TRADING_DATE_OFFSET = 114;

    /**
     * Where {@link #settlementType()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TYPE_OFFSET = 118;

    /**
     * Where {@link #settlementPricingMethod()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICING_METHOD_OFFSET = 119;

    /**
     * Where {@link #underlyingType()} starts, from the message's start.
     */
    public static final int UNDERLYING_TYPE_OFFSET = 120;

    private final TextView tradingVenueView = new TextView(2, (byte) ' ', false, true);

    private final TextView productCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView tradingCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView contractCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView promptDateLabelView = new TextView(6, (byte) ' ', false, true);

    private final TextView priceCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView cfiCodeView = new TextView(6, (byte) ' ', false, true);

    private final TextView marketCodeView = new TextView(4, (byte) ' ', false, true);

    private final TextView marketSegmentCodeView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OutrightDefinitionMessage() {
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
     * The id of the security for which trades in this tradable instrument are held.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradableInstrumentId() {
        return Codec.getLongLE(buffer, offset + TRADABLE_INSTRUMENT_ID_OFFSET);
    }

    /**
     * The TradableInstrumentID of the merged tradable instrument. Null means no merged tradable instrument.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mergedTradableInstrumentId() {
        return Codec.getLongLE(buffer, offset + MERGED_TRADABLE_INSTRUMENT_ID_OFFSET);
    }

    /**
     * The TradableInstrumentID of the linked tradable instrument.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long linkedTradableInstrumentId() {
        return Codec.getLongLE(buffer, offset + LINKED_TRADABLE_INSTRUMENT_ID_OFFSET);
    }

    /**
     * Product code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productCode() {
        return productCodeView.wrap(buffer, offset + PRODUCT_CODE_OFFSET);
    }

    /**
     * Product code.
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
     * A unique code to identify the contract.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contractCode() {
        return contractCodeView.wrap(buffer, offset + CONTRACT_CODE_OFFSET);
    }

    /**
     * The expiry date for this tradable instrument, as YYYYMMDD.
     *
     * @return the value
     */
    public long expiryDate() {
        return Codec.getIntLE(buffer, offset + EXPIRY_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies whether the prompt is single or a range.
     *
     * @return the value, or null when the protocol declares none for {@link #promptTypeRaw()}
     */
    public PromptType promptType() {
        return PromptType.get(promptTypeRaw());
    }

    /**
     * Identifies whether the prompt is single or a range.
     *
     * @return the value as it was sent
     */
    public char promptTypeRaw() {
        return (char) (buffer.getByte(offset + PROMPT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The strike price for this tradable instrument, in implicit six decimal place format. Null for futures.
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * For option tradable instruments, the type of option.
     *
     * @return the value, or null when the protocol declares none for {@link #optionTypeRaw()}
     */
    public OptionType optionType() {
        return OptionType.get(optionTypeRaw());
    }

    /**
     * For option tradable instruments, the type of option.
     *
     * @return the value as it was sent
     */
    public char optionTypeRaw() {
        return (char) (buffer.getByte(offset + OPTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Exercise Style. Null for futures.
     *
     * @return the value, or null when the protocol declares none for {@link #exerciseStyleRaw()}
     */
    public ExerciseStyle exerciseStyle() {
        return ExerciseStyle.get(exerciseStyleRaw());
    }

    /**
     * Exercise Style. Null for futures.
     *
     * @return the value as it was sent
     */
    public byte exerciseStyleRaw() {
        return buffer.getByte(offset + EXERCISE_STYLE_OFFSET);
    }

    /**
     * Prompt Date Label.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView promptDateLabel() {
        return promptDateLabelView.wrap(buffer, offset + PROMPT_DATE_LABEL_OFFSET);
    }

    /**
     * Prompt Date Label.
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
     * A code to represent the Trade at Reference or Trade at Settlement price code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceCode() {
        return priceCodeView.wrap(buffer, offset + PRICE_CODE_OFFSET);
    }

    /**
     * A code to represent the Trade at Reference or Trade at Settlement price code.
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
     * ISIN Code. Space if not applicable.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * The instrument classification code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cfiCode() {
        return cfiCodeView.wrap(buffer, offset + CFI_CODE_OFFSET);
    }

    /**
     * The instrument classification code.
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
     * A string identifier for the individual market segment to which the outright belongs.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketSegmentCode() {
        return marketSegmentCodeView.wrap(buffer, offset + MARKET_SEGMENT_CODE_OFFSET);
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
     * The lot size for this tradable instrument.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lotSize() {
        return Codec.getLongLE(buffer, offset + LOT_SIZE_OFFSET);
    }

    /**
     * Lot Size Type.
     *
     * @return the value, or null when the protocol declares none for {@link #lotSizeTypeRaw()}
     */
    public LotSizeType lotSizeType() {
        return LotSizeType.get(lotSizeTypeRaw());
    }

    /**
     * Lot Size Type.
     *
     * @return the value as it was sent
     */
    public char lotSizeTypeRaw() {
        return (char) (buffer.getByte(offset + LOT_SIZE_TYPE_OFFSET) & 0xFF);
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
     * Settlement Type.
     *
     * @return the value, or null when the protocol declares none for {@link #settlementTypeRaw()}
     */
    public SettlementType settlementType() {
        return SettlementType.get(settlementTypeRaw());
    }

    /**
     * Settlement Type.
     *
     * @return the value as it was sent
     */
    public char settlementTypeRaw() {
        return (char) (buffer.getByte(offset + SETTLEMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Settlement Pricing Method.
     *
     * @return the value, or null when the protocol declares none for {@link #settlementPricingMethodRaw()}
     */
    public SettlementPricingMethod settlementPricingMethod() {
        return SettlementPricingMethod.get(settlementPricingMethodRaw());
    }

    /**
     * Settlement Pricing Method.
     *
     * @return the value as it was sent
     */
    public char settlementPricingMethodRaw() {
        return (char) (buffer.getByte(offset + SETTLEMENT_PRICING_METHOD_OFFSET) & 0xFF);
    }

    /**
     * Underlying Type.
     *
     * @return the value, or null when the protocol declares none for {@link #underlyingTypeRaw()}
     */
    public UnderlyingType underlyingType() {
        return UnderlyingType.get(underlyingTypeRaw());
    }

    /**
     * Underlying Type.
     *
     * @return the value as it was sent
     */
    public char underlyingTypeRaw() {
        return (char) (buffer.getByte(offset + UNDERLYING_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradingVenue=").append(tradingVenue());
        builder.append(", tradableInstrumentId=").append(Long.toUnsignedString(tradableInstrumentId()));
        builder.append(", mergedTradableInstrumentId=").append(Long.toUnsignedString(mergedTradableInstrumentId()));
        builder.append(", linkedTradableInstrumentId=").append(Long.toUnsignedString(linkedTradableInstrumentId()));
        builder.append(", productCode=").append(productCode());
        ContractType contractType = contractType();
        if (contractType == null) {
            builder.append(", contractType=").append(contractTypeRaw());
        }
        else {
            builder.append(", contractType=").append(contractType.name());
        }
        builder.append(", tradingCurrency=").append(tradingCurrency());
        builder.append(", contractCode=").append(contractCode());
        builder.append(", expiryDate=").append(expiryDate());
        PromptType promptType = promptType();
        if (promptType == null) {
            builder.append(", promptType=").append(promptTypeRaw());
        }
        else {
            builder.append(", promptType=").append(promptType.name());
        }
        builder.append(", strikePrice=").append(strikePrice());
        OptionType optionType = optionType();
        if (optionType == null) {
            builder.append(", optionType=").append(optionTypeRaw());
        }
        else {
            builder.append(", optionType=").append(optionType.name());
        }
        ExerciseStyle exerciseStyle = exerciseStyle();
        if (exerciseStyle == null) {
            builder.append(", exerciseStyle=").append(exerciseStyleRaw());
        }
        else {
            builder.append(", exerciseStyle=").append(exerciseStyle.name());
        }
        builder.append(", promptDateLabel=").append(promptDateLabel());
        builder.append(", priceCode=").append(priceCode());
        builder.append(", isin=").append(isin());
        builder.append(", cfiCode=").append(cfiCode());
        builder.append(", marketCode=").append(marketCode());
        builder.append(", marketSegmentCode=").append(marketSegmentCode());
        builder.append(", tickSizeId=").append(tickSizeId());
        builder.append(", lotSize=").append(Long.toUnsignedString(lotSize()));
        LotSizeType lotSizeType = lotSizeType();
        if (lotSizeType == null) {
            builder.append(", lotSizeType=").append(lotSizeTypeRaw());
        }
        else {
            builder.append(", lotSizeType=").append(lotSizeType.name());
        }
        builder.append(", lastTradingDate=").append(lastTradingDate());
        SettlementType settlementType = settlementType();
        if (settlementType == null) {
            builder.append(", settlementType=").append(settlementTypeRaw());
        }
        else {
            builder.append(", settlementType=").append(settlementType.name());
        }
        SettlementPricingMethod settlementPricingMethod = settlementPricingMethod();
        if (settlementPricingMethod == null) {
            builder.append(", settlementPricingMethod=").append(settlementPricingMethodRaw());
        }
        else {
            builder.append(", settlementPricingMethod=").append(settlementPricingMethod.name());
        }
        UnderlyingType underlyingType = underlyingType();
        if (underlyingType == null) {
            builder.append(", underlyingType=").append(underlyingTypeRaw());
        }
        else {
            builder.append(", underlyingType=").append(underlyingType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
