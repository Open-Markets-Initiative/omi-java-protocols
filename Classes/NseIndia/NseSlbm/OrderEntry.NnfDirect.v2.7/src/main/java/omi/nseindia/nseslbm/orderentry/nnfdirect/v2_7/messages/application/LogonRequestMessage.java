package omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.BranchIdField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.BrokerEligibilityPerMarketField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.BrokerIdField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.BrokerStatusField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.LastPasswordChangeDateTimeField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.LogonRequestBrokerNameField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.NewPasswordField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.PasswordField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.SequenceNumberField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.ShowIndexField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.TraderNameField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.UserIdField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.UserTypeField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.VersionNumberField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.WorkstationNumberField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Field;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Message;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.PrintOptions;

/**
 * Represents the LogonRequestMessage message from the OrderEntry protocol.
 *
 * <p>Sent as SIGN_ON_REQUEST_IN to establish an interactive circuit with the host</p>
 */
public final class LogonRequestMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 172;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Logon Request Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 55, 1, 62, 56 };

    /**
     * User ID of the user or broker
     */
    private final UserIdField userId = new UserIdField();

    /**
     * Password entered by the user
     */
    private final PasswordField password = new PasswordField();

    /**
     * New password, entered only to change the password; otherwise blank
     */
    private final NewPasswordField newPassword = new NewPasswordField();

    /**
     * User's name when received from the host; sent as blanks
     */
    private final TraderNameField traderName = new TraderNameField();

    /**
     * Set to zero while logging on
     */
    private final LastPasswordChangeDateTimeField lastPasswordChangeDateTime = new LastPasswordChangeDateTimeField();

    /**
     * Trading member ID
     */
    private final BrokerIdField brokerId = new BrokerIdField();

    /**
     * Branch the broker belongs to
     */
    private final BranchIdField branchId = new BranchIdField();

    /**
     * Version number of the trading system, as VERSION RELEASE SUB_RELEASE
     */
    private final VersionNumberField versionNumber = new VersionNumberField();

    /**
     * Type of user; set to zero while sending to the host
     */
    private final UserTypeField userType = new UserTypeField();

    /**
     * Set to zero while sending the request to the host
     */
    private final SequenceNumberField sequenceNumber = new SequenceNumberField();

    /**
     * Network ID of the workstation
     */
    private final WorkstationNumberField workstationNumber = new WorkstationNumberField();

    /**
     * Set to blank
     */
    private final BrokerStatusField brokerStatus = new BrokerStatusField();

    /**
     * Show index
     */
    private final ShowIndexField showIndex = new ShowIndexField();

    /**
     * Markets the trading member may enter orders in, packed into 2 bytes
     */
    private final BrokerEligibilityPerMarketField brokerEligibilityPerMarket = new BrokerEligibilityPerMarketField();

    /**
     * Set to blank
     */
    private final LogonRequestBrokerNameField logonRequestBrokerName = new LogonRequestBrokerNameField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(userId, password, newPassword, traderName, lastPasswordChangeDateTime, brokerId, branchId, versionNumber, userType, sequenceNumber, workstationNumber, brokerStatus, showIndex, brokerEligibilityPerMarket, logonRequestBrokerName);

    private byte[] buffer;

    private boolean decoded;

    /**
     * User ID of the user or broker
     *
     * @return the UserId field
     */
    public UserIdField userId() {
        return userId;
    }

    /**
     * Password entered by the user
     *
     * @return the Password field
     */
    public PasswordField password() {
        return password;
    }

    /**
     * New password, entered only to change the password; otherwise blank
     *
     * @return the NewPassword field
     */
    public NewPasswordField newPassword() {
        return newPassword;
    }

    /**
     * User's name when received from the host; sent as blanks
     *
     * @return the TraderName field
     */
    public TraderNameField traderName() {
        return traderName;
    }

    /**
     * Set to zero while logging on
     *
     * @return the LastPasswordChangeDateTime field
     */
    public LastPasswordChangeDateTimeField lastPasswordChangeDateTime() {
        return lastPasswordChangeDateTime;
    }

    /**
     * Trading member ID
     *
     * @return the BrokerId field
     */
    public BrokerIdField brokerId() {
        return brokerId;
    }

    /**
     * Branch the broker belongs to
     *
     * @return the BranchId field
     */
    public BranchIdField branchId() {
        return branchId;
    }

    /**
     * Version number of the trading system, as VERSION RELEASE SUB_RELEASE
     *
     * @return the VersionNumber field
     */
    public VersionNumberField versionNumber() {
        return versionNumber;
    }

    /**
     * Type of user; set to zero while sending to the host
     *
     * @return the UserType field
     */
    public UserTypeField userType() {
        return userType;
    }

    /**
     * Set to zero while sending the request to the host
     *
     * @return the SequenceNumber field
     */
    public SequenceNumberField sequenceNumber() {
        return sequenceNumber;
    }

    /**
     * Network ID of the workstation
     *
     * @return the WorkstationNumber field
     */
    public WorkstationNumberField workstationNumber() {
        return workstationNumber;
    }

    /**
     * Set to blank
     *
     * @return the BrokerStatus field
     */
    public BrokerStatusField brokerStatus() {
        return brokerStatus;
    }

    /**
     * Show index
     *
     * @return the ShowIndex field
     */
    public ShowIndexField showIndex() {
        return showIndex;
    }

    /**
     * Markets the trading member may enter orders in, packed into 2 bytes
     *
     * @return the BrokerEligibilityPerMarket field
     */
    public BrokerEligibilityPerMarketField brokerEligibilityPerMarket() {
        return brokerEligibilityPerMarket;
    }

    /**
     * Set to blank
     *
     * @return the LogonRequestBrokerName field
     */
    public LogonRequestBrokerNameField logonRequestBrokerName() {
        return logonRequestBrokerName;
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
        if (!password.parse(data, cursor)) {
            return false;
        }
        cursor += PasswordField.BYTE_LENGTH;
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
        return logonRequestBrokerName.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = userId.encode(data, cursor);
        cursor = password.encode(data, cursor);
        cursor = newPassword.encode(data, cursor);
        cursor = traderName.encode(data, cursor);
        cursor = lastPasswordChangeDateTime.encode(data, cursor);
        cursor = brokerId.encode(data, cursor);
        if (buffer != null && buffer.length >= 56) {
            System.arraycopy(buffer, 55, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = branchId.encode(data, cursor);
        cursor = versionNumber.encode(data, cursor);
        if (buffer != null && buffer.length >= 118) {
            System.arraycopy(buffer, 62, data, cursor, 56); // padding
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
        cursor = logonRequestBrokerName.encode(data, cursor);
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
            case "LogonRequestBrokerName" -> Optional.of(logonRequestBrokerName);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof LogonRequestMessage message)) {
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
        if (!(other instanceof LogonRequestMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
