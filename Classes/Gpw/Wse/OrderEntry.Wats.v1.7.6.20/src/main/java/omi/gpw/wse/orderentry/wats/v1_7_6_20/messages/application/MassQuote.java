package omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.AccountField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.AccountTypeField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.CapacityField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.ClearingMemberClearingIdentifierField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.ClearingMemberCodeField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.FeeStructureIdField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.FlagsField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.InterestedPartyField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.MemoField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.QuoteIdField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.StpIdField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.structs.MifidFields;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.structs.Quotes;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.Field;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.Message;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.PrintOptions;

/**
 * Represents the MassQuote message from the OrderEntry protocol.
 *
 * <p>Mass Quote</p>
 */
public final class MassQuote implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 1184;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Mass Quote";

    /**
     * ID assigned by the client used in the Self Trade Prevention mechanism. Optional: Never required, can be 0 to disable stp
     */
    private final StpIdField stpId = new StpIdField();

    /**
     * Capacity of the party making the order (either principal or agency)
     */
    private final CapacityField capacity = new CapacityField();

    /**
     * Account number. Optional: Required for AccountType different than Missing, otherwise filled with 0x0
     */
    private final AccountField account = new AccountField();

    /**
     * Type of account associated with the order
     */
    private final AccountTypeField accountType = new AccountTypeField();

    /**
     * Order related flags
     */
    private final FlagsField flags = new FlagsField();

    /**
     * Free text. Optional: Never required, if unused filled with 0x0
     */
    private final MemoField memo = new MemoField();

    /**
     * Clearing member code. Optional: Never required, if unused filled with 0x0
     */
    private final ClearingMemberCodeField clearingMemberCode = new ClearingMemberCodeField();

    /**
     * Clearing member's clearing identifier
     */
    private final ClearingMemberClearingIdentifierField clearingMemberClearingIdentifier = new ClearingMemberClearingIdentifierField();

    /**
     * Optional identifier of a fee scheme for billing purposes. Optional: Never required, if unused 0
     */
    private final FeeStructureIdField feeStructureId = new FeeStructureIdField();

    /**
     * 3rd party interested in this order or trade. Optional: Never required, if unused filled with 0x0
     */
    private final InterestedPartyField interestedParty = new InterestedPartyField();

    /**
     * Arbitrary user provided value associated with the mass quote. Optional: Never required, if unused filled with 0x0
     */
    private final QuoteIdField quoteId = new QuoteIdField();

    /**
     * MifidFields
     */
    private final MifidFields mifidFields = new MifidFields();

    /**
     * Quotes
     */
    private final Quotes quotes = new Quotes();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(stpId), List.<Field>of(capacity), List.<Field>of(account), List.<Field>of(accountType), List.<Field>of(flags), mifidFields.fields(), List.<Field>of(memo), List.<Field>of(clearingMemberCode), List.<Field>of(clearingMemberClearingIdentifier), List.<Field>of(feeStructureId), List.<Field>of(interestedParty), List.<Field>of(quoteId)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * ID assigned by the client used in the Self Trade Prevention mechanism. Optional: Never required, can be 0 to disable stp
     *
     * @return the StpId field
     */
    public StpIdField stpId() {
        return stpId;
    }

    /**
     * Capacity of the party making the order (either principal or agency)
     *
     * @return the Capacity field
     */
    public CapacityField capacity() {
        return capacity;
    }

    /**
     * Account number. Optional: Required for AccountType different than Missing, otherwise filled with 0x0
     *
     * @return the Account field
     */
    public AccountField account() {
        return account;
    }

    /**
     * Type of account associated with the order
     *
     * @return the AccountType field
     */
    public AccountTypeField accountType() {
        return accountType;
    }

    /**
     * Order related flags
     *
     * @return the Flags field
     */
    public FlagsField flags() {
        return flags;
    }

    /**
     * Free text. Optional: Never required, if unused filled with 0x0
     *
     * @return the Memo field
     */
    public MemoField memo() {
        return memo;
    }

    /**
     * Clearing member code. Optional: Never required, if unused filled with 0x0
     *
     * @return the ClearingMemberCode field
     */
    public ClearingMemberCodeField clearingMemberCode() {
        return clearingMemberCode;
    }

    /**
     * Clearing member's clearing identifier
     *
     * @return the ClearingMemberClearingIdentifier field
     */
    public ClearingMemberClearingIdentifierField clearingMemberClearingIdentifier() {
        return clearingMemberClearingIdentifier;
    }

    /**
     * Optional identifier of a fee scheme for billing purposes. Optional: Never required, if unused 0
     *
     * @return the FeeStructureId field
     */
    public FeeStructureIdField feeStructureId() {
        return feeStructureId;
    }

    /**
     * 3rd party interested in this order or trade. Optional: Never required, if unused filled with 0x0
     *
     * @return the InterestedParty field
     */
    public InterestedPartyField interestedParty() {
        return interestedParty;
    }

    /**
     * Arbitrary user provided value associated with the mass quote. Optional: Never required, if unused filled with 0x0
     *
     * @return the QuoteId field
     */
    public QuoteIdField quoteId() {
        return quoteId;
    }

    /**
     * MifidFields
     *
     * @return the MifidFields record
     */
    public MifidFields mifidFields() {
        return mifidFields;
    }

    /**
     * Quotes
     *
     * @return the Quotes record
     */
    public Quotes quotes() {
        return quotes;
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
        if (!stpId.parse(data, cursor)) {
            return false;
        }
        cursor += StpIdField.BYTE_LENGTH;
        if (!capacity.parse(data, cursor)) {
            return false;
        }
        cursor += CapacityField.BYTE_LENGTH;
        if (!account.parse(data, cursor)) {
            return false;
        }
        cursor += AccountField.BYTE_LENGTH;
        if (!accountType.parse(data, cursor)) {
            return false;
        }
        cursor += AccountTypeField.BYTE_LENGTH;
        if (!flags.parse(data, cursor)) {
            return false;
        }
        cursor += FlagsField.BYTE_LENGTH;
        if (!mifidFields.parseFrom(data, cursor, end - 1149)) {
            return false;
        }
        cursor += mifidFields.byteLength();
        if (!memo.parse(data, cursor)) {
            return false;
        }
        cursor += MemoField.BYTE_LENGTH;
        if (!clearingMemberCode.parse(data, cursor)) {
            return false;
        }
        cursor += ClearingMemberCodeField.BYTE_LENGTH;
        if (!clearingMemberClearingIdentifier.parse(data, cursor)) {
            return false;
        }
        cursor += ClearingMemberClearingIdentifierField.BYTE_LENGTH;
        if (!quotes.parseFrom(data, cursor, end - 29)) {
            return false;
        }
        cursor += quotes.byteLength();
        if (!feeStructureId.parse(data, cursor)) {
            return false;
        }
        cursor += FeeStructureIdField.BYTE_LENGTH;
        if (!interestedParty.parse(data, cursor)) {
            return false;
        }
        cursor += InterestedPartyField.BYTE_LENGTH;
        return quoteId.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = stpId.encode(data, cursor);
        cursor = capacity.encode(data, cursor);
        cursor = account.encode(data, cursor);
        cursor = accountType.encode(data, cursor);
        cursor = flags.encode(data, cursor);
        cursor = mifidFields.encode(data, cursor);
        cursor = memo.encode(data, cursor);
        cursor = clearingMemberCode.encode(data, cursor);
        cursor = clearingMemberClearingIdentifier.encode(data, cursor);
        cursor = quotes.encode(data, cursor);
        cursor = feeStructureId.encode(data, cursor);
        cursor = interestedParty.encode(data, cursor);
        cursor = quoteId.encode(data, cursor);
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
        mifidFields.clear();
        quotes.clear();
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
            if (!field.isRecognized()) {
                return false;
            }
        }
        return quotes.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!quotes.isValid()) {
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
        if (!stpId.isDecoded()) {
            return Optional.of(stpId);
        }
        if (!capacity.isDecoded()) {
            return Optional.of(capacity);
        }
        if (!account.isDecoded()) {
            return Optional.of(account);
        }
        if (!accountType.isDecoded()) {
            return Optional.of(accountType);
        }
        if (!flags.isDecoded()) {
            return Optional.of(flags);
        }
        if (!mifidFields.isDecoded()) {
            return mifidFields.failedAt();
        }
        if (!memo.isDecoded()) {
            return Optional.of(memo);
        }
        if (!clearingMemberCode.isDecoded()) {
            return Optional.of(clearingMemberCode);
        }
        if (!clearingMemberClearingIdentifier.isDecoded()) {
            return Optional.of(clearingMemberClearingIdentifier);
        }
        if (!quotes.isDecoded()) {
            return quotes.failedAt();
        }
        if (!feeStructureId.isDecoded()) {
            return Optional.of(feeStructureId);
        }
        if (!interestedParty.isDecoded()) {
            return Optional.of(interestedParty);
        }
        if (!quoteId.isDecoded()) {
            return Optional.of(quoteId);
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
            case "StpId" -> Optional.of(stpId);
            case "Capacity" -> Optional.of(capacity);
            case "Account" -> Optional.of(account);
            case "AccountType" -> Optional.of(accountType);
            case "Flags" -> Optional.of(flags);
            case "Memo" -> Optional.of(memo);
            case "ClearingMemberCode" -> Optional.of(clearingMemberCode);
            case "ClearingMemberClearingIdentifier" -> Optional.of(clearingMemberClearingIdentifier);
            case "FeeStructureId" -> Optional.of(feeStructureId);
            case "InterestedParty" -> Optional.of(interestedParty);
            case "QuoteId" -> Optional.of(quoteId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MassQuote message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(quotes.diffFields(message.quotes));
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
            quotes.toFormattedString(builder, options);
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
        quotes.toFormattedString(builder, nested);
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
        if (!(other instanceof MassQuote message)) {
            return false;
        }
        return fields.equals(message.fields) && quotes.equals(message.quotes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, quotes);
    }
}
