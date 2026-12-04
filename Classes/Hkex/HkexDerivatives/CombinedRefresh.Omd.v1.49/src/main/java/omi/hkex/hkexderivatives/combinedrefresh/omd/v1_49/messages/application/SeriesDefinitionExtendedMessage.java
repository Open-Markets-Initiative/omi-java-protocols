package omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.fields.CommodityCodeField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.fields.ContractSizeExtendedField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.fields.CountryField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.fields.DateTimeFirstTradingField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.fields.DateTimeLastTradingField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.fields.EffectiveExpDateField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.fields.EffectiveTomorrowField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.fields.ExpiryDateField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.fields.InstrumentGroupField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.fields.IsinCodeField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.fields.MarketField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.fields.ModifierField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.fields.OrderbookIdField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.fields.PriceMethodField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.fields.PriceQuotationFactorField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.fields.SeriesStatusField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.fields.StrikePriceField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.fields.SymbolField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.types.Field;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.types.Message;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.types.PrintOptions;

/**
 * Represents the SeriesDefinitionExtendedMessage message from the CombinedRefresh protocol.
 *
 * <p>Describes series static data</p>
 */
public final class SeriesDefinitionExtendedMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 100;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Series Definition Extended Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 75, 1 };

    /**
     * Uniquely identifies a series
     */
    private final OrderbookIdField orderbookId = new OrderbookIdField();

    /**
     * Short Name
     */
    private final SymbolField symbol = new SymbolField();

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
     * Expiry date of the series
     */
    private final ExpiryDateField expiryDate = new ExpiryDateField();

    /**
     * In general, it is the price at which a
     */
    private final StrikePriceField strikePrice = new StrikePriceField();

    /**
     * Number of Underlying entities per contract
     */
    private final ContractSizeExtendedField contractSizeExtended = new ContractSizeExtendedField();

    /**
     * A code which uniquely identifies a specific
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * The actual status of the series
     */
    private final SeriesStatusField seriesStatus = new SeriesStatusField();

    /**
     * This declaration is for series to be traded the
     */
    private final EffectiveTomorrowField effectiveTomorrow = new EffectiveTomorrowField();

    /**
     * Implies the contracted value
     */
    private final PriceQuotationFactorField priceQuotationFactor = new PriceQuotationFactorField();

    /**
     * Specifics the pricing method used for the combo series
     */
    private final PriceMethodField priceMethod = new PriceMethodField();

    /**
     * The effective expiration date is the
     */
    private final EffectiveExpDateField effectiveExpDate = new EffectiveExpDateField();

    /**
     * The last trading date/time of the Series in UTC timestamp (nanoseconds since 1970), precision to the nearest second. 0 = Not Applicable.
     */
    private final DateTimeLastTradingField dateTimeLastTrading = new DateTimeLastTradingField();

    /**
     * The first trading date/time of the Series in UTC timestamp (nanoseconds since 1970), precision to the nearest second. 0 = Not Applicable.
     */
    private final DateTimeFirstTradingField dateTimeFirstTrading = new DateTimeFirstTradingField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(orderbookId, symbol, country, market, instrumentGroup, modifier, commodityCode, expiryDate, strikePrice, contractSizeExtended, isinCode, seriesStatus, effectiveTomorrow, priceQuotationFactor, priceMethod, effectiveExpDate, dateTimeLastTrading, dateTimeFirstTrading);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Uniquely identifies a series
     *
     * @return the OrderbookId field
     */
    public OrderbookIdField orderbookId() {
        return orderbookId;
    }

    /**
     * Short Name
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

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
     * Expiry date of the series
     *
     * @return the ExpiryDate field
     */
    public ExpiryDateField expiryDate() {
        return expiryDate;
    }

    /**
     * In general, it is the price at which a
     *
     * @return the StrikePrice field
     */
    public StrikePriceField strikePrice() {
        return strikePrice;
    }

    /**
     * Number of Underlying entities per contract
     *
     * @return the ContractSizeExtended field
     */
    public ContractSizeExtendedField contractSizeExtended() {
        return contractSizeExtended;
    }

    /**
     * A code which uniquely identifies a specific
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * The actual status of the series
     *
     * @return the SeriesStatus field
     */
    public SeriesStatusField seriesStatus() {
        return seriesStatus;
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
     * Implies the contracted value
     *
     * @return the PriceQuotationFactor field
     */
    public PriceQuotationFactorField priceQuotationFactor() {
        return priceQuotationFactor;
    }

    /**
     * Specifics the pricing method used for the combo series
     *
     * @return the PriceMethod field
     */
    public PriceMethodField priceMethod() {
        return priceMethod;
    }

    /**
     * The effective expiration date is the
     *
     * @return the EffectiveExpDate field
     */
    public EffectiveExpDateField effectiveExpDate() {
        return effectiveExpDate;
    }

    /**
     * The last trading date/time of the Series in UTC timestamp (nanoseconds since 1970), precision to the nearest second. 0 = Not Applicable.
     *
     * @return the DateTimeLastTrading field
     */
    public DateTimeLastTradingField dateTimeLastTrading() {
        return dateTimeLastTrading;
    }

    /**
     * The first trading date/time of the Series in UTC timestamp (nanoseconds since 1970), precision to the nearest second. 0 = Not Applicable.
     *
     * @return the DateTimeFirstTrading field
     */
    public DateTimeFirstTradingField dateTimeFirstTrading() {
        return dateTimeFirstTrading;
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
        if (!expiryDate.parse(data, cursor)) {
            return false;
        }
        cursor += ExpiryDateField.BYTE_LENGTH;
        if (!strikePrice.parse(data, cursor)) {
            return false;
        }
        cursor += StrikePriceField.BYTE_LENGTH;
        if (!contractSizeExtended.parse(data, cursor)) {
            return false;
        }
        cursor += ContractSizeExtendedField.BYTE_LENGTH;
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!seriesStatus.parse(data, cursor)) {
            return false;
        }
        cursor += SeriesStatusField.BYTE_LENGTH;
        if (!effectiveTomorrow.parse(data, cursor)) {
            return false;
        }
        cursor += EffectiveTomorrowField.BYTE_LENGTH;
        if (!priceQuotationFactor.parse(data, cursor)) {
            return false;
        }
        cursor += PriceQuotationFactorField.BYTE_LENGTH;
        if (!priceMethod.parse(data, cursor)) {
            return false;
        }
        cursor += PriceMethodField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!effectiveExpDate.parse(data, cursor)) {
            return false;
        }
        cursor += EffectiveExpDateField.BYTE_LENGTH;
        if (!dateTimeLastTrading.parse(data, cursor)) {
            return false;
        }
        cursor += DateTimeLastTradingField.BYTE_LENGTH;
        return dateTimeFirstTrading.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = orderbookId.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = country.encode(data, cursor);
        cursor = market.encode(data, cursor);
        cursor = instrumentGroup.encode(data, cursor);
        cursor = modifier.encode(data, cursor);
        cursor = commodityCode.encode(data, cursor);
        cursor = expiryDate.encode(data, cursor);
        cursor = strikePrice.encode(data, cursor);
        cursor = contractSizeExtended.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = seriesStatus.encode(data, cursor);
        cursor = effectiveTomorrow.encode(data, cursor);
        cursor = priceQuotationFactor.encode(data, cursor);
        cursor = priceMethod.encode(data, cursor);
        if (buffer != null && buffer.length >= 76) {
            System.arraycopy(buffer, 75, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = effectiveExpDate.encode(data, cursor);
        cursor = dateTimeLastTrading.encode(data, cursor);
        cursor = dateTimeFirstTrading.encode(data, cursor);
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
            case "Country" -> Optional.of(country);
            case "Market" -> Optional.of(market);
            case "InstrumentGroup" -> Optional.of(instrumentGroup);
            case "Modifier" -> Optional.of(modifier);
            case "CommodityCode" -> Optional.of(commodityCode);
            case "ExpiryDate" -> Optional.of(expiryDate);
            case "StrikePrice" -> Optional.of(strikePrice);
            case "ContractSizeExtended" -> Optional.of(contractSizeExtended);
            case "IsinCode" -> Optional.of(isinCode);
            case "SeriesStatus" -> Optional.of(seriesStatus);
            case "EffectiveTomorrow" -> Optional.of(effectiveTomorrow);
            case "PriceQuotationFactor" -> Optional.of(priceQuotationFactor);
            case "PriceMethod" -> Optional.of(priceMethod);
            case "EffectiveExpDate" -> Optional.of(effectiveExpDate);
            case "DateTimeLastTrading" -> Optional.of(dateTimeLastTrading);
            case "DateTimeFirstTrading" -> Optional.of(dateTimeFirstTrading);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SeriesDefinitionExtendedMessage message)) {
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
        if (!(other instanceof SeriesDefinitionExtendedMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
