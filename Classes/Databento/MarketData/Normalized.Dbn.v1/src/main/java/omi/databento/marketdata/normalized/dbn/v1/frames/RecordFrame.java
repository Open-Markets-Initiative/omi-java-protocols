package omi.databento.marketdata.normalized.dbn.v1.frames;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalLong;
import java.util.stream.Stream;
import omi.databento.marketdata.normalized.dbn.v1.dispatch.RecordRecordBodyDispatch;
import omi.databento.marketdata.normalized.dbn.v1.enums.Rtype;
import omi.databento.marketdata.normalized.dbn.v1.fields.TsOutTimeField;
import omi.databento.marketdata.normalized.dbn.v1.messages.application.BboMsg;
import omi.databento.marketdata.normalized.dbn.v1.messages.application.CbboMsg;
import omi.databento.marketdata.normalized.dbn.v1.messages.application.Cmbp1Msg;
import omi.databento.marketdata.normalized.dbn.v1.messages.application.ErrorMsg;
import omi.databento.marketdata.normalized.dbn.v1.messages.application.ImbalanceMsg;
import omi.databento.marketdata.normalized.dbn.v1.messages.application.InstrumentDefMsg;
import omi.databento.marketdata.normalized.dbn.v1.messages.application.MboMsg;
import omi.databento.marketdata.normalized.dbn.v1.messages.application.Mbp10Msg;
import omi.databento.marketdata.normalized.dbn.v1.messages.application.Mbp1Msg;
import omi.databento.marketdata.normalized.dbn.v1.messages.application.OhlcvMsg;
import omi.databento.marketdata.normalized.dbn.v1.messages.application.StatMsg;
import omi.databento.marketdata.normalized.dbn.v1.messages.application.StatusMsg;
import omi.databento.marketdata.normalized.dbn.v1.messages.application.SymbolMappingMsg;
import omi.databento.marketdata.normalized.dbn.v1.messages.application.SystemMsg;
import omi.databento.marketdata.normalized.dbn.v1.messages.application.TradeMsg;
import omi.databento.marketdata.normalized.dbn.v1.structs.RecordHeader;
import omi.databento.marketdata.normalized.dbn.v1.types.Field;
import omi.databento.marketdata.normalized.dbn.v1.types.Message;
import omi.databento.marketdata.normalized.dbn.v1.types.PrintOptions;
import omi.databento.marketdata.normalized.dbn.v1.types.UnknownMessage;

/**
 * Represents the RecordFrame record of a Normalized File, which its decoder reads itself.
 *
 * <p>A DBN record: the common header, the record its rtype selects, and the ts_out trailer when the metadata asks for it</p>
 */
public final class RecordFrame implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 16;

    /**
     * This message takes the rest of the bytes it is given, so where those bytes end is its own end.
     */
    public static final boolean RUNS_TO_END = true;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Record";

    /**
     * The live gateway send timestamp, present on every record when the metadata ts_out flag is set
     */
    private final TsOutTimeField tsOutTime = new TsOutTimeField();

    /**
     * Branch
     */
    private Message recordBody = new UnknownMessage();

    /**
     * DBN common header of every record
     */
    private final RecordHeader recordHeader = new RecordHeader();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(recordHeader.fields(), List.<Field>of(tsOutTime)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * The live gateway send timestamp, present on every record when the metadata ts_out flag is set
     *
     * @return the TsOutTime field
     */
    public TsOutTimeField tsOutTime() {
        return tsOutTime;
    }

    /**
     * Branch
     *
     * <p>The message its Rtype selected, or an {@link UnknownMessage} holding the bytes of one this library does not decode.</p>
     *
     * @return the RecordBody message
     */
    public Message recordBody() {
        return recordBody;
    }

    /**
     * Sets the message to hold. Encode writes the Rtype that selects it; an unknown message keeps the one it arrived with.
     *
     * @param message the message
     */
    public void recordBody(Message message) {
        this.recordBody = Objects.requireNonNull(message, "message");
    }

    /**
     * DBN common header of every record
     *
     * @return the RecordHeader record
     */
    public RecordHeader recordHeader() {
        return recordHeader;
    }

    /**
     * Returns whether the fields before the TsOutTime put it on the wire.
     *
     * <p>Decode reads the TsOutTime where this holds, and encode writes it where this holds, refusing a field holding a value this leaves off the wire, or none this puts on it.</p>
     *
     * @return true when the TsOutTime is on the wire
     */
    public boolean tsOutTimePresent() {
        return (tsOutStoredKnown ? tsOutStored : 0L) == 1L;
    }

    private boolean onWire(Field field) {
        return (field != tsOutTime || tsOutTimePresent());
    }

    private long tsOutStored;

    private boolean tsOutStoredGiven;

    private boolean tsOutStoredKnown;

    /**
     * Gives this message the TsOut that the bytes around it state, which its rules read.
     *
     * <p>It is kept from an earlier record by its Store action, which the reader keeping it gives; where none is given, its rules read 0, the value it has before any is stored. A given value is kept until another is given.</p>
     *
     * @param value the TsOut
     */
    public void tsOutStored(long value) {
        this.tsOutStored = value;
        this.tsOutStoredGiven = true;
        this.tsOutStoredKnown = true;
    }

    /**
     * Returns the TsOut this message's rules read: as given, or as its width stated it at its last decode.
     *
     * @return the TsOut, or empty when none is given or known
     */
    public OptionalLong tsOutStored() {
        return tsOutStoredKnown ? OptionalLong.of(tsOutStored) : OptionalLong.empty();
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + recordBody.byteLength() + (tsOutTimePresent() ? TsOutTimeField.BYTE_LENGTH : 0);
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(recordHeader.tsEvent().value());
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!recordHeader.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += recordHeader.byteLength();
        long stated = recordHeader.recordLength().value() * 4L;
        if (stated < MINIMUM_BYTE_LENGTH || stated > end - offset) {
            return false;
        }
        end = offset + (int) stated;
        Optional<Message> recordBodySelected = RecordRecordBodyDispatch.decode(recordHeader.rtype().rawValue(), data, cursor, end - (tsOutTimePresent() ? TsOutTimeField.BYTE_LENGTH : 0));
        if (recordBodySelected.isPresent()) {
            if (!recordBodySelected.get().isDecoded()) {
                return false;
            }
            recordBody = recordBodySelected.get();
        } else {
            UnknownMessage recordBodyUnknown = new UnknownMessage();
            if (!recordBodyUnknown.parseFrom(data, cursor, end - (tsOutTimePresent() ? TsOutTimeField.BYTE_LENGTH : 0))) {
                return false;
            }
            recordBody = recordBodyUnknown;
        }
        cursor += recordBody.byteLength();
        if (end - cursor < 0) {
            return false;
        }
        if (tsOutTimePresent()) {
            if (end - cursor < TsOutTimeField.BYTE_LENGTH || !tsOutTime.parse(data, cursor)) {
                return false;
            }
            cursor += TsOutTimeField.BYTE_LENGTH;
        }
        if (end - cursor < 0) {
            return false;
        }

        return cursor == end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if ((byteLength()) % 4 != 0) {
            throw new IllegalStateException("this record holds " + byteLength() + " bytes, which its length field, counting units of 4, cannot state");
        }
        if ((byteLength()) / 4 > 255) {
            throw new IllegalStateException("this record holds " + byteLength() + " bytes, more than its length field can state");
        }
        recordHeader.recordLength().value((short) ((byteLength()) / 4));
        if (recordBody instanceof TradeMsg) {
            recordHeader.rtype().value(Rtype.MARKET_BY_PRICE_0);
        } else if (recordBody instanceof Mbp1Msg) {
            recordHeader.rtype().value(Rtype.MARKET_BY_PRICE_1);
        } else if (recordBody instanceof Mbp10Msg) {
            recordHeader.rtype().value(Rtype.MARKET_BY_PRICE_10);
        } else if (recordBody instanceof OhlcvMsg) {
            if (!recordHeader.rtype().hasValue() || !(recordHeader.rtype().rawValue() == 17L || recordHeader.rtype().rawValue() == 32L || recordHeader.rtype().rawValue() == 33L || recordHeader.rtype().rawValue() == 34L || recordHeader.rtype().rawValue() == 35L || recordHeader.rtype().rawValue() == 36L)) {
                recordHeader.rtype().value(Rtype.OHLCV_DEPRECATED);
            }
        } else if (recordBody instanceof StatusMsg) {
            recordHeader.rtype().value(Rtype.STATUS);
        } else if (recordBody instanceof InstrumentDefMsg) {
            recordHeader.rtype().value(Rtype.INSTRUMENT_DEFINITION);
        } else if (recordBody instanceof ImbalanceMsg) {
            recordHeader.rtype().value(Rtype.IMBALANCE);
        } else if (recordBody instanceof ErrorMsg) {
            recordHeader.rtype().value(Rtype.ERROR);
        } else if (recordBody instanceof SymbolMappingMsg) {
            recordHeader.rtype().value(Rtype.SYMBOL_MAPPING);
        } else if (recordBody instanceof SystemMsg) {
            recordHeader.rtype().value(Rtype.SYSTEM);
        } else if (recordBody instanceof StatMsg) {
            recordHeader.rtype().value(Rtype.STATISTICS);
        } else if (recordBody instanceof MboMsg) {
            recordHeader.rtype().value(Rtype.MARKET_BY_ORDER);
        } else if (recordBody instanceof Cmbp1Msg) {
            if (!recordHeader.rtype().hasValue() || !(recordHeader.rtype().rawValue() == 177L || recordHeader.rtype().rawValue() == 194L)) {
                recordHeader.rtype().value(Rtype.CONSOLIDATED_MARKET_BY_PRICE_1);
            }
        } else if (recordBody instanceof CbboMsg) {
            if (!recordHeader.rtype().hasValue() || !(recordHeader.rtype().rawValue() == 192L || recordHeader.rtype().rawValue() == 193L)) {
                recordHeader.rtype().value(Rtype.CONSOLIDATED_BBO_1_SECOND);
            }
        } else if (recordBody instanceof BboMsg) {
            if (!recordHeader.rtype().hasValue() || !(recordHeader.rtype().rawValue() == 195L || recordHeader.rtype().rawValue() == 196L)) {
                recordHeader.rtype().value(Rtype.BBO_1_SECOND);
            }
        }
        if (tsOutTimePresent() != tsOutTime.hasValue()) {
            throw new IllegalStateException(tsOutTime.hasValue() ? "tsOutTime holds a value the fields before it leave off the wire" : "tsOutTime holds no value, though the fields before it put it on the wire");
        }
        int cursor = offset;
        cursor = recordHeader.encode(data, cursor);
        cursor = recordBody.encode(data, cursor);
        if (tsOutTimePresent()) {
            cursor = tsOutTime.encode(data, cursor);
        }
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        recordHeader.clear();
        this.recordBody = new UnknownMessage();
        this.tsOutStoredKnown = tsOutStoredGiven;
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields()) {
            if (field != recordHeader.recordLength() && field != recordHeader.rtype() && !field.isRecognized()) {
                return false;
            }
        }
        return recordBody.isRecognized();
    }

    @Override
    public boolean isValid() {
        for (Field field : fields()) {
            if (field != recordHeader.recordLength() && field != recordHeader.rtype() && !field.isValid()) {
                return false;
            }
        }
        if (!recordBody.isValid()) {
            return false;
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
        return fields.stream().filter(this::onWire).toList();
    }

    @Override
    public Optional<Field> field(String name) {
        return "TsOutTime".equals(name) ? Optional.of(tsOutTime) : Optional.empty();
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof RecordFrame message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(recordBody.diffFields(message.recordBody));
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

        List<Field> onWire = fields();
        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < onWire.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                onWire.get(index).toFormattedString(builder, options);
            }
            builder.append(", ");
            recordBody.toFormattedString(builder, options);
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : onWire) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
        recordBody.toFormattedString(builder, nested);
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
        if (!(other instanceof RecordFrame message)) {
            return false;
        }
        return fields.equals(message.fields) && recordBody.equals(message.recordBody);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, recordBody);
    }
}
