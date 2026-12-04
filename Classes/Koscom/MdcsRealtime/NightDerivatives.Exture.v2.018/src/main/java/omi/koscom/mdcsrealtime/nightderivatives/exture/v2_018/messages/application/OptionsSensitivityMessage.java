package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.ADesignatedNumberForAnIssueField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.CalculatingDateField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.CalculationTimeSensitivityField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.ImpliedVolatilityTypeCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.SensitivityDeltaField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.SensitivityGammaField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.SensitivityRhoField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.SensitivityThetaField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.SensitivityVegaField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.UnderlyingAssetIdField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.types.Field;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.types.Message;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.types.PrintOptions;

/**
 * Represents the OptionsSensitivityMessage message from the NightDerivatives protocol.
 *
 * <p>Options Sensitivity. Greeks (Delta, Gamma, Theta, Vega, Rho) per option contract.</p>
 */
public final class OptionsSensitivityMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 140;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Options Sensitivity Message";

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     */
    private final ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue = new ADesignatedNumberForAnIssueField();

    /**
     * Calculating Date.
     */
    private final CalculatingDateField calculatingDate = new CalculatingDateField();

    /**
     * Calculation Time.
     */
    private final CalculationTimeSensitivityField calculationTimeSensitivity = new CalculationTimeSensitivityField();

    /**
     * 1: Yesterday's final data 2: Today's temporary data 3: Today's final data.
     */
    private final ImpliedVolatilityTypeCodeField impliedVolatilityTypeCode = new ImpliedVolatilityTypeCodeField();

    /**
     * Underlying Asset ID of Derivatives.
     */
    private final UnderlyingAssetIdField underlyingAssetId = new UnderlyingAssetIdField();

    /**
     * Sensitivity Delta.
     */
    private final SensitivityDeltaField sensitivityDelta = new SensitivityDeltaField();

    /**
     * Sensitivity Theta.
     */
    private final SensitivityThetaField sensitivityTheta = new SensitivityThetaField();

    /**
     * Sensitivity Vega.
     */
    private final SensitivityVegaField sensitivityVega = new SensitivityVegaField();

    /**
     * Sensitivity Gamma.
     */
    private final SensitivityGammaField sensitivityGamma = new SensitivityGammaField();

    /**
     * Sensitivity Rho.
     */
    private final SensitivityRhoField sensitivityRho = new SensitivityRhoField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(isinCode, aDesignatedNumberForAnIssue, calculatingDate, calculationTimeSensitivity, impliedVolatilityTypeCode, underlyingAssetId, sensitivityDelta, sensitivityTheta, sensitivityVega, sensitivityGamma, sensitivityRho, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * ISIN Code.
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     *
     * @return the ADesignatedNumberForAnIssue field
     */
    public ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue() {
        return aDesignatedNumberForAnIssue;
    }

    /**
     * Calculating Date.
     *
     * @return the CalculatingDate field
     */
    public CalculatingDateField calculatingDate() {
        return calculatingDate;
    }

    /**
     * Calculation Time.
     *
     * @return the CalculationTimeSensitivity field
     */
    public CalculationTimeSensitivityField calculationTimeSensitivity() {
        return calculationTimeSensitivity;
    }

    /**
     * 1: Yesterday's final data 2: Today's temporary data 3: Today's final data.
     *
     * @return the ImpliedVolatilityTypeCode field
     */
    public ImpliedVolatilityTypeCodeField impliedVolatilityTypeCode() {
        return impliedVolatilityTypeCode;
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
     * Sensitivity Delta.
     *
     * @return the SensitivityDelta field
     */
    public SensitivityDeltaField sensitivityDelta() {
        return sensitivityDelta;
    }

    /**
     * Sensitivity Theta.
     *
     * @return the SensitivityTheta field
     */
    public SensitivityThetaField sensitivityTheta() {
        return sensitivityTheta;
    }

    /**
     * Sensitivity Vega.
     *
     * @return the SensitivityVega field
     */
    public SensitivityVegaField sensitivityVega() {
        return sensitivityVega;
    }

    /**
     * Sensitivity Gamma.
     *
     * @return the SensitivityGamma field
     */
    public SensitivityGammaField sensitivityGamma() {
        return sensitivityGamma;
    }

    /**
     * Sensitivity Rho.
     *
     * @return the SensitivityRho field
     */
    public SensitivityRhoField sensitivityRho() {
        return sensitivityRho;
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
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!aDesignatedNumberForAnIssue.parse(data, cursor)) {
            return false;
        }
        cursor += ADesignatedNumberForAnIssueField.BYTE_LENGTH;
        if (!calculatingDate.parse(data, cursor)) {
            return false;
        }
        cursor += CalculatingDateField.BYTE_LENGTH;
        if (!calculationTimeSensitivity.parse(data, cursor)) {
            return false;
        }
        cursor += CalculationTimeSensitivityField.BYTE_LENGTH;
        if (!impliedVolatilityTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += ImpliedVolatilityTypeCodeField.BYTE_LENGTH;
        if (!underlyingAssetId.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingAssetIdField.BYTE_LENGTH;
        if (!sensitivityDelta.parse(data, cursor)) {
            return false;
        }
        cursor += SensitivityDeltaField.BYTE_LENGTH;
        if (!sensitivityTheta.parse(data, cursor)) {
            return false;
        }
        cursor += SensitivityThetaField.BYTE_LENGTH;
        if (!sensitivityVega.parse(data, cursor)) {
            return false;
        }
        cursor += SensitivityVegaField.BYTE_LENGTH;
        if (!sensitivityGamma.parse(data, cursor)) {
            return false;
        }
        cursor += SensitivityGammaField.BYTE_LENGTH;
        if (!sensitivityRho.parse(data, cursor)) {
            return false;
        }
        cursor += SensitivityRhoField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = isinCode.encode(data, cursor);
        cursor = aDesignatedNumberForAnIssue.encode(data, cursor);
        cursor = calculatingDate.encode(data, cursor);
        cursor = calculationTimeSensitivity.encode(data, cursor);
        cursor = impliedVolatilityTypeCode.encode(data, cursor);
        cursor = underlyingAssetId.encode(data, cursor);
        cursor = sensitivityDelta.encode(data, cursor);
        cursor = sensitivityTheta.encode(data, cursor);
        cursor = sensitivityVega.encode(data, cursor);
        cursor = sensitivityGamma.encode(data, cursor);
        cursor = sensitivityRho.encode(data, cursor);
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
            case "IsinCode" -> Optional.of(isinCode);
            case "ADesignatedNumberForAnIssue" -> Optional.of(aDesignatedNumberForAnIssue);
            case "CalculatingDate" -> Optional.of(calculatingDate);
            case "CalculationTimeSensitivity" -> Optional.of(calculationTimeSensitivity);
            case "ImpliedVolatilityTypeCode" -> Optional.of(impliedVolatilityTypeCode);
            case "UnderlyingAssetId" -> Optional.of(underlyingAssetId);
            case "SensitivityDelta" -> Optional.of(sensitivityDelta);
            case "SensitivityTheta" -> Optional.of(sensitivityTheta);
            case "SensitivityVega" -> Optional.of(sensitivityVega);
            case "SensitivityGamma" -> Optional.of(sensitivityGamma);
            case "SensitivityRho" -> Optional.of(sensitivityRho);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OptionsSensitivityMessage message)) {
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
        if (!(other instanceof OptionsSensitivityMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
