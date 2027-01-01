package omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.AverageConvexityField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.AverageCouponPriceField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.AverageDurationField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.AverageRemainingMaturityPriceField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.AverageYldField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.CalculatingDateField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.CleanPriceIndexField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.IndexIdField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.MarketPriceIndexField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.MessageSequenceNumberTreasuryField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.TotalEarningsIndexField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.types.Field;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.types.Message;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.types.PrintOptions;

/**
 * Represents the KrxUsTreasuryBond10YIndexMessage message from the IndexProduct2 protocol.
 *
 * <p>KRX U.S. Treasury Bond 10Y Index, end of day. Batch data sent at 19:00:00.</p>
 */
public final class KrxUsTreasuryBond10YIndexMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 151;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Krx Us Treasury Bond 10 Y Index Message";

    /**
     * Message Sequence Number.
     */
    private final MessageSequenceNumberTreasuryField messageSequenceNumberTreasury = new MessageSequenceNumberTreasuryField();

    /**
     * Calculating Date. YYYYMMDD.
     */
    private final CalculatingDateField calculatingDate = new CalculatingDateField();

    /**
     * Index identifier. Refer to Code Table sheet "Index List by Contracts (Real-Time)".
     */
    private final IndexIdField indexId = new IndexIdField();

    /**
     * Total Earnings Index.
     */
    private final TotalEarningsIndexField totalEarningsIndex = new TotalEarningsIndexField();

    /**
     * Clean Price Index.
     */
    private final CleanPriceIndexField cleanPriceIndex = new CleanPriceIndexField();

    /**
     * Market Price Index.
     */
    private final MarketPriceIndexField marketPriceIndex = new MarketPriceIndexField();

    /**
     * Average Duration.
     */
    private final AverageDurationField averageDuration = new AverageDurationField();

    /**
     * Average Convexity.
     */
    private final AverageConvexityField averageConvexity = new AverageConvexityField();

    /**
     * Average YLD. Unit: percent.
     */
    private final AverageYldField averageYld = new AverageYldField();

    /**
     * Average Coupon Price. Unit: percent.
     */
    private final AverageCouponPriceField averageCouponPrice = new AverageCouponPriceField();

    /**
     * Average Remaining Maturity Price. Unit: year.
     */
    private final AverageRemainingMaturityPriceField averageRemainingMaturityPrice = new AverageRemainingMaturityPriceField();

    /**
     * End of text sentinel (0xFF) marking the end of the message.
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumberTreasury, calculatingDate, indexId, totalEarningsIndex, cleanPriceIndex, marketPriceIndex, averageDuration, averageConvexity, averageYld, averageCouponPrice, averageRemainingMaturityPrice, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Message Sequence Number.
     *
     * @return the MessageSequenceNumberTreasury field
     */
    public MessageSequenceNumberTreasuryField messageSequenceNumberTreasury() {
        return messageSequenceNumberTreasury;
    }

    /**
     * Calculating Date. YYYYMMDD.
     *
     * @return the CalculatingDate field
     */
    public CalculatingDateField calculatingDate() {
        return calculatingDate;
    }

    /**
     * Index identifier. Refer to Code Table sheet "Index List by Contracts (Real-Time)".
     *
     * @return the IndexId field
     */
    public IndexIdField indexId() {
        return indexId;
    }

    /**
     * Total Earnings Index.
     *
     * @return the TotalEarningsIndex field
     */
    public TotalEarningsIndexField totalEarningsIndex() {
        return totalEarningsIndex;
    }

    /**
     * Clean Price Index.
     *
     * @return the CleanPriceIndex field
     */
    public CleanPriceIndexField cleanPriceIndex() {
        return cleanPriceIndex;
    }

    /**
     * Market Price Index.
     *
     * @return the MarketPriceIndex field
     */
    public MarketPriceIndexField marketPriceIndex() {
        return marketPriceIndex;
    }

    /**
     * Average Duration.
     *
     * @return the AverageDuration field
     */
    public AverageDurationField averageDuration() {
        return averageDuration;
    }

    /**
     * Average Convexity.
     *
     * @return the AverageConvexity field
     */
    public AverageConvexityField averageConvexity() {
        return averageConvexity;
    }

    /**
     * Average YLD. Unit: percent.
     *
     * @return the AverageYld field
     */
    public AverageYldField averageYld() {
        return averageYld;
    }

    /**
     * Average Coupon Price. Unit: percent.
     *
     * @return the AverageCouponPrice field
     */
    public AverageCouponPriceField averageCouponPrice() {
        return averageCouponPrice;
    }

    /**
     * Average Remaining Maturity Price. Unit: year.
     *
     * @return the AverageRemainingMaturityPrice field
     */
    public AverageRemainingMaturityPriceField averageRemainingMaturityPrice() {
        return averageRemainingMaturityPrice;
    }

    /**
     * End of text sentinel (0xFF) marking the end of the message.
     *
     * @return the EndKeyword field
     */
    public EndKeywordField endKeyword() {
        return endKeyword;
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
        if (!messageSequenceNumberTreasury.parse(data, cursor)) {
            return false;
        }
        cursor += MessageSequenceNumberTreasuryField.BYTE_LENGTH;
        if (!calculatingDate.parse(data, cursor)) {
            return false;
        }
        cursor += CalculatingDateField.BYTE_LENGTH;
        if (!indexId.parse(data, cursor)) {
            return false;
        }
        cursor += IndexIdField.BYTE_LENGTH;
        if (!totalEarningsIndex.parse(data, cursor)) {
            return false;
        }
        cursor += TotalEarningsIndexField.BYTE_LENGTH;
        if (!cleanPriceIndex.parse(data, cursor)) {
            return false;
        }
        cursor += CleanPriceIndexField.BYTE_LENGTH;
        if (!marketPriceIndex.parse(data, cursor)) {
            return false;
        }
        cursor += MarketPriceIndexField.BYTE_LENGTH;
        if (!averageDuration.parse(data, cursor)) {
            return false;
        }
        cursor += AverageDurationField.BYTE_LENGTH;
        if (!averageConvexity.parse(data, cursor)) {
            return false;
        }
        cursor += AverageConvexityField.BYTE_LENGTH;
        if (!averageYld.parse(data, cursor)) {
            return false;
        }
        cursor += AverageYldField.BYTE_LENGTH;
        if (!averageCouponPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AverageCouponPriceField.BYTE_LENGTH;
        if (!averageRemainingMaturityPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AverageRemainingMaturityPriceField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = messageSequenceNumberTreasury.encode(data, cursor);
        cursor = calculatingDate.encode(data, cursor);
        cursor = indexId.encode(data, cursor);
        cursor = totalEarningsIndex.encode(data, cursor);
        cursor = cleanPriceIndex.encode(data, cursor);
        cursor = marketPriceIndex.encode(data, cursor);
        cursor = averageDuration.encode(data, cursor);
        cursor = averageConvexity.encode(data, cursor);
        cursor = averageYld.encode(data, cursor);
        cursor = averageCouponPrice.encode(data, cursor);
        cursor = averageRemainingMaturityPrice.encode(data, cursor);
        cursor = endKeyword.encode(data, cursor);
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
            case "MessageSequenceNumberTreasury" -> Optional.of(messageSequenceNumberTreasury);
            case "CalculatingDate" -> Optional.of(calculatingDate);
            case "IndexId" -> Optional.of(indexId);
            case "TotalEarningsIndex" -> Optional.of(totalEarningsIndex);
            case "CleanPriceIndex" -> Optional.of(cleanPriceIndex);
            case "MarketPriceIndex" -> Optional.of(marketPriceIndex);
            case "AverageDuration" -> Optional.of(averageDuration);
            case "AverageConvexity" -> Optional.of(averageConvexity);
            case "AverageYld" -> Optional.of(averageYld);
            case "AverageCouponPrice" -> Optional.of(averageCouponPrice);
            case "AverageRemainingMaturityPrice" -> Optional.of(averageRemainingMaturityPrice);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof KrxUsTreasuryBond10YIndexMessage message)) {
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
        if (!(other instanceof KrxUsTreasuryBond10YIndexMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
