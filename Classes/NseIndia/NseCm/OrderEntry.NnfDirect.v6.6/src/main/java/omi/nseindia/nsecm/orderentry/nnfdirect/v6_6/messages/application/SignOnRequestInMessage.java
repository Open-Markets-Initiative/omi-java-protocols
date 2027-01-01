package omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.fields.BranchIdField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.fields.BrokerEligibilityPerMarketField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.fields.BrokerIdField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.fields.BrokerNameField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.fields.BrokerStatusField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.fields.LastPasswordChangeDateTimeField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.fields.NewPasswordField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.fields.PasswordField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.fields.SequenceNumberField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.fields.ShowIndexField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.fields.TraderNameField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.fields.UserIdField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.fields.UserTypeField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.fields.VersionNumberField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.fields.WorkstationNumberField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.types.Field;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.types.Message;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.types.PrintOptions;

/**
 * Represents the SignOnRequestInMessage message from the OrderEntry protocol.
 *
 * <p>Sent as SIGN_ON_REQUEST_IN, SIGN_OFF_TRADER_IN</p>
 */
public final class SignOnRequestInMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 236;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Sign On Request In Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 4, 8, 20, 8, 71, 1, 78, 56, 188, 16, 204, 16, 220, 16 };

    /**
     * This field should contain User ID of user/broker
     */
    private final UserIdField userId = new UserIdField();

    /**
     * This field should contain the password entered by the user
     */
    private final PasswordField password = new PasswordField();

    /**
     * This field should contain the new password entered by the user
     */
    private final NewPasswordField newPassword = new NewPasswordField();

    /**
     * This field when received from the host contains the user’s name
     */
    private final TraderNameField traderName = new TraderNameField();

    /**
     * Last Password Change Date Time
     */
    private final LastPasswordChangeDateTimeField lastPasswordChangeDateTime = new LastPasswordChangeDateTimeField();

    /**
     * This field should contain the trading member ID
     */
    private final BrokerIdField brokerId = new BrokerIdField();

    /**
     * This field should contain the Branch ID to which the broker belongs
     */
    private final BranchIdField branchId = new BranchIdField();

    /**
     * This field should contain the version number of the trading system
     */
    private final VersionNumberField versionNumber = new VersionNumberField();

    /**
     * This field indicates the type of user
     */
    private final UserTypeField userType = new UserTypeField();

    /**
     * This field should be set to numerical zero while sending the request to host
     */
    private final SequenceNumberField sequenceNumber = new SequenceNumberField();

    /**
     * Workstation Number
     */
    private final WorkstationNumberField workstationNumber = new WorkstationNumberField();

    /**
     * This field should be set to blank
     */
    private final BrokerStatusField brokerStatus = new BrokerStatusField();

    /**
     * ‘T’ = to use Trimmed-NNF protocol with Total Traded Quantity and Value Data Type Change Note: Only Trimmed-NNF protocol is supported by Direct Interface 167 HEARTBEAT
     */
    private final ShowIndexField showIndex = new ShowIndexField();

    /**
     * Flags packed into 2 bytes
     */
    private final BrokerEligibilityPerMarketField brokerEligibilityPerMarket = new BrokerEligibilityPerMarketField();

    /**
     * This field should be set to blank This field contains the broker’s name (trading member name)
     */
    private final BrokerNameField brokerName = new BrokerNameField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(userId, password, newPassword, traderName, lastPasswordChangeDateTime, brokerId, branchId, versionNumber, userType, sequenceNumber, workstationNumber, brokerStatus, showIndex, brokerEligibilityPerMarket, brokerName);

    private byte[] buffer;

    private boolean decoded;

    /**
     * This field should contain User ID of user/broker
     *
     * @return the UserId field
     */
    public UserIdField userId() {
        return userId;
    }

    /**
     * This field should contain the password entered by the user
     *
     * @return the Password field
     */
    public PasswordField password() {
        return password;
    }

    /**
     * This field should contain the new password entered by the user
     *
     * @return the NewPassword field
     */
    public NewPasswordField newPassword() {
        return newPassword;
    }

    /**
     * This field when received from the host contains the user’s name
     *
     * @return the TraderName field
     */
    public TraderNameField traderName() {
        return traderName;
    }

    /**
     * Last Password Change Date Time
     *
     * @return the LastPasswordChangeDateTime field
     */
    public LastPasswordChangeDateTimeField lastPasswordChangeDateTime() {
        return lastPasswordChangeDateTime;
    }

    /**
     * This field should contain the trading member ID
     *
     * @return the BrokerId field
     */
    public BrokerIdField brokerId() {
        return brokerId;
    }

    /**
     * This field should contain the Branch ID to which the broker belongs
     *
     * @return the BranchId field
     */
    public BranchIdField branchId() {
        return branchId;
    }

    /**
     * This field should contain the version number of the trading system
     *
     * @return the VersionNumber field
     */
    public VersionNumberField versionNumber() {
        return versionNumber;
    }

    /**
     * This field indicates the type of user
     *
     * @return the UserType field
     */
    public UserTypeField userType() {
        return userType;
    }

    /**
     * This field should be set to numerical zero while sending the request to host
     *
     * @return the SequenceNumber field
     */
    public SequenceNumberField sequenceNumber() {
        return sequenceNumber;
    }

    /**
     * Workstation Number
     *
     * @return the WorkstationNumber field
     */
    public WorkstationNumberField workstationNumber() {
        return workstationNumber;
    }

    /**
     * This field should be set to blank
     *
     * @return the BrokerStatus field
     */
    public BrokerStatusField brokerStatus() {
        return brokerStatus;
    }

    /**
     * ‘T’ = to use Trimmed-NNF protocol with Total Traded Quantity and Value Data Type Change Note: Only Trimmed-NNF protocol is supported by Direct Interface 167 HEARTBEAT
     *
     * @return the ShowIndex field
     */
    public ShowIndexField showIndex() {
        return showIndex;
    }

    /**
     * Flags packed into 2 bytes
     *
     * @return the BrokerEligibilityPerMarket field
     */
    public BrokerEligibilityPerMarketField brokerEligibilityPerMarket() {
        return brokerEligibilityPerMarket;
    }

    /**
     * This field should be set to blank This field contains the broker’s name (trading member name)
     *
     * @return the BrokerName field
     */
    public BrokerNameField brokerName() {
        return brokerName;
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
        if (!userId.parse(data, cursor)) {
            return false;
        }
        cursor += UserIdField.BYTE_LENGTH;
        cursor += 8; // padding
        if (!password.parse(data, cursor)) {
            return false;
        }
        cursor += PasswordField.BYTE_LENGTH;
        cursor += 8; // padding
        if (!newPassword.parse(data, cursor)) {
            return false;
        }
        cursor += NewPasswordField.BYTE_LENGTH;
        if (!traderName.parse(data, cursor)) {
            return false;
        }
        cursor += TraderNameField.BYTE_LENGTH;
        if (!lastPasswordChangeDateTime.parse(data, cursor)) {
            return false;
        }
        cursor += LastPasswordChangeDateTimeField.BYTE_LENGTH;
        if (!brokerId.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerIdField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!branchId.parse(data, cursor)) {
            return false;
        }
        cursor += BranchIdField.BYTE_LENGTH;
        if (!versionNumber.parse(data, cursor)) {
            return false;
        }
        cursor += VersionNumberField.BYTE_LENGTH;
        cursor += 56; // padding
        if (!userType.parse(data, cursor)) {
            return false;
        }
        cursor += UserTypeField.BYTE_LENGTH;
        if (!sequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += SequenceNumberField.BYTE_LENGTH;
        if (!workstationNumber.parse(data, cursor)) {
            return false;
        }
        cursor += WorkstationNumberField.BYTE_LENGTH;
        if (!brokerStatus.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerStatusField.BYTE_LENGTH;
        if (!showIndex.parse(data, cursor)) {
            return false;
        }
        cursor += ShowIndexField.BYTE_LENGTH;
        if (!brokerEligibilityPerMarket.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerEligibilityPerMarketField.BYTE_LENGTH;
        if (!brokerName.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerNameField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = userId.encode(data, cursor);
        if (buffer != null && buffer.length >= 12) {
            System.arraycopy(buffer, 4, data, cursor, 8); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 8, (byte) 0); // padding
        }
        cursor += 8;
        cursor = password.encode(data, cursor);
        if (buffer != null && buffer.length >= 28) {
            System.arraycopy(buffer, 20, data, cursor, 8); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 8, (byte) 0); // padding
        }
        cursor += 8;
        cursor = newPassword.encode(data, cursor);
        cursor = traderName.encode(data, cursor);
        cursor = lastPasswordChangeDateTime.encode(data, cursor);
        cursor = brokerId.encode(data, cursor);
        if (buffer != null && buffer.length >= 72) {
            System.arraycopy(buffer, 71, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = branchId.encode(data, cursor);
        cursor = versionNumber.encode(data, cursor);
        if (buffer != null && buffer.length >= 134) {
            System.arraycopy(buffer, 78, data, cursor, 56); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 56, (byte) 0); // padding
        }
        cursor += 56;
        cursor = userType.encode(data, cursor);
        cursor = sequenceNumber.encode(data, cursor);
        cursor = workstationNumber.encode(data, cursor);
        cursor = brokerStatus.encode(data, cursor);
        cursor = showIndex.encode(data, cursor);
        cursor = brokerEligibilityPerMarket.encode(data, cursor);
        cursor = brokerName.encode(data, cursor);
        if (buffer != null && buffer.length >= 236) {
            System.arraycopy(buffer, 188, data, cursor, 48); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 48, (byte) 0); // padding
        }
        cursor += 48;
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
            case "UserId" -> Optional.of(userId);
            case "Password" -> Optional.of(password);
            case "NewPassword" -> Optional.of(newPassword);
            case "TraderName" -> Optional.of(traderName);
            case "LastPasswordChangeDateTime" -> Optional.of(lastPasswordChangeDateTime);
            case "BrokerId" -> Optional.of(brokerId);
            case "BranchId" -> Optional.of(branchId);
            case "VersionNumber" -> Optional.of(versionNumber);
            case "UserType" -> Optional.of(userType);
            case "SequenceNumber" -> Optional.of(sequenceNumber);
            case "WorkstationNumber" -> Optional.of(workstationNumber);
            case "BrokerStatus" -> Optional.of(brokerStatus);
            case "ShowIndex" -> Optional.of(showIndex);
            case "BrokerEligibilityPerMarket" -> Optional.of(brokerEligibilityPerMarket);
            case "BrokerName" -> Optional.of(brokerName);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SignOnRequestInMessage message)) {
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
        if (!(other instanceof SignOnRequestInMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
