package omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.BranchIdField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.BrokerIdField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.UserIdField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.UserNameField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.UserTypeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.groups.InstrumentUserEntry;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.groups.InstrumentUserList;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Field;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Message;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.PrintOptions;

/**
 * Represents the UserOrderLimitUpdateMessage message from the OrderEntry protocol.
 *
 * <p>Carries the branch and user order value limits</p>
 */
public final class UserOrderLimitUpdateMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 166;

    /**
     * This message's declared name.
     */
    public static final String NAME = "User Order Limit Update Message";

    /**
     * The number of entries that InstrumentUser carries on the wire.
     */
    public static final int INSTRUMENT_USER_COUNT = 2;

    /**
     * Trading member Id
     */
    private final BrokerIdField brokerId = new BrokerIdField();

    /**
     * Branch Id of the trading member
     */
    private final BranchIdField branchId = new BranchIdField();

    /**
     * Name of the user
     */
    private final UserNameField userName = new UserNameField();

    /**
     * Id of the user signing on
     */
    private final UserIdField userId = new UserIdField();

    /**
     * Type of the user
     */
    private final UserTypeField userType = new UserTypeField();

    /**
     * INSTRUMENT_USER
     */
    private final InstrumentUserList instrumentUser = new InstrumentUserList(INSTRUMENT_USER_COUNT);

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(brokerId, branchId, userName, userId, userType);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Trading member Id
     *
     * @return the BrokerId field
     */
    public BrokerIdField brokerId() {
        return brokerId;
    }

    /**
     * Branch Id of the trading member
     *
     * @return the BranchId field
     */
    public BranchIdField branchId() {
        return branchId;
    }

    /**
     * Name of the user
     *
     * @return the UserName field
     */
    public UserNameField userName() {
        return userName;
    }

    /**
     * Id of the user signing on
     *
     * @return the UserId field
     */
    public UserIdField userId() {
        return userId;
    }

    /**
     * Type of the user
     *
     * @return the UserType field
     */
    public UserTypeField userType() {
        return userType;
    }

    /**
     * INSTRUMENT_USER
     *
     * <p>This list always holds 2 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the InstrumentUser entries
     */
    public InstrumentUserList instrumentUser() {
        return instrumentUser;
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
        if (!brokerId.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerIdField.BYTE_LENGTH;
        if (!branchId.parse(data, cursor)) {
            return false;
        }
        cursor += BranchIdField.BYTE_LENGTH;
        if (!userName.parse(data, cursor)) {
            return false;
        }
        cursor += UserNameField.BYTE_LENGTH;
        if (!userId.parse(data, cursor)) {
            return false;
        }
        cursor += UserIdField.BYTE_LENGTH;
        if (!userType.parse(data, cursor)) {
            return false;
        }
        cursor += UserTypeField.BYTE_LENGTH;
        if (!instrumentUser.parse(data, cursor, end, INSTRUMENT_USER_COUNT)) {
            return false;
        }
        cursor += instrumentUser.byteLength();

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = brokerId.encode(data, cursor);
        cursor = branchId.encode(data, cursor);
        cursor = userName.encode(data, cursor);
        cursor = userId.encode(data, cursor);
        cursor = userType.encode(data, cursor);
        cursor = instrumentUser.encode(data, cursor);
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
        instrumentUser.clear();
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
        return instrumentUser.isRecognized();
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
        if (!instrumentUser.isValid()) {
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
        if (!brokerId.isDecoded()) {
            return Optional.of(brokerId);
        }
        if (!branchId.isDecoded()) {
            return Optional.of(branchId);
        }
        if (!userName.isDecoded()) {
            return Optional.of(userName);
        }
        if (!userId.isDecoded()) {
            return Optional.of(userId);
        }
        if (!userType.isDecoded()) {
            return Optional.of(userType);
        }
        if (!instrumentUser.isDecoded()) {
            return instrumentUser.failedEntry().flatMap(InstrumentUserEntry::failedAt);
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
            case "BrokerId" -> Optional.of(brokerId);
            case "BranchId" -> Optional.of(branchId);
            case "UserName" -> Optional.of(userName);
            case "UserId" -> Optional.of(userId);
            case "UserType" -> Optional.of(userType);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof UserOrderLimitUpdateMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(instrumentUser.diffFields(message.instrumentUser));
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
            instrumentUser.toFormattedString(builder, options);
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
        instrumentUser.toFormattedString(builder, nested);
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
        if (!(other instanceof UserOrderLimitUpdateMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && instrumentUser.equals(message.instrumentUser);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, instrumentUser);
    }
}
