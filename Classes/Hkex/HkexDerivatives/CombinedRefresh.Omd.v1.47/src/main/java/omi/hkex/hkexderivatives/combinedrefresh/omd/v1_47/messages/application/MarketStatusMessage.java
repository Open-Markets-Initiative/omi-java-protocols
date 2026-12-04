package omi.hkex.hkexderivatives.combinedrefresh.omd.v1_47.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_47.fields.ActualStartDateField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_47.fields.ActualStartTimeField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_47.fields.CommodityCodeField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_47.fields.InstrumentField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_47.fields.MarketField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_47.fields.OrderbookIdField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_47.fields.PlannedStartDateField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_47.fields.PlannedStartTimeField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_47.fields.PriorityField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_47.fields.SecondsToStateChangeField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_47.fields.StateField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_47.fields.StateLevelField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_47.types.Field;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_47.types.Message;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_47.types.PrintOptions;

/**
 * Represents the MarketStatusMessage message from the CombinedRefresh protocol.
 *
 * <p>The Market Status message can be used to derive the active state of a series</p>
 */
public final class MarketStatusMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Market Status Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 10, 2, 45, 3 };

    /**
     * Indicates the level which a state applies
     */
    private final StateLevelField stateLevel = new StateLevelField();

    /**
     * Market Code
     */
    private final MarketField market = new MarketField();

    /**
     * Instrument Group
     */
    private final InstrumentField instrument = new InstrumentField();

    /**
     * Uniquely identifies a series
     */
    private final OrderbookIdField orderbookId = new OrderbookIdField();

    /**
     * Numerical identifier of the Underlying This
     */
    private final CommodityCodeField commodityCode = new CommodityCodeField();

    /**
     * UTC Start Date
     */
    private final ActualStartDateField actualStartDate = new ActualStartDateField();

    /**
     * UTC Start Time If specified it is a
     */
    private final ActualStartTimeField actualStartTime = new ActualStartTimeField();

    /**
     * UTC next planned Date
     */
    private final PlannedStartDateField plannedStartDate = new PlannedStartDateField();

    /**
     * UTC next planned time
     */
    private final PlannedStartTimeField plannedStartTime = new PlannedStartTimeField();

    /**
     * Number of seconds to the next
     */
    private final SecondsToStateChangeField secondsToStateChange = new SecondsToStateChangeField();

    /**
     * Numeric identification of the State Type
     */
    private final StateField state = new StateField();

    /**
     * Priority
     */
    private final PriorityField priority = new PriorityField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(stateLevel, market, instrument, orderbookId, commodityCode, actualStartDate, actualStartTime, plannedStartDate, plannedStartTime, secondsToStateChange, state, priority);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Indicates the level which a state applies
     *
     * @return the StateLevel field
     */
    public StateLevelField stateLevel() {
        return stateLevel;
    }

    /**
     * Market Code
     *
     * @return the Market field
     */
    public MarketField market() {
        return market;
    }

    /**
     * Instrument Group
     *
     * @return the Instrument field
     */
    public InstrumentField instrument() {
        return instrument;
    }

    /**
     * Uniquely identifies a series
     *
     * @return the OrderbookId field
     */
    public OrderbookIdField orderbookId() {
        return orderbookId;
    }

    /**
     * Numerical identifier of the Underlying This
     *
     * @return the CommodityCode field
     */
    public CommodityCodeField commodityCode() {
        return commodityCode;
    }

    /**
     * UTC Start Date
     *
     * @return the ActualStartDate field
     */
    public ActualStartDateField actualStartDate() {
        return actualStartDate;
    }

    /**
     * UTC Start Time If specified it is a
     *
     * @return the ActualStartTime field
     */
    public ActualStartTimeField actualStartTime() {
        return actualStartTime;
    }

    /**
     * UTC next planned Date
     *
     * @return the PlannedStartDate field
     */
    public PlannedStartDateField plannedStartDate() {
        return plannedStartDate;
    }

    /**
     * UTC next planned time
     *
     * @return the PlannedStartTime field
     */
    public PlannedStartTimeField plannedStartTime() {
        return plannedStartTime;
    }

    /**
     * Number of seconds to the next
     *
     * @return the SecondsToStateChange field
     */
    public SecondsToStateChangeField secondsToStateChange() {
        return secondsToStateChange;
    }

    /**
     * Numeric identification of the State Type
     *
     * @return the State field
     */
    public StateField state() {
        return state;
    }

    /**
     * Priority
     *
     * @return the Priority field
     */
    public PriorityField priority() {
        return priority;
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
        if (!stateLevel.parse(data, cursor)) {
            return false;
        }
        cursor += StateLevelField.BYTE_LENGTH;
        if (!market.parse(data, cursor)) {
            return false;
        }
        cursor += MarketField.BYTE_LENGTH;
        if (!instrument.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentField.BYTE_LENGTH;
        if (!orderbookId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderbookIdField.BYTE_LENGTH;
        if (!commodityCode.parse(data, cursor)) {
            return false;
        }
        cursor += CommodityCodeField.BYTE_LENGTH;
        cursor += 2; // padding
        if (!actualStartDate.parse(data, cursor)) {
            return false;
        }
        cursor += ActualStartDateField.BYTE_LENGTH;
        if (!actualStartTime.parse(data, cursor)) {
            return false;
        }
        cursor += ActualStartTimeField.BYTE_LENGTH;
        if (!plannedStartDate.parse(data, cursor)) {
            return false;
        }
        cursor += PlannedStartDateField.BYTE_LENGTH;
        if (!plannedStartTime.parse(data, cursor)) {
            return false;
        }
        cursor += PlannedStartTimeField.BYTE_LENGTH;
        if (!secondsToStateChange.parse(data, cursor)) {
            return false;
        }
        cursor += SecondsToStateChangeField.BYTE_LENGTH;
        if (!state.parse(data, cursor)) {
            return false;
        }
        cursor += StateField.BYTE_LENGTH;
        if (!priority.parse(data, cursor)) {
            return false;
        }
        cursor += PriorityField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = stateLevel.encode(data, cursor);
        cursor = market.encode(data, cursor);
        cursor = instrument.encode(data, cursor);
        cursor = orderbookId.encode(data, cursor);
        cursor = commodityCode.encode(data, cursor);
        if (buffer != null && buffer.length >= 12) {
            System.arraycopy(buffer, 10, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
        cursor = actualStartDate.encode(data, cursor);
        cursor = actualStartTime.encode(data, cursor);
        cursor = plannedStartDate.encode(data, cursor);
        cursor = plannedStartTime.encode(data, cursor);
        cursor = secondsToStateChange.encode(data, cursor);
        cursor = state.encode(data, cursor);
        cursor = priority.encode(data, cursor);
        if (buffer != null && buffer.length >= 48) {
            System.arraycopy(buffer, 45, data, cursor, 3); // padding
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
            case "StateLevel" -> Optional.of(stateLevel);
            case "Market" -> Optional.of(market);
            case "Instrument" -> Optional.of(instrument);
            case "OrderbookId" -> Optional.of(orderbookId);
            case "CommodityCode" -> Optional.of(commodityCode);
            case "ActualStartDate" -> Optional.of(actualStartDate);
            case "ActualStartTime" -> Optional.of(actualStartTime);
            case "PlannedStartDate" -> Optional.of(plannedStartDate);
            case "PlannedStartTime" -> Optional.of(plannedStartTime);
            case "SecondsToStateChange" -> Optional.of(secondsToStateChange);
            case "State" -> Optional.of(state);
            case "Priority" -> Optional.of(priority);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MarketStatusMessage message)) {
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
        if (!(other instanceof MarketStatusMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
