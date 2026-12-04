package omi.tmx.mx.solaorderentry.sail.v1_21.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.NumberOfTradersInTeamField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.TeamLevelRiskOptionField;
import omi.tmx.mx.solaorderentry.sail.v1_21.groups.FirmRiskConfigTraderTeamTraderEntry;
import omi.tmx.mx.solaorderentry.sail.v1_21.groups.FirmRiskConfigTraderTeamTraderList;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Field;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.GroupEntry;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.PrintOptions;

/**
 * One entry of the FirmRiskConfigTraderTeam repeating group.
 *
 * <p>The guide states this block as (1 to 5 occurrences).</p>
 */
public final class FirmRiskConfigTraderTeamEntry implements GroupEntry {

    /**
     * This entry's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 4;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "FirmRiskConfigTraderTeam";

    /**
     * Configures the Risk Netting Options: ‘ ’ = Netting is disabled T = Cancel post Trader-Team level netting N = Netting is enabled P = Cancel post Firm level netting
     */
    private final TeamLevelRiskOptionField teamLevelRiskOption = new TeamLevelRiskOptionField();

    /**
     * Stated inline as Numeric (3)
     */
    private final NumberOfTradersInTeamField numberOfTradersInTeam = new NumberOfTradersInTeamField();

    /**
     * The guide states this block as (1 to 200 occurrences).
     */
    private final FirmRiskConfigTraderTeamTraderList firmRiskConfigTraderTeamTrader = new FirmRiskConfigTraderTeamTraderList();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(teamLevelRiskOption, numberOfTradersInTeam);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Configures the Risk Netting Options: ‘ ’ = Netting is disabled T = Cancel post Trader-Team level netting N = Netting is enabled P = Cancel post Firm level netting
     *
     * @return the TeamLevelRiskOption field
     */
    public TeamLevelRiskOptionField teamLevelRiskOption() {
        return teamLevelRiskOption;
    }

    /**
     * Stated inline as Numeric (3)
     *
     * @return the NumberOfTradersInTeam field
     */
    public NumberOfTradersInTeamField numberOfTradersInTeam() {
        return numberOfTradersInTeam;
    }

    /**
     * The guide states this block as (1 to 200 occurrences).
     *
     * <p>Encode writes this list's size to the NumberOfTradersInTeam field.</p>
     *
     * @return the FirmRiskConfigTraderTeamTrader entries
     */
    public FirmRiskConfigTraderTeamTraderList firmRiskConfigTraderTeamTrader() {
        return firmRiskConfigTraderTeamTrader;
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + firmRiskConfigTraderTeamTrader.byteLength();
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
        if (!teamLevelRiskOption.parse(data, cursor)) {
            return false;
        }
        cursor += TeamLevelRiskOptionField.BYTE_LENGTH;
        if (!numberOfTradersInTeam.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfTradersInTeamField.BYTE_LENGTH;
        if (numberOfTradersInTeam.value() == null) {
            return false;
        }
        if (!firmRiskConfigTraderTeamTrader.parse(data, cursor, end, numberOfTradersInTeam.value())) {
            return false;
        }
        cursor += firmRiskConfigTraderTeamTrader.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (firmRiskConfigTraderTeamTrader.size() > 999) {
            throw new IllegalStateException("firmRiskConfigTraderTeamTrader holds " + firmRiskConfigTraderTeamTrader.size() + " entries, more than its count field can state");
        }
        numberOfTradersInTeam.value((long) firmRiskConfigTraderTeamTrader.size());
        int cursor = offset;
        cursor = teamLevelRiskOption.encode(data, cursor);
        cursor = numberOfTradersInTeam.encode(data, cursor);
        cursor = firmRiskConfigTraderTeamTrader.encode(data, cursor);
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
        firmRiskConfigTraderTeamTrader.clear();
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
            if (field != numberOfTradersInTeam && !field.isRecognized()) {
                return false;
            }
        }
        return firmRiskConfigTraderTeamTrader.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != numberOfTradersInTeam && !field.isValid()) {
                return false;
            }
        }
        if (!firmRiskConfigTraderTeamTrader.isValid()) {
            return false;
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this entry was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the entry bytes, or empty when no decode has been attempted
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
        if (!teamLevelRiskOption.isDecoded()) {
            return Optional.of(teamLevelRiskOption);
        }
        if (!numberOfTradersInTeam.isDecoded()) {
            return Optional.of(numberOfTradersInTeam);
        }
        if (!firmRiskConfigTraderTeamTrader.isDecoded()) {
            return Optional.of(firmRiskConfigTraderTeamTrader.failedEntry().flatMap(FirmRiskConfigTraderTeamTraderEntry::failedAt).orElse(numberOfTradersInTeam));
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
            case "TeamLevelRiskOption" -> Optional.of(teamLevelRiskOption);
            case "NumberOfTradersInTeam" -> Optional.of(numberOfTradersInTeam);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof FirmRiskConfigTraderTeamEntry message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(firmRiskConfigTraderTeamTrader.diffFields(message.firmRiskConfigTraderTeamTrader));
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this entry's formatted representation.
     *
     * <p>The identifier form renders the entry name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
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
            firmRiskConfigTraderTeamTrader.toFormattedString(builder, options);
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
        firmRiskConfigTraderTeamTrader.toFormattedString(builder, nested);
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
        if (!(other instanceof FirmRiskConfigTraderTeamEntry message)) {
            return false;
        }
        return fields.equals(message.fields) && firmRiskConfigTraderTeamTrader.equals(message.firmRiskConfigTraderTeamTrader);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, firmRiskConfigTraderTeamTrader);
    }
}
