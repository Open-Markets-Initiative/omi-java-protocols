package omi.nasdaq.utdf.output.utp.v3_0_hft.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.utdf.output.utp.v3_0_hft.fields.ConsolidatedHighPriceField;
import omi.nasdaq.utdf.output.utp.v3_0_hft.fields.ConsolidatedLastPriceField;
import omi.nasdaq.utdf.output.utp.v3_0_hft.fields.ConsolidatedLastPriceOriginatorField;
import omi.nasdaq.utdf.output.utp.v3_0_hft.fields.ConsolidatedLowPriceField;
import omi.nasdaq.utdf.output.utp.v3_0_hft.fields.ConsolidatedPriceChangeIndicatorField;
import omi.nasdaq.utdf.output.utp.v3_0_hft.fields.ConsolidatedVolumeField;
import omi.nasdaq.utdf.output.utp.v3_0_hft.fields.MarketParticipantHighPriceField;
import omi.nasdaq.utdf.output.utp.v3_0_hft.fields.MarketParticipantLastPriceField;
import omi.nasdaq.utdf.output.utp.v3_0_hft.fields.MarketParticipantLowPriceField;
import omi.nasdaq.utdf.output.utp.v3_0_hft.fields.MarketParticipantVolumeField;
import omi.nasdaq.utdf.output.utp.v3_0_hft.fields.OriginalSaleConditionField;
import omi.nasdaq.utdf.output.utp.v3_0_hft.fields.OriginalSellersSaleDaysField;
import omi.nasdaq.utdf.output.utp.v3_0_hft.fields.OriginalTradeIdField;
import omi.nasdaq.utdf.output.utp.v3_0_hft.fields.OriginalTradePriceField;
import omi.nasdaq.utdf.output.utp.v3_0_hft.fields.OriginalTradeThroughExemptFlagField;
import omi.nasdaq.utdf.output.utp.v3_0_hft.fields.OriginalVolumeLongField;
import omi.nasdaq.utdf.output.utp.v3_0_hft.fields.SymbolLongField;
import omi.nasdaq.utdf.output.utp.v3_0_hft.fields.TimestampField;
import omi.nasdaq.utdf.output.utp.v3_0_hft.fields.TradeCancellationTypeField;
import omi.nasdaq.utdf.output.utp.v3_0_hft.types.Field;
import omi.nasdaq.utdf.output.utp.v3_0_hft.types.Message;
import omi.nasdaq.utdf.output.utp.v3_0_hft.types.PrintOptions;

/**
 * Represents the FractionalTradeCancelErrorMessage message from the Output protocol.
 *
 * <p>Fractional Trade Cancel/Error Message. Introduced with the Fractional Share Release on February 23, 2026.</p>
 */
public final class FractionalTradeCancelErrorMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 117;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Fractional Trade Cancel Error Message";

    /**
     * FINRA Timestamp, nanoseconds since Epoch. Set to 0 if from an exchange
     */
    private final TimestampField timestampField = new TimestampField();

    /**
     * Security symbol
     */
    private final SymbolLongField symbolLong = new SymbolLongField();

    /**
     * Trade Cancellation Type
     */
    private final TradeCancellationTypeField tradeCancellationType = new TradeCancellationTypeField();

    /**
     * Original Trade Id of the trade being canceled
     */
    private final OriginalTradeIdField originalTradeId = new OriginalTradeIdField();

    /**
     * Original Trade Price, 6 implied decimal places
     */
    private final OriginalTradePriceField originalTradePrice = new OriginalTradePriceField();

    /**
     * Original Volume, 6 implied decimal places
     */
    private final OriginalVolumeLongField originalVolumeLong = new OriginalVolumeLongField();

    /**
     * Original Sale Condition
     */
    private final OriginalSaleConditionField originalSaleCondition = new OriginalSaleConditionField();

    /**
     * Original Trade Through Exempt Flag
     */
    private final OriginalTradeThroughExemptFlagField originalTradeThroughExemptFlag = new OriginalTradeThroughExemptFlagField();

    /**
     * Original Seller's Sale Days
     */
    private final OriginalSellersSaleDaysField originalSellersSaleDays = new OriginalSellersSaleDaysField();

    /**
     * Consolidated High Price
     */
    private final ConsolidatedHighPriceField consolidatedHighPrice = new ConsolidatedHighPriceField();

    /**
     * Consolidated Low Price
     */
    private final ConsolidatedLowPriceField consolidatedLowPrice = new ConsolidatedLowPriceField();

    /**
     * Consolidated Last Price
     */
    private final ConsolidatedLastPriceField consolidatedLastPrice = new ConsolidatedLastPriceField();

    /**
     * Consolidated Volume
     */
    private final ConsolidatedVolumeField consolidatedVolume = new ConsolidatedVolumeField();

    /**
     * Consolidated Price Change Indicator
     */
    private final ConsolidatedPriceChangeIndicatorField consolidatedPriceChangeIndicator = new ConsolidatedPriceChangeIndicatorField();

    /**
     * Market Center Originator for consolidated last price
     */
    private final ConsolidatedLastPriceOriginatorField consolidatedLastPriceOriginator = new ConsolidatedLastPriceOriginatorField();

    /**
     * Market Participant High Price
     */
    private final MarketParticipantHighPriceField marketParticipantHighPrice = new MarketParticipantHighPriceField();

    /**
     * Market Participant Low Price
     */
    private final MarketParticipantLowPriceField marketParticipantLowPrice = new MarketParticipantLowPriceField();

    /**
     * Market Participant Last Price
     */
    private final MarketParticipantLastPriceField marketParticipantLastPrice = new MarketParticipantLastPriceField();

    /**
     * Market Participant Volume
     */
    private final MarketParticipantVolumeField marketParticipantVolume = new MarketParticipantVolumeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timestampField, symbolLong, tradeCancellationType, originalTradeId, originalTradePrice, originalVolumeLong, originalSaleCondition, originalTradeThroughExemptFlag, originalSellersSaleDays, consolidatedHighPrice, consolidatedLowPrice, consolidatedLastPrice, consolidatedVolume, consolidatedPriceChangeIndicator, consolidatedLastPriceOriginator, marketParticipantHighPrice, marketParticipantLowPrice, marketParticipantLastPrice, marketParticipantVolume);

    private byte[] buffer;

    private boolean decoded;

    /**
     * FINRA Timestamp, nanoseconds since Epoch. Set to 0 if from an exchange
     *
     * @return the Timestamp field
     */
    public TimestampField timestampField() {
        return timestampField;
    }

    /**
     * Security symbol
     *
     * @return the SymbolLong field
     */
    public SymbolLongField symbolLong() {
        return symbolLong;
    }

    /**
     * Trade Cancellation Type
     *
     * @return the TradeCancellationType field
     */
    public TradeCancellationTypeField tradeCancellationType() {
        return tradeCancellationType;
    }

    /**
     * Original Trade Id of the trade being canceled
     *
     * @return the OriginalTradeId field
     */
    public OriginalTradeIdField originalTradeId() {
        return originalTradeId;
    }

    /**
     * Original Trade Price, 6 implied decimal places
     *
     * @return the OriginalTradePrice field
     */
    public OriginalTradePriceField originalTradePrice() {
        return originalTradePrice;
    }

    /**
     * Original Volume, 6 implied decimal places
     *
     * @return the OriginalVolumeLong field
     */
    public OriginalVolumeLongField originalVolumeLong() {
        return originalVolumeLong;
    }

    /**
     * Original Sale Condition
     *
     * @return the OriginalSaleCondition field
     */
    public OriginalSaleConditionField originalSaleCondition() {
        return originalSaleCondition;
    }

    /**
     * Original Trade Through Exempt Flag
     *
     * @return the OriginalTradeThroughExemptFlag field
     */
    public OriginalTradeThroughExemptFlagField originalTradeThroughExemptFlag() {
        return originalTradeThroughExemptFlag;
    }

    /**
     * Original Seller's Sale Days
     *
     * @return the OriginalSellersSaleDays field
     */
    public OriginalSellersSaleDaysField originalSellersSaleDays() {
        return originalSellersSaleDays;
    }

    /**
     * Consolidated High Price
     *
     * @return the ConsolidatedHighPrice field
     */
    public ConsolidatedHighPriceField consolidatedHighPrice() {
        return consolidatedHighPrice;
    }

    /**
     * Consolidated Low Price
     *
     * @return the ConsolidatedLowPrice field
     */
    public ConsolidatedLowPriceField consolidatedLowPrice() {
        return consolidatedLowPrice;
    }

    /**
     * Consolidated Last Price
     *
     * @return the ConsolidatedLastPrice field
     */
    public ConsolidatedLastPriceField consolidatedLastPrice() {
        return consolidatedLastPrice;
    }

    /**
     * Consolidated Volume
     *
     * @return the ConsolidatedVolume field
     */
    public ConsolidatedVolumeField consolidatedVolume() {
        return consolidatedVolume;
    }

    /**
     * Consolidated Price Change Indicator
     *
     * @return the ConsolidatedPriceChangeIndicator field
     */
    public ConsolidatedPriceChangeIndicatorField consolidatedPriceChangeIndicator() {
        return consolidatedPriceChangeIndicator;
    }

    /**
     * Market Center Originator for consolidated last price
     *
     * @return the ConsolidatedLastPriceOriginator field
     */
    public ConsolidatedLastPriceOriginatorField consolidatedLastPriceOriginator() {
        return consolidatedLastPriceOriginator;
    }

    /**
     * Market Participant High Price
     *
     * @return the MarketParticipantHighPrice field
     */
    public MarketParticipantHighPriceField marketParticipantHighPrice() {
        return marketParticipantHighPrice;
    }

    /**
     * Market Participant Low Price
     *
     * @return the MarketParticipantLowPrice field
     */
    public MarketParticipantLowPriceField marketParticipantLowPrice() {
        return marketParticipantLowPrice;
    }

    /**
     * Market Participant Last Price
     *
     * @return the MarketParticipantLastPrice field
     */
    public MarketParticipantLastPriceField marketParticipantLastPrice() {
        return marketParticipantLastPrice;
    }

    /**
     * Market Participant Volume
     *
     * @return the MarketParticipantVolume field
     */
    public MarketParticipantVolumeField marketParticipantVolume() {
        return marketParticipantVolume;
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
        return Optional.ofNullable(timestampField.value());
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
        if (!timestampField.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampField.BYTE_LENGTH;
        if (!symbolLong.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolLongField.BYTE_LENGTH;
        if (!tradeCancellationType.parse(data, cursor)) {
            return false;
        }
        cursor += TradeCancellationTypeField.BYTE_LENGTH;
        if (!originalTradeId.parse(data, cursor)) {
            return false;
        }
        cursor += OriginalTradeIdField.BYTE_LENGTH;
        if (!originalTradePrice.parse(data, cursor)) {
            return false;
        }
        cursor += OriginalTradePriceField.BYTE_LENGTH;
        if (!originalVolumeLong.parse(data, cursor)) {
            return false;
        }
        cursor += OriginalVolumeLongField.BYTE_LENGTH;
        if (!originalSaleCondition.parse(data, cursor)) {
            return false;
        }
        cursor += OriginalSaleConditionField.BYTE_LENGTH;
        if (!originalTradeThroughExemptFlag.parse(data, cursor)) {
            return false;
        }
        cursor += OriginalTradeThroughExemptFlagField.BYTE_LENGTH;
        if (!originalSellersSaleDays.parse(data, cursor)) {
            return false;
        }
        cursor += OriginalSellersSaleDaysField.BYTE_LENGTH;
        if (!consolidatedHighPrice.parse(data, cursor)) {
            return false;
        }
        cursor += ConsolidatedHighPriceField.BYTE_LENGTH;
        if (!consolidatedLowPrice.parse(data, cursor)) {
            return false;
        }
        cursor += ConsolidatedLowPriceField.BYTE_LENGTH;
        if (!consolidatedLastPrice.parse(data, cursor)) {
            return false;
        }
        cursor += ConsolidatedLastPriceField.BYTE_LENGTH;
        if (!consolidatedVolume.parse(data, cursor)) {
            return false;
        }
        cursor += ConsolidatedVolumeField.BYTE_LENGTH;
        if (!consolidatedPriceChangeIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += ConsolidatedPriceChangeIndicatorField.BYTE_LENGTH;
        if (!consolidatedLastPriceOriginator.parse(data, cursor)) {
            return false;
        }
        cursor += ConsolidatedLastPriceOriginatorField.BYTE_LENGTH;
        if (!marketParticipantHighPrice.parse(data, cursor)) {
            return false;
        }
        cursor += MarketParticipantHighPriceField.BYTE_LENGTH;
        if (!marketParticipantLowPrice.parse(data, cursor)) {
            return false;
        }
        cursor += MarketParticipantLowPriceField.BYTE_LENGTH;
        if (!marketParticipantLastPrice.parse(data, cursor)) {
            return false;
        }
        cursor += MarketParticipantLastPriceField.BYTE_LENGTH;
        return marketParticipantVolume.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = timestampField.encode(data, cursor);
        cursor = symbolLong.encode(data, cursor);
        cursor = tradeCancellationType.encode(data, cursor);
        cursor = originalTradeId.encode(data, cursor);
        cursor = originalTradePrice.encode(data, cursor);
        cursor = originalVolumeLong.encode(data, cursor);
        cursor = originalSaleCondition.encode(data, cursor);
        cursor = originalTradeThroughExemptFlag.encode(data, cursor);
        cursor = originalSellersSaleDays.encode(data, cursor);
        cursor = consolidatedHighPrice.encode(data, cursor);
        cursor = consolidatedLowPrice.encode(data, cursor);
        cursor = consolidatedLastPrice.encode(data, cursor);
        cursor = consolidatedVolume.encode(data, cursor);
        cursor = consolidatedPriceChangeIndicator.encode(data, cursor);
        cursor = consolidatedLastPriceOriginator.encode(data, cursor);
        cursor = marketParticipantHighPrice.encode(data, cursor);
        cursor = marketParticipantLowPrice.encode(data, cursor);
        cursor = marketParticipantLastPrice.encode(data, cursor);
        cursor = marketParticipantVolume.encode(data, cursor);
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
            case "Timestamp" -> Optional.of(timestampField);
            case "SymbolLong" -> Optional.of(symbolLong);
            case "TradeCancellationType" -> Optional.of(tradeCancellationType);
            case "OriginalTradeId" -> Optional.of(originalTradeId);
            case "OriginalTradePrice" -> Optional.of(originalTradePrice);
            case "OriginalVolumeLong" -> Optional.of(originalVolumeLong);
            case "OriginalSaleCondition" -> Optional.of(originalSaleCondition);
            case "OriginalTradeThroughExemptFlag" -> Optional.of(originalTradeThroughExemptFlag);
            case "OriginalSellersSaleDays" -> Optional.of(originalSellersSaleDays);
            case "ConsolidatedHighPrice" -> Optional.of(consolidatedHighPrice);
            case "ConsolidatedLowPrice" -> Optional.of(consolidatedLowPrice);
            case "ConsolidatedLastPrice" -> Optional.of(consolidatedLastPrice);
            case "ConsolidatedVolume" -> Optional.of(consolidatedVolume);
            case "ConsolidatedPriceChangeIndicator" -> Optional.of(consolidatedPriceChangeIndicator);
            case "ConsolidatedLastPriceOriginator" -> Optional.of(consolidatedLastPriceOriginator);
            case "MarketParticipantHighPrice" -> Optional.of(marketParticipantHighPrice);
            case "MarketParticipantLowPrice" -> Optional.of(marketParticipantLowPrice);
            case "MarketParticipantLastPrice" -> Optional.of(marketParticipantLastPrice);
            case "MarketParticipantVolume" -> Optional.of(marketParticipantVolume);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof FractionalTradeCancelErrorMessage message)) {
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
        if (!(other instanceof FractionalTradeCancelErrorMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
