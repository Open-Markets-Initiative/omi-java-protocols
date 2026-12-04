package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.fields.AnAbbreviatedNameOfAMarketParticipantInKrField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.fields.BusinessDateField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.fields.MarketParticipantNumberField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.fields.NameOfAMarketParticipantInEnField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.fields.NameOfAMarketParticipantInKrField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.types.Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.types.Message;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.types.PrintOptions;

/**
 * Represents the SecuritiesMemberInformationMessage message from the EquityDerivatives protocol.
 *
 * <p>Member firm information reference data (IFMSBTD0012) — Securities C STK variant.</p>
 */
public final class SecuritiesMemberInformationMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 202;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Securities Member Information Message";

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     */
    private final MessageSequenceNumberField messageSequenceNumber = new MessageSequenceNumberField();

    /**
     * Business Date.
     */
    private final BusinessDateField businessDate = new BusinessDateField();

    /**
     * A number given to each market participants. If a participant is a member of more than two exchanges, different numbers to be given by exchanges.
     */
    private final MarketParticipantNumberField marketParticipantNumber = new MarketParticipantNumberField();

    /**
     * Name of a Market Participant in KR.
     */
    private final NameOfAMarketParticipantInKrField nameOfAMarketParticipantInKr = new NameOfAMarketParticipantInKrField();

    /**
     * Name of a Market Participant in EN.
     */
    private final NameOfAMarketParticipantInEnField nameOfAMarketParticipantInEn = new NameOfAMarketParticipantInEnField();

    /**
     * Managing an abbreviated name of a market participant in KR.
     */
    private final AnAbbreviatedNameOfAMarketParticipantInKrField anAbbreviatedNameOfAMarketParticipantInKr = new AnAbbreviatedNameOfAMarketParticipantInKrField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, businessDate, marketParticipantNumber, nameOfAMarketParticipantInKr, nameOfAMarketParticipantInEn, anAbbreviatedNameOfAMarketParticipantInKr, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the MessageSequenceNumber field
     */
    public MessageSequenceNumberField messageSequenceNumber() {
        return messageSequenceNumber;
    }

    /**
     * Business Date.
     *
     * @return the BusinessDate field
     */
    public BusinessDateField businessDate() {
        return businessDate;
    }

    /**
     * A number given to each market participants. If a participant is a member of more than two exchanges, different numbers to be given by exchanges.
     *
     * @return the MarketParticipantNumber field
     */
    public MarketParticipantNumberField marketParticipantNumber() {
        return marketParticipantNumber;
    }

    /**
     * Name of a Market Participant in KR.
     *
     * @return the NameOfAMarketParticipantInKr field
     */
    public NameOfAMarketParticipantInKrField nameOfAMarketParticipantInKr() {
        return nameOfAMarketParticipantInKr;
    }

    /**
     * Name of a Market Participant in EN.
     *
     * @return the NameOfAMarketParticipantInEn field
     */
    public NameOfAMarketParticipantInEnField nameOfAMarketParticipantInEn() {
        return nameOfAMarketParticipantInEn;
    }

    /**
     * Managing an abbreviated name of a market participant in KR.
     *
     * @return the AnAbbreviatedNameOfAMarketParticipantInKr field
     */
    public AnAbbreviatedNameOfAMarketParticipantInKrField anAbbreviatedNameOfAMarketParticipantInKr() {
        return anAbbreviatedNameOfAMarketParticipantInKr;
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the EndKeyword field
     */
    public EndKeywordField endKeyword() {
        return endKeyword;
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
        if (!messageSequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += MessageSequenceNumberField.BYTE_LENGTH;
        if (!businessDate.parse(data, cursor)) {
            return false;
        }
        cursor += BusinessDateField.BYTE_LENGTH;
        if (!marketParticipantNumber.parse(data, cursor)) {
            return false;
        }
        cursor += MarketParticipantNumberField.BYTE_LENGTH;
        if (!nameOfAMarketParticipantInKr.parse(data, cursor)) {
            return false;
        }
        cursor += NameOfAMarketParticipantInKrField.BYTE_LENGTH;
        if (!nameOfAMarketParticipantInEn.parse(data, cursor)) {
            return false;
        }
        cursor += NameOfAMarketParticipantInEnField.BYTE_LENGTH;
        if (!anAbbreviatedNameOfAMarketParticipantInKr.parse(data, cursor)) {
            return false;
        }
        cursor += AnAbbreviatedNameOfAMarketParticipantInKrField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = messageSequenceNumber.encode(data, cursor);
        cursor = businessDate.encode(data, cursor);
        cursor = marketParticipantNumber.encode(data, cursor);
        cursor = nameOfAMarketParticipantInKr.encode(data, cursor);
        cursor = nameOfAMarketParticipantInEn.encode(data, cursor);
        cursor = anAbbreviatedNameOfAMarketParticipantInKr.encode(data, cursor);
        cursor = endKeyword.encode(data, cursor);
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
            case "MessageSequenceNumber" -> Optional.of(messageSequenceNumber);
            case "BusinessDate" -> Optional.of(businessDate);
            case "MarketParticipantNumber" -> Optional.of(marketParticipantNumber);
            case "NameOfAMarketParticipantInKr" -> Optional.of(nameOfAMarketParticipantInKr);
            case "NameOfAMarketParticipantInEn" -> Optional.of(nameOfAMarketParticipantInEn);
            case "AnAbbreviatedNameOfAMarketParticipantInKr" -> Optional.of(anAbbreviatedNameOfAMarketParticipantInKr);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SecuritiesMemberInformationMessage message)) {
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
        if (!(other instanceof SecuritiesMemberInformationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
