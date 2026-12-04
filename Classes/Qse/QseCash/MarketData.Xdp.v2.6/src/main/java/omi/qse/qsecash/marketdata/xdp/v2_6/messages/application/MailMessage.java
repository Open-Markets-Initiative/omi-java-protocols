package omi.qse.qsecash.marketdata.xdp.v2_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.AddressTypeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.EMailMsgNumberField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.InstrumentGroupCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.NumberOfMessageField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.PriorityIndicatorField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SequenceNumberField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SourceSeqNumField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SourceTimeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SourceTimeMicroSecsField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SystemIdField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TextField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TitleField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TypeOfMessageField;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.Field;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.Message;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.PrintOptions;

/**
 * Represents the MailMessage message from the MarketData protocol.
 *
 * <p>A Mail message carries a free text notice broadcast to market participants.</p>
 */
public final class MailMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 964;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Mail Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 23, 1, 962, 2 };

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
     * Helps in rebuilding a mail message that was sent in several messages
     */
    private final EMailMsgNumberField eMailMsgNumber = new EMailMsgNumberField();

    /**
     * Helps in rebuilding a mail message that was sent in several transmission (between 1 to 20)
     */
    private final NumberOfMessageField numberOfMessage = new NumberOfMessageField();

    /**
     * Current sequence number message
     */
    private final SequenceNumberField sequenceNumber = new SequenceNumberField();

    /**
     * Instrument Group / Class Identification
     */
    private final InstrumentGroupCodeField instrumentGroupCode = new InstrumentGroupCodeField();

    /**
     * Urgency of the mail, valid values: ‘O’ - Urgent message
     */
    private final PriorityIndicatorField priorityIndicator = new PriorityIndicatorField();

    /**
     * General contents of the message
     */
    private final TypeOfMessageField typeOfMessage = new TypeOfMessageField();

    /**
     * Indicates the users to whom the message is addressed
     */
    private final AddressTypeField addressType = new AddressTypeField();

    /**
     * Title of the mail
     */
    private final TitleField title = new TitleField();

    /**
     * Text, line break (@), page break (#)
     */
    private final TextField text = new TextField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(sourceSeqNum, sourceTime, systemId, sourceTimeMicroSecs, eMailMsgNumber, numberOfMessage, sequenceNumber, instrumentGroupCode, priorityIndicator, typeOfMessage, addressType, title, text);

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
     * Helps in rebuilding a mail message that was sent in several messages
     *
     * @return the EMailMsgNumber field
     */
    public EMailMsgNumberField eMailMsgNumber() {
        return eMailMsgNumber;
    }

    /**
     * Helps in rebuilding a mail message that was sent in several transmission (between 1 to 20)
     *
     * @return the NumberOfMessage field
     */
    public NumberOfMessageField numberOfMessage() {
        return numberOfMessage;
    }

    /**
     * Current sequence number message
     *
     * @return the SequenceNumber field
     */
    public SequenceNumberField sequenceNumber() {
        return sequenceNumber;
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
     * Urgency of the mail, valid values: ‘O’ - Urgent message
     *
     * @return the PriorityIndicator field
     */
    public PriorityIndicatorField priorityIndicator() {
        return priorityIndicator;
    }

    /**
     * General contents of the message
     *
     * @return the TypeOfMessage field
     */
    public TypeOfMessageField typeOfMessage() {
        return typeOfMessage;
    }

    /**
     * Indicates the users to whom the message is addressed
     *
     * @return the AddressType field
     */
    public AddressTypeField addressType() {
        return addressType;
    }

    /**
     * Title of the mail
     *
     * @return the Title field
     */
    public TitleField title() {
        return title;
    }

    /**
     * Text, line break (@), page break (#)
     *
     * @return the Text field
     */
    public TextField text() {
        return text;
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
        if (!eMailMsgNumber.parse(data, cursor)) {
            return false;
        }
        cursor += EMailMsgNumberField.BYTE_LENGTH;
        if (!numberOfMessage.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfMessageField.BYTE_LENGTH;
        if (!sequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += SequenceNumberField.BYTE_LENGTH;
        if (!instrumentGroupCode.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentGroupCodeField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!priorityIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += PriorityIndicatorField.BYTE_LENGTH;
        if (!typeOfMessage.parse(data, cursor)) {
            return false;
        }
        cursor += TypeOfMessageField.BYTE_LENGTH;
        if (!addressType.parse(data, cursor)) {
            return false;
        }
        cursor += AddressTypeField.BYTE_LENGTH;
        if (!title.parse(data, cursor)) {
            return false;
        }
        cursor += TitleField.BYTE_LENGTH;
        if (!text.parse(data, cursor)) {
            return false;
        }
        cursor += TextField.BYTE_LENGTH;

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
        cursor = eMailMsgNumber.encode(data, cursor);
        cursor = numberOfMessage.encode(data, cursor);
        cursor = sequenceNumber.encode(data, cursor);
        cursor = instrumentGroupCode.encode(data, cursor);
        if (buffer != null && buffer.length >= 24) {
            System.arraycopy(buffer, 23, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = priorityIndicator.encode(data, cursor);
        cursor = typeOfMessage.encode(data, cursor);
        cursor = addressType.encode(data, cursor);
        cursor = title.encode(data, cursor);
        cursor = text.encode(data, cursor);
        if (buffer != null && buffer.length >= 964) {
            System.arraycopy(buffer, 962, data, cursor, 2); // padding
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
            case "EMailMsgNumber" -> Optional.of(eMailMsgNumber);
            case "NumberOfMessage" -> Optional.of(numberOfMessage);
            case "SequenceNumber" -> Optional.of(sequenceNumber);
            case "InstrumentGroupCode" -> Optional.of(instrumentGroupCode);
            case "PriorityIndicator" -> Optional.of(priorityIndicator);
            case "TypeOfMessage" -> Optional.of(typeOfMessage);
            case "AddressType" -> Optional.of(addressType);
            case "Title" -> Optional.of(title);
            case "Text" -> Optional.of(text);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MailMessage message)) {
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
        if (!(other instanceof MailMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
