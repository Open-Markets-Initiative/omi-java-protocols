package omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.messages.application;

import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.enums.ContractPriceType;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.enums.ContractType;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.enums.ExerciseStyle;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.enums.LotSizeType;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.enums.SettlementPricingMethod;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.enums.SettlementType;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.enums.UnderlyingType;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.types.Message;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.types.TextView;

/**
 * Represents the ContractDefinitionMessage message from the ReferenceDataSnapshot protocol.
 *
 * <p>
 * Published for a new contract prior to its first trading date, to enable participants to configure risk management parameters before the contract becomes tradable.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ContractDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Contract Definition Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 134;

    /**
     * Where {@link #tradingVenue()} starts, from the message's start.
     */
    public static final int TRADING_VENUE_OFFSET = 0;

    /**
     * Where {@link #contractCode()} starts, from the message's start.
     */
    public static final int CONTRACT_CODE_OFFSET = 2;

    /**
     * Where {@link #nameField()} starts, from the message's start.
     */
    public static final int NAME_OFFSET = 14;

    /**
     * Where {@link #contractType()} starts, from the message's start.
     */
    public static final int CONTRACT_TYPE_OFFSET = 78;

    /**
     * Where {@link #productCode()} starts, from the message's start.
     */
    public static final int PRODUCT_CODE_OFFSET = 79;

    /**
     * Where {@link #underlyingType()} starts, from the message's start.
     */
    public static final int UNDERLYING_TYPE_OFFSET = 81;

    /**
     * Where {@link #underlyingContractCode()} starts, from the message's start.
     */
    public static final int UNDERLYING_CONTRACT_CODE_OFFSET = 82;

    /**
     * Where {@link #tradingCurrency()} starts, from the message's start.
     */
    public static final int TRADING_CURRENCY_OFFSET = 94;

    /**
     * Where {@link #settlementType()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TYPE_OFFSET = 97;

    /**
     * Where {@link #settlementPricingMethod()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICING_METHOD_OFFSET = 98;

    /**
     * Where {@link #exerciseStyle()} starts, from the message's start.
     */
    public static final int EXERCISE_STYLE_OFFSET = 99;

    /**
     * Where {@link #lotUnit()} starts, from the message's start.
     */
    public static final int LOT_UNIT_OFFSET = 100;

    /**
     * Where {@link #lotSize()} starts, from the message's start.
     */
    public static final int LOT_SIZE_OFFSET = 120;

    /**
     * Where {@link #lotSizeType()} starts, from the message's start.
     */
    public static final int LOT_SIZE_TYPE_OFFSET = 128;

    /**
     * Where {@link #contractPriceType()} starts, from the message's start.
     */
    public static final int CONTRACT_PRICE_TYPE_OFFSET = 129;

    /**
     * Where {@link #firstTradingDate()} starts, from the message's start.
     */
    public static final int FIRST_TRADING_DATE_OFFSET = 130;

    private final TextView tradingVenueView = new TextView(2, (byte) ' ', false, true);

    private final TextView contractCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView nameFieldView = new TextView(64, (byte) ' ', false, true);

    private final TextView productCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView underlyingContractCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView tradingCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView lotUnitView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ContractDefinitionMessage() {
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
     * Name of the contract.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nameField() {
        return nameFieldView.wrap(buffer, offset + NAME_OFFSET);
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

    /**
     * Reference to the underlying contract.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingContractCode() {
        return underlyingContractCodeView.wrap(buffer, offset + UNDERLYING_CONTRACT_CODE_OFFSET);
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
     * Lot Unit.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView lotUnit() {
        return lotUnitView.wrap(buffer, offset + LOT_UNIT_OFFSET);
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
     * Price for futures, premium or volatility for options. The specification names this field PriceType; it is qualified here because the Reference Price message gives a PriceType of its own carrying a different set of values.
     *
     * @return the value, or null when the protocol declares none for {@link #contractPriceTypeRaw()}
     */
    public ContractPriceType contractPriceType() {
        return ContractPriceType.get(contractPriceTypeRaw());
    }

    /**
     * Price for futures, premium or volatility for options. The specification names this field PriceType; it is qualified here because the Reference Price message gives a PriceType of its own carrying a different set of values.
     *
     * @return the value as it was sent
     */
    public char contractPriceTypeRaw() {
        return (char) (buffer.getByte(offset + CONTRACT_PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * First Trading Date, as YYYYMMDD.
     *
     * @return the value
     */
    public long firstTradingDate() {
        return Codec.getIntLE(buffer, offset + FIRST_TRADING_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradingVenue=").append(tradingVenue());
        builder.append(", contractCode=").append(contractCode());
        builder.append(", nameField=").append(nameField());
        ContractType contractType = contractType();
        if (contractType == null) {
            builder.append(", contractType=").append(contractTypeRaw());
        }
        else {
            builder.append(", contractType=").append(contractType.name());
        }
        builder.append(", productCode=").append(productCode());
        UnderlyingType underlyingType = underlyingType();
        if (underlyingType == null) {
            builder.append(", underlyingType=").append(underlyingTypeRaw());
        }
        else {
            builder.append(", underlyingType=").append(underlyingType.name());
        }
        builder.append(", underlyingContractCode=").append(underlyingContractCode());
        builder.append(", tradingCurrency=").append(tradingCurrency());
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
        ExerciseStyle exerciseStyle = exerciseStyle();
        if (exerciseStyle == null) {
            builder.append(", exerciseStyle=").append(exerciseStyleRaw());
        }
        else {
            builder.append(", exerciseStyle=").append(exerciseStyle.name());
        }
        builder.append(", lotUnit=").append(lotUnit());
        builder.append(", lotSize=").append(Long.toUnsignedString(lotSize()));
        LotSizeType lotSizeType = lotSizeType();
        if (lotSizeType == null) {
            builder.append(", lotSizeType=").append(lotSizeTypeRaw());
        }
        else {
            builder.append(", lotSizeType=").append(lotSizeType.name());
        }
        ContractPriceType contractPriceType = contractPriceType();
        if (contractPriceType == null) {
            builder.append(", contractPriceType=").append(contractPriceTypeRaw());
        }
        else {
            builder.append(", contractPriceType=").append(contractPriceType.name());
        }
        builder.append(", firstTradingDate=").append(firstTradingDate());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
