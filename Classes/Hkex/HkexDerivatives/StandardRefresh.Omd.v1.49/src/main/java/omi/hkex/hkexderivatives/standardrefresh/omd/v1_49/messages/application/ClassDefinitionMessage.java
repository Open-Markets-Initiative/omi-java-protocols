package omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.BaseCurrencyField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.CommodityCodeField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.ContractSizeField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.CountryField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.DecimalInContractSizeField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.DecimalInPremiumField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.DecimalInStrikePriceField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.EffectiveTomorrowField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.InstrumentClassIdField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.InstrumentClassNameField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.InstrumentGroupField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.IsFractionsField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.MarketField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.ModifierField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.PremiumUnit4PriceField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.PriceQuotationFactorField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.RankingTypeField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.SettlementCurrencyIdField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.TickStepSizeField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.TradableField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.types.Field;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.types.Message;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.types.PrintOptions;

/**
 * Represents the ClassDefinitionMessage message from the StandardRefresh protocol.
 *
 * <p>Describes individual instrument classes available from the OMD-D system</p>
 */
public final class ClassDefinitionMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 114;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Class Definition Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 6, 2, 113, 1 };

    /**
     * Country Identifier
     */
    private final CountryField country = new CountryField();

    /**
     * Market Code
     */
    private final MarketField market = new MarketField();

    /**
     * Instrument Group This field
     */
    private final InstrumentGroupField instrumentGroup = new InstrumentGroupField();

    /**
     * Expiration date modified
     */
    private final ModifierField modifier = new ModifierField();

    /**
     * Numerical identifier of the Underlying This
     */
    private final CommodityCodeField commodityCode = new CommodityCodeField();

    /**
     * Implies the contracted value
     */
    private final PriceQuotationFactorField priceQuotationFactor = new PriceQuotationFactorField();

    /**
     * Number of Underlying
     */
    private final ContractSizeField contractSize = new ContractSizeField();

    /**
     * Number of implicit decimals
     */
    private final DecimalInStrikePriceField decimalInStrikePrice = new DecimalInStrikePriceField();

    /**
     * in the Contract Size and the
     */
    private final DecimalInContractSizeField decimalInContractSize = new DecimalInContractSizeField();

    /**
     * The number of decimals
     */
    private final DecimalInPremiumField decimalInPremium = new DecimalInPremiumField();

    /**
     * This identifies how the instrument is ranked
     */
    private final RankingTypeField rankingType = new RankingTypeField();

    /**
     * Defines if the instrument is a
     */
    private final TradableField tradable = new TradableField();

    /**
     * The premium unit that describes the price unit in the order
     */
    private final PremiumUnit4PriceField premiumUnit4Price = new PremiumUnit4PriceField();

    /**
     * underlying The representation of the
     */
    private final BaseCurrencyField baseCurrency = new BaseCurrencyField();

    /**
     * The ASCII representation of
     */
    private final InstrumentClassIdField instrumentClassId = new InstrumentClassIdField();

    /**
     * The full ASCII representation
     */
    private final InstrumentClassNameField instrumentClassName = new InstrumentClassNameField();

    /**
     * Is the premium internally
     */
    private final IsFractionsField isFractions = new IsFractionsField();

    /**
     * Full descriptive name of the
     */
    private final SettlementCurrencyIdField settlementCurrencyId = new SettlementCurrencyIdField();

    /**
     * This declaration is for series to be traded the
     */
    private final EffectiveTomorrowField effectiveTomorrow = new EffectiveTomorrowField();

    /**
     * Minimum Fluctuation of the
     */
    private final TickStepSizeField tickStepSize = new TickStepSizeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(country, market, instrumentGroup, modifier, commodityCode, priceQuotationFactor, contractSize, decimalInStrikePrice, decimalInContractSize, decimalInPremium, rankingType, tradable, premiumUnit4Price, baseCurrency, instrumentClassId, instrumentClassName, isFractions, settlementCurrencyId, effectiveTomorrow, tickStepSize);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Country Identifier
     *
     * @return the Country field
     */
    public CountryField country() {
        return country;
    }

    /**
     * Market Code
     *
     * @return the Market field
     */
    public MarketField market() {
        return market;
    }

    /**
     * Instrument Group This field
     *
     * @return the InstrumentGroup field
     */
    public InstrumentGroupField instrumentGroup() {
        return instrumentGroup;
    }

    /**
     * Expiration date modified
     *
     * @return the Modifier field
     */
    public ModifierField modifier() {
        return modifier;
    }

    /**
     * Numerical identifier of the Underlying This
     *
     * @return the CommodityCode field
     */
    public CommodityCodeField commodityCode() {
        return commodityCode;
    }

    /**
     * Implies the contracted value
     *
     * @return the PriceQuotationFactor field
     */
    public PriceQuotationFactorField priceQuotationFactor() {
        return priceQuotationFactor;
    }

    /**
     * Number of Underlying
     *
     * @return the ContractSize field
     */
    public ContractSizeField contractSize() {
        return contractSize;
    }

    /**
     * Number of implicit decimals
     *
     * @return the DecimalInStrikePrice field
     */
    public DecimalInStrikePriceField decimalInStrikePrice() {
        return decimalInStrikePrice;
    }

    /**
     * in the Contract Size and the
     *
     * @return the DecimalInContractSize field
     */
    public DecimalInContractSizeField decimalInContractSize() {
        return decimalInContractSize;
    }

    /**
     * The number of decimals
     *
     * @return the DecimalInPremium field
     */
    public DecimalInPremiumField decimalInPremium() {
        return decimalInPremium;
    }

    /**
     * This identifies how the instrument is ranked
     *
     * @return the RankingType field
     */
    public RankingTypeField rankingType() {
        return rankingType;
    }

    /**
     * Defines if the instrument is a
     *
     * @return the Tradable field
     */
    public TradableField tradable() {
        return tradable;
    }

    /**
     * The premium unit that describes the price unit in the order
     *
     * @return the PremiumUnit4Price field
     */
    public PremiumUnit4PriceField premiumUnit4Price() {
        return premiumUnit4Price;
    }

    /**
     * underlying The representation of the
     *
     * @return the BaseCurrency field
     */
    public BaseCurrencyField baseCurrency() {
        return baseCurrency;
    }

    /**
     * The ASCII representation of
     *
     * @return the InstrumentClassId field
     */
    public InstrumentClassIdField instrumentClassId() {
        return instrumentClassId;
    }

    /**
     * The full ASCII representation
     *
     * @return the InstrumentClassName field
     */
    public InstrumentClassNameField instrumentClassName() {
        return instrumentClassName;
    }

    /**
     * Is the premium internally
     *
     * @return the IsFractions field
     */
    public IsFractionsField isFractions() {
        return isFractions;
    }

    /**
     * Full descriptive name of the
     *
     * @return the SettlementCurrencyId field
     */
    public SettlementCurrencyIdField settlementCurrencyId() {
        return settlementCurrencyId;
    }

    /**
     * This declaration is for series to be traded the
     *
     * @return the EffectiveTomorrow field
     */
    public EffectiveTomorrowField effectiveTomorrow() {
        return effectiveTomorrow;
    }

    /**
     * Minimum Fluctuation of the
     *
     * @return the TickStepSize field
     */
    public TickStepSizeField tickStepSize() {
        return tickStepSize;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return PADDING.clone();
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!country.parse(data, cursor)) {
            return false;
        }
        cursor += CountryField.BYTE_LENGTH;
        if (!market.parse(data, cursor)) {
            return false;
        }
        cursor += MarketField.BYTE_LENGTH;
        if (!instrumentGroup.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentGroupField.BYTE_LENGTH;
        if (!modifier.parse(data, cursor)) {
            return false;
        }
        cursor += ModifierField.BYTE_LENGTH;
        if (!commodityCode.parse(data, cursor)) {
            return false;
        }
        cursor += CommodityCodeField.BYTE_LENGTH;
        cursor += 2; // padding
        if (!priceQuotationFactor.parse(data, cursor)) {
            return false;
        }
        cursor += PriceQuotationFactorField.BYTE_LENGTH;
        if (!contractSize.parse(data, cursor)) {
            return false;
        }
        cursor += ContractSizeField.BYTE_LENGTH;
        if (!decimalInStrikePrice.parse(data, cursor)) {
            return false;
        }
        cursor += DecimalInStrikePriceField.BYTE_LENGTH;
        if (!decimalInContractSize.parse(data, cursor)) {
            return false;
        }
        cursor += DecimalInContractSizeField.BYTE_LENGTH;
        if (!decimalInPremium.parse(data, cursor)) {
            return false;
        }
        cursor += DecimalInPremiumField.BYTE_LENGTH;
        if (!rankingType.parse(data, cursor)) {
            return false;
        }
        cursor += RankingTypeField.BYTE_LENGTH;
        if (!tradable.parse(data, cursor)) {
            return false;
        }
        cursor += TradableField.BYTE_LENGTH;
        if (!premiumUnit4Price.parse(data, cursor)) {
            return false;
        }
        cursor += PremiumUnit4PriceField.BYTE_LENGTH;
        if (!baseCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += BaseCurrencyField.BYTE_LENGTH;
        if (!instrumentClassId.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentClassIdField.BYTE_LENGTH;
        if (!instrumentClassName.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentClassNameField.BYTE_LENGTH;
        if (!isFractions.parse(data, cursor)) {
            return false;
        }
        cursor += IsFractionsField.BYTE_LENGTH;
        if (!settlementCurrencyId.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementCurrencyIdField.BYTE_LENGTH;
        if (!effectiveTomorrow.parse(data, cursor)) {
            return false;
        }
        cursor += EffectiveTomorrowField.BYTE_LENGTH;
        if (!tickStepSize.parse(data, cursor)) {
            return false;
        }
        cursor += TickStepSizeField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = country.encode(data, cursor);
        cursor = market.encode(data, cursor);
        cursor = instrumentGroup.encode(data, cursor);
        cursor = modifier.encode(data, cursor);
        cursor = commodityCode.encode(data, cursor);
        if (buffer != null && buffer.length >= 8) {
            System.arraycopy(buffer, 6, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
        cursor = priceQuotationFactor.encode(data, cursor);
        cursor = contractSize.encode(data, cursor);
        cursor = decimalInStrikePrice.encode(data, cursor);
        cursor = decimalInContractSize.encode(data, cursor);
        cursor = decimalInPremium.encode(data, cursor);
        cursor = rankingType.encode(data, cursor);
        cursor = tradable.encode(data, cursor);
        cursor = premiumUnit4Price.encode(data, cursor);
        cursor = baseCurrency.encode(data, cursor);
        cursor = instrumentClassId.encode(data, cursor);
        cursor = instrumentClassName.encode(data, cursor);
        cursor = isFractions.encode(data, cursor);
        cursor = settlementCurrencyId.encode(data, cursor);
        cursor = effectiveTomorrow.encode(data, cursor);
        cursor = tickStepSize.encode(data, cursor);
        if (buffer != null && buffer.length >= 114) {
            System.arraycopy(buffer, 113, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "Country" -> Optional.of(country);
            case "Market" -> Optional.of(market);
            case "InstrumentGroup" -> Optional.of(instrumentGroup);
            case "Modifier" -> Optional.of(modifier);
            case "CommodityCode" -> Optional.of(commodityCode);
            case "PriceQuotationFactor" -> Optional.of(priceQuotationFactor);
            case "ContractSize" -> Optional.of(contractSize);
            case "DecimalInStrikePrice" -> Optional.of(decimalInStrikePrice);
            case "DecimalInContractSize" -> Optional.of(decimalInContractSize);
            case "DecimalInPremium" -> Optional.of(decimalInPremium);
            case "RankingType" -> Optional.of(rankingType);
            case "Tradable" -> Optional.of(tradable);
            case "PremiumUnit4Price" -> Optional.of(premiumUnit4Price);
            case "BaseCurrency" -> Optional.of(baseCurrency);
            case "InstrumentClassId" -> Optional.of(instrumentClassId);
            case "InstrumentClassName" -> Optional.of(instrumentClassName);
            case "IsFractions" -> Optional.of(isFractions);
            case "SettlementCurrencyId" -> Optional.of(settlementCurrencyId);
            case "EffectiveTomorrow" -> Optional.of(effectiveTomorrow);
            case "TickStepSize" -> Optional.of(tickStepSize);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ClassDefinitionMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClassDefinitionMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
