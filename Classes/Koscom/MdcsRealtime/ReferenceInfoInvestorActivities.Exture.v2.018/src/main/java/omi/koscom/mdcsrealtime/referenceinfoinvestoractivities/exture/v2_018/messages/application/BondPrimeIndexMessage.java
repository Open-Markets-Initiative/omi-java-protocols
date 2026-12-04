package omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.fields.AverageConvexityField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.fields.AverageDurationField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.fields.AverageYldField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.fields.CalculatingDateField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.fields.CalculatingTimeField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.fields.CleanPriceIndexKrxField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.fields.CleanPriceIndexWeightField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.fields.GroupCodeField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.fields.MaturityCodeField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.fields.TotalEarningsIndexField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.fields.TotalEarningsIndexWeightField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.fields.TransmissionTimeField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.fields.WeightOfCleanIndexValueForIntegrityIndexWeightField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.fields.WeightOfSumIndexValueForIntegrityIndexWeightField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.types.Field;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.types.Message;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.types.PrintOptions;

/**
 * Represents the BondPrimeIndexMessage message from the ReferenceInfoInvestorActivities protocol.
 *
 * <p>Bond Prime Index intraday calculation. Reports clean and total-earnings index values plus their weighted variants and average duration / convexity / yield for one Group Code and Maturity Code pair.</p>
 */
public final class BondPrimeIndexMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 177;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Bond Prime Index Message";

    /**
     * Calculation date in YYYYMMDD format.
     */
    private final CalculatingDateField calculatingDate = new CalculatingDateField();

    /**
     * Calculation time in HHMMSS plus two trailing spaces.
     */
    private final CalculatingTimeField calculatingTime = new CalculatingTimeField();

    /**
     * Bond Prime Index Group Code. JA000 group identifier; check the TR-CODE for the specific group.
     */
    private final GroupCodeField groupCode = new GroupCodeField();

    /**
     * Bond Prime Index Maturity Code. JA000 maturity identifier; check the TR-CODE for the specific maturity bucket.
     */
    private final MaturityCodeField maturityCode = new MaturityCodeField();

    /**
     * Clean price index value (16 ASCII digits with 6 implied decimal places).
     */
    private final CleanPriceIndexKrxField cleanPriceIndexKrx = new CleanPriceIndexKrxField();

    /**
     * Total earnings index value (16 ASCII digits with 6 implied decimal places).
     */
    private final TotalEarningsIndexField totalEarningsIndex = new TotalEarningsIndexField();

    /**
     * Weighted clean price index value (16 ASCII digits with 6 implied decimal places).
     */
    private final CleanPriceIndexWeightField cleanPriceIndexWeight = new CleanPriceIndexWeightField();

    /**
     * Weighted total earnings index value (16 ASCII digits with 6 implied decimal places).
     */
    private final TotalEarningsIndexWeightField totalEarningsIndexWeight = new TotalEarningsIndexWeightField();

    /**
     * Integrity-index weight for the clean index value (16 ASCII digits with 6 implied decimal places).
     */
    private final WeightOfCleanIndexValueForIntegrityIndexWeightField weightOfCleanIndexValueForIntegrityIndexWeight = new WeightOfCleanIndexValueForIntegrityIndexWeightField();

    /**
     * Integrity-index weight for the sum index value (16 ASCII digits with 6 implied decimal places).
     */
    private final WeightOfSumIndexValueForIntegrityIndexWeightField weightOfSumIndexValueForIntegrityIndexWeight = new WeightOfSumIndexValueForIntegrityIndexWeightField();

    /**
     * Average duration across the index constituents (16 ASCII digits with 6 implied decimal places).
     */
    private final AverageDurationField averageDuration = new AverageDurationField();

    /**
     * Average convexity across the index constituents (16 ASCII digits with 6 implied decimal places).
     */
    private final AverageConvexityField averageConvexity = new AverageConvexityField();

    /**
     * Average yield across the index constituents (16 ASCII digits with 6 implied decimal places). Unit: percent.
     */
    private final AverageYldField averageYld = new AverageYldField();

    /**
     * Transmission time in HHMMSSMM format (8 ASCII digits).
     */
    private final TransmissionTimeField transmissionTime = new TransmissionTimeField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(calculatingDate, calculatingTime, groupCode, maturityCode, cleanPriceIndexKrx, totalEarningsIndex, cleanPriceIndexWeight, totalEarningsIndexWeight, weightOfCleanIndexValueForIntegrityIndexWeight, weightOfSumIndexValueForIntegrityIndexWeight, averageDuration, averageConvexity, averageYld, transmissionTime, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Calculation date in YYYYMMDD format.
     *
     * @return the CalculatingDate field
     */
    public CalculatingDateField calculatingDate() {
        return calculatingDate;
    }

    /**
     * Calculation time in HHMMSS plus two trailing spaces.
     *
     * @return the CalculatingTime field
     */
    public CalculatingTimeField calculatingTime() {
        return calculatingTime;
    }

    /**
     * Bond Prime Index Group Code. JA000 group identifier; check the TR-CODE for the specific group.
     *
     * @return the GroupCode field
     */
    public GroupCodeField groupCode() {
        return groupCode;
    }

    /**
     * Bond Prime Index Maturity Code. JA000 maturity identifier; check the TR-CODE for the specific maturity bucket.
     *
     * @return the MaturityCode field
     */
    public MaturityCodeField maturityCode() {
        return maturityCode;
    }

    /**
     * Clean price index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the CleanPriceIndexKrx field
     */
    public CleanPriceIndexKrxField cleanPriceIndexKrx() {
        return cleanPriceIndexKrx;
    }

    /**
     * Total earnings index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the TotalEarningsIndex field
     */
    public TotalEarningsIndexField totalEarningsIndex() {
        return totalEarningsIndex;
    }

    /**
     * Weighted clean price index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the CleanPriceIndexWeight field
     */
    public CleanPriceIndexWeightField cleanPriceIndexWeight() {
        return cleanPriceIndexWeight;
    }

    /**
     * Weighted total earnings index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the TotalEarningsIndexWeight field
     */
    public TotalEarningsIndexWeightField totalEarningsIndexWeight() {
        return totalEarningsIndexWeight;
    }

    /**
     * Integrity-index weight for the clean index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the WeightOfCleanIndexValueForIntegrityIndexWeight field
     */
    public WeightOfCleanIndexValueForIntegrityIndexWeightField weightOfCleanIndexValueForIntegrityIndexWeight() {
        return weightOfCleanIndexValueForIntegrityIndexWeight;
    }

    /**
     * Integrity-index weight for the sum index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the WeightOfSumIndexValueForIntegrityIndexWeight field
     */
    public WeightOfSumIndexValueForIntegrityIndexWeightField weightOfSumIndexValueForIntegrityIndexWeight() {
        return weightOfSumIndexValueForIntegrityIndexWeight;
    }

    /**
     * Average duration across the index constituents (16 ASCII digits with 6 implied decimal places).
     *
     * @return the AverageDuration field
     */
    public AverageDurationField averageDuration() {
        return averageDuration;
    }

    /**
     * Average convexity across the index constituents (16 ASCII digits with 6 implied decimal places).
     *
     * @return the AverageConvexity field
     */
    public AverageConvexityField averageConvexity() {
        return averageConvexity;
    }

    /**
     * Average yield across the index constituents (16 ASCII digits with 6 implied decimal places). Unit: percent.
     *
     * @return the AverageYld field
     */
    public AverageYldField averageYld() {
        return averageYld;
    }

    /**
     * Transmission time in HHMMSSMM format (8 ASCII digits).
     *
     * @return the TransmissionTime field
     */
    public TransmissionTimeField transmissionTime() {
        return transmissionTime;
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
        if (!calculatingDate.parse(data, cursor)) {
            return false;
        }
        cursor += CalculatingDateField.BYTE_LENGTH;
        if (!calculatingTime.parse(data, cursor)) {
            return false;
        }
        cursor += CalculatingTimeField.BYTE_LENGTH;
        if (!groupCode.parse(data, cursor)) {
            return false;
        }
        cursor += GroupCodeField.BYTE_LENGTH;
        if (!maturityCode.parse(data, cursor)) {
            return false;
        }
        cursor += MaturityCodeField.BYTE_LENGTH;
        if (!cleanPriceIndexKrx.parse(data, cursor)) {
            return false;
        }
        cursor += CleanPriceIndexKrxField.BYTE_LENGTH;
        if (!totalEarningsIndex.parse(data, cursor)) {
            return false;
        }
        cursor += TotalEarningsIndexField.BYTE_LENGTH;
        if (!cleanPriceIndexWeight.parse(data, cursor)) {
            return false;
        }
        cursor += CleanPriceIndexWeightField.BYTE_LENGTH;
        if (!totalEarningsIndexWeight.parse(data, cursor)) {
            return false;
        }
        cursor += TotalEarningsIndexWeightField.BYTE_LENGTH;
        if (!weightOfCleanIndexValueForIntegrityIndexWeight.parse(data, cursor)) {
            return false;
        }
        cursor += WeightOfCleanIndexValueForIntegrityIndexWeightField.BYTE_LENGTH;
        if (!weightOfSumIndexValueForIntegrityIndexWeight.parse(data, cursor)) {
            return false;
        }
        cursor += WeightOfSumIndexValueForIntegrityIndexWeightField.BYTE_LENGTH;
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
        if (!transmissionTime.parse(data, cursor)) {
            return false;
        }
        cursor += TransmissionTimeField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = calculatingDate.encode(data, cursor);
        cursor = calculatingTime.encode(data, cursor);
        cursor = groupCode.encode(data, cursor);
        cursor = maturityCode.encode(data, cursor);
        cursor = cleanPriceIndexKrx.encode(data, cursor);
        cursor = totalEarningsIndex.encode(data, cursor);
        cursor = cleanPriceIndexWeight.encode(data, cursor);
        cursor = totalEarningsIndexWeight.encode(data, cursor);
        cursor = weightOfCleanIndexValueForIntegrityIndexWeight.encode(data, cursor);
        cursor = weightOfSumIndexValueForIntegrityIndexWeight.encode(data, cursor);
        cursor = averageDuration.encode(data, cursor);
        cursor = averageConvexity.encode(data, cursor);
        cursor = averageYld.encode(data, cursor);
        cursor = transmissionTime.encode(data, cursor);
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
            case "CalculatingDate" -> Optional.of(calculatingDate);
            case "CalculatingTime" -> Optional.of(calculatingTime);
            case "GroupCode" -> Optional.of(groupCode);
            case "MaturityCode" -> Optional.of(maturityCode);
            case "CleanPriceIndexKrx" -> Optional.of(cleanPriceIndexKrx);
            case "TotalEarningsIndex" -> Optional.of(totalEarningsIndex);
            case "CleanPriceIndexWeight" -> Optional.of(cleanPriceIndexWeight);
            case "TotalEarningsIndexWeight" -> Optional.of(totalEarningsIndexWeight);
            case "WeightOfCleanIndexValueForIntegrityIndexWeight" -> Optional.of(weightOfCleanIndexValueForIntegrityIndexWeight);
            case "WeightOfSumIndexValueForIntegrityIndexWeight" -> Optional.of(weightOfSumIndexValueForIntegrityIndexWeight);
            case "AverageDuration" -> Optional.of(averageDuration);
            case "AverageConvexity" -> Optional.of(averageConvexity);
            case "AverageYld" -> Optional.of(averageYld);
            case "TransmissionTime" -> Optional.of(transmissionTime);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof BondPrimeIndexMessage message)) {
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
        if (!(other instanceof BondPrimeIndexMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
