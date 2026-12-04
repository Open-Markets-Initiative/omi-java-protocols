package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.AdjustmentCoefficientOfOpenIntetestVolumesThatHaveBeenAdjustedField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.BusinessDateField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.DenominatorCoefficientOfAdjustmentField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.ExercisePriceAfterAdjustmentField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.ExercisePriceBeforeAdjustmentField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.NumeratorAdjustmentOfCoefficientField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.TradingMultiplierAfterAdjustmentEquityOptionsField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.TradingMultiplierBeforeAdjustmentField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.Field;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.Message;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.PrintOptions;

/**
 * Represents the EquityDerivativesAdjustmentDetailsMessage message from the NightDerivatives protocol.
 *
 * <p>Equity Derivatives Adjustment Details. Corporate-action and contract-spec adjustments to equity-derivatives positions.</p>
 */
public final class EquityDerivativesAdjustmentDetailsMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 151;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Equity Derivatives Adjustment Details Message";

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     */
    private final MessageSequenceNumberField messageSequenceNumber = new MessageSequenceNumberField();

    /**
     * Business Date.
     */
    private final BusinessDateField businessDate = new BusinessDateField();

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * Denominator Coefficient of Adjustment.
     */
    private final DenominatorCoefficientOfAdjustmentField denominatorCoefficientOfAdjustment = new DenominatorCoefficientOfAdjustmentField();

    /**
     * Numerator Adjustment of Coefficient.
     */
    private final NumeratorAdjustmentOfCoefficientField numeratorAdjustmentOfCoefficient = new NumeratorAdjustmentOfCoefficientField();

    /**
     * Trading Multiplier before Adjustment (Equity options: 10).
     */
    private final TradingMultiplierBeforeAdjustmentField tradingMultiplierBeforeAdjustment = new TradingMultiplierBeforeAdjustmentField();

    /**
     * Trading Multiplier after Adjustment (Equity options: 10).
     */
    private final TradingMultiplierAfterAdjustmentEquityOptionsField tradingMultiplierAfterAdjustmentEquityOptions = new TradingMultiplierAfterAdjustmentEquityOptionsField();

    /**
     * Exercise Price before Adjustment.
     */
    private final ExercisePriceBeforeAdjustmentField exercisePriceBeforeAdjustment = new ExercisePriceBeforeAdjustmentField();

    /**
     * Exercise Price after Adjustment.
     */
    private final ExercisePriceAfterAdjustmentField exercisePriceAfterAdjustment = new ExercisePriceAfterAdjustmentField();

    /**
     * Adjustment Coefficient of Open Intetest Volumes that have been adjusted.
     */
    private final AdjustmentCoefficientOfOpenIntetestVolumesThatHaveBeenAdjustedField adjustmentCoefficientOfOpenIntetestVolumesThatHaveBeenAdjusted = new AdjustmentCoefficientOfOpenIntetestVolumesThatHaveBeenAdjustedField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, businessDate, isinCode, denominatorCoefficientOfAdjustment, numeratorAdjustmentOfCoefficient, tradingMultiplierBeforeAdjustment, tradingMultiplierAfterAdjustmentEquityOptions, exercisePriceBeforeAdjustment, exercisePriceAfterAdjustment, adjustmentCoefficientOfOpenIntetestVolumesThatHaveBeenAdjusted, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the MessageSequenceNumber field
     */
    public MessageSequenceNumberField messageSequenceNumber() {
        return messageSequenceNumber;
    }

    /**
     * Business Date.
     *
     * @return the BusinessDate field
     */
    public BusinessDateField businessDate() {
        return businessDate;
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
     * Denominator Coefficient of Adjustment.
     *
     * @return the DenominatorCoefficientOfAdjustment field
     */
    public DenominatorCoefficientOfAdjustmentField denominatorCoefficientOfAdjustment() {
        return denominatorCoefficientOfAdjustment;
    }

    /**
     * Numerator Adjustment of Coefficient.
     *
     * @return the NumeratorAdjustmentOfCoefficient field
     */
    public NumeratorAdjustmentOfCoefficientField numeratorAdjustmentOfCoefficient() {
        return numeratorAdjustmentOfCoefficient;
    }

    /**
     * Trading Multiplier before Adjustment (Equity options: 10).
     *
     * @return the TradingMultiplierBeforeAdjustment field
     */
    public TradingMultiplierBeforeAdjustmentField tradingMultiplierBeforeAdjustment() {
        return tradingMultiplierBeforeAdjustment;
    }

    /**
     * Trading Multiplier after Adjustment (Equity options: 10).
     *
     * @return the TradingMultiplierAfterAdjustmentEquityOptions field
     */
    public TradingMultiplierAfterAdjustmentEquityOptionsField tradingMultiplierAfterAdjustmentEquityOptions() {
        return tradingMultiplierAfterAdjustmentEquityOptions;
    }

    /**
     * Exercise Price before Adjustment.
     *
     * @return the ExercisePriceBeforeAdjustment field
     */
    public ExercisePriceBeforeAdjustmentField exercisePriceBeforeAdjustment() {
        return exercisePriceBeforeAdjustment;
    }

    /**
     * Exercise Price after Adjustment.
     *
     * @return the ExercisePriceAfterAdjustment field
     */
    public ExercisePriceAfterAdjustmentField exercisePriceAfterAdjustment() {
        return exercisePriceAfterAdjustment;
    }

    /**
     * Adjustment Coefficient of Open Intetest Volumes that have been adjusted.
     *
     * @return the AdjustmentCoefficientOfOpenIntetestVolumesThatHaveBeenAdjusted field
     */
    public AdjustmentCoefficientOfOpenIntetestVolumesThatHaveBeenAdjustedField adjustmentCoefficientOfOpenIntetestVolumesThatHaveBeenAdjusted() {
        return adjustmentCoefficientOfOpenIntetestVolumesThatHaveBeenAdjusted;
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
        if (!messageSequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += MessageSequenceNumberField.BYTE_LENGTH;
        if (!businessDate.parse(data, cursor)) {
            return false;
        }
        cursor += BusinessDateField.BYTE_LENGTH;
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!denominatorCoefficientOfAdjustment.parse(data, cursor)) {
            return false;
        }
        cursor += DenominatorCoefficientOfAdjustmentField.BYTE_LENGTH;
        if (!numeratorAdjustmentOfCoefficient.parse(data, cursor)) {
            return false;
        }
        cursor += NumeratorAdjustmentOfCoefficientField.BYTE_LENGTH;
        if (!tradingMultiplierBeforeAdjustment.parse(data, cursor)) {
            return false;
        }
        cursor += TradingMultiplierBeforeAdjustmentField.BYTE_LENGTH;
        if (!tradingMultiplierAfterAdjustmentEquityOptions.parse(data, cursor)) {
            return false;
        }
        cursor += TradingMultiplierAfterAdjustmentEquityOptionsField.BYTE_LENGTH;
        if (!exercisePriceBeforeAdjustment.parse(data, cursor)) {
            return false;
        }
        cursor += ExercisePriceBeforeAdjustmentField.BYTE_LENGTH;
        if (!exercisePriceAfterAdjustment.parse(data, cursor)) {
            return false;
        }
        cursor += ExercisePriceAfterAdjustmentField.BYTE_LENGTH;
        if (!adjustmentCoefficientOfOpenIntetestVolumesThatHaveBeenAdjusted.parse(data, cursor)) {
            return false;
        }
        cursor += AdjustmentCoefficientOfOpenIntetestVolumesThatHaveBeenAdjustedField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = messageSequenceNumber.encode(data, cursor);
        cursor = businessDate.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = denominatorCoefficientOfAdjustment.encode(data, cursor);
        cursor = numeratorAdjustmentOfCoefficient.encode(data, cursor);
        cursor = tradingMultiplierBeforeAdjustment.encode(data, cursor);
        cursor = tradingMultiplierAfterAdjustmentEquityOptions.encode(data, cursor);
        cursor = exercisePriceBeforeAdjustment.encode(data, cursor);
        cursor = exercisePriceAfterAdjustment.encode(data, cursor);
        cursor = adjustmentCoefficientOfOpenIntetestVolumesThatHaveBeenAdjusted.encode(data, cursor);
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
            case "MessageSequenceNumber" -> Optional.of(messageSequenceNumber);
            case "BusinessDate" -> Optional.of(businessDate);
            case "IsinCode" -> Optional.of(isinCode);
            case "DenominatorCoefficientOfAdjustment" -> Optional.of(denominatorCoefficientOfAdjustment);
            case "NumeratorAdjustmentOfCoefficient" -> Optional.of(numeratorAdjustmentOfCoefficient);
            case "TradingMultiplierBeforeAdjustment" -> Optional.of(tradingMultiplierBeforeAdjustment);
            case "TradingMultiplierAfterAdjustmentEquityOptions" -> Optional.of(tradingMultiplierAfterAdjustmentEquityOptions);
            case "ExercisePriceBeforeAdjustment" -> Optional.of(exercisePriceBeforeAdjustment);
            case "ExercisePriceAfterAdjustment" -> Optional.of(exercisePriceAfterAdjustment);
            case "AdjustmentCoefficientOfOpenIntetestVolumesThatHaveBeenAdjusted" -> Optional.of(adjustmentCoefficientOfOpenIntetestVolumesThatHaveBeenAdjusted);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof EquityDerivativesAdjustmentDetailsMessage message)) {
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
        if (!(other instanceof EquityDerivativesAdjustmentDetailsMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
