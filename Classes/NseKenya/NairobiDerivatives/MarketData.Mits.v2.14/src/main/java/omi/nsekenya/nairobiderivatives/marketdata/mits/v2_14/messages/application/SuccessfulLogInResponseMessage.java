package omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.IsSuccessfulField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.NumberOfUniqueMembersField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.groups.PairMemberCodesWithUniqueNumberEntry;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.groups.PairMemberCodesWithUniqueNumberList;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.structs.CountryCode;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.structs.PreviousBusinessDay;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.structs.TextP2;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.structs.TodayDate;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Field;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Message;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.PrintOptions;

/**
 * Represents the SuccessfulLogInResponseMessage message from the MarketData protocol.
 *
 * <p>Returned to users when the user successfully authenticates to the system.</p>
 */
public final class SuccessfulLogInResponseMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '\u0001';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 96;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Successful Log In Response Message";

    /**
     * The number of member codes that is affiliated with this member.
     */
    private final NumberOfUniqueMembersField numberOfUniqueMembers = new NumberOfUniqueMembersField();

    /**
     * Indicates if the login was successful or not.
     */
    private final IsSuccessfulField isSuccessful = new IsSuccessfulField();

    /**
     * The structure for the Member Unique Numbers send with the login reply message
     */
    private final PairMemberCodesWithUniqueNumberList pairMemberCodesWithUniqueNumber = new PairMemberCodesWithUniqueNumberList();

    /**
     * Today date
     */
    private final TodayDate todayDate = new TodayDate();

    /**
     * Indicates the exchanges country code.
     */
    private final CountryCode countryCode = new CountryCode();

    /**
     * Previous Business Day
     */
    private final PreviousBusinessDay previousBusinessDay = new PreviousBusinessDay();

    /**
     * Indicates further detail on logon failures and success.
     */
    private final TextP2 textP = new TextP2();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(todayDate.fields(), countryCode.fields(), previousBusinessDay.fields(), List.<Field>of(numberOfUniqueMembers), List.<Field>of(isSuccessful), textP.fields()).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * The number of member codes that is affiliated with this member.
     *
     * @return the NumberOfUniqueMembers field
     */
    public NumberOfUniqueMembersField numberOfUniqueMembers() {
        return numberOfUniqueMembers;
    }

    /**
     * Indicates if the login was successful or not.
     *
     * @return the IsSuccessful field
     */
    public IsSuccessfulField isSuccessful() {
        return isSuccessful;
    }

    /**
     * The structure for the Member Unique Numbers send with the login reply message
     *
     * <p>Encode writes this list's size to the NumberOfUniqueMembers field.</p>
     *
     * @return the PairMemberCodesWithUniqueNumber entries
     */
    public PairMemberCodesWithUniqueNumberList pairMemberCodesWithUniqueNumber() {
        return pairMemberCodesWithUniqueNumber;
    }

    /**
     * Today date
     *
     * @return the TodayDate record
     */
    public TodayDate todayDate() {
        return todayDate;
    }

    /**
     * Indicates the exchanges country code.
     *
     * @return the CountryCode record
     */
    public CountryCode countryCode() {
        return countryCode;
    }

    /**
     * Previous Business Day
     *
     * @return the PreviousBusinessDay record
     */
    public PreviousBusinessDay previousBusinessDay() {
        return previousBusinessDay;
    }

    /**
     * Indicates further detail on logon failures and success.
     *
     * @return the TextP record
     */
    public TextP2 textP() {
        return textP;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + pairMemberCodesWithUniqueNumber.byteLength();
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
        runs.add(cursor).add(12);
        cursor += 12;
        for (int[] run = TodayDate.padding(), index = { 0 }; index[0] < run.length; index[0] += 2) {
            runs.add(cursor + run[index[0]]).add(run[index[0] + 1]);
        }
        cursor += TodayDate.BYTE_LENGTH;
        for (int[] run = CountryCode.padding(), index = { 0 }; index[0] < run.length; index[0] += 2) {
            runs.add(cursor + run[index[0]]).add(run[index[0] + 1]);
        }
        cursor += CountryCode.BYTE_LENGTH;
        for (int[] run = PreviousBusinessDay.padding(), index = { 0 }; index[0] < run.length; index[0] += 2) {
            runs.add(cursor + run[index[0]]).add(run[index[0] + 1]);
        }
        cursor += PreviousBusinessDay.BYTE_LENGTH;
        runs.add(cursor).add(1);
        cursor += 1;
        cursor += 4;
        cursor += 1;
        for (int[] run = TextP2.padding(), index = { 0 }; index[0] < run.length; index[0] += 2) {
            runs.add(cursor + run[index[0]]).add(run[index[0] + 1]);
        }
        cursor += TextP2.BYTE_LENGTH;
        cursor += pairMemberCodesWithUniqueNumber.byteLength();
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

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        cursor += 12; // padding
        if (!todayDate.parseFrom(data, cursor, end - 72)) {
            return false;
        }
        cursor += todayDate.byteLength();
        if (!countryCode.parseFrom(data, cursor, end - 68)) {
            return false;
        }
        cursor += countryCode.byteLength();
        if (!previousBusinessDay.parseFrom(data, cursor, end - 56)) {
            return false;
        }
        cursor += previousBusinessDay.byteLength();
        cursor += 1; // padding
        if (!numberOfUniqueMembers.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfUniqueMembersField.BYTE_LENGTH;
        if (!isSuccessful.parse(data, cursor)) {
            return false;
        }
        cursor += IsSuccessfulField.BYTE_LENGTH;
        if (!textP.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += textP.byteLength();
        if (!pairMemberCodesWithUniqueNumber.parse(data, cursor, end, numberOfUniqueMembers.value())) {
            return false;
        }
        cursor += pairMemberCodesWithUniqueNumber.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        numberOfUniqueMembers.value(pairMemberCodesWithUniqueNumber.size());
        int cursor = offset;
        if (buffer != null && buffer.length >= 12) {
            System.arraycopy(buffer, 0, data, cursor, 12); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 12, (byte) 0); // padding
        }
        cursor += 12;
        cursor = todayDate.encode(data, cursor);
        cursor = countryCode.encode(data, cursor);
        cursor = previousBusinessDay.encode(data, cursor);
        if (buffer != null && buffer.length >= 41) {
            System.arraycopy(buffer, 40, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = numberOfUniqueMembers.encode(data, cursor);
        cursor = isSuccessful.encode(data, cursor);
        cursor = textP.encode(data, cursor);
        cursor = pairMemberCodesWithUniqueNumber.encode(data, cursor);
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
        todayDate.clear();
        countryCode.clear();
        previousBusinessDay.clear();
        textP.clear();
        pairMemberCodesWithUniqueNumber.clear();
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
            if (field != numberOfUniqueMembers && !field.isRecognized()) {
                return false;
            }
        }
        return pairMemberCodesWithUniqueNumber.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != numberOfUniqueMembers && !field.isValid()) {
                return false;
            }
        }
        if (!pairMemberCodesWithUniqueNumber.isValid()) {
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
        if (!todayDate.isDecoded()) {
            return todayDate.failedAt();
        }
        if (!countryCode.isDecoded()) {
            return countryCode.failedAt();
        }
        if (!previousBusinessDay.isDecoded()) {
            return previousBusinessDay.failedAt();
        }
        if (!numberOfUniqueMembers.isDecoded()) {
            return Optional.of(numberOfUniqueMembers);
        }
        if (!isSuccessful.isDecoded()) {
            return Optional.of(isSuccessful);
        }
        if (!textP.isDecoded()) {
            return textP.failedAt();
        }
        if (!pairMemberCodesWithUniqueNumber.isDecoded()) {
            return Optional.of(pairMemberCodesWithUniqueNumber.failedEntry().flatMap(PairMemberCodesWithUniqueNumberEntry::failedAt).orElse(numberOfUniqueMembers));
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
            case "NumberOfUniqueMembers" -> Optional.of(numberOfUniqueMembers);
            case "IsSuccessful" -> Optional.of(isSuccessful);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SuccessfulLogInResponseMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(pairMemberCodesWithUniqueNumber.diffFields(message.pairMemberCodesWithUniqueNumber));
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
            pairMemberCodesWithUniqueNumber.toFormattedString(builder, options);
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
        pairMemberCodesWithUniqueNumber.toFormattedString(builder, nested);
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
        if (!(other instanceof SuccessfulLogInResponseMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && pairMemberCodesWithUniqueNumber.equals(message.pairMemberCodesWithUniqueNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, pairMemberCodesWithUniqueNumber);
    }
}
