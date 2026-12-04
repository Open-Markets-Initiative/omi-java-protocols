package omi.qse.qsecash.marketdata.xdp.v2_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.ForerunnerLevelField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.IndexLevelCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.IndexLevelField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.LevelScaleCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.NumOfSecuritiesQuotedField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.PercentageOfCapitalizationField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.PercentageScaleCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.RebroadcastIndicatorField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SessionHighField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SessionLowField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SourceTimeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SourceTimeMicroSecsField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SymbolIndexField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SystemIdField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TypeOfLevelField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.VariationFromPreviousDaysPriceField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.VariationScaleCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.Field;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.Message;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.PrintOptions;

/**
 * Represents the RealTimeIndexMessage message from the MarketData protocol.
 *
 * <p>A Real Time Index message carries the current level of an index.</p>
 */
public final class RealTimeIndexMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Real Time Index Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 46, 2 };

    /**
     * UTP-MD proprietary identification of the instrument
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * This field specifies the message generation time
     */
    private final SourceTimeField sourceTime = new SourceTimeField();

    /**
     * The value of the last level for the index that is the subject of this message To be calculated with the LevelScaleCode)
     */
    private final IndexLevelField indexLevel = new IndexLevelField();

    /**
     * The percentage of variation of the last Forerunner level for the index that is the subject of this message, if any (To be calculated with the LevelScaleCode)
     */
    private final ForerunnerLevelField forerunnerLevel = new ForerunnerLevelField();

    /**
     * Highest level of the day (To be calculated with the LevelScaleCode)
     */
    private final SessionHighField sessionHigh = new SessionHighField();

    /**
     * Lowest level of the day (To be calculated with the LevelScaleCode)
     */
    private final SessionLowField sessionLow = new SessionLowField();

    /**
     * Percentage of capitalization for the active instruments in the index (To be calculated with the PercentageScaleCode)
     */
    private final PercentageOfCapitalizationField percentageOfCapitalization = new PercentageOfCapitalizationField();

    /**
     * Percentage of variation for day's index / Previous day's reference (To be calculated with the VariationScaleCode)
     */
    private final VariationFromPreviousDaysPriceField variationFromPreviousDaysPrice = new VariationFromPreviousDaysPriceField();

    /**
     * The ID of the originating Exchange/System of the message
     */
    private final SystemIdField systemId = new SystemIdField();

    /**
     * Number of micro seconds to be combined with SourceTime
     */
    private final SourceTimeMicroSecsField sourceTimeMicroSecs = new SourceTimeMicroSecsField();

    /**
     * Number of instruments in the index that have actually traded (active instruments)
     */
    private final NumOfSecuritiesQuotedField numOfSecuritiesQuoted = new NumOfSecuritiesQuotedField();

    /**
     * Index Level Code
     */
    private final IndexLevelCodeField indexLevelCode = new IndexLevelCodeField();

    /**
     * ‘1’ - Price level ‘2’ - Gross profitability level ‘3’ - Net profitability level
     */
    private final TypeOfLevelField typeOfLevel = new TypeOfLevelField();

    /**
     * To be combined with IndexLevel, ForerunnerLevel, SessionHigh, SessionLow
     */
    private final LevelScaleCodeField levelScaleCode = new LevelScaleCodeField();

    /**
     * To be combined with PercentageOfCapitalization
     */
    private final PercentageScaleCodeField percentageScaleCode = new PercentageScaleCodeField();

    /**
     * To be combined with Variation
     */
    private final VariationScaleCodeField variationScaleCode = new VariationScaleCodeField();

    /**
     * On occasion the 542 message carrying the closing level of the previous day is rebroadcast at the beginning of the trading day
     */
    private final RebroadcastIndicatorField rebroadcastIndicator = new RebroadcastIndicatorField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbolIndex, sourceTime, indexLevel, forerunnerLevel, sessionHigh, sessionLow, percentageOfCapitalization, variationFromPreviousDaysPrice, systemId, sourceTimeMicroSecs, numOfSecuritiesQuoted, indexLevelCode, typeOfLevel, levelScaleCode, percentageScaleCode, variationScaleCode, rebroadcastIndicator);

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
     * The value of the last level for the index that is the subject of this message To be calculated with the LevelScaleCode)
     *
     * @return the IndexLevel field
     */
    public IndexLevelField indexLevel() {
        return indexLevel;
    }

    /**
     * The percentage of variation of the last Forerunner level for the index that is the subject of this message, if any (To be calculated with the LevelScaleCode)
     *
     * @return the ForerunnerLevel field
     */
    public ForerunnerLevelField forerunnerLevel() {
        return forerunnerLevel;
    }

    /**
     * Highest level of the day (To be calculated with the LevelScaleCode)
     *
     * @return the SessionHigh field
     */
    public SessionHighField sessionHigh() {
        return sessionHigh;
    }

    /**
     * Lowest level of the day (To be calculated with the LevelScaleCode)
     *
     * @return the SessionLow field
     */
    public SessionLowField sessionLow() {
        return sessionLow;
    }

    /**
     * Percentage of capitalization for the active instruments in the index (To be calculated with the PercentageScaleCode)
     *
     * @return the PercentageOfCapitalization field
     */
    public PercentageOfCapitalizationField percentageOfCapitalization() {
        return percentageOfCapitalization;
    }

    /**
     * Percentage of variation for day's index / Previous day's reference (To be calculated with the VariationScaleCode)
     *
     * @return the VariationFromPreviousDaysPrice field
     */
    public VariationFromPreviousDaysPriceField variationFromPreviousDaysPrice() {
        return variationFromPreviousDaysPrice;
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
     * Number of instruments in the index that have actually traded (active instruments)
     *
     * @return the NumOfSecuritiesQuoted field
     */
    public NumOfSecuritiesQuotedField numOfSecuritiesQuoted() {
        return numOfSecuritiesQuoted;
    }

    /**
     * Index Level Code
     *
     * @return the IndexLevelCode field
     */
    public IndexLevelCodeField indexLevelCode() {
        return indexLevelCode;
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
     * To be combined with PercentageOfCapitalization
     *
     * @return the PercentageScaleCode field
     */
    public PercentageScaleCodeField percentageScaleCode() {
        return percentageScaleCode;
    }

    /**
     * To be combined with Variation
     *
     * @return the VariationScaleCode field
     */
    public VariationScaleCodeField variationScaleCode() {
        return variationScaleCode;
    }

    /**
     * On occasion the 542 message carrying the closing level of the previous day is rebroadcast at the beginning of the trading day
     *
     * @return the RebroadcastIndicator field
     */
    public RebroadcastIndicatorField rebroadcastIndicator() {
        return rebroadcastIndicator;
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
        if (!indexLevel.parse(data, cursor)) {
            return false;
        }
        cursor += IndexLevelField.BYTE_LENGTH;
        if (!forerunnerLevel.parse(data, cursor)) {
            return false;
        }
        cursor += ForerunnerLevelField.BYTE_LENGTH;
        if (!sessionHigh.parse(data, cursor)) {
            return false;
        }
        cursor += SessionHighField.BYTE_LENGTH;
        if (!sessionLow.parse(data, cursor)) {
            return false;
        }
        cursor += SessionLowField.BYTE_LENGTH;
        if (!percentageOfCapitalization.parse(data, cursor)) {
            return false;
        }
        cursor += PercentageOfCapitalizationField.BYTE_LENGTH;
        if (!variationFromPreviousDaysPrice.parse(data, cursor)) {
            return false;
        }
        cursor += VariationFromPreviousDaysPriceField.BYTE_LENGTH;
        if (!systemId.parse(data, cursor)) {
            return false;
        }
        cursor += SystemIdField.BYTE_LENGTH;
        if (!sourceTimeMicroSecs.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeMicroSecsField.BYTE_LENGTH;
        if (!numOfSecuritiesQuoted.parse(data, cursor)) {
            return false;
        }
        cursor += NumOfSecuritiesQuotedField.BYTE_LENGTH;
        if (!indexLevelCode.parse(data, cursor)) {
            return false;
        }
        cursor += IndexLevelCodeField.BYTE_LENGTH;
        if (!typeOfLevel.parse(data, cursor)) {
            return false;
        }
        cursor += TypeOfLevelField.BYTE_LENGTH;
        if (!levelScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += LevelScaleCodeField.BYTE_LENGTH;
        if (!percentageScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += PercentageScaleCodeField.BYTE_LENGTH;
        if (!variationScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += VariationScaleCodeField.BYTE_LENGTH;
        if (!rebroadcastIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += RebroadcastIndicatorField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbolIndex.encode(data, cursor);
        cursor = sourceTime.encode(data, cursor);
        cursor = indexLevel.encode(data, cursor);
        cursor = forerunnerLevel.encode(data, cursor);
        cursor = sessionHigh.encode(data, cursor);
        cursor = sessionLow.encode(data, cursor);
        cursor = percentageOfCapitalization.encode(data, cursor);
        cursor = variationFromPreviousDaysPrice.encode(data, cursor);
        cursor = systemId.encode(data, cursor);
        cursor = sourceTimeMicroSecs.encode(data, cursor);
        cursor = numOfSecuritiesQuoted.encode(data, cursor);
        cursor = indexLevelCode.encode(data, cursor);
        cursor = typeOfLevel.encode(data, cursor);
        cursor = levelScaleCode.encode(data, cursor);
        cursor = percentageScaleCode.encode(data, cursor);
        cursor = variationScaleCode.encode(data, cursor);
        cursor = rebroadcastIndicator.encode(data, cursor);
        if (buffer != null && buffer.length >= 48) {
            System.arraycopy(buffer, 46, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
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
            case "IndexLevel" -> Optional.of(indexLevel);
            case "ForerunnerLevel" -> Optional.of(forerunnerLevel);
            case "SessionHigh" -> Optional.of(sessionHigh);
            case "SessionLow" -> Optional.of(sessionLow);
            case "PercentageOfCapitalization" -> Optional.of(percentageOfCapitalization);
            case "VariationFromPreviousDaysPrice" -> Optional.of(variationFromPreviousDaysPrice);
            case "SystemId" -> Optional.of(systemId);
            case "SourceTimeMicroSecs" -> Optional.of(sourceTimeMicroSecs);
            case "NumOfSecuritiesQuoted" -> Optional.of(numOfSecuritiesQuoted);
            case "IndexLevelCode" -> Optional.of(indexLevelCode);
            case "TypeOfLevel" -> Optional.of(typeOfLevel);
            case "LevelScaleCode" -> Optional.of(levelScaleCode);
            case "PercentageScaleCode" -> Optional.of(percentageScaleCode);
            case "VariationScaleCode" -> Optional.of(variationScaleCode);
            case "RebroadcastIndicator" -> Optional.of(rebroadcastIndicator);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof RealTimeIndexMessage message)) {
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
        if (!(other instanceof RealTimeIndexMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
