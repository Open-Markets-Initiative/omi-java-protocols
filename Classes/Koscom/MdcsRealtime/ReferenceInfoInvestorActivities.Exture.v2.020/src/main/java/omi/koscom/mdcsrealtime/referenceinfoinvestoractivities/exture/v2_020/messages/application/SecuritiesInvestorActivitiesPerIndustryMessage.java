package omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.AccumulatedAskTradingValueField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.AccumulatedAskTradingVolumeField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.AccumulatedBidTradingValueField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.AccumulatedBidTradingVolumeField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.CalculationTimeField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.IndexIdField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.InvestorCodeField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.types.Field;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.types.Message;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.types.PrintOptions;

/**
 * Represents the SecuritiesInvestorActivitiesPerIndustryMessage message from the ReferenceInfoInvestorActivities protocol.
 *
 * <p>Investor Activities per Industry. Aggregated bid/ask volumes and values per investor category and industry.</p>
 */
public final class SecuritiesInvestorActivitiesPerIndustryMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 100;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Securities Investor Activities Per Industry Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 96, 3 };

    /**
     * Calculation Time (HHMMSS).
     */
    private final CalculationTimeField calculationTime = new CalculationTimeField();

    /**
     * Investor Code 1000: Financial Investors 2000: Insurance Company 3000: Asset Management Company and Investment Trust Company 3100: Private Equity Fund 4000: Banks 5000: Other Financial Institutions 600.
     */
    private final InvestorCodeField investorCode = new InvestorCodeField();

    /**
     * Index ID comprising of 6 digits.
     */
    private final IndexIdField indexId = new IndexIdField();

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * Accumulated Ask Trading Volume.
     */
    private final AccumulatedAskTradingVolumeField accumulatedAskTradingVolume = new AccumulatedAskTradingVolumeField();

    /**
     * Accumulated Ask Trading Value.
     */
    private final AccumulatedAskTradingValueField accumulatedAskTradingValue = new AccumulatedAskTradingValueField();

    /**
     * Accumulated Bid Trading Volume.
     */
    private final AccumulatedBidTradingVolumeField accumulatedBidTradingVolume = new AccumulatedBidTradingVolumeField();

    /**
     * Accumulated Bid Trading Volume.
     */
    private final AccumulatedBidTradingValueField accumulatedBidTradingValue = new AccumulatedBidTradingValueField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(calculationTime, investorCode, indexId, isinCode, accumulatedAskTradingVolume, accumulatedAskTradingValue, accumulatedBidTradingVolume, accumulatedBidTradingValue, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Calculation Time (HHMMSS).
     *
     * @return the CalculationTime field
     */
    public CalculationTimeField calculationTime() {
        return calculationTime;
    }

    /**
     * Investor Code 1000: Financial Investors 2000: Insurance Company 3000: Asset Management Company and Investment Trust Company 3100: Private Equity Fund 4000: Banks 5000: Other Financial Institutions 600.
     *
     * @return the InvestorCode field
     */
    public InvestorCodeField investorCode() {
        return investorCode;
    }

    /**
     * Index ID comprising of 6 digits.
     *
     * @return the IndexId field
     */
    public IndexIdField indexId() {
        return indexId;
    }

    /**
     * ISIN Code.
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * Accumulated Ask Trading Volume.
     *
     * @return the AccumulatedAskTradingVolume field
     */
    public AccumulatedAskTradingVolumeField accumulatedAskTradingVolume() {
        return accumulatedAskTradingVolume;
    }

    /**
     * Accumulated Ask Trading Value.
     *
     * @return the AccumulatedAskTradingValue field
     */
    public AccumulatedAskTradingValueField accumulatedAskTradingValue() {
        return accumulatedAskTradingValue;
    }

    /**
     * Accumulated Bid Trading Volume.
     *
     * @return the AccumulatedBidTradingVolume field
     */
    public AccumulatedBidTradingVolumeField accumulatedBidTradingVolume() {
        return accumulatedBidTradingVolume;
    }

    /**
     * Accumulated Bid Trading Volume.
     *
     * @return the AccumulatedBidTradingValue field
     */
    public AccumulatedBidTradingValueField accumulatedBidTradingValue() {
        return accumulatedBidTradingValue;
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
        if (!calculationTime.parse(data, cursor)) {
            return false;
        }
        cursor += CalculationTimeField.BYTE_LENGTH;
        if (!investorCode.parse(data, cursor)) {
            return false;
        }
        cursor += InvestorCodeField.BYTE_LENGTH;
        if (!indexId.parse(data, cursor)) {
            return false;
        }
        cursor += IndexIdField.BYTE_LENGTH;
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!accumulatedAskTradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += AccumulatedAskTradingVolumeField.BYTE_LENGTH;
        if (!accumulatedAskTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += AccumulatedAskTradingValueField.BYTE_LENGTH;
        if (!accumulatedBidTradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += AccumulatedBidTradingVolumeField.BYTE_LENGTH;
        if (!accumulatedBidTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += AccumulatedBidTradingValueField.BYTE_LENGTH;
        cursor += 3; // padding
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = calculationTime.encode(data, cursor);
        cursor = investorCode.encode(data, cursor);
        cursor = indexId.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = accumulatedAskTradingVolume.encode(data, cursor);
        cursor = accumulatedAskTradingValue.encode(data, cursor);
        cursor = accumulatedBidTradingVolume.encode(data, cursor);
        cursor = accumulatedBidTradingValue.encode(data, cursor);
        if (buffer != null && buffer.length >= 99) {
            System.arraycopy(buffer, 96, data, cursor, 3); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 3, (byte) 0); // padding
        }
        cursor += 3;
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
            case "CalculationTime" -> Optional.of(calculationTime);
            case "InvestorCode" -> Optional.of(investorCode);
            case "IndexId" -> Optional.of(indexId);
            case "IsinCode" -> Optional.of(isinCode);
            case "AccumulatedAskTradingVolume" -> Optional.of(accumulatedAskTradingVolume);
            case "AccumulatedAskTradingValue" -> Optional.of(accumulatedAskTradingValue);
            case "AccumulatedBidTradingVolume" -> Optional.of(accumulatedBidTradingVolume);
            case "AccumulatedBidTradingValue" -> Optional.of(accumulatedBidTradingValue);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SecuritiesInvestorActivitiesPerIndustryMessage message)) {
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
        if (!(other instanceof SecuritiesInvestorActivitiesPerIndustryMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
