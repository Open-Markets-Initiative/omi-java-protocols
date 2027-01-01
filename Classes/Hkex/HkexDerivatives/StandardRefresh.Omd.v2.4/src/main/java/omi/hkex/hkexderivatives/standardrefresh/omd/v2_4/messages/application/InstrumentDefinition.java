package omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.fields.CommodityCodeField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.fields.DateTimeFirstTradingField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.fields.DateTimeLastTradingField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.fields.DecimalInPriceField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.fields.DecimalInStrikePriceField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.fields.EffectiveLastTradingDateField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.fields.EffectiveTomorrowField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.fields.ExchangeField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.fields.FinancialProductField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.fields.InstrumentClassKeyField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.fields.InstrumentContractSizeField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.fields.InstrumentDefinitionStatusCodeField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.fields.InstrumentGroupField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.fields.InstrumentPriceQuotationFactorField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.fields.IsinCodeField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.fields.LastTradingDateField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.fields.MarketField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.fields.ModifierField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.fields.NumberOfLegsField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.fields.OrderbookIdField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.fields.PutOrCallField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.fields.StrikePriceField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.fields.SymbolField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.fields.VcmFlagField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.types.Field;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.types.Message;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_4.types.PrintOptions;

/**
 * Represents the InstrumentDefinition message from the StandardRefresh protocol.
 *
 * <p>Describes instrument static data.</p>
 */
public final class InstrumentDefinition implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 118;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Instrument Definition";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 63, 3, 114, 4 };

    /**
     * Uniquely identifies an instrument available for trading
     */
    private final OrderbookIdField orderbookId = new OrderbookIdField();

    /**
     * Symbol
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * A short-cut key of the Instrument Class
     */
    private final InstrumentClassKeyField instrumentClassKey = new InstrumentClassKeyField();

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
     * Value is incremented by one each time the instrument is involved in an issue, split, etc
     */
    private final ModifierField modifier = new ModifierField();

    /**
     * Numerical identifier of the Underlying
     */
    private final CommodityCodeField commodityCode = new CommodityCodeField();

    /**
     * Last trading date of the instrument
     */
    private final LastTradingDateField lastTradingDate = new LastTradingDateField();

    /**
     * Price at which a specific options instrument can be exercised
     */
    private final StrikePriceField strikePrice = new StrikePriceField();

    /**
     * The last trading time of the instrument in UTC timestamp (nanoseconds since 1970)
     */
    private final DateTimeLastTradingField dateTimeLastTrading = new DateTimeLastTradingField();

    /**
     * Sets the effective last trading date
     */
    private final EffectiveLastTradingDateField effectiveLastTradingDate = new EffectiveLastTradingDateField();

    /**
     * The first trading time of the instrument in UTC timestamp (nanoseconds since 1970)
     */
    private final DateTimeFirstTradingField dateTimeFirstTrading = new DateTimeFirstTradingField();

    /**
     * The actual status of the instrument at start of the day
     */
    private final InstrumentDefinitionStatusCodeField instrumentDefinitionStatusCode = new InstrumentDefinitionStatusCodeField();

    /**
     * Number of implicit decimals in the Strike Price
     */
    private final DecimalInStrikePriceField decimalInStrikePrice = new DecimalInStrikePriceField();

    /**
     * Number of implicit decimals in Price fields and Tick Size
     */
    private final DecimalInPriceField decimalInPrice = new DecimalInPriceField();

    /**
     * Financial Product
     */
    private final FinancialProductField financialProduct = new FinancialProductField();

    /**
     * Identifies whether the series is a put or call type
     */
    private final PutOrCallField putOrCall = new PutOrCallField();

    /**
     * Number of Underlying entities per contract
     */
    private final InstrumentContractSizeField instrumentContractSize = new InstrumentContractSizeField();

    /**
     * Implies the contracted value of the product
     */
    private final InstrumentPriceQuotationFactorField instrumentPriceQuotationFactor = new InstrumentPriceQuotationFactorField();

    /**
     * Number of legs in the instrument
     */
    private final NumberOfLegsField numberOfLegs = new NumberOfLegsField();

    /**
     * Indicate whether Volatility Control Mechanism (VCM) is applicable
     */
    private final VcmFlagField vcmFlag = new VcmFlagField();

    /**
     * International Securities Identification Number. Null If Not Available
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * Declaration for instrument to be traded the next day
     */
    private final EffectiveTomorrowField effectiveTomorrow = new EffectiveTomorrowField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(orderbookId, symbol, instrumentClassKey, exchange, market, instrumentGroup, modifier, commodityCode, lastTradingDate, strikePrice, dateTimeLastTrading, effectiveLastTradingDate, dateTimeFirstTrading, instrumentDefinitionStatusCode, decimalInStrikePrice, decimalInPrice, financialProduct, putOrCall, instrumentContractSize, instrumentPriceQuotationFactor, numberOfLegs, vcmFlag, isinCode, effectiveTomorrow);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Uniquely identifies an instrument available for trading
     *
     * @return the OrderbookId field
     */
    public OrderbookIdField orderbookId() {
        return orderbookId;
    }

    /**
     * Symbol
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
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
     * Value is incremented by one each time the instrument is involved in an issue, split, etc
     *
     * @return the Modifier field
     */
    public ModifierField modifier() {
        return modifier;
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
     * Last trading date of the instrument
     *
     * @return the LastTradingDate field
     */
    public LastTradingDateField lastTradingDate() {
        return lastTradingDate;
    }

    /**
     * Price at which a specific options instrument can be exercised
     *
     * @return the StrikePrice field
     */
    public StrikePriceField strikePrice() {
        return strikePrice;
    }

    /**
     * The last trading time of the instrument in UTC timestamp (nanoseconds since 1970)
     *
     * @return the DateTimeLastTrading field
     */
    public DateTimeLastTradingField dateTimeLastTrading() {
        return dateTimeLastTrading;
    }

    /**
     * Sets the effective last trading date
     *
     * @return the EffectiveLastTradingDate field
     */
    public EffectiveLastTradingDateField effectiveLastTradingDate() {
        return effectiveLastTradingDate;
    }

    /**
     * The first trading time of the instrument in UTC timestamp (nanoseconds since 1970)
     *
     * @return the DateTimeFirstTrading field
     */
    public DateTimeFirstTradingField dateTimeFirstTrading() {
        return dateTimeFirstTrading;
    }

    /**
     * The actual status of the instrument at start of the day
     *
     * @return the InstrumentDefinitionStatusCode field
     */
    public InstrumentDefinitionStatusCodeField instrumentDefinitionStatusCode() {
        return instrumentDefinitionStatusCode;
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
     * Financial Product
     *
     * @return the FinancialProduct field
     */
    public FinancialProductField financialProduct() {
        return financialProduct;
    }

    /**
     * Identifies whether the series is a put or call type
     *
     * @return the PutOrCall field
     */
    public PutOrCallField putOrCall() {
        return putOrCall;
    }

    /**
     * Number of Underlying entities per contract
     *
     * @return the InstrumentContractSize field
     */
    public InstrumentContractSizeField instrumentContractSize() {
        return instrumentContractSize;
    }

    /**
     * Implies the contracted value of the product
     *
     * @return the InstrumentPriceQuotationFactor field
     */
    public InstrumentPriceQuotationFactorField instrumentPriceQuotationFactor() {
        return instrumentPriceQuotationFactor;
    }

    /**
     * Number of legs in the instrument
     *
     * @return the NumberOfLegs field
     */
    public NumberOfLegsField numberOfLegs() {
        return numberOfLegs;
    }

    /**
     * Indicate whether Volatility Control Mechanism (VCM) is applicable
     *
     * @return the VcmFlag field
     */
    public VcmFlagField vcmFlag() {
        return vcmFlag;
    }

    /**
     * International Securities Identification Number. Null If Not Available
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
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
        return Optional.ofNullable(dateTimeLastTrading.value());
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
        if (!orderbookId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderbookIdField.BYTE_LENGTH;
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!instrumentClassKey.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentClassKeyField.BYTE_LENGTH;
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
        if (!modifier.parse(data, cursor)) {
            return false;
        }
        cursor += ModifierField.BYTE_LENGTH;
        if (!commodityCode.parse(data, cursor)) {
            return false;
        }
        cursor += CommodityCodeField.BYTE_LENGTH;
        if (!lastTradingDate.parse(data, cursor)) {
            return false;
        }
        cursor += LastTradingDateField.BYTE_LENGTH;
        if (!strikePrice.parse(data, cursor)) {
            return false;
        }
        cursor += StrikePriceField.BYTE_LENGTH;
        cursor += 3; // padding
        if (!dateTimeLastTrading.parse(data, cursor)) {
            return false;
        }
        cursor += DateTimeLastTradingField.BYTE_LENGTH;
        if (!effectiveLastTradingDate.parse(data, cursor)) {
            return false;
        }
        cursor += EffectiveLastTradingDateField.BYTE_LENGTH;
        if (!dateTimeFirstTrading.parse(data, cursor)) {
            return false;
        }
        cursor += DateTimeFirstTradingField.BYTE_LENGTH;
        if (!instrumentDefinitionStatusCode.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentDefinitionStatusCodeField.BYTE_LENGTH;
        if (!decimalInStrikePrice.parse(data, cursor)) {
            return false;
        }
        cursor += DecimalInStrikePriceField.BYTE_LENGTH;
        if (!decimalInPrice.parse(data, cursor)) {
            return false;
        }
        cursor += DecimalInPriceField.BYTE_LENGTH;
        if (!financialProduct.parse(data, cursor)) {
            return false;
        }
        cursor += FinancialProductField.BYTE_LENGTH;
        if (!putOrCall.parse(data, cursor)) {
            return false;
        }
        cursor += PutOrCallField.BYTE_LENGTH;
        if (!instrumentContractSize.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentContractSizeField.BYTE_LENGTH;
        if (!instrumentPriceQuotationFactor.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentPriceQuotationFactorField.BYTE_LENGTH;
        if (!numberOfLegs.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfLegsField.BYTE_LENGTH;
        if (!vcmFlag.parse(data, cursor)) {
            return false;
        }
        cursor += VcmFlagField.BYTE_LENGTH;
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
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
        cursor = orderbookId.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = instrumentClassKey.encode(data, cursor);
        cursor = exchange.encode(data, cursor);
        cursor = market.encode(data, cursor);
        cursor = instrumentGroup.encode(data, cursor);
        cursor = modifier.encode(data, cursor);
        cursor = commodityCode.encode(data, cursor);
        cursor = lastTradingDate.encode(data, cursor);
        cursor = strikePrice.encode(data, cursor);
        if (buffer != null && buffer.length >= 66) {
            System.arraycopy(buffer, 63, data, cursor, 3); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 3, (byte) 0); // padding
        }
        cursor += 3;
        cursor = dateTimeLastTrading.encode(data, cursor);
        cursor = effectiveLastTradingDate.encode(data, cursor);
        cursor = dateTimeFirstTrading.encode(data, cursor);
        cursor = instrumentDefinitionStatusCode.encode(data, cursor);
        cursor = decimalInStrikePrice.encode(data, cursor);
        cursor = decimalInPrice.encode(data, cursor);
        cursor = financialProduct.encode(data, cursor);
        cursor = putOrCall.encode(data, cursor);
        cursor = instrumentContractSize.encode(data, cursor);
        cursor = instrumentPriceQuotationFactor.encode(data, cursor);
        cursor = numberOfLegs.encode(data, cursor);
        cursor = vcmFlag.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = effectiveTomorrow.encode(data, cursor);
        if (buffer != null && buffer.length >= 118) {
            System.arraycopy(buffer, 114, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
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
            case "OrderbookId" -> Optional.of(orderbookId);
            case "Symbol" -> Optional.of(symbol);
            case "InstrumentClassKey" -> Optional.of(instrumentClassKey);
            case "Exchange" -> Optional.of(exchange);
            case "Market" -> Optional.of(market);
            case "InstrumentGroup" -> Optional.of(instrumentGroup);
            case "Modifier" -> Optional.of(modifier);
            case "CommodityCode" -> Optional.of(commodityCode);
            case "LastTradingDate" -> Optional.of(lastTradingDate);
            case "StrikePrice" -> Optional.of(strikePrice);
            case "DateTimeLastTrading" -> Optional.of(dateTimeLastTrading);
            case "EffectiveLastTradingDate" -> Optional.of(effectiveLastTradingDate);
            case "DateTimeFirstTrading" -> Optional.of(dateTimeFirstTrading);
            case "InstrumentDefinitionStatusCode" -> Optional.of(instrumentDefinitionStatusCode);
            case "DecimalInStrikePrice" -> Optional.of(decimalInStrikePrice);
            case "DecimalInPrice" -> Optional.of(decimalInPrice);
            case "FinancialProduct" -> Optional.of(financialProduct);
            case "PutOrCall" -> Optional.of(putOrCall);
            case "InstrumentContractSize" -> Optional.of(instrumentContractSize);
            case "InstrumentPriceQuotationFactor" -> Optional.of(instrumentPriceQuotationFactor);
            case "NumberOfLegs" -> Optional.of(numberOfLegs);
            case "VcmFlag" -> Optional.of(vcmFlag);
            case "IsinCode" -> Optional.of(isinCode);
            case "EffectiveTomorrow" -> Optional.of(effectiveTomorrow);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof InstrumentDefinition message)) {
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
        if (!(other instanceof InstrumentDefinition message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
