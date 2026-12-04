package omi.iex.iexoptions.marketdata.sbe.v1_03.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.iex.iexoptions.marketdata.sbe.v1_03.fields.CapacityField;
import omi.iex.iexoptions.marketdata.sbe.v1_03.fields.ContractsField;
import omi.iex.iexoptions.marketdata.sbe.v1_03.fields.EventEndOffsetField;
import omi.iex.iexoptions.marketdata.sbe.v1_03.fields.EventIdField;
import omi.iex.iexoptions.marketdata.sbe.v1_03.fields.InstrumentIdField;
import omi.iex.iexoptions.marketdata.sbe.v1_03.fields.LiquidityEventTypeField;
import omi.iex.iexoptions.marketdata.sbe.v1_03.fields.ParticipantIdField;
import omi.iex.iexoptions.marketdata.sbe.v1_03.fields.PriceField;
import omi.iex.iexoptions.marketdata.sbe.v1_03.fields.SideField;
import omi.iex.iexoptions.marketdata.sbe.v1_03.fields.TimeField;
import omi.iex.iexoptions.marketdata.sbe.v1_03.types.Field;
import omi.iex.iexoptions.marketdata.sbe.v1_03.types.Message;
import omi.iex.iexoptions.marketdata.sbe.v1_03.types.PrintOptions;

/**
 * Represents the LiquidityEventNotificationMessage message from the MarketData protocol.
 *
 * <p>LiquidityEventNotificationMessage</p>
 */
public final class LiquidityEventNotificationMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 39;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Liquidity Event Notification Message";

    /**
     * time
     */
    private final TimeField time = new TimeField();

    /**
     * instrumentId
     */
    private final InstrumentIdField instrumentId = new InstrumentIdField();

    /**
     * eventId
     */
    private final EventIdField eventId = new EventIdField();

    /**
     * liquidityEventType
     */
    private final LiquidityEventTypeField liquidityEventType = new LiquidityEventTypeField();

    /**
     * side
     */
    private final SideField side = new SideField();

    /**
     * price
     */
    private final PriceField price = new PriceField();

    /**
     * contracts
     */
    private final ContractsField contracts = new ContractsField();

    /**
     * capacity
     */
    private final CapacityField capacity = new CapacityField();

    /**
     * participantId
     */
    private final ParticipantIdField participantId = new ParticipantIdField();

    /**
     * eventEndOffset
     */
    private final EventEndOffsetField eventEndOffset = new EventEndOffsetField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(time, instrumentId, eventId, liquidityEventType, side, price, contracts, capacity, participantId, eventEndOffset);

    private byte[] buffer;

    private boolean decoded;

    /**
     * time
     *
     * @return the Time field
     */
    public TimeField time() {
        return time;
    }

    /**
     * instrumentId
     *
     * @return the InstrumentId field
     */
    public InstrumentIdField instrumentId() {
        return instrumentId;
    }

    /**
     * eventId
     *
     * @return the EventId field
     */
    public EventIdField eventId() {
        return eventId;
    }

    /**
     * liquidityEventType
     *
     * @return the LiquidityEventType field
     */
    public LiquidityEventTypeField liquidityEventType() {
        return liquidityEventType;
    }

    /**
     * side
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * price
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * contracts
     *
     * @return the Contracts field
     */
    public ContractsField contracts() {
        return contracts;
    }

    /**
     * capacity
     *
     * @return the Capacity field
     */
    public CapacityField capacity() {
        return capacity;
    }

    /**
     * participantId
     *
     * @return the ParticipantId field
     */
    public ParticipantIdField participantId() {
        return participantId;
    }

    /**
     * eventEndOffset
     *
     * @return the EventEndOffset field
     */
    public EventEndOffsetField eventEndOffset() {
        return eventEndOffset;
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
        return Optional.ofNullable(time.value());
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
        if (!time.parse(data, cursor)) {
            return false;
        }
        cursor += TimeField.BYTE_LENGTH;
        if (!instrumentId.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdField.BYTE_LENGTH;
        if (!eventId.parse(data, cursor)) {
            return false;
        }
        cursor += EventIdField.BYTE_LENGTH;
        if (!liquidityEventType.parse(data, cursor)) {
            return false;
        }
        cursor += LiquidityEventTypeField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!contracts.parse(data, cursor)) {
            return false;
        }
        cursor += ContractsField.BYTE_LENGTH;
        if (!capacity.parse(data, cursor)) {
            return false;
        }
        cursor += CapacityField.BYTE_LENGTH;
        if (!participantId.parse(data, cursor)) {
            return false;
        }
        cursor += ParticipantIdField.BYTE_LENGTH;
        return eventEndOffset.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = time.encode(data, cursor);
        cursor = instrumentId.encode(data, cursor);
        cursor = eventId.encode(data, cursor);
        cursor = liquidityEventType.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = contracts.encode(data, cursor);
        cursor = capacity.encode(data, cursor);
        cursor = participantId.encode(data, cursor);
        cursor = eventEndOffset.encode(data, cursor);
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
            case "Time" -> Optional.of(time);
            case "InstrumentId" -> Optional.of(instrumentId);
            case "EventId" -> Optional.of(eventId);
            case "LiquidityEventType" -> Optional.of(liquidityEventType);
            case "Side" -> Optional.of(side);
            case "Price" -> Optional.of(price);
            case "Contracts" -> Optional.of(contracts);
            case "Capacity" -> Optional.of(capacity);
            case "ParticipantId" -> Optional.of(participantId);
            case "EventEndOffset" -> Optional.of(eventEndOffset);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof LiquidityEventNotificationMessage message)) {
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
        if (!(other instanceof LiquidityEventNotificationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
