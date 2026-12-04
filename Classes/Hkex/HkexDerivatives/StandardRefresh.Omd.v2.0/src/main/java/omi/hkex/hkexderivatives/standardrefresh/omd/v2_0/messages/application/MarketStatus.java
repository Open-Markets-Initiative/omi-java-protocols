package omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.fields.ActualStartTimeField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.fields.InstrumentClassKeyField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.fields.InstrumentTypeKeyField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.fields.PlannedStartTimeField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.fields.StateField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.fields.StateLevelField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.fields.StatusMarketField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.types.Field;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.types.Message;
import omi.hkex.hkexderivatives.standardrefresh.omd.v2_0.types.PrintOptions;

/**
 * Represents the MarketStatus message from the StandardRefresh protocol.
 *
 * <p>Indicates the state of the Exchange, Market, Instrument Type, or Class.</p>
 */
public final class MarketStatus implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Market Status";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 13, 4, 35, 1 };

    /**
     * Indicates the level which a state applies to
     */
    private final StateLevelField stateLevel = new StateLevelField();

    /**
     * Market Code
     */
    private final StatusMarketField statusMarket = new StatusMarketField();

    /**
     * A short-cut key of the Instrument Type
     */
    private final InstrumentTypeKeyField instrumentTypeKey = new InstrumentTypeKeyField();

    /**
     * A short-cut key of the Instrument Class
     */
    private final InstrumentClassKeyField instrumentClassKey = new InstrumentClassKeyField();

    /**
     * Actual start time
     */
    private final ActualStartTimeField actualStartTime = new ActualStartTimeField();

    /**
     * Next planned time
     */
    private final PlannedStartTimeField plannedStartTime = new PlannedStartTimeField();

    /**
     * Numeric identification of the State Type
     */
    private final StateField state = new StateField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(stateLevel, statusMarket, instrumentTypeKey, instrumentClassKey, actualStartTime, plannedStartTime, state);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Indicates the level which a state applies to
     *
     * @return the StateLevel field
     */
    public StateLevelField stateLevel() {
        return stateLevel;
    }

    /**
     * Market Code
     *
     * @return the StatusMarket field
     */
    public StatusMarketField statusMarket() {
        return statusMarket;
    }

    /**
     * A short-cut key of the Instrument Type
     *
     * @return the InstrumentTypeKey field
     */
    public InstrumentTypeKeyField instrumentTypeKey() {
        return instrumentTypeKey;
    }

    /**
     * A short-cut key of the Instrument Class
     *
     * @return the InstrumentClassKey field
     */
    public InstrumentClassKeyField instrumentClassKey() {
        return instrumentClassKey;
    }

    /**
     * Actual start time
     *
     * @return the ActualStartTime field
     */
    public ActualStartTimeField actualStartTime() {
        return actualStartTime;
    }

    /**
     * Next planned time
     *
     * @return the PlannedStartTime field
     */
    public PlannedStartTimeField plannedStartTime() {
        return plannedStartTime;
    }

    /**
     * Numeric identification of the State Type
     *
     * @return the State field
     */
    public StateField state() {
        return state;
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
        return Optional.ofNullable(actualStartTime.value());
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
        if (!stateLevel.parse(data, cursor)) {
            return false;
        }
        cursor += StateLevelField.BYTE_LENGTH;
        if (!statusMarket.parse(data, cursor)) {
            return false;
        }
        cursor += StatusMarketField.BYTE_LENGTH;
        if (!instrumentTypeKey.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentTypeKeyField.BYTE_LENGTH;
        if (!instrumentClassKey.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentClassKeyField.BYTE_LENGTH;
        cursor += 4; // padding
        if (!actualStartTime.parse(data, cursor)) {
            return false;
        }
        cursor += ActualStartTimeField.BYTE_LENGTH;
        if (!plannedStartTime.parse(data, cursor)) {
            return false;
        }
        cursor += PlannedStartTimeField.BYTE_LENGTH;
        if (!state.parse(data, cursor)) {
            return false;
        }
        cursor += StateField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = stateLevel.encode(data, cursor);
        cursor = statusMarket.encode(data, cursor);
        cursor = instrumentTypeKey.encode(data, cursor);
        cursor = instrumentClassKey.encode(data, cursor);
        if (buffer != null && buffer.length >= 17) {
            System.arraycopy(buffer, 13, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
        cursor = actualStartTime.encode(data, cursor);
        cursor = plannedStartTime.encode(data, cursor);
        cursor = state.encode(data, cursor);
        if (buffer != null && buffer.length >= 36) {
            System.arraycopy(buffer, 35, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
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
            case "StateLevel" -> Optional.of(stateLevel);
            case "StatusMarket" -> Optional.of(statusMarket);
            case "InstrumentTypeKey" -> Optional.of(instrumentTypeKey);
            case "InstrumentClassKey" -> Optional.of(instrumentClassKey);
            case "ActualStartTime" -> Optional.of(actualStartTime);
            case "PlannedStartTime" -> Optional.of(plannedStartTime);
            case "State" -> Optional.of(state);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MarketStatus message)) {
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
        if (!(other instanceof MarketStatus message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
