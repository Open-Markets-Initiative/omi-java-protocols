package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.NumberOfRepoTradePeriodsField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.RepoTradePeriod10Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.RepoTradePeriod1Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.RepoTradePeriod2Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.RepoTradePeriod3Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.RepoTradePeriod4Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.RepoTradePeriod5Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.RepoTradePeriod6Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.RepoTradePeriod7Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.RepoTradePeriod8Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.RepoTradePeriod9Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.Message;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.PrintOptions;

/**
 * Represents the RepoTradeAvailabilityPerTermMessage message from the EquityDerivatives protocol.
 *
 * <p>REPO Trade Availability per Term.</p>
 */
public final class RepoTradeAvailabilityPerTermMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 54;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Repo Trade Availability Per Term Message";

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     */
    private final MessageSequenceNumberField messageSequenceNumber = new MessageSequenceNumberField();

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * Acutal number of Repo trade periods in Spec.
     */
    private final NumberOfRepoTradePeriodsField numberOfRepoTradePeriods = new NumberOfRepoTradePeriodsField();

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     */
    private final RepoTradePeriod1Field repoTradePeriod1 = new RepoTradePeriod1Field();

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     */
    private final RepoTradePeriod2Field repoTradePeriod2 = new RepoTradePeriod2Field();

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     */
    private final RepoTradePeriod3Field repoTradePeriod3 = new RepoTradePeriod3Field();

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     */
    private final RepoTradePeriod4Field repoTradePeriod4 = new RepoTradePeriod4Field();

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     */
    private final RepoTradePeriod5Field repoTradePeriod5 = new RepoTradePeriod5Field();

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     */
    private final RepoTradePeriod6Field repoTradePeriod6 = new RepoTradePeriod6Field();

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     */
    private final RepoTradePeriod7Field repoTradePeriod7 = new RepoTradePeriod7Field();

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     */
    private final RepoTradePeriod8Field repoTradePeriod8 = new RepoTradePeriod8Field();

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     */
    private final RepoTradePeriod9Field repoTradePeriod9 = new RepoTradePeriod9Field();

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     */
    private final RepoTradePeriod10Field repoTradePeriod10 = new RepoTradePeriod10Field();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, isinCode, numberOfRepoTradePeriods, repoTradePeriod1, repoTradePeriod2, repoTradePeriod3, repoTradePeriod4, repoTradePeriod5, repoTradePeriod6, repoTradePeriod7, repoTradePeriod8, repoTradePeriod9, repoTradePeriod10, endKeyword);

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
     * ISIN Code.
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * Acutal number of Repo trade periods in Spec.
     *
     * @return the NumberOfRepoTradePeriods field
     */
    public NumberOfRepoTradePeriodsField numberOfRepoTradePeriods() {
        return numberOfRepoTradePeriods;
    }

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     *
     * @return the RepoTradePeriod1 field
     */
    public RepoTradePeriod1Field repoTradePeriod1() {
        return repoTradePeriod1;
    }

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     *
     * @return the RepoTradePeriod2 field
     */
    public RepoTradePeriod2Field repoTradePeriod2() {
        return repoTradePeriod2;
    }

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     *
     * @return the RepoTradePeriod3 field
     */
    public RepoTradePeriod3Field repoTradePeriod3() {
        return repoTradePeriod3;
    }

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     *
     * @return the RepoTradePeriod4 field
     */
    public RepoTradePeriod4Field repoTradePeriod4() {
        return repoTradePeriod4;
    }

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     *
     * @return the RepoTradePeriod5 field
     */
    public RepoTradePeriod5Field repoTradePeriod5() {
        return repoTradePeriod5;
    }

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     *
     * @return the RepoTradePeriod6 field
     */
    public RepoTradePeriod6Field repoTradePeriod6() {
        return repoTradePeriod6;
    }

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     *
     * @return the RepoTradePeriod7 field
     */
    public RepoTradePeriod7Field repoTradePeriod7() {
        return repoTradePeriod7;
    }

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     *
     * @return the RepoTradePeriod8 field
     */
    public RepoTradePeriod8Field repoTradePeriod8() {
        return repoTradePeriod8;
    }

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     *
     * @return the RepoTradePeriod9 field
     */
    public RepoTradePeriod9Field repoTradePeriod9() {
        return repoTradePeriod9;
    }

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     *
     * @return the RepoTradePeriod10 field
     */
    public RepoTradePeriod10Field repoTradePeriod10() {
        return repoTradePeriod10;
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
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!numberOfRepoTradePeriods.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfRepoTradePeriodsField.BYTE_LENGTH;
        if (!repoTradePeriod1.parse(data, cursor)) {
            return false;
        }
        cursor += RepoTradePeriod1Field.BYTE_LENGTH;
        if (!repoTradePeriod2.parse(data, cursor)) {
            return false;
        }
        cursor += RepoTradePeriod2Field.BYTE_LENGTH;
        if (!repoTradePeriod3.parse(data, cursor)) {
            return false;
        }
        cursor += RepoTradePeriod3Field.BYTE_LENGTH;
        if (!repoTradePeriod4.parse(data, cursor)) {
            return false;
        }
        cursor += RepoTradePeriod4Field.BYTE_LENGTH;
        if (!repoTradePeriod5.parse(data, cursor)) {
            return false;
        }
        cursor += RepoTradePeriod5Field.BYTE_LENGTH;
        if (!repoTradePeriod6.parse(data, cursor)) {
            return false;
        }
        cursor += RepoTradePeriod6Field.BYTE_LENGTH;
        if (!repoTradePeriod7.parse(data, cursor)) {
            return false;
        }
        cursor += RepoTradePeriod7Field.BYTE_LENGTH;
        if (!repoTradePeriod8.parse(data, cursor)) {
            return false;
        }
        cursor += RepoTradePeriod8Field.BYTE_LENGTH;
        if (!repoTradePeriod9.parse(data, cursor)) {
            return false;
        }
        cursor += RepoTradePeriod9Field.BYTE_LENGTH;
        if (!repoTradePeriod10.parse(data, cursor)) {
            return false;
        }
        cursor += RepoTradePeriod10Field.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = messageSequenceNumber.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = numberOfRepoTradePeriods.encode(data, cursor);
        cursor = repoTradePeriod1.encode(data, cursor);
        cursor = repoTradePeriod2.encode(data, cursor);
        cursor = repoTradePeriod3.encode(data, cursor);
        cursor = repoTradePeriod4.encode(data, cursor);
        cursor = repoTradePeriod5.encode(data, cursor);
        cursor = repoTradePeriod6.encode(data, cursor);
        cursor = repoTradePeriod7.encode(data, cursor);
        cursor = repoTradePeriod8.encode(data, cursor);
        cursor = repoTradePeriod9.encode(data, cursor);
        cursor = repoTradePeriod10.encode(data, cursor);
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
            case "IsinCode" -> Optional.of(isinCode);
            case "NumberOfRepoTradePeriods" -> Optional.of(numberOfRepoTradePeriods);
            case "RepoTradePeriod1" -> Optional.of(repoTradePeriod1);
            case "RepoTradePeriod2" -> Optional.of(repoTradePeriod2);
            case "RepoTradePeriod3" -> Optional.of(repoTradePeriod3);
            case "RepoTradePeriod4" -> Optional.of(repoTradePeriod4);
            case "RepoTradePeriod5" -> Optional.of(repoTradePeriod5);
            case "RepoTradePeriod6" -> Optional.of(repoTradePeriod6);
            case "RepoTradePeriod7" -> Optional.of(repoTradePeriod7);
            case "RepoTradePeriod8" -> Optional.of(repoTradePeriod8);
            case "RepoTradePeriod9" -> Optional.of(repoTradePeriod9);
            case "RepoTradePeriod10" -> Optional.of(repoTradePeriod10);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof RepoTradeAvailabilityPerTermMessage message)) {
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
        if (!(other instanceof RepoTradeAvailabilityPerTermMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
