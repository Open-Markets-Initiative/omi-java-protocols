package omi.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.FirmLevelRiskOptionField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.NumberOfTraderTeamsField;
import omi.tmx.mx.solaorderentry.sail.v1_21.groups.FirmRiskConfigTraderTeamEntry;
import omi.tmx.mx.solaorderentry.sail.v1_21.groups.FirmRiskConfigTraderTeamList;
import omi.tmx.mx.solaorderentry.sail.v1_21.structs.IncomingMessagesHeader;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Field;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Message;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.PrintOptions;

/**
 * Represents the FirmRiskConfig message from the SolaOrderEntry protocol.
 *
 * <p>This message is sent by the Participant to configure Trader Teams and Risk Netting options. It is acknowledged by the LB: Bulk Command Acknowledgement message.</p>
 */
public final class FirmRiskConfig implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 26;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Firm Risk Config";

    /**
     * Configures the Risk Netting Options: ‘ ’ = Netting is disabled T = Cancel post Trader-Team level netting N = Netting is enabled P = Cancel post Firm level netting
     */
    private final FirmLevelRiskOptionField firmLevelRiskOption = new FirmLevelRiskOptionField();

    /**
     * Stated inline as Numeric (3)
     */
    private final NumberOfTraderTeamsField numberOfTraderTeams = new NumberOfTraderTeamsField();

    /**
     * The guide states this block as (1 to 5 occurrences).
     */
    private final FirmRiskConfigTraderTeamList firmRiskConfigTraderTeam = new FirmRiskConfigTraderTeamList();

    /**
     * The guide states these fields once, as the Incoming Messages Header, for every business message a Participant sends. Message Type is read by the packet before the branch, so it is not repeated here.
     */
    private final IncomingMessagesHeader incomingMessagesHeader = new IncomingMessagesHeader();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(incomingMessagesHeader.fields(), List.<Field>of(firmLevelRiskOption), List.<Field>of(numberOfTraderTeams)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Configures the Risk Netting Options: ‘ ’ = Netting is disabled T = Cancel post Trader-Team level netting N = Netting is enabled P = Cancel post Firm level netting
     *
     * @return the FirmLevelRiskOption field
     */
    public FirmLevelRiskOptionField firmLevelRiskOption() {
        return firmLevelRiskOption;
    }

    /**
     * Stated inline as Numeric (3)
     *
     * @return the NumberOfTraderTeams field
     */
    public NumberOfTraderTeamsField numberOfTraderTeams() {
        return numberOfTraderTeams;
    }

    /**
     * The guide states this block as (1 to 5 occurrences).
     *
     * <p>Encode writes this list's size to the NumberOfTraderTeams field.</p>
     *
     * @return the FirmRiskConfigTraderTeam entries
     */
    public FirmRiskConfigTraderTeamList firmRiskConfigTraderTeam() {
        return firmRiskConfigTraderTeam;
    }

    /**
     * The guide states these fields once, as the Incoming Messages Header, for every business message a Participant sends. Message Type is read by the packet before the branch, so it is not repeated here.
     *
     * @return the IncomingMessagesHeader record
     */
    public IncomingMessagesHeader incomingMessagesHeader() {
        return incomingMessagesHeader;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + firmRiskConfigTraderTeam.byteLength();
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

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!incomingMessagesHeader.parseFrom(data, cursor, end - 4)) {
            return false;
        }
        cursor += incomingMessagesHeader.byteLength();
        if (!firmLevelRiskOption.parse(data, cursor)) {
            return false;
        }
        cursor += FirmLevelRiskOptionField.BYTE_LENGTH;
        if (!numberOfTraderTeams.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfTraderTeamsField.BYTE_LENGTH;
        if (numberOfTraderTeams.value() == null) {
            return false;
        }
        if (!firmRiskConfigTraderTeam.parse(data, cursor, end, numberOfTraderTeams.value())) {
            return false;
        }
        cursor += firmRiskConfigTraderTeam.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (firmRiskConfigTraderTeam.size() > 999) {
            throw new IllegalStateException("firmRiskConfigTraderTeam holds " + firmRiskConfigTraderTeam.size() + " entries, more than its count field can state");
        }
        numberOfTraderTeams.value((long) firmRiskConfigTraderTeam.size());
        int cursor = offset;
        cursor = incomingMessagesHeader.encode(data, cursor);
        cursor = firmLevelRiskOption.encode(data, cursor);
        cursor = numberOfTraderTeams.encode(data, cursor);
        cursor = firmRiskConfigTraderTeam.encode(data, cursor);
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
        incomingMessagesHeader.clear();
        firmRiskConfigTraderTeam.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != numberOfTraderTeams && !field.isRecognized()) {
                return false;
            }
        }
        return firmRiskConfigTraderTeam.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != numberOfTraderTeams && !field.isValid()) {
                return false;
            }
        }
        if (!firmRiskConfigTraderTeam.isValid()) {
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
        if (!incomingMessagesHeader.isDecoded()) {
            return incomingMessagesHeader.failedAt();
        }
        if (!firmLevelRiskOption.isDecoded()) {
            return Optional.of(firmLevelRiskOption);
        }
        if (!numberOfTraderTeams.isDecoded()) {
            return Optional.of(numberOfTraderTeams);
        }
        if (!firmRiskConfigTraderTeam.isDecoded()) {
            return Optional.of(firmRiskConfigTraderTeam.failedEntry().flatMap(FirmRiskConfigTraderTeamEntry::failedAt).orElse(numberOfTraderTeams));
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
            case "FirmLevelRiskOption" -> Optional.of(firmLevelRiskOption);
            case "NumberOfTraderTeams" -> Optional.of(numberOfTraderTeams);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof FirmRiskConfig message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(firmRiskConfigTraderTeam.diffFields(message.firmRiskConfigTraderTeam));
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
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
            firmRiskConfigTraderTeam.toFormattedString(builder, options);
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
        firmRiskConfigTraderTeam.toFormattedString(builder, nested);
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
        if (!(other instanceof FirmRiskConfig message)) {
            return false;
        }
        return fields.equals(message.fields) && firmRiskConfigTraderTeam.equals(message.firmRiskConfigTraderTeam);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, firmRiskConfigTraderTeam);
    }
}
