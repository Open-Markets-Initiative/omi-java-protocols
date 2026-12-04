package omi.hkex.hkexderivatives.fulltickretrans.omd.v2_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_0.fields.BaseCurrencyField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_0.fields.CommodityCodeField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_0.fields.ContractSizeField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_0.fields.DecimalInContractSizeField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_0.fields.DecimalInPriceField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_0.fields.DecimalInStrikePriceField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_0.fields.EffectiveTomorrowField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_0.fields.ExchangeField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_0.fields.InstrumentClassIdField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_0.fields.InstrumentClassKeyField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_0.fields.InstrumentClassNameField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_0.fields.InstrumentGroupField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_0.fields.InstrumentTypeIdField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_0.fields.InstrumentTypeKeyField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_0.fields.KeyTypeField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_0.fields.MarketField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_0.fields.PriceQuotationFactorField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_0.fields.SettlementCurrencyIdField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_0.fields.TickSizeField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_0.fields.TradableField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_0.types.Field;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_0.types.Message;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_0.types.PrintOptions;

/**
 * Represents the ClassDefinition message from the FullTickRetrans protocol.
 *
 * <p>Describes individual instrument classes available from the OMD-D system.</p>
 */
public final class ClassDefinition implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 116;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Class Definition";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 81, 3, 114, 2 };

    /**
     * The ASCII representation of the instrument class
     */
    private final InstrumentClassIdField instrumentClassId = new InstrumentClassIdField();

    /**
     * A short-cut key of the Instrument Class
     */
    private final InstrumentClassKeyField instrumentClassKey = new InstrumentClassKeyField();

    /**
     * A indicator of the type of the Class
     */
    private final KeyTypeField keyType = new KeyTypeField();

    /**
     * The full ASCII representation
     */
    private final InstrumentClassNameField instrumentClassName = new InstrumentClassNameField();

    /**
     * Exchange Identifier
     */
    private final ExchangeField exchange = new ExchangeField();

    /**
     * Market Code
     */
    private final MarketField market = new MarketField();

    /**
     * Instrument Group
     */
    private final InstrumentGroupField instrumentGroup = new InstrumentGroupField();

    /**
     * Numerical identifier of the Underlying
     */
    private final CommodityCodeField commodityCode = new CommodityCodeField();

    /**
     * This identifies the instrument type ID
     */
    private final InstrumentTypeIdField instrumentTypeId = new InstrumentTypeIdField();

    /**
     * A short-cut key of the Instrument Type
     */
    private final InstrumentTypeKeyField instrumentTypeKey = new InstrumentTypeKeyField();

    /**
     * Implies the contracted value of the product
     */
    private final PriceQuotationFactorField priceQuotationFactor = new PriceQuotationFactorField();

    /**
     * Number of Underlying entities per contract
     */
    private final ContractSizeField contractSize = new ContractSizeField();

    /**
     * Implicit decimals in Contract Size and Price Quotation Factor
     */
    private final DecimalInContractSizeField decimalInContractSize = new DecimalInContractSizeField();

    /**
     * Number of implicit decimals in the Strike Price
     */
    private final DecimalInStrikePriceField decimalInStrikePrice = new DecimalInStrikePriceField();

    /**
     * Number of implicit decimals in Price fields and Tick Size
     */
    private final DecimalInPriceField decimalInPrice = new DecimalInPriceField();

    /**
     * Minimum Fluctuation of the product
     */
    private final TickSizeField tickSize = new TickSizeField();

    /**
     * Defines if the instrument is a tradable instrument
     */
    private final TradableField tradable = new TradableField();

    /**
     * Defines the trading currency
     */
    private final BaseCurrencyField baseCurrency = new BaseCurrencyField();

    /**
     * Full descriptive name of the Settlement Currency
     */
    private final SettlementCurrencyIdField settlementCurrencyId = new SettlementCurrencyIdField();

    /**
     * Declaration for instrument to be traded the next day
     */
    private final EffectiveTomorrowField effectiveTomorrow = new EffectiveTomorrowField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(instrumentClassId, instrumentClassKey, keyType, instrumentClassName, exchange, market, instrumentGroup, commodityCode, instrumentTypeId, instrumentTypeKey, priceQuotationFactor, contractSize, decimalInContractSize, decimalInStrikePrice, decimalInPrice, tickSize, tradable, baseCurrency, settlementCurrencyId, effectiveTomorrow);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The ASCII representation of the instrument class
     *
     * @return the InstrumentClassId field
     */
    public InstrumentClassIdField instrumentClassId() {
        return instrumentClassId;
    }

    /**
     * A short-cut key of the Instrument Class
     *
     * @return the InstrumentClassKey field
     */
    public InstrumentClassKeyField instrumentClassKey() {
        return instrumentClassKey;
    }

    /**
     * A indicator of the type of the Class
     *
     * @return the KeyType field
     */
    public KeyTypeField keyType() {
        return keyType;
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
     * Exchange Identifier
     *
     * @return the Exchange field
     */
    public ExchangeField exchange() {
        return exchange;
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
     * Instrument Group
     *
     * @return the InstrumentGroup field
     */
    public InstrumentGroupField instrumentGroup() {
        return instrumentGroup;
    }

    /**
     * Numerical identifier of the Underlying
     *
     * @return the CommodityCode field
     */
    public CommodityCodeField commodityCode() {
        return commodityCode;
    }

    /**
     * This identifies the instrument type ID
     *
     * @return the InstrumentTypeId field
     */
    public InstrumentTypeIdField instrumentTypeId() {
        return instrumentTypeId;
    }

    /**
     * A short-cut key of the Instrument Type
     *
     * @return the InstrumentTypeKey field
     */
    public InstrumentTypeKeyField instrumentTypeKey() {
        return instrumentTypeKey;
    }

    /**
     * Implies the contracted value of the product
     *
     * @return the PriceQuotationFactor field
     */
    public PriceQuotationFactorField priceQuotationFactor() {
        return priceQuotationFactor;
    }

    /**
     * Number of Underlying entities per contract
     *
     * @return the ContractSize field
     */
    public ContractSizeField contractSize() {
        return contractSize;
    }

    /**
     * Implicit decimals in Contract Size and Price Quotation Factor
     *
     * @return the DecimalInContractSize field
     */
    public DecimalInContractSizeField decimalInContractSize() {
        return decimalInContractSize;
    }

    /**
     * Number of implicit decimals in the Strike Price
     *
     * @return the DecimalInStrikePrice field
     */
    public DecimalInStrikePriceField decimalInStrikePrice() {
        return decimalInStrikePrice;
    }

    /**
     * Number of implicit decimals in Price fields and Tick Size
     *
     * @return the DecimalInPrice field
     */
    public DecimalInPriceField decimalInPrice() {
        return decimalInPrice;
    }

    /**
     * Minimum Fluctuation of the product
     *
     * @return the TickSize field
     */
    public TickSizeField tickSize() {
        return tickSize;
    }

    /**
     * Defines if the instrument is a tradable instrument
     *
     * @return the Tradable field
     */
    public TradableField tradable() {
        return tradable;
    }

    /**
     * Defines the trading currency
     *
     * @return the BaseCurrency field
     */
    public BaseCurrencyField baseCurrency() {
        return baseCurrency;
    }

    /**
     * Full descriptive name of the Settlement Currency
     *
     * @return the SettlementCurrencyId field
     */
    public SettlementCurrencyIdField settlementCurrencyId() {
        return settlementCurrencyId;
    }

    /**
     * Declaration for instrument to be traded the next day
     *
     * @return the EffectiveTomorrow field
     */
    public EffectiveTomorrowField effectiveTomorrow() {
        return effectiveTomorrow;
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
        if (!instrumentClassId.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentClassIdField.BYTE_LENGTH;
        if (!instrumentClassKey.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentClassKeyField.BYTE_LENGTH;
        if (!keyType.parse(data, cursor)) {
            return false;
        }
        cursor += KeyTypeField.BYTE_LENGTH;
        if (!instrumentClassName.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentClassNameField.BYTE_LENGTH;
        if (!exchange.parse(data, cursor)) {
            return false;
        }
        cursor += ExchangeField.BYTE_LENGTH;
        if (!market.parse(data, cursor)) {
            return false;
        }
        cursor += MarketField.BYTE_LENGTH;
        if (!instrumentGroup.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentGroupField.BYTE_LENGTH;
        if (!commodityCode.parse(data, cursor)) {
            return false;
        }
        cursor += CommodityCodeField.BYTE_LENGTH;
        if (!instrumentTypeId.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentTypeIdField.BYTE_LENGTH;
        if (!instrumentTypeKey.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentTypeKeyField.BYTE_LENGTH;
        cursor += 3; // padding
        if (!priceQuotationFactor.parse(data, cursor)) {
            return false;
        }
        cursor += PriceQuotationFactorField.BYTE_LENGTH;
        if (!contractSize.parse(data, cursor)) {
            return false;
        }
        cursor += ContractSizeField.BYTE_LENGTH;
        if (!decimalInContractSize.parse(data, cursor)) {
            return false;
        }
        cursor += DecimalInContractSizeField.BYTE_LENGTH;
        if (!decimalInStrikePrice.parse(data, cursor)) {
            return false;
        }
        cursor += DecimalInStrikePriceField.BYTE_LENGTH;
        if (!decimalInPrice.parse(data, cursor)) {
            return false;
        }
        cursor += DecimalInPriceField.BYTE_LENGTH;
        if (!tickSize.parse(data, cursor)) {
            return false;
        }
        cursor += TickSizeField.BYTE_LENGTH;
        if (!tradable.parse(data, cursor)) {
            return false;
        }
        cursor += TradableField.BYTE_LENGTH;
        if (!baseCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += BaseCurrencyField.BYTE_LENGTH;
        if (!settlementCurrencyId.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementCurrencyIdField.BYTE_LENGTH;
        if (!effectiveTomorrow.parse(data, cursor)) {
            return false;
        }
        cursor += EffectiveTomorrowField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = instrumentClassId.encode(data, cursor);
        cursor = instrumentClassKey.encode(data, cursor);
        cursor = keyType.encode(data, cursor);
        cursor = instrumentClassName.encode(data, cursor);
        cursor = exchange.encode(data, cursor);
        cursor = market.encode(data, cursor);
        cursor = instrumentGroup.encode(data, cursor);
        cursor = commodityCode.encode(data, cursor);
        cursor = instrumentTypeId.encode(data, cursor);
        cursor = instrumentTypeKey.encode(data, cursor);
        if (buffer != null && buffer.length >= 84) {
            System.arraycopy(buffer, 81, data, cursor, 3); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 3, (byte) 0); // padding
        }
        cursor += 3;
        cursor = priceQuotationFactor.encode(data, cursor);
        cursor = contractSize.encode(data, cursor);
        cursor = decimalInContractSize.encode(data, cursor);
        cursor = decimalInStrikePrice.encode(data, cursor);
        cursor = decimalInPrice.encode(data, cursor);
        cursor = tickSize.encode(data, cursor);
        cursor = tradable.encode(data, cursor);
        cursor = baseCurrency.encode(data, cursor);
        cursor = settlementCurrencyId.encode(data, cursor);
        cursor = effectiveTomorrow.encode(data, cursor);
        if (buffer != null && buffer.length >= 116) {
            System.arraycopy(buffer, 114, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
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
            case "InstrumentClassId" -> Optional.of(instrumentClassId);
            case "InstrumentClassKey" -> Optional.of(instrumentClassKey);
            case "KeyType" -> Optional.of(keyType);
            case "InstrumentClassName" -> Optional.of(instrumentClassName);
            case "Exchange" -> Optional.of(exchange);
            case "Market" -> Optional.of(market);
            case "InstrumentGroup" -> Optional.of(instrumentGroup);
            case "CommodityCode" -> Optional.of(commodityCode);
            case "InstrumentTypeId" -> Optional.of(instrumentTypeId);
            case "InstrumentTypeKey" -> Optional.of(instrumentTypeKey);
            case "PriceQuotationFactor" -> Optional.of(priceQuotationFactor);
            case "ContractSize" -> Optional.of(contractSize);
            case "DecimalInContractSize" -> Optional.of(decimalInContractSize);
            case "DecimalInStrikePrice" -> Optional.of(decimalInStrikePrice);
            case "DecimalInPrice" -> Optional.of(decimalInPrice);
            case "TickSize" -> Optional.of(tickSize);
            case "Tradable" -> Optional.of(tradable);
            case "BaseCurrency" -> Optional.of(baseCurrency);
            case "SettlementCurrencyId" -> Optional.of(settlementCurrencyId);
            case "EffectiveTomorrow" -> Optional.of(effectiveTomorrow);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ClassDefinition message)) {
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
        if (!(other instanceof ClassDefinition message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
