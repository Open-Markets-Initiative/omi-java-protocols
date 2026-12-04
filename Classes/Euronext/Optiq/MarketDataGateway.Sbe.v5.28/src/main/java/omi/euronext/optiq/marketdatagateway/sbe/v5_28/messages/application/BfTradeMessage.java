package omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.fields.BidOfferDateTimeField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.fields.BidPriceField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.fields.EventTimeField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.fields.MdSeqNumOptionalField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.fields.MifidPriceNotationField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.fields.MifidTransactionIdField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.fields.MmtAgencyCrossTradeIndicatorField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.fields.MmtBenchmarkIndicatorField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.fields.MmtModificationIndicatorField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.fields.MmtSpecialDividendIndicatorField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.fields.MmtTradingModeField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.fields.NotionalAmountTradedField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.fields.OfferPriceField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.fields.PriceField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.fields.QuantityField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.fields.QuantityNotationField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.fields.RebroadcastIndicatorField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.fields.SymbolIndexField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.fields.TradingCurrencyOptionalField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.types.Field;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.types.Message;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.types.PrintOptions;

/**
 * Represents the BfTradeMessage message from the MarketDataGateway protocol.
 *
 * <p>BFTradeMessage</p>
 */
public final class BfTradeMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 148;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Bf Trade Message";

    /**
     * mDSeqNum
     */
    private final MdSeqNumOptionalField mdSeqNumOptional = new MdSeqNumOptionalField();

    /**
     * rebroadcastIndicator
     */
    private final RebroadcastIndicatorField rebroadcastIndicator = new RebroadcastIndicatorField();

    /**
     * symbolIndex
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * miFIDTransactionID
     */
    private final MifidTransactionIdField mifidTransactionId = new MifidTransactionIdField();

    /**
     * eventTime
     */
    private final EventTimeField eventTime = new EventTimeField();

    /**
     * bidOfferDateTime
     */
    private final BidOfferDateTimeField bidOfferDateTime = new BidOfferDateTimeField();

    /**
     * mMTModificationIndicator
     */
    private final MmtModificationIndicatorField mmtModificationIndicator = new MmtModificationIndicatorField();

    /**
     * price
     */
    private final PriceField price = new PriceField();

    /**
     * bidPrice
     */
    private final BidPriceField bidPrice = new BidPriceField();

    /**
     * offerPrice
     */
    private final OfferPriceField offerPrice = new OfferPriceField();

    /**
     * quantity
     */
    private final QuantityField quantity = new QuantityField();

    /**
     * mMTAgencyCrossTradeIndicator
     */
    private final MmtAgencyCrossTradeIndicatorField mmtAgencyCrossTradeIndicator = new MmtAgencyCrossTradeIndicatorField();

    /**
     * mMTBenchmarkIndicator
     */
    private final MmtBenchmarkIndicatorField mmtBenchmarkIndicator = new MmtBenchmarkIndicatorField();

    /**
     * mMTSpecialDividendIndicator
     */
    private final MmtSpecialDividendIndicatorField mmtSpecialDividendIndicator = new MmtSpecialDividendIndicatorField();

    /**
     * mMTTradingMode
     */
    private final MmtTradingModeField mmtTradingMode = new MmtTradingModeField();

    /**
     * mifidPriceNotation
     */
    private final MifidPriceNotationField mifidPriceNotation = new MifidPriceNotationField();

    /**
     * quantityNotation
     */
    private final QuantityNotationField quantityNotation = new QuantityNotationField();

    /**
     * notionalAmountTraded
     */
    private final NotionalAmountTradedField notionalAmountTraded = new NotionalAmountTradedField();

    /**
     * tradingCurrency
     */
    private final TradingCurrencyOptionalField tradingCurrencyOptional = new TradingCurrencyOptionalField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(mdSeqNumOptional, rebroadcastIndicator, symbolIndex, mifidTransactionId, eventTime, bidOfferDateTime, mmtModificationIndicator, price, bidPrice, offerPrice, quantity, mmtAgencyCrossTradeIndicator, mmtBenchmarkIndicator, mmtSpecialDividendIndicator, mmtTradingMode, mifidPriceNotation, quantityNotation, notionalAmountTraded, tradingCurrencyOptional);

    private byte[] buffer;

    private boolean decoded;

    /**
     * mDSeqNum
     *
     * @return the MdSeqNumOptional field
     */
    public MdSeqNumOptionalField mdSeqNumOptional() {
        return mdSeqNumOptional;
    }

    /**
     * rebroadcastIndicator
     *
     * @return the RebroadcastIndicator field
     */
    public RebroadcastIndicatorField rebroadcastIndicator() {
        return rebroadcastIndicator;
    }

    /**
     * symbolIndex
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
    }

    /**
     * miFIDTransactionID
     *
     * @return the MifidTransactionId field
     */
    public MifidTransactionIdField mifidTransactionId() {
        return mifidTransactionId;
    }

    /**
     * eventTime
     *
     * @return the EventTime field
     */
    public EventTimeField eventTime() {
        return eventTime;
    }

    /**
     * bidOfferDateTime
     *
     * @return the BidOfferDateTime field
     */
    public BidOfferDateTimeField bidOfferDateTime() {
        return bidOfferDateTime;
    }

    /**
     * mMTModificationIndicator
     *
     * @return the MmtModificationIndicator field
     */
    public MmtModificationIndicatorField mmtModificationIndicator() {
        return mmtModificationIndicator;
    }

    /**
     * price
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * bidPrice
     *
     * @return the BidPrice field
     */
    public BidPriceField bidPrice() {
        return bidPrice;
    }

    /**
     * offerPrice
     *
     * @return the OfferPrice field
     */
    public OfferPriceField offerPrice() {
        return offerPrice;
    }

    /**
     * quantity
     *
     * @return the Quantity field
     */
    public QuantityField quantity() {
        return quantity;
    }

    /**
     * mMTAgencyCrossTradeIndicator
     *
     * @return the MmtAgencyCrossTradeIndicator field
     */
    public MmtAgencyCrossTradeIndicatorField mmtAgencyCrossTradeIndicator() {
        return mmtAgencyCrossTradeIndicator;
    }

    /**
     * mMTBenchmarkIndicator
     *
     * @return the MmtBenchmarkIndicator field
     */
    public MmtBenchmarkIndicatorField mmtBenchmarkIndicator() {
        return mmtBenchmarkIndicator;
    }

    /**
     * mMTSpecialDividendIndicator
     *
     * @return the MmtSpecialDividendIndicator field
     */
    public MmtSpecialDividendIndicatorField mmtSpecialDividendIndicator() {
        return mmtSpecialDividendIndicator;
    }

    /**
     * mMTTradingMode
     *
     * @return the MmtTradingMode field
     */
    public MmtTradingModeField mmtTradingMode() {
        return mmtTradingMode;
    }

    /**
     * mifidPriceNotation
     *
     * @return the MifidPriceNotation field
     */
    public MifidPriceNotationField mifidPriceNotation() {
        return mifidPriceNotation;
    }

    /**
     * quantityNotation
     *
     * @return the QuantityNotation field
     */
    public QuantityNotationField quantityNotation() {
        return quantityNotation;
    }

    /**
     * notionalAmountTraded
     *
     * @return the NotionalAmountTraded field
     */
    public NotionalAmountTradedField notionalAmountTraded() {
        return notionalAmountTraded;
    }

    /**
     * tradingCurrency
     *
     * @return the TradingCurrencyOptional field
     */
    public TradingCurrencyOptionalField tradingCurrencyOptional() {
        return tradingCurrencyOptional;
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
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(eventTime.value());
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
        if (!mdSeqNumOptional.parse(data, cursor)) {
            return false;
        }
        cursor += MdSeqNumOptionalField.BYTE_LENGTH;
        if (!rebroadcastIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += RebroadcastIndicatorField.BYTE_LENGTH;
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!mifidTransactionId.parse(data, cursor)) {
            return false;
        }
        cursor += MifidTransactionIdField.BYTE_LENGTH;
        if (!eventTime.parse(data, cursor)) {
            return false;
        }
        cursor += EventTimeField.BYTE_LENGTH;
        if (!bidOfferDateTime.parse(data, cursor)) {
            return false;
        }
        cursor += BidOfferDateTimeField.BYTE_LENGTH;
        if (!mmtModificationIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += MmtModificationIndicatorField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!bidPrice.parse(data, cursor)) {
            return false;
        }
        cursor += BidPriceField.BYTE_LENGTH;
        if (!offerPrice.parse(data, cursor)) {
            return false;
        }
        cursor += OfferPriceField.BYTE_LENGTH;
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField.BYTE_LENGTH;
        if (!mmtAgencyCrossTradeIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += MmtAgencyCrossTradeIndicatorField.BYTE_LENGTH;
        if (!mmtBenchmarkIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += MmtBenchmarkIndicatorField.BYTE_LENGTH;
        if (!mmtSpecialDividendIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += MmtSpecialDividendIndicatorField.BYTE_LENGTH;
        if (!mmtTradingMode.parse(data, cursor)) {
            return false;
        }
        cursor += MmtTradingModeField.BYTE_LENGTH;
        if (!mifidPriceNotation.parse(data, cursor)) {
            return false;
        }
        cursor += MifidPriceNotationField.BYTE_LENGTH;
        if (!quantityNotation.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityNotationField.BYTE_LENGTH;
        if (!notionalAmountTraded.parse(data, cursor)) {
            return false;
        }
        cursor += NotionalAmountTradedField.BYTE_LENGTH;
        return tradingCurrencyOptional.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = mdSeqNumOptional.encode(data, cursor);
        cursor = rebroadcastIndicator.encode(data, cursor);
        cursor = symbolIndex.encode(data, cursor);
        cursor = mifidTransactionId.encode(data, cursor);
        cursor = eventTime.encode(data, cursor);
        cursor = bidOfferDateTime.encode(data, cursor);
        cursor = mmtModificationIndicator.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = bidPrice.encode(data, cursor);
        cursor = offerPrice.encode(data, cursor);
        cursor = quantity.encode(data, cursor);
        cursor = mmtAgencyCrossTradeIndicator.encode(data, cursor);
        cursor = mmtBenchmarkIndicator.encode(data, cursor);
        cursor = mmtSpecialDividendIndicator.encode(data, cursor);
        cursor = mmtTradingMode.encode(data, cursor);
        cursor = mifidPriceNotation.encode(data, cursor);
        cursor = quantityNotation.encode(data, cursor);
        cursor = notionalAmountTraded.encode(data, cursor);
        cursor = tradingCurrencyOptional.encode(data, cursor);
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
            case "MdSeqNumOptional" -> Optional.of(mdSeqNumOptional);
            case "RebroadcastIndicator" -> Optional.of(rebroadcastIndicator);
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "MifidTransactionId" -> Optional.of(mifidTransactionId);
            case "EventTime" -> Optional.of(eventTime);
            case "BidOfferDateTime" -> Optional.of(bidOfferDateTime);
            case "MmtModificationIndicator" -> Optional.of(mmtModificationIndicator);
            case "Price" -> Optional.of(price);
            case "BidPrice" -> Optional.of(bidPrice);
            case "OfferPrice" -> Optional.of(offerPrice);
            case "Quantity" -> Optional.of(quantity);
            case "MmtAgencyCrossTradeIndicator" -> Optional.of(mmtAgencyCrossTradeIndicator);
            case "MmtBenchmarkIndicator" -> Optional.of(mmtBenchmarkIndicator);
            case "MmtSpecialDividendIndicator" -> Optional.of(mmtSpecialDividendIndicator);
            case "MmtTradingMode" -> Optional.of(mmtTradingMode);
            case "MifidPriceNotation" -> Optional.of(mifidPriceNotation);
            case "QuantityNotation" -> Optional.of(quantityNotation);
            case "NotionalAmountTraded" -> Optional.of(notionalAmountTraded);
            case "TradingCurrencyOptional" -> Optional.of(tradingCurrencyOptional);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof BfTradeMessage message)) {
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
        if (!(other instanceof BfTradeMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
