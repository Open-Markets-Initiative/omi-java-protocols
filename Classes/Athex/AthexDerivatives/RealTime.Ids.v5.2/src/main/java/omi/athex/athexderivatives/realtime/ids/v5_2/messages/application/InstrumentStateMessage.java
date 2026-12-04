package omi.athex.athexderivatives.realtime.ids.v5_2.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.HaltSuspendReasonField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.InstrumentStatusField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.PhaseIdField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.SymbolField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.TimeStampField;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.Field;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.Message;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.PrintOptions;

/**
 * Represents the InstrumentStateMessage message from the RealTime protocol.
 *
 * <p>Transmitted at the beginning of the trading day, and whenever the instrument changes its trading phase or its status</p>
 */
public final class InstrumentStateMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'O';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 38;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Instrument State Message";

    /**
     * The Instrument's fifteen character symbol
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * The Instrument's trading phase
     */
    private final PhaseIdField phaseId = new PhaseIdField();

    /**
     * The Instrument's status
     */
    private final InstrumentStatusField instrumentStatus = new InstrumentStatusField();

    /**
     * The Reason for Halting or Suspending the Instrument
     */
    private final HaltSuspendReasonField haltSuspendReason = new HaltSuspendReasonField();

    /**
     * Time the message was created in the Trading System, as local time to the microsecond
     */
    private final TimeStampField timeStamp = new TimeStampField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbol, phaseId, instrumentStatus, haltSuspendReason, timeStamp);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The Instrument's fifteen character symbol
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * The Instrument's trading phase
     *
     * @return the PhaseId field
     */
    public PhaseIdField phaseId() {
        return phaseId;
    }

    /**
     * The Instrument's status
     *
     * @return the InstrumentStatus field
     */
    public InstrumentStatusField instrumentStatus() {
        return instrumentStatus;
    }

    /**
     * The Reason for Halting or Suspending the Instrument
     *
     * @return the HaltSuspendReason field
     */
    public HaltSuspendReasonField haltSuspendReason() {
        return haltSuspendReason;
    }

    /**
     * Time the message was created in the Trading System, as local time to the microsecond
     *
     * @return the TimeStamp field
     */
    public TimeStampField timeStamp() {
        return timeStamp;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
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
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!phaseId.parse(data, cursor)) {
            return false;
        }
        cursor += PhaseIdField.BYTE_LENGTH;
        if (!instrumentStatus.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentStatusField.BYTE_LENGTH;
        if (!haltSuspendReason.parse(data, cursor)) {
            return false;
        }
        cursor += HaltSuspendReasonField.BYTE_LENGTH;
        return timeStamp.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbol.encode(data, cursor);
        cursor = phaseId.encode(data, cursor);
        cursor = instrumentStatus.encode(data, cursor);
        cursor = haltSuspendReason.encode(data, cursor);
        cursor = timeStamp.encode(data, cursor);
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
            case "Symbol" -> Optional.of(symbol);
            case "PhaseId" -> Optional.of(phaseId);
            case "InstrumentStatus" -> Optional.of(instrumentStatus);
            case "HaltSuspendReason" -> Optional.of(haltSuspendReason);
            case "TimeStamp" -> Optional.of(timeStamp);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof InstrumentStateMessage message)) {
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
        if (!(other instanceof InstrumentStateMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
