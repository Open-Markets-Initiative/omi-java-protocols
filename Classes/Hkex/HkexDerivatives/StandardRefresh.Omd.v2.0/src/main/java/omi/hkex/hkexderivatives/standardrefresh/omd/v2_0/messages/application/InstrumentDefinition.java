package omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.fields.CommodityCodeField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.fields.EffectiveLastTradingDateField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.fields.EffectiveTomorrowField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.fields.FirstTradingDateField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.fields.FirstTradingTimeField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.fields.InstrumentClassKeyField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.fields.InstrumentContractSizeField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.fields.InstrumentGroupField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.fields.InstrumentPriceQuotationFactorField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.fields.InstrumentStatusCodeField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.fields.IsinCodeField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.fields.LastTradingDateField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.fields.LastTradingTimeField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.fields.MarketField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.fields.ModifierField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.fields.NumberOfLegsField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.fields.OrderbookIdField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.fields.StrikePriceField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.fields.SymbolField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.fields.VcmFlagField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.types.Field;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.types.Message;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.types.PrintOptions;

/**
 * Represents the InstrumentDefinition message from the StandardRefresh protocol.
 *
 * <p>Describes instrument static data.</p>
 */
public final class InstrumentDefinition implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 116;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Instrument Definition";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 86, 3, 113, 3 };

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
     * Market Code
     */
    private final MarketField market = new MarketField();

    /**
     * Instrument Group
     */
    private final InstrumentGroupField instrumentGroup = new InstrumentGroupField();

    /**
     * Value is incremented by one each time the instrument is involved in an issue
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
     * The last trading time of the instrument
     */
    private final LastTradingTimeField lastTradingTime = new LastTradingTimeField();

    /**
     * Price at which a specific options instrument can be exercised
     */
    private final StrikePriceField strikePrice = new StrikePriceField();

    /**
     * Sets the effective last trading date
     */
    private final EffectiveLastTradingDateField effectiveLastTradingDate = new EffectiveLastTradingDateField();

    /**
     * The first trading date
     */
    private final FirstTradingDateField firstTradingDate = new FirstTradingDateField();

    /**
     * The first trading time (UTC timestamp)
     */
    private final FirstTradingTimeField firstTradingTime = new FirstTradingTimeField();

    /**
     * The actual status of the instrument
     */
    private final InstrumentStatusCodeField instrumentStatusCode = new InstrumentStatusCodeField();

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
     * International Securities Identification Number
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * Declaration for instrument to be traded the next day
     */
    private final EffectiveTomorrowField effectiveTomorrow = new EffectiveTomorrowField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(orderbookId, symbol, instrumentClassKey, market, instrumentGroup, modifier, commodityCode, lastTradingDate, lastTradingTime, strikePrice, effectiveLastTradingDate, firstTradingDate, firstTradingTime, instrumentStatusCode, instrumentContractSize, instrumentPriceQuotationFactor, numberOfLegs, vcmFlag, isinCode, effectiveTomorrow);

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
     * Value is incremented by one each time the instrument is involved in an issue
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
     * The last trading time of the instrument
     *
     * @return the LastTradingTime field
     */
    public LastTradingTimeField lastTradingTime() {
        return lastTradingTime;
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
     * Sets the effective last trading date
     *
     * @return the EffectiveLastTradingDate field
     */
    public EffectiveLastTradingDateField effectiveLastTradingDate() {
        return effectiveLastTradingDate;
    }

    /**
     * The first trading date
     *
     * @return the FirstTradingDate field
     */
    public FirstTradingDateField firstTradingDate() {
        return firstTradingDate;
    }

    /**
     * The first trading time (UTC timestamp)
     *
     * @return the FirstTradingTime field
     */
    public FirstTradingTimeField firstTradingTime() {
        return firstTradingTime;
    }

    /**
     * The actual status of the instrument
     *
     * @return the InstrumentStatusCode field
     */
    public InstrumentStatusCodeField instrumentStatusCode() {
        return instrumentStatusCode;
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
     * International Securities Identification Number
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
        return Optional.ofNullable(lastTradingTime.value());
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
        if (!lastTradingTime.parse(data, cursor)) {
            return false;
        }
        cursor += LastTradingTimeField.BYTE_LENGTH;
        if (!strikePrice.parse(data, cursor)) {
            return false;
        }
        cursor += StrikePriceField.BYTE_LENGTH;
        if (!effectiveLastTradingDate.parse(data, cursor)) {
            return false;
        }
        cursor += EffectiveLastTradingDateField.BYTE_LENGTH;
        if (!firstTradingDate.parse(data, cursor)) {
            return false;
        }
        cursor += FirstTradingDateField.BYTE_LENGTH;
        if (!firstTradingTime.parse(data, cursor)) {
            return false;
        }
        cursor += FirstTradingTimeField.BYTE_LENGTH;
        cursor += 3; // padding
        if (!instrumentStatusCode.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentStatusCodeField.BYTE_LENGTH;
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
        cursor = market.encode(data, cursor);
        cursor = instrumentGroup.encode(data, cursor);
        cursor = modifier.encode(data, cursor);
        cursor = commodityCode.encode(data, cursor);
        cursor = lastTradingDate.encode(data, cursor);
        cursor = lastTradingTime.encode(data, cursor);
        cursor = strikePrice.encode(data, cursor);
        cursor = effectiveLastTradingDate.encode(data, cursor);
        cursor = firstTradingDate.encode(data, cursor);
        cursor = firstTradingTime.encode(data, cursor);
        if (buffer != null && buffer.length >= 89) {
            System.arraycopy(buffer, 86, data, cursor, 3); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 3, (byte) 0); // padding
        }
        cursor += 3;
        cursor = instrumentStatusCode.encode(data, cursor);
        cursor = instrumentContractSize.encode(data, cursor);
        cursor = instrumentPriceQuotationFactor.encode(data, cursor);
        cursor = numberOfLegs.encode(data, cursor);
        cursor = vcmFlag.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = effectiveTomorrow.encode(data, cursor);
        if (buffer != null && buffer.length >= 116) {
            System.arraycopy(buffer, 113, data, cursor, 3); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 3, (byte) 0); // padding
        }
        cursor += 3;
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
            case "Market" -> Optional.of(market);
            case "InstrumentGroup" -> Optional.of(instrumentGroup);
            case "Modifier" -> Optional.of(modifier);
            case "CommodityCode" -> Optional.of(commodityCode);
            case "LastTradingDate" -> Optional.of(lastTradingDate);
            case "LastTradingTime" -> Optional.of(lastTradingTime);
            case "StrikePrice" -> Optional.of(strikePrice);
            case "EffectiveLastTradingDate" -> Optional.of(effectiveLastTradingDate);
            case "FirstTradingDate" -> Optional.of(firstTradingDate);
            case "FirstTradingTime" -> Optional.of(firstTradingTime);
            case "InstrumentStatusCode" -> Optional.of(instrumentStatusCode);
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
