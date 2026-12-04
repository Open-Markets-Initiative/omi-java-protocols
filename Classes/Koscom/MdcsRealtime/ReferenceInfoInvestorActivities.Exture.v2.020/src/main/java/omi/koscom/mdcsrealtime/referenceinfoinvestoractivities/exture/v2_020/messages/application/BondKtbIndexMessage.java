package omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.AverageForwardYtmField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.AverageYtmField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.BaseDateField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.BaseTimeField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.BondIndexIdField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.CallReinvestmentIndexKtbField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.CleanPriceIndexKtbField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.ConvexityField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.DurationField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.FuturesBasisPriceField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.MarketPriceIndexKtbField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.TotalProfitIndexField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.ZeroReinvestmentIndexKtbField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.types.Field;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.types.Message;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.types.PrintOptions;

/**
 * Represents the BondKtbIndexMessage message from the ReferenceInfoInvestorActivities protocol.
 *
 * <p>Bond KTB Index intraday calculation. Reports total profit, clean price, market price, call and zero re-investment indices, futures basis price, duration, convexity, and YTM for one KTB-based Bond Index ID.</p>
 */
public final class BondKtbIndexMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 114;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Bond Ktb Index Message";

    /**
     * Bond index identifier. Examples: BGG01T (KTB Index), BGG03T (KTB 10Y Index).
     */
    private final BondIndexIdField bondIndexId = new BondIndexIdField();

    /**
     * Base date for the index calculation in YYYYMMDD format.
     */
    private final BaseDateField baseDate = new BaseDateField();

    /**
     * Base time for the index calculation in HHMMSS format.
     */
    private final BaseTimeField baseTime = new BaseTimeField();

    /**
     * Total profit index (11 ASCII digits with 4 implied decimal places).
     */
    private final TotalProfitIndexField totalProfitIndex = new TotalProfitIndexField();

    /**
     * Clean price index (11 ASCII digits with 4 implied decimal places).
     */
    private final CleanPriceIndexKtbField cleanPriceIndexKtb = new CleanPriceIndexKtbField();

    /**
     * Market price index (11 ASCII digits with 4 implied decimal places).
     */
    private final MarketPriceIndexKtbField marketPriceIndexKtb = new MarketPriceIndexKtbField();

    /**
     * Call re-investment index (11 ASCII digits with 4 implied decimal places).
     */
    private final CallReinvestmentIndexKtbField callReinvestmentIndexKtb = new CallReinvestmentIndexKtbField();

    /**
     * Zero re-investment index (11 ASCII digits with 4 implied decimal places).
     */
    private final ZeroReinvestmentIndexKtbField zeroReinvestmentIndexKtb = new ZeroReinvestmentIndexKtbField();

    /**
     * Futures basis price (10 ASCII digits with 2 implied decimal places).
     */
    private final FuturesBasisPriceField futuresBasisPrice = new FuturesBasisPriceField();

    /**
     * Bond index average duration (7 ASCII digits with 3 implied decimal places).
     */
    private final DurationField duration = new DurationField();

    /**
     * Bond index average convexity (7 ASCII digits with 3 implied decimal places).
     */
    private final ConvexityField convexity = new ConvexityField();

    /**
     * Average yield to maturity (7 ASCII digits with 3 implied decimal places). Unit: percent.
     */
    private final AverageYtmField averageYtm = new AverageYtmField();

    /**
     * Average forward yield to maturity (7 ASCII digits with 3 implied decimal places). Unit: percent.
     */
    private final AverageForwardYtmField averageForwardYtm = new AverageForwardYtmField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(bondIndexId, baseDate, baseTime, totalProfitIndex, cleanPriceIndexKtb, marketPriceIndexKtb, callReinvestmentIndexKtb, zeroReinvestmentIndexKtb, futuresBasisPrice, duration, convexity, averageYtm, averageForwardYtm, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Bond index identifier. Examples: BGG01T (KTB Index), BGG03T (KTB 10Y Index).
     *
     * @return the BondIndexId field
     */
    public BondIndexIdField bondIndexId() {
        return bondIndexId;
    }

    /**
     * Base date for the index calculation in YYYYMMDD format.
     *
     * @return the BaseDate field
     */
    public BaseDateField baseDate() {
        return baseDate;
    }

    /**
     * Base time for the index calculation in HHMMSS format.
     *
     * @return the BaseTime field
     */
    public BaseTimeField baseTime() {
        return baseTime;
    }

    /**
     * Total profit index (11 ASCII digits with 4 implied decimal places).
     *
     * @return the TotalProfitIndex field
     */
    public TotalProfitIndexField totalProfitIndex() {
        return totalProfitIndex;
    }

    /**
     * Clean price index (11 ASCII digits with 4 implied decimal places).
     *
     * @return the CleanPriceIndexKtb field
     */
    public CleanPriceIndexKtbField cleanPriceIndexKtb() {
        return cleanPriceIndexKtb;
    }

    /**
     * Market price index (11 ASCII digits with 4 implied decimal places).
     *
     * @return the MarketPriceIndexKtb field
     */
    public MarketPriceIndexKtbField marketPriceIndexKtb() {
        return marketPriceIndexKtb;
    }

    /**
     * Call re-investment index (11 ASCII digits with 4 implied decimal places).
     *
     * @return the CallReinvestmentIndexKtb field
     */
    public CallReinvestmentIndexKtbField callReinvestmentIndexKtb() {
        return callReinvestmentIndexKtb;
    }

    /**
     * Zero re-investment index (11 ASCII digits with 4 implied decimal places).
     *
     * @return the ZeroReinvestmentIndexKtb field
     */
    public ZeroReinvestmentIndexKtbField zeroReinvestmentIndexKtb() {
        return zeroReinvestmentIndexKtb;
    }

    /**
     * Futures basis price (10 ASCII digits with 2 implied decimal places).
     *
     * @return the FuturesBasisPrice field
     */
    public FuturesBasisPriceField futuresBasisPrice() {
        return futuresBasisPrice;
    }

    /**
     * Bond index average duration (7 ASCII digits with 3 implied decimal places).
     *
     * @return the Duration field
     */
    public DurationField duration() {
        return duration;
    }

    /**
     * Bond index average convexity (7 ASCII digits with 3 implied decimal places).
     *
     * @return the Convexity field
     */
    public ConvexityField convexity() {
        return convexity;
    }

    /**
     * Average yield to maturity (7 ASCII digits with 3 implied decimal places). Unit: percent.
     *
     * @return the AverageYtm field
     */
    public AverageYtmField averageYtm() {
        return averageYtm;
    }

    /**
     * Average forward yield to maturity (7 ASCII digits with 3 implied decimal places). Unit: percent.
     *
     * @return the AverageForwardYtm field
     */
    public AverageForwardYtmField averageForwardYtm() {
        return averageForwardYtm;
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
        if (!bondIndexId.parse(data, cursor)) {
            return false;
        }
        cursor += BondIndexIdField.BYTE_LENGTH;
        if (!baseDate.parse(data, cursor)) {
            return false;
        }
        cursor += BaseDateField.BYTE_LENGTH;
        if (!baseTime.parse(data, cursor)) {
            return false;
        }
        cursor += BaseTimeField.BYTE_LENGTH;
        if (!totalProfitIndex.parse(data, cursor)) {
            return false;
        }
        cursor += TotalProfitIndexField.BYTE_LENGTH;
        if (!cleanPriceIndexKtb.parse(data, cursor)) {
            return false;
        }
        cursor += CleanPriceIndexKtbField.BYTE_LENGTH;
        if (!marketPriceIndexKtb.parse(data, cursor)) {
            return false;
        }
        cursor += MarketPriceIndexKtbField.BYTE_LENGTH;
        if (!callReinvestmentIndexKtb.parse(data, cursor)) {
            return false;
        }
        cursor += CallReinvestmentIndexKtbField.BYTE_LENGTH;
        if (!zeroReinvestmentIndexKtb.parse(data, cursor)) {
            return false;
        }
        cursor += ZeroReinvestmentIndexKtbField.BYTE_LENGTH;
        if (!futuresBasisPrice.parse(data, cursor)) {
            return false;
        }
        cursor += FuturesBasisPriceField.BYTE_LENGTH;
        if (!duration.parse(data, cursor)) {
            return false;
        }
        cursor += DurationField.BYTE_LENGTH;
        if (!convexity.parse(data, cursor)) {
            return false;
        }
        cursor += ConvexityField.BYTE_LENGTH;
        if (!averageYtm.parse(data, cursor)) {
            return false;
        }
        cursor += AverageYtmField.BYTE_LENGTH;
        if (!averageForwardYtm.parse(data, cursor)) {
            return false;
        }
        cursor += AverageForwardYtmField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = bondIndexId.encode(data, cursor);
        cursor = baseDate.encode(data, cursor);
        cursor = baseTime.encode(data, cursor);
        cursor = totalProfitIndex.encode(data, cursor);
        cursor = cleanPriceIndexKtb.encode(data, cursor);
        cursor = marketPriceIndexKtb.encode(data, cursor);
        cursor = callReinvestmentIndexKtb.encode(data, cursor);
        cursor = zeroReinvestmentIndexKtb.encode(data, cursor);
        cursor = futuresBasisPrice.encode(data, cursor);
        cursor = duration.encode(data, cursor);
        cursor = convexity.encode(data, cursor);
        cursor = averageYtm.encode(data, cursor);
        cursor = averageForwardYtm.encode(data, cursor);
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
            case "BondIndexId" -> Optional.of(bondIndexId);
            case "BaseDate" -> Optional.of(baseDate);
            case "BaseTime" -> Optional.of(baseTime);
            case "TotalProfitIndex" -> Optional.of(totalProfitIndex);
            case "CleanPriceIndexKtb" -> Optional.of(cleanPriceIndexKtb);
            case "MarketPriceIndexKtb" -> Optional.of(marketPriceIndexKtb);
            case "CallReinvestmentIndexKtb" -> Optional.of(callReinvestmentIndexKtb);
            case "ZeroReinvestmentIndexKtb" -> Optional.of(zeroReinvestmentIndexKtb);
            case "FuturesBasisPrice" -> Optional.of(futuresBasisPrice);
            case "Duration" -> Optional.of(duration);
            case "Convexity" -> Optional.of(convexity);
            case "AverageYtm" -> Optional.of(averageYtm);
            case "AverageForwardYtm" -> Optional.of(averageForwardYtm);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof BondKtbIndexMessage message)) {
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
        if (!(other instanceof BondKtbIndexMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
