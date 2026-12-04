package omi.qse.qsecash.marketdata.xdp.v2_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.ClearingLevelField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.ClearingTimeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.ClosingReferenceLevelField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.ClosingReferenceTimeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.FirstLevelField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.FirstTimeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.HighLevelField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.HighTimeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.LevelScaleCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.LiquidationLevelField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.LiquidationTimeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.LowLevelField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.LowTimeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.OpeningReferenceLevelField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.OpeningReferenceTimeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.PercentVariationPrevClosField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.PreliminaryOpeningLevelField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.PreliminaryOpeningTimeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SourceTimeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SourceTimeMicroSecsField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SymbolIndexField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SystemIdField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TypeOfLevelField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.VariationScaleCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.Field;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.Message;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.PrintOptions;

/**
 * Represents the IndexSummaryMessage message from the MarketData protocol.
 *
 * <p>An Index Summary message gives the summary of an index for the trading day.</p>
 */
public final class IndexSummaryMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 88;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Index Summary Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 85, 3 };

    /**
     * UTP-MD proprietary identification of the instrument
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * This field specifies the message generation time
     */
    private final SourceTimeField sourceTime = new SourceTimeField();

    /**
     * Preliminary Opening index level(To be calculated with the LevelScaleCode)
     */
    private final PreliminaryOpeningLevelField preliminaryOpeningLevel = new PreliminaryOpeningLevelField();

    /**
     * Time of provisional opening index level
     */
    private final PreliminaryOpeningTimeField preliminaryOpeningTime = new PreliminaryOpeningTimeField();

    /**
     * First index level broadcast (To be calculated with the LevelScaleCode)
     */
    private final FirstLevelField firstLevel = new FirstLevelField();

    /**
     * Time of provisional first index level
     */
    private final FirstTimeField firstTime = new FirstTimeField();

    /**
     * Reference opening index level (To be calculated with the LevelScaleCode)
     */
    private final OpeningReferenceLevelField openingReferenceLevel = new OpeningReferenceLevelField();

    /**
     * Time of provisional opening reference index level
     */
    private final OpeningReferenceTimeField openingReferenceTime = new OpeningReferenceTimeField();

    /**
     * Reference closing index level (To be calculated with the LevelScaleCode)
     */
    private final ClosingReferenceLevelField closingReferenceLevel = new ClosingReferenceLevelField();

    /**
     * Time of provisional closing reference index level
     */
    private final ClosingReferenceTimeField closingReferenceTime = new ClosingReferenceTimeField();

    /**
     * Percentage of variation for last index level vs. previous day's closing (To be calculated with the VariationScaleCode).
     */
    private final PercentVariationPrevClosField percentVariationPrevClos = new PercentVariationPrevClosField();

    /**
     * Highest index level (To be calculated with the LevelScaleCode)
     */
    private final HighLevelField highLevel = new HighLevelField();

    /**
     * Time of provisional highest index level
     */
    private final HighTimeField highTime = new HighTimeField();

    /**
     * Lowest index level (To be calculated with the LevelScaleCode)
     */
    private final LowLevelField lowLevel = new LowLevelField();

    /**
     * Time of provisional lowest index level
     */
    private final LowTimeField lowTime = new LowTimeField();

    /**
     * Reference daily settlement index level (To be calculated with the LevelScaleCode)
     */
    private final ClearingLevelField clearingLevel = new ClearingLevelField();

    /**
     * Time of provisional daily settlement index level
     */
    private final ClearingTimeField clearingTime = new ClearingTimeField();

    /**
     * Reference at-expiration settlement index level (To be calculated with the LevelScaleCode)
     */
    private final LiquidationLevelField liquidationLevel = new LiquidationLevelField();

    /**
     * Time of provisional expiation settlement index level
     */
    private final LiquidationTimeField liquidationTime = new LiquidationTimeField();

    /**
     * The ID of the originating Exchange/System of the message
     */
    private final SystemIdField systemId = new SystemIdField();

    /**
     * Number of micro seconds to be combined with SourceTime
     */
    private final SourceTimeMicroSecsField sourceTimeMicroSecs = new SourceTimeMicroSecsField();

    /**
     * ‘1’ - Price level ‘2’ - Gross profitability level ‘3’ - Net profitability level
     */
    private final TypeOfLevelField typeOfLevel = new TypeOfLevelField();

    /**
     * To be combined with IndexLevel, ForerunnerLevel, SessionHigh, SessionLow
     */
    private final LevelScaleCodeField levelScaleCode = new LevelScaleCodeField();

    /**
     * To be combined with Variation
     */
    private final VariationScaleCodeField variationScaleCode = new VariationScaleCodeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbolIndex, sourceTime, preliminaryOpeningLevel, preliminaryOpeningTime, firstLevel, firstTime, openingReferenceLevel, openingReferenceTime, closingReferenceLevel, closingReferenceTime, percentVariationPrevClos, highLevel, highTime, lowLevel, lowTime, clearingLevel, clearingTime, liquidationLevel, liquidationTime, systemId, sourceTimeMicroSecs, typeOfLevel, levelScaleCode, variationScaleCode);

    private byte[] buffer;

    private boolean decoded;

    /**
     * UTP-MD proprietary identification of the instrument
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
    }

    /**
     * This field specifies the message generation time
     *
     * @return the SourceTime field
     */
    public SourceTimeField sourceTime() {
        return sourceTime;
    }

    /**
     * Preliminary Opening index level(To be calculated with the LevelScaleCode)
     *
     * @return the PreliminaryOpeningLevel field
     */
    public PreliminaryOpeningLevelField preliminaryOpeningLevel() {
        return preliminaryOpeningLevel;
    }

    /**
     * Time of provisional opening index level
     *
     * @return the PreliminaryOpeningTime field
     */
    public PreliminaryOpeningTimeField preliminaryOpeningTime() {
        return preliminaryOpeningTime;
    }

    /**
     * First index level broadcast (To be calculated with the LevelScaleCode)
     *
     * @return the FirstLevel field
     */
    public FirstLevelField firstLevel() {
        return firstLevel;
    }

    /**
     * Time of provisional first index level
     *
     * @return the FirstTime field
     */
    public FirstTimeField firstTime() {
        return firstTime;
    }

    /**
     * Reference opening index level (To be calculated with the LevelScaleCode)
     *
     * @return the OpeningReferenceLevel field
     */
    public OpeningReferenceLevelField openingReferenceLevel() {
        return openingReferenceLevel;
    }

    /**
     * Time of provisional opening reference index level
     *
     * @return the OpeningReferenceTime field
     */
    public OpeningReferenceTimeField openingReferenceTime() {
        return openingReferenceTime;
    }

    /**
     * Reference closing index level (To be calculated with the LevelScaleCode)
     *
     * @return the ClosingReferenceLevel field
     */
    public ClosingReferenceLevelField closingReferenceLevel() {
        return closingReferenceLevel;
    }

    /**
     * Time of provisional closing reference index level
     *
     * @return the ClosingReferenceTime field
     */
    public ClosingReferenceTimeField closingReferenceTime() {
        return closingReferenceTime;
    }

    /**
     * Percentage of variation for last index level vs. previous day's closing (To be calculated with the VariationScaleCode).
     *
     * @return the PercentVariationPrevClos field
     */
    public PercentVariationPrevClosField percentVariationPrevClos() {
        return percentVariationPrevClos;
    }

    /**
     * Highest index level (To be calculated with the LevelScaleCode)
     *
     * @return the HighLevel field
     */
    public HighLevelField highLevel() {
        return highLevel;
    }

    /**
     * Time of provisional highest index level
     *
     * @return the HighTime field
     */
    public HighTimeField highTime() {
        return highTime;
    }

    /**
     * Lowest index level (To be calculated with the LevelScaleCode)
     *
     * @return the LowLevel field
     */
    public LowLevelField lowLevel() {
        return lowLevel;
    }

    /**
     * Time of provisional lowest index level
     *
     * @return the LowTime field
     */
    public LowTimeField lowTime() {
        return lowTime;
    }

    /**
     * Reference daily settlement index level (To be calculated with the LevelScaleCode)
     *
     * @return the ClearingLevel field
     */
    public ClearingLevelField clearingLevel() {
        return clearingLevel;
    }

    /**
     * Time of provisional daily settlement index level
     *
     * @return the ClearingTime field
     */
    public ClearingTimeField clearingTime() {
        return clearingTime;
    }

    /**
     * Reference at-expiration settlement index level (To be calculated with the LevelScaleCode)
     *
     * @return the LiquidationLevel field
     */
    public LiquidationLevelField liquidationLevel() {
        return liquidationLevel;
    }

    /**
     * Time of provisional expiation settlement index level
     *
     * @return the LiquidationTime field
     */
    public LiquidationTimeField liquidationTime() {
        return liquidationTime;
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the SystemId field
     */
    public SystemIdField systemId() {
        return systemId;
    }

    /**
     * Number of micro seconds to be combined with SourceTime
     *
     * @return the SourceTimeMicroSecs field
     */
    public SourceTimeMicroSecsField sourceTimeMicroSecs() {
        return sourceTimeMicroSecs;
    }

    /**
     * ‘1’ - Price level ‘2’ - Gross profitability level ‘3’ - Net profitability level
     *
     * @return the TypeOfLevel field
     */
    public TypeOfLevelField typeOfLevel() {
        return typeOfLevel;
    }

    /**
     * To be combined with IndexLevel, ForerunnerLevel, SessionHigh, SessionLow
     *
     * @return the LevelScaleCode field
     */
    public LevelScaleCodeField levelScaleCode() {
        return levelScaleCode;
    }

    /**
     * To be combined with Variation
     *
     * @return the VariationScaleCode field
     */
    public VariationScaleCodeField variationScaleCode() {
        return variationScaleCode;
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
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!sourceTime.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeField.BYTE_LENGTH;
        if (!preliminaryOpeningLevel.parse(data, cursor)) {
            return false;
        }
        cursor += PreliminaryOpeningLevelField.BYTE_LENGTH;
        if (!preliminaryOpeningTime.parse(data, cursor)) {
            return false;
        }
        cursor += PreliminaryOpeningTimeField.BYTE_LENGTH;
        if (!firstLevel.parse(data, cursor)) {
            return false;
        }
        cursor += FirstLevelField.BYTE_LENGTH;
        if (!firstTime.parse(data, cursor)) {
            return false;
        }
        cursor += FirstTimeField.BYTE_LENGTH;
        if (!openingReferenceLevel.parse(data, cursor)) {
            return false;
        }
        cursor += OpeningReferenceLevelField.BYTE_LENGTH;
        if (!openingReferenceTime.parse(data, cursor)) {
            return false;
        }
        cursor += OpeningReferenceTimeField.BYTE_LENGTH;
        if (!closingReferenceLevel.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingReferenceLevelField.BYTE_LENGTH;
        if (!closingReferenceTime.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingReferenceTimeField.BYTE_LENGTH;
        if (!percentVariationPrevClos.parse(data, cursor)) {
            return false;
        }
        cursor += PercentVariationPrevClosField.BYTE_LENGTH;
        if (!highLevel.parse(data, cursor)) {
            return false;
        }
        cursor += HighLevelField.BYTE_LENGTH;
        if (!highTime.parse(data, cursor)) {
            return false;
        }
        cursor += HighTimeField.BYTE_LENGTH;
        if (!lowLevel.parse(data, cursor)) {
            return false;
        }
        cursor += LowLevelField.BYTE_LENGTH;
        if (!lowTime.parse(data, cursor)) {
            return false;
        }
        cursor += LowTimeField.BYTE_LENGTH;
        if (!clearingLevel.parse(data, cursor)) {
            return false;
        }
        cursor += ClearingLevelField.BYTE_LENGTH;
        if (!clearingTime.parse(data, cursor)) {
            return false;
        }
        cursor += ClearingTimeField.BYTE_LENGTH;
        if (!liquidationLevel.parse(data, cursor)) {
            return false;
        }
        cursor += LiquidationLevelField.BYTE_LENGTH;
        if (!liquidationTime.parse(data, cursor)) {
            return false;
        }
        cursor += LiquidationTimeField.BYTE_LENGTH;
        if (!systemId.parse(data, cursor)) {
            return false;
        }
        cursor += SystemIdField.BYTE_LENGTH;
        if (!sourceTimeMicroSecs.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeMicroSecsField.BYTE_LENGTH;
        if (!typeOfLevel.parse(data, cursor)) {
            return false;
        }
        cursor += TypeOfLevelField.BYTE_LENGTH;
        if (!levelScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += LevelScaleCodeField.BYTE_LENGTH;
        if (!variationScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += VariationScaleCodeField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbolIndex.encode(data, cursor);
        cursor = sourceTime.encode(data, cursor);
        cursor = preliminaryOpeningLevel.encode(data, cursor);
        cursor = preliminaryOpeningTime.encode(data, cursor);
        cursor = firstLevel.encode(data, cursor);
        cursor = firstTime.encode(data, cursor);
        cursor = openingReferenceLevel.encode(data, cursor);
        cursor = openingReferenceTime.encode(data, cursor);
        cursor = closingReferenceLevel.encode(data, cursor);
        cursor = closingReferenceTime.encode(data, cursor);
        cursor = percentVariationPrevClos.encode(data, cursor);
        cursor = highLevel.encode(data, cursor);
        cursor = highTime.encode(data, cursor);
        cursor = lowLevel.encode(data, cursor);
        cursor = lowTime.encode(data, cursor);
        cursor = clearingLevel.encode(data, cursor);
        cursor = clearingTime.encode(data, cursor);
        cursor = liquidationLevel.encode(data, cursor);
        cursor = liquidationTime.encode(data, cursor);
        cursor = systemId.encode(data, cursor);
        cursor = sourceTimeMicroSecs.encode(data, cursor);
        cursor = typeOfLevel.encode(data, cursor);
        cursor = levelScaleCode.encode(data, cursor);
        cursor = variationScaleCode.encode(data, cursor);
        if (buffer != null && buffer.length >= 88) {
            System.arraycopy(buffer, 85, data, cursor, 3); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 3, (byte) 0); // padding
        }
        cursor += 3;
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
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "SourceTime" -> Optional.of(sourceTime);
            case "PreliminaryOpeningLevel" -> Optional.of(preliminaryOpeningLevel);
            case "PreliminaryOpeningTime" -> Optional.of(preliminaryOpeningTime);
            case "FirstLevel" -> Optional.of(firstLevel);
            case "FirstTime" -> Optional.of(firstTime);
            case "OpeningReferenceLevel" -> Optional.of(openingReferenceLevel);
            case "OpeningReferenceTime" -> Optional.of(openingReferenceTime);
            case "ClosingReferenceLevel" -> Optional.of(closingReferenceLevel);
            case "ClosingReferenceTime" -> Optional.of(closingReferenceTime);
            case "PercentVariationPrevClos" -> Optional.of(percentVariationPrevClos);
            case "HighLevel" -> Optional.of(highLevel);
            case "HighTime" -> Optional.of(highTime);
            case "LowLevel" -> Optional.of(lowLevel);
            case "LowTime" -> Optional.of(lowTime);
            case "ClearingLevel" -> Optional.of(clearingLevel);
            case "ClearingTime" -> Optional.of(clearingTime);
            case "LiquidationLevel" -> Optional.of(liquidationLevel);
            case "LiquidationTime" -> Optional.of(liquidationTime);
            case "SystemId" -> Optional.of(systemId);
            case "SourceTimeMicroSecs" -> Optional.of(sourceTimeMicroSecs);
            case "TypeOfLevel" -> Optional.of(typeOfLevel);
            case "LevelScaleCode" -> Optional.of(levelScaleCode);
            case "VariationScaleCode" -> Optional.of(variationScaleCode);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof IndexSummaryMessage message)) {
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
        if (!(other instanceof IndexSummaryMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
