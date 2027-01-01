package omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.Batch2StartTimeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.BranchIdField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.BrokerIdField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.BrokerNameField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.BrokerStatusField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.ClearingStatusField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.ColourField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.HostSwitchContextField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.LastPasswordChangeDateField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.MemberTypeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.NewPasswordField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.PasswordField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.SequenceNumberField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.ShowIndexField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.StBrokerEligibilityPerMktField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.TraderNameField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.UserIdField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.UserTypeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.VersionNumberField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.WsClassNameField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Field;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Message;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.PrintOptions;

/**
 * Represents the SignOnRequestInMessage message from the OrderEntry protocol.
 *
 * <p>Logs a trader on to the trading system</p>
 */
public final class SignOnRequestInMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 238;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Sign On Request In Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 4, 8, 20, 8, 71, 1, 133, 1, 190, 16, 206, 16, 222, 16 };

    /**
     * Id of the user signing on
     */
    private final UserIdField userId = new UserIdField();

    /**
     * Password of the user
     */
    private final PasswordField password = new PasswordField();

    /**
     * New password when the user is changing it
     */
    private final NewPasswordField newPassword = new NewPasswordField();

    /**
     * Name of the trader
     */
    private final TraderNameField traderName = new TraderNameField();

    /**
     * Date the password was last changed
     */
    private final LastPasswordChangeDateField lastPasswordChangeDate = new LastPasswordChangeDateField();

    /**
     * Trading member Id
     */
    private final BrokerIdField brokerId = new BrokerIdField();

    /**
     * Branch Id of the trading member
     */
    private final BranchIdField branchId = new BranchIdField();

    /**
     * Version number of the front end
     */
    private final VersionNumberField versionNumber = new VersionNumberField();

    /**
     * Start time of the second batch
     */
    private final Batch2StartTimeField batch2StartTime = new Batch2StartTimeField();

    /**
     * Host switch context
     */
    private final HostSwitchContextField hostSwitchContext = new HostSwitchContextField();

    /**
     * Colour
     */
    private final ColourField colour = new ColourField();

    /**
     * Type of the user
     */
    private final UserTypeField userType = new UserTypeField();

    /**
     * Sequence number
     */
    private final SequenceNumberField sequenceNumber = new SequenceNumberField();

    /**
     * Workstation class name
     */
    private final WsClassNameField wsClassName = new WsClassNameField();

    /**
     * Status of the trading member
     */
    private final BrokerStatusField brokerStatus = new BrokerStatusField();

    /**
     * Whether the index is shown
     */
    private final ShowIndexField showIndex = new ShowIndexField();

    /**
     * Markets the trading member may place orders in
     */
    private final StBrokerEligibilityPerMktField stBrokerEligibilityPerMkt = new StBrokerEligibilityPerMktField();

    /**
     * Type of the trading member
     */
    private final MemberTypeField memberType = new MemberTypeField();

    /**
     * Clearing status of the trading member
     */
    private final ClearingStatusField clearingStatus = new ClearingStatusField();

    /**
     * Name of the trading member
     */
    private final BrokerNameField brokerName = new BrokerNameField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(userId, password, newPassword, traderName, lastPasswordChangeDate, brokerId, branchId, versionNumber, batch2StartTime, hostSwitchContext, colour, userType, sequenceNumber, wsClassName, brokerStatus, showIndex, stBrokerEligibilityPerMkt, memberType, clearingStatus, brokerName);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Id of the user signing on
     *
     * @return the UserId field
     */
    public UserIdField userId() {
        return userId;
    }

    /**
     * Password of the user
     *
     * @return the Password field
     */
    public PasswordField password() {
        return password;
    }

    /**
     * New password when the user is changing it
     *
     * @return the NewPassword field
     */
    public NewPasswordField newPassword() {
        return newPassword;
    }

    /**
     * Name of the trader
     *
     * @return the TraderName field
     */
    public TraderNameField traderName() {
        return traderName;
    }

    /**
     * Date the password was last changed
     *
     * @return the LastPasswordChangeDate field
     */
    public LastPasswordChangeDateField lastPasswordChangeDate() {
        return lastPasswordChangeDate;
    }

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
     * Version number of the front end
     *
     * @return the VersionNumber field
     */
    public VersionNumberField versionNumber() {
        return versionNumber;
    }

    /**
     * Start time of the second batch
     *
     * @return the Batch2StartTime field
     */
    public Batch2StartTimeField batch2StartTime() {
        return batch2StartTime;
    }

    /**
     * Host switch context
     *
     * @return the HostSwitchContext field
     */
    public HostSwitchContextField hostSwitchContext() {
        return hostSwitchContext;
    }

    /**
     * Colour
     *
     * @return the Colour field
     */
    public ColourField colour() {
        return colour;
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
     * Sequence number
     *
     * @return the SequenceNumber field
     */
    public SequenceNumberField sequenceNumber() {
        return sequenceNumber;
    }

    /**
     * Workstation class name
     *
     * @return the WsClassName field
     */
    public WsClassNameField wsClassName() {
        return wsClassName;
    }

    /**
     * Status of the trading member
     *
     * @return the BrokerStatus field
     */
    public BrokerStatusField brokerStatus() {
        return brokerStatus;
    }

    /**
     * Whether the index is shown
     *
     * @return the ShowIndex field
     */
    public ShowIndexField showIndex() {
        return showIndex;
    }

    /**
     * Markets the trading member may place orders in
     *
     * @return the StBrokerEligibilityPerMkt field
     */
    public StBrokerEligibilityPerMktField stBrokerEligibilityPerMkt() {
        return stBrokerEligibilityPerMkt;
    }

    /**
     * Type of the trading member
     *
     * @return the MemberType field
     */
    public MemberTypeField memberType() {
        return memberType;
    }

    /**
     * Clearing status of the trading member
     *
     * @return the ClearingStatus field
     */
    public ClearingStatusField clearingStatus() {
        return clearingStatus;
    }

    /**
     * Name of the trading member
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
        if (!lastPasswordChangeDate.parse(data, cursor)) {
            return false;
        }
        cursor += LastPasswordChangeDateField.BYTE_LENGTH;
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
        if (!batch2StartTime.parse(data, cursor)) {
            return false;
        }
        cursor += Batch2StartTimeField.BYTE_LENGTH;
        if (!hostSwitchContext.parse(data, cursor)) {
            return false;
        }
        cursor += HostSwitchContextField.BYTE_LENGTH;
        if (!colour.parse(data, cursor)) {
            return false;
        }
        cursor += ColourField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!userType.parse(data, cursor)) {
            return false;
        }
        cursor += UserTypeField.BYTE_LENGTH;
        if (!sequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += SequenceNumberField.BYTE_LENGTH;
        if (!wsClassName.parse(data, cursor)) {
            return false;
        }
        cursor += WsClassNameField.BYTE_LENGTH;
        if (!brokerStatus.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerStatusField.BYTE_LENGTH;
        if (!showIndex.parse(data, cursor)) {
            return false;
        }
        cursor += ShowIndexField.BYTE_LENGTH;
        if (!stBrokerEligibilityPerMkt.parse(data, cursor)) {
            return false;
        }
        cursor += StBrokerEligibilityPerMktField.BYTE_LENGTH;
        if (!memberType.parse(data, cursor)) {
            return false;
        }
        cursor += MemberTypeField.BYTE_LENGTH;
        if (!clearingStatus.parse(data, cursor)) {
            return false;
        }
        cursor += ClearingStatusField.BYTE_LENGTH;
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
        cursor = lastPasswordChangeDate.encode(data, cursor);
        cursor = brokerId.encode(data, cursor);
        if (buffer != null && buffer.length >= 72) {
            System.arraycopy(buffer, 71, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = branchId.encode(data, cursor);
        cursor = versionNumber.encode(data, cursor);
        cursor = batch2StartTime.encode(data, cursor);
        cursor = hostSwitchContext.encode(data, cursor);
        cursor = colour.encode(data, cursor);
        if (buffer != null && buffer.length >= 134) {
            System.arraycopy(buffer, 133, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = userType.encode(data, cursor);
        cursor = sequenceNumber.encode(data, cursor);
        cursor = wsClassName.encode(data, cursor);
        cursor = brokerStatus.encode(data, cursor);
        cursor = showIndex.encode(data, cursor);
        cursor = stBrokerEligibilityPerMkt.encode(data, cursor);
        cursor = memberType.encode(data, cursor);
        cursor = clearingStatus.encode(data, cursor);
        cursor = brokerName.encode(data, cursor);
        if (buffer != null && buffer.length >= 238) {
            System.arraycopy(buffer, 190, data, cursor, 48); // padding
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
            case "LastPasswordChangeDate" -> Optional.of(lastPasswordChangeDate);
            case "BrokerId" -> Optional.of(brokerId);
            case "BranchId" -> Optional.of(branchId);
            case "VersionNumber" -> Optional.of(versionNumber);
            case "Batch2StartTime" -> Optional.of(batch2StartTime);
            case "HostSwitchContext" -> Optional.of(hostSwitchContext);
            case "Colour" -> Optional.of(colour);
            case "UserType" -> Optional.of(userType);
            case "SequenceNumber" -> Optional.of(sequenceNumber);
            case "WsClassName" -> Optional.of(wsClassName);
            case "BrokerStatus" -> Optional.of(brokerStatus);
            case "ShowIndex" -> Optional.of(showIndex);
            case "StBrokerEligibilityPerMkt" -> Optional.of(stBrokerEligibilityPerMkt);
            case "MemberType" -> Optional.of(memberType);
            case "ClearingStatus" -> Optional.of(clearingStatus);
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
