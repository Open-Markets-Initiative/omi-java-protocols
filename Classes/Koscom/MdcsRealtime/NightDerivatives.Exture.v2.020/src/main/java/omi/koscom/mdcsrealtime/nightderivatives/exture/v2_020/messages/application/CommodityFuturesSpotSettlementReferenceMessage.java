package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.BisAnnouncementDateField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.BisAnnouncementTimeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.BisTimeOfInputtingYieldRateField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.BisYieldRatioField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.IsinOfBaseIssueForPaymentField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.KtbIsinField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.UnderlyingAssetIdField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.Field;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.Message;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.PrintOptions;

/**
 * Represents the CommodityFuturesSpotSettlementReferenceMessage message from the NightDerivatives protocol.
 *
 * <p>Commodity Futures Spot Market Info Settlement Reference.</p>
 */
public final class CommodityFuturesSpotSettlementReferenceMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 55;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Commodity Futures Spot Settlement Reference Message";

    /**
     * BIS_Announcement Date.
     */
    private final BisAnnouncementDateField bisAnnouncementDate = new BisAnnouncementDateField();

    /**
     * BIS_Announcement Time (HHMMSS).
     */
    private final BisAnnouncementTimeField bisAnnouncementTime = new BisAnnouncementTimeField();

    /**
     * Underlying Asset ID of Derivatives.
     */
    private final UnderlyingAssetIdField underlyingAssetId = new UnderlyingAssetIdField();

    /**
     * BIS_Yield Ratio.
     */
    private final BisYieldRatioField bisYieldRatio = new BisYieldRatioField();

    /**
     * ISIN of Base Issue for Payment.
     */
    private final IsinOfBaseIssueForPaymentField isinOfBaseIssueForPayment = new IsinOfBaseIssueForPaymentField();

    /**
     * KTB_ISIN.
     */
    private final KtbIsinField ktbIsin = new KtbIsinField();

    /**
     * BIS_Time of Inputting Yield Rate (HHMM or HH" ").
     */
    private final BisTimeOfInputtingYieldRateField bisTimeOfInputtingYieldRate = new BisTimeOfInputtingYieldRateField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(bisAnnouncementDate, bisAnnouncementTime, underlyingAssetId, bisYieldRatio, isinOfBaseIssueForPayment, ktbIsin, bisTimeOfInputtingYieldRate, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * BIS_Announcement Date.
     *
     * @return the BisAnnouncementDate field
     */
    public BisAnnouncementDateField bisAnnouncementDate() {
        return bisAnnouncementDate;
    }

    /**
     * BIS_Announcement Time (HHMMSS).
     *
     * @return the BisAnnouncementTime field
     */
    public BisAnnouncementTimeField bisAnnouncementTime() {
        return bisAnnouncementTime;
    }

    /**
     * Underlying Asset ID of Derivatives.
     *
     * @return the UnderlyingAssetId field
     */
    public UnderlyingAssetIdField underlyingAssetId() {
        return underlyingAssetId;
    }

    /**
     * BIS_Yield Ratio.
     *
     * @return the BisYieldRatio field
     */
    public BisYieldRatioField bisYieldRatio() {
        return bisYieldRatio;
    }

    /**
     * ISIN of Base Issue for Payment.
     *
     * @return the IsinOfBaseIssueForPayment field
     */
    public IsinOfBaseIssueForPaymentField isinOfBaseIssueForPayment() {
        return isinOfBaseIssueForPayment;
    }

    /**
     * KTB_ISIN.
     *
     * @return the KtbIsin field
     */
    public KtbIsinField ktbIsin() {
        return ktbIsin;
    }

    /**
     * BIS_Time of Inputting Yield Rate (HHMM or HH" ").
     *
     * @return the BisTimeOfInputtingYieldRate field
     */
    public BisTimeOfInputtingYieldRateField bisTimeOfInputtingYieldRate() {
        return bisTimeOfInputtingYieldRate;
    }

    /**
     * End of text sentinel (0xFF).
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
        if (!bisAnnouncementDate.parse(data, cursor)) {
            return false;
        }
        cursor += BisAnnouncementDateField.BYTE_LENGTH;
        if (!bisAnnouncementTime.parse(data, cursor)) {
            return false;
        }
        cursor += BisAnnouncementTimeField.BYTE_LENGTH;
        if (!underlyingAssetId.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingAssetIdField.BYTE_LENGTH;
        if (!bisYieldRatio.parse(data, cursor)) {
            return false;
        }
        cursor += BisYieldRatioField.BYTE_LENGTH;
        if (!isinOfBaseIssueForPayment.parse(data, cursor)) {
            return false;
        }
        cursor += IsinOfBaseIssueForPaymentField.BYTE_LENGTH;
        if (!ktbIsin.parse(data, cursor)) {
            return false;
        }
        cursor += KtbIsinField.BYTE_LENGTH;
        if (!bisTimeOfInputtingYieldRate.parse(data, cursor)) {
            return false;
        }
        cursor += BisTimeOfInputtingYieldRateField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = bisAnnouncementDate.encode(data, cursor);
        cursor = bisAnnouncementTime.encode(data, cursor);
        cursor = underlyingAssetId.encode(data, cursor);
        cursor = bisYieldRatio.encode(data, cursor);
        cursor = isinOfBaseIssueForPayment.encode(data, cursor);
        cursor = ktbIsin.encode(data, cursor);
        cursor = bisTimeOfInputtingYieldRate.encode(data, cursor);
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
            case "BisAnnouncementDate" -> Optional.of(bisAnnouncementDate);
            case "BisAnnouncementTime" -> Optional.of(bisAnnouncementTime);
            case "UnderlyingAssetId" -> Optional.of(underlyingAssetId);
            case "BisYieldRatio" -> Optional.of(bisYieldRatio);
            case "IsinOfBaseIssueForPayment" -> Optional.of(isinOfBaseIssueForPayment);
            case "KtbIsin" -> Optional.of(ktbIsin);
            case "BisTimeOfInputtingYieldRate" -> Optional.of(bisTimeOfInputtingYieldRate);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof CommodityFuturesSpotSettlementReferenceMessage message)) {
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
        if (!(other instanceof CommodityFuturesSpotSettlementReferenceMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
