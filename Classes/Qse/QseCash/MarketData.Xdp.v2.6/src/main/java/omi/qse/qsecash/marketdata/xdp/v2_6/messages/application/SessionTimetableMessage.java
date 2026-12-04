package omi.qse.qsecash.marketdata.xdp.v2_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.EodTimeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.InstrumentGroupCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SessionTypeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SourceSeqNumField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SourceTimeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SourceTimeMicroSecsField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SystemIdField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TimeClosing1Field;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TimeClosing2Field;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TimeClosing3Field;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TimeOpening1Field;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TimeOpening2Field;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TimeOpening3Field;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TimePreOpening1Field;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TimePreOpening2Field;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TimePreOpening3Field;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.Field;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.Message;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.PrintOptions;

/**
 * Represents the SessionTimetableMessage message from the MarketData protocol.
 *
 * <p>A Session Timetable message gives the timetable of the trading session for a group of instruments.</p>
 */
public final class SessionTimetableMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 80;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Session Timetable Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 78, 2 };

    /**
     * This field specifies the sequence number assigned by the source system to this message
     */
    private final SourceSeqNumField sourceSeqNum = new SourceSeqNumField();

    /**
     * This field specifies the message generation time
     */
    private final SourceTimeField sourceTime = new SourceTimeField();

    /**
     * The ID of the originating Exchange/System of the message
     */
    private final SystemIdField systemId = new SystemIdField();

    /**
     * Number of micro seconds to be combined with SourceTime
     */
    private final SourceTimeMicroSecsField sourceTimeMicroSecs = new SourceTimeMicroSecsField();

    /**
     * Instrument Group / Class Identification
     */
    private final InstrumentGroupCodeField instrumentGroupCode = new InstrumentGroupCodeField();

    /**
     * Market Session
     */
    private final SessionTypeField sessionType = new SessionTypeField();

    /**
     * Indicates the pre-opening time of the Class / Instrument Group for the session
     */
    private final TimePreOpening1Field timePreOpening1 = new TimePreOpening1Field();

    /**
     * Indicates the opening time of the Class / Instrument Group for the session
     */
    private final TimeOpening1Field timeOpening1 = new TimeOpening1Field();

    /**
     * Indicates the closing time of the Class / Instrument Group for the session nd
     */
    private final TimeClosing1Field timeClosing1 = new TimeClosing1Field();

    /**
     * Indicates, if applicable, the pre-opening time of 2 auction nd
     */
    private final TimePreOpening2Field timePreOpening2 = new TimePreOpening2Field();

    /**
     * Indicates, if applicable, the opening time of 2 auction nd
     */
    private final TimeOpening2Field timeOpening2 = new TimeOpening2Field();

    /**
     * Indicates, if applicable, the closing time of 2 auction rd
     */
    private final TimeClosing2Field timeClosing2 = new TimeClosing2Field();

    /**
     * Indicates, if applicable, the pre-opening time of 3 auction rd
     */
    private final TimePreOpening3Field timePreOpening3 = new TimePreOpening3Field();

    /**
     * Indicates, if applicable, the opening time of 3 auction rd
     */
    private final TimeOpening3Field timeOpening3 = new TimeOpening3Field();

    /**
     * Indicates, if applicable, the closing time of 3 auction
     */
    private final TimeClosing3Field timeClosing3 = new TimeClosing3Field();

    /**
     * Time of End of day inquiry / Late Monitoring
     */
    private final EodTimeField eodTime = new EodTimeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(sourceSeqNum, sourceTime, systemId, sourceTimeMicroSecs, instrumentGroupCode, sessionType, timePreOpening1, timeOpening1, timeClosing1, timePreOpening2, timeOpening2, timeClosing2, timePreOpening3, timeOpening3, timeClosing3, eodTime);

    private byte[] buffer;

    private boolean decoded;

    /**
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the SourceSeqNum field
     */
    public SourceSeqNumField sourceSeqNum() {
        return sourceSeqNum;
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
     * Instrument Group / Class Identification
     *
     * @return the InstrumentGroupCode field
     */
    public InstrumentGroupCodeField instrumentGroupCode() {
        return instrumentGroupCode;
    }

    /**
     * Market Session
     *
     * @return the SessionType field
     */
    public SessionTypeField sessionType() {
        return sessionType;
    }

    /**
     * Indicates the pre-opening time of the Class / Instrument Group for the session
     *
     * @return the TimePreOpening1 field
     */
    public TimePreOpening1Field timePreOpening1() {
        return timePreOpening1;
    }

    /**
     * Indicates the opening time of the Class / Instrument Group for the session
     *
     * @return the TimeOpening1 field
     */
    public TimeOpening1Field timeOpening1() {
        return timeOpening1;
    }

    /**
     * Indicates the closing time of the Class / Instrument Group for the session nd
     *
     * @return the TimeClosing1 field
     */
    public TimeClosing1Field timeClosing1() {
        return timeClosing1;
    }

    /**
     * Indicates, if applicable, the pre-opening time of 2 auction nd
     *
     * @return the TimePreOpening2 field
     */
    public TimePreOpening2Field timePreOpening2() {
        return timePreOpening2;
    }

    /**
     * Indicates, if applicable, the opening time of 2 auction nd
     *
     * @return the TimeOpening2 field
     */
    public TimeOpening2Field timeOpening2() {
        return timeOpening2;
    }

    /**
     * Indicates, if applicable, the closing time of 2 auction rd
     *
     * @return the TimeClosing2 field
     */
    public TimeClosing2Field timeClosing2() {
        return timeClosing2;
    }

    /**
     * Indicates, if applicable, the pre-opening time of 3 auction rd
     *
     * @return the TimePreOpening3 field
     */
    public TimePreOpening3Field timePreOpening3() {
        return timePreOpening3;
    }

    /**
     * Indicates, if applicable, the opening time of 3 auction rd
     *
     * @return the TimeOpening3 field
     */
    public TimeOpening3Field timeOpening3() {
        return timeOpening3;
    }

    /**
     * Indicates, if applicable, the closing time of 3 auction
     *
     * @return the TimeClosing3 field
     */
    public TimeClosing3Field timeClosing3() {
        return timeClosing3;
    }

    /**
     * Time of End of day inquiry / Late Monitoring
     *
     * @return the EodTime field
     */
    public EodTimeField eodTime() {
        return eodTime;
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
        if (!sourceSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += SourceSeqNumField.BYTE_LENGTH;
        if (!sourceTime.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeField.BYTE_LENGTH;
        if (!systemId.parse(data, cursor)) {
            return false;
        }
        cursor += SystemIdField.BYTE_LENGTH;
        if (!sourceTimeMicroSecs.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeMicroSecsField.BYTE_LENGTH;
        if (!instrumentGroupCode.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentGroupCodeField.BYTE_LENGTH;
        if (!sessionType.parse(data, cursor)) {
            return false;
        }
        cursor += SessionTypeField.BYTE_LENGTH;
        if (!timePreOpening1.parse(data, cursor)) {
            return false;
        }
        cursor += TimePreOpening1Field.BYTE_LENGTH;
        if (!timeOpening1.parse(data, cursor)) {
            return false;
        }
        cursor += TimeOpening1Field.BYTE_LENGTH;
        if (!timeClosing1.parse(data, cursor)) {
            return false;
        }
        cursor += TimeClosing1Field.BYTE_LENGTH;
        if (!timePreOpening2.parse(data, cursor)) {
            return false;
        }
        cursor += TimePreOpening2Field.BYTE_LENGTH;
        if (!timeOpening2.parse(data, cursor)) {
            return false;
        }
        cursor += TimeOpening2Field.BYTE_LENGTH;
        if (!timeClosing2.parse(data, cursor)) {
            return false;
        }
        cursor += TimeClosing2Field.BYTE_LENGTH;
        if (!timePreOpening3.parse(data, cursor)) {
            return false;
        }
        cursor += TimePreOpening3Field.BYTE_LENGTH;
        if (!timeOpening3.parse(data, cursor)) {
            return false;
        }
        cursor += TimeOpening3Field.BYTE_LENGTH;
        if (!timeClosing3.parse(data, cursor)) {
            return false;
        }
        cursor += TimeClosing3Field.BYTE_LENGTH;
        if (!eodTime.parse(data, cursor)) {
            return false;
        }
        cursor += EodTimeField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = sourceSeqNum.encode(data, cursor);
        cursor = sourceTime.encode(data, cursor);
        cursor = systemId.encode(data, cursor);
        cursor = sourceTimeMicroSecs.encode(data, cursor);
        cursor = instrumentGroupCode.encode(data, cursor);
        cursor = sessionType.encode(data, cursor);
        cursor = timePreOpening1.encode(data, cursor);
        cursor = timeOpening1.encode(data, cursor);
        cursor = timeClosing1.encode(data, cursor);
        cursor = timePreOpening2.encode(data, cursor);
        cursor = timeOpening2.encode(data, cursor);
        cursor = timeClosing2.encode(data, cursor);
        cursor = timePreOpening3.encode(data, cursor);
        cursor = timeOpening3.encode(data, cursor);
        cursor = timeClosing3.encode(data, cursor);
        cursor = eodTime.encode(data, cursor);
        if (buffer != null && buffer.length >= 80) {
            System.arraycopy(buffer, 78, data, cursor, 2); // padding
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
            case "SourceSeqNum" -> Optional.of(sourceSeqNum);
            case "SourceTime" -> Optional.of(sourceTime);
            case "SystemId" -> Optional.of(systemId);
            case "SourceTimeMicroSecs" -> Optional.of(sourceTimeMicroSecs);
            case "InstrumentGroupCode" -> Optional.of(instrumentGroupCode);
            case "SessionType" -> Optional.of(sessionType);
            case "TimePreOpening1" -> Optional.of(timePreOpening1);
            case "TimeOpening1" -> Optional.of(timeOpening1);
            case "TimeClosing1" -> Optional.of(timeClosing1);
            case "TimePreOpening2" -> Optional.of(timePreOpening2);
            case "TimeOpening2" -> Optional.of(timeOpening2);
            case "TimeClosing2" -> Optional.of(timeClosing2);
            case "TimePreOpening3" -> Optional.of(timePreOpening3);
            case "TimeOpening3" -> Optional.of(timeOpening3);
            case "TimeClosing3" -> Optional.of(timeClosing3);
            case "EodTime" -> Optional.of(eodTime);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SessionTimetableMessage message)) {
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
        if (!(other instanceof SessionTimetableMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
