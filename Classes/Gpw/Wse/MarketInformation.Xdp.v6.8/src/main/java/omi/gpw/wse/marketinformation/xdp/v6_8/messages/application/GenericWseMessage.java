package omi.gpw.wse.marketinformation.xdp.v6_8.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;
import omi.gpw.wse.marketinformation.xdp.v6_8.branches.BodyMessage;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.EventDateField;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.InstrumentGroupCodeField;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.InstrumentIdField;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.InternalMsgTypeField;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.LanguageVersionField;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.MsgSerialNumField;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.MsgTypeIndicatorField;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.SourceDataField;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.SourceSeqNumField;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.SourceTimeField;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.SourceTimeMicroSecsField;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.SystemIdField;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.TypeOffRecipientField;
import omi.gpw.wse.marketinformation.xdp.v6_8.types.Field;
import omi.gpw.wse.marketinformation.xdp.v6_8.types.Message;
import omi.gpw.wse.marketinformation.xdp.v6_8.types.PrintOptions;

/**
 * Represents the GenericWseMessage message from the MarketInformation protocol.
 *
 * <p>This message is a free format message with a container of 250 bytes</p>
 */
public final class GenericWseMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 264;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Generic Wse Message";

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
     * Number of micro seconds
     */
    private final SourceTimeMicroSecsField sourceTimeMicroSecs = new SourceTimeMicroSecsField();

    /**
     * Source of Data: '1' - UTP Cash '2' - UTP Derivatives '3' - Indexator '4' -BondSpot '5' – other 'space' - not applicable
     */
    private final SourceDataField sourceData = new SourceDataField();

    /**
     * This field specifies the internal message type
     */
    private final InternalMsgTypeField internalMsgType = new InternalMsgTypeField();

    /**
     * Date of the last modification of the characteristics of the instrument except the following ones (which are modified every day)
     */
    private final EventDateField eventDate = new EventDateField();

    /**
     * WSE: TradingCode BS: InstrumentCode 'Space' – not applicable
     */
    private final InstrumentIdField instrumentId = new InstrumentIdField();

    /**
     * Class Identification
     */
    private final InstrumentGroupCodeField instrumentGroupCode = new InstrumentGroupCodeField();

    /**
     * Field defines the character or nature of the message being sent
     */
    private final MsgTypeIndicatorField msgTypeIndicator = new MsgTypeIndicatorField();

    /**
     * Field defines the language of the contents of the message
     */
    private final LanguageVersionField languageVersion = new LanguageVersionField();

    /**
     * This field defines the class of the recipient of a message being sent This field assumes one of the below specified values: 'D' – distributors of information 'M' – exchange members
     */
    private final TypeOffRecipientField typeOffRecipient = new TypeOffRecipientField();

    /**
     * The message serial number within the framework of the whole given message based on InternalMsgType
     */
    private final MsgSerialNumField msgSerialNum = new MsgSerialNumField();

    /**
     * Branch
     */
    private final BodyMessage bodyMessage = new BodyMessage();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(sourceSeqNum, sourceTime, systemId, sourceTimeMicroSecs, sourceData, internalMsgType, eventDate, instrumentId, instrumentGroupCode, msgTypeIndicator, languageVersion, typeOffRecipient, msgSerialNum);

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
     * Number of micro seconds
     *
     * @return the SourceTimeMicroSecs field
     */
    public SourceTimeMicroSecsField sourceTimeMicroSecs() {
        return sourceTimeMicroSecs;
    }

    /**
     * Source of Data: '1' - UTP Cash '2' - UTP Derivatives '3' - Indexator '4' -BondSpot '5' – other 'space' - not applicable
     *
     * @return the SourceData field
     */
    public SourceDataField sourceData() {
        return sourceData;
    }

    /**
     * This field specifies the internal message type
     *
     * @return the InternalMsgType field
     */
    public InternalMsgTypeField internalMsgType() {
        return internalMsgType;
    }

    /**
     * Date of the last modification of the characteristics of the instrument except the following ones (which are modified every day)
     *
     * @return the EventDate field
     */
    public EventDateField eventDate() {
        return eventDate;
    }

    /**
     * WSE: TradingCode BS: InstrumentCode 'Space' – not applicable
     *
     * @return the InstrumentId field
     */
    public InstrumentIdField instrumentId() {
        return instrumentId;
    }

    /**
     * Class Identification
     *
     * @return the InstrumentGroupCode field
     */
    public InstrumentGroupCodeField instrumentGroupCode() {
        return instrumentGroupCode;
    }

    /**
     * Field defines the character or nature of the message being sent
     *
     * @return the MsgTypeIndicator field
     */
    public MsgTypeIndicatorField msgTypeIndicator() {
        return msgTypeIndicator;
    }

    /**
     * Field defines the language of the contents of the message
     *
     * @return the LanguageVersion field
     */
    public LanguageVersionField languageVersion() {
        return languageVersion;
    }

    /**
     * This field defines the class of the recipient of a message being sent This field assumes one of the below specified values: 'D' – distributors of information 'M' – exchange members
     *
     * @return the TypeOffRecipient field
     */
    public TypeOffRecipientField typeOffRecipient() {
        return typeOffRecipient;
    }

    /**
     * The message serial number within the framework of the whole given message based on InternalMsgType
     *
     * @return the MsgSerialNum field
     */
    public MsgSerialNumField msgSerialNum() {
        return msgSerialNum;
    }

    /**
     * Branch
     *
     * @return the BodyMessage record
     */
    public BodyMessage bodyMessage() {
        return bodyMessage;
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
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        IntStream.Builder runs = IntStream.builder();
        padding(runs, 0);
        return runs.build().toArray();
    }

    /**
     * Adds the declared padding runs, as offset and length pairs.
     *
     * @param runs   the destination
     * @param offset the offset of this class's first byte, relative to the start of the message
     * @return the offset just past this class's last byte
     */
    public int padding(IntStream.Builder runs, int offset) {
        int cursor = offset;
        cursor += 4;
        cursor += 4;
        cursor += 4;
        cursor += 2;
        cursor += 1;
        cursor += 2;
        cursor += 8;
        cursor += 12;
        cursor += 3;
        cursor += 1;
        cursor += 1;
        cursor += 1;
        cursor += 1;
        cursor = bodyMessage.padding(runs, cursor);
        return cursor;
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
        if (!sourceData.parse(data, cursor)) {
            return false;
        }
        cursor += SourceDataField.BYTE_LENGTH;
        if (!internalMsgType.parse(data, cursor)) {
            return false;
        }
        cursor += InternalMsgTypeField.BYTE_LENGTH;
        if (!eventDate.parse(data, cursor)) {
            return false;
        }
        cursor += EventDateField.BYTE_LENGTH;
        if (!instrumentId.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdField.BYTE_LENGTH;
        if (!instrumentGroupCode.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentGroupCodeField.BYTE_LENGTH;
        if (!msgTypeIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += MsgTypeIndicatorField.BYTE_LENGTH;
        if (!languageVersion.parse(data, cursor)) {
            return false;
        }
        cursor += LanguageVersionField.BYTE_LENGTH;
        if (!typeOffRecipient.parse(data, cursor)) {
            return false;
        }
        cursor += TypeOffRecipientField.BYTE_LENGTH;
        if (!msgSerialNum.parse(data, cursor)) {
            return false;
        }
        cursor += MsgSerialNumField.BYTE_LENGTH;
        if (!bodyMessage.parseFrom(internalMsgType, data, cursor, end)) {
            return false;
        }
        cursor += bodyMessage.byteLength();

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        bodyMessage.writeKey(internalMsgType);
        int cursor = offset;
        cursor = sourceSeqNum.encode(data, cursor);
        cursor = sourceTime.encode(data, cursor);
        cursor = systemId.encode(data, cursor);
        cursor = sourceTimeMicroSecs.encode(data, cursor);
        cursor = sourceData.encode(data, cursor);
        cursor = internalMsgType.encode(data, cursor);
        cursor = eventDate.encode(data, cursor);
        cursor = instrumentId.encode(data, cursor);
        cursor = instrumentGroupCode.encode(data, cursor);
        cursor = msgTypeIndicator.encode(data, cursor);
        cursor = languageVersion.encode(data, cursor);
        cursor = typeOffRecipient.encode(data, cursor);
        cursor = msgSerialNum.encode(data, cursor);
        cursor = bodyMessage.encode(data, cursor);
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
        bodyMessage.clear();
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
            if (field != internalMsgType && !field.isRecognized()) {
                return false;
            }
        }
        return bodyMessage.isRecognized();
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (field != internalMsgType && !field.isValid()) {
                return false;
            }
        }
        if (!bodyMessage.isValid()) {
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
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "SourceSeqNum" -> Optional.of(sourceSeqNum);
            case "SourceTime" -> Optional.of(sourceTime);
            case "SystemId" -> Optional.of(systemId);
            case "SourceTimeMicroSecs" -> Optional.of(sourceTimeMicroSecs);
            case "SourceData" -> Optional.of(sourceData);
            case "InternalMsgType" -> Optional.of(internalMsgType);
            case "EventDate" -> Optional.of(eventDate);
            case "InstrumentId" -> Optional.of(instrumentId);
            case "InstrumentGroupCode" -> Optional.of(instrumentGroupCode);
            case "MsgTypeIndicator" -> Optional.of(msgTypeIndicator);
            case "LanguageVersion" -> Optional.of(languageVersion);
            case "TypeOffRecipient" -> Optional.of(typeOffRecipient);
            case "MsgSerialNum" -> Optional.of(msgSerialNum);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof GenericWseMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(bodyMessage.diffFields(message.bodyMessage));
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
            builder.append(", ");
            bodyMessage.toFormattedString(builder, options);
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
        bodyMessage.toFormattedString(builder, nested);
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
        if (!(other instanceof GenericWseMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && bodyMessage.equals(message.bodyMessage);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, bodyMessage);
    }
}
