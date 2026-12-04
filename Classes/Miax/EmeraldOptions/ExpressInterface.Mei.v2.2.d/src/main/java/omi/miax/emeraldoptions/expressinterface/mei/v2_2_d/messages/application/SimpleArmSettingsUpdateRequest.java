package omi.miax.emeraldoptions.expressinterface.mei.v2_2_d.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_d.fields.ActionField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_d.fields.AllowableEngagementPercentageField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_d.fields.ClientMessageIdField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_d.fields.CountingPeriodField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_d.fields.MpidField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_d.fields.UnderlyingSymbolField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_d.types.Field;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_d.types.Message;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_d.types.PrintOptions;

/**
 * Represents the SimpleArmSettingsUpdateRequest message from the ExpressInterface protocol.
 *
 * <p>Firms can use this message format to set up their ARM protection settings for each session. Changes to these settings can be made throughout the day.</p>
 */
public final class SimpleArmSettingsUpdateRequest implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Simple Arm Settings Update Request";

    /**
     * Unique message ID assigned by the firm
     */
    private final ClientMessageIdField clientMessageId = new ClientMessageIdField();

    /**
     * Emerald assigned ID of the Market Maker
     */
    private final MpidField mpid = new MpidField();

    /**
     * Action
     */
    private final ActionField action = new ActionField();

    /**
     * Stock Symbol for the option.
     */
    private final UnderlyingSymbolField underlyingSymbol = new UnderlyingSymbolField();

    /**
     * Percentage of quote size at which the Market Maker wants Emerald to trigger ARM protection for this underlying. Please refer to the rules for details of ARM. Maximum value is 65,535 (65,535%). See note below on minimum value.
     */
    private final AllowableEngagementPercentageField allowableEngagementPercentage = new AllowableEngagementPercentageField();

    /**
     * Duration (in number of milliseconds) in which Engagement percentage is calculated in order to determine if the MPID should be put on ARM protection for this underlying. Allowable Range: 100 to 15,000 milliseconds Must be a multiple of 100 milliseconds.
     */
    private final CountingPeriodField countingPeriod = new CountingPeriodField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(clientMessageId, mpid, action, underlyingSymbol, allowableEngagementPercentage, countingPeriod);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Unique message ID assigned by the firm
     *
     * @return the ClientMessageId field
     */
    public ClientMessageIdField clientMessageId() {
        return clientMessageId;
    }

    /**
     * Emerald assigned ID of the Market Maker
     *
     * @return the Mpid field
     */
    public MpidField mpid() {
        return mpid;
    }

    /**
     * Action
     *
     * @return the Action field
     */
    public ActionField action() {
        return action;
    }

    /**
     * Stock Symbol for the option.
     *
     * @return the UnderlyingSymbol field
     */
    public UnderlyingSymbolField underlyingSymbol() {
        return underlyingSymbol;
    }

    /**
     * Percentage of quote size at which the Market Maker wants Emerald to trigger ARM protection for this underlying. Please refer to the rules for details of ARM. Maximum value is 65,535 (65,535%). See note below on minimum value.
     *
     * @return the AllowableEngagementPercentage field
     */
    public AllowableEngagementPercentageField allowableEngagementPercentage() {
        return allowableEngagementPercentage;
    }

    /**
     * Duration (in number of milliseconds) in which Engagement percentage is calculated in order to determine if the MPID should be put on ARM protection for this underlying. Allowable Range: 100 to 15,000 milliseconds Must be a multiple of 100 milliseconds.
     *
     * @return the CountingPeriod field
     */
    public CountingPeriodField countingPeriod() {
        return countingPeriod;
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
        if (!clientMessageId.parse(data, cursor)) {
            return false;
        }
        cursor += ClientMessageIdField.BYTE_LENGTH;
        if (!mpid.parse(data, cursor)) {
            return false;
        }
        cursor += MpidField.BYTE_LENGTH;
        if (!action.parse(data, cursor)) {
            return false;
        }
        cursor += ActionField.BYTE_LENGTH;
        if (!underlyingSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingSymbolField.BYTE_LENGTH;
        if (!allowableEngagementPercentage.parse(data, cursor)) {
            return false;
        }
        cursor += AllowableEngagementPercentageField.BYTE_LENGTH;
        return countingPeriod.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = clientMessageId.encode(data, cursor);
        cursor = mpid.encode(data, cursor);
        cursor = action.encode(data, cursor);
        cursor = underlyingSymbol.encode(data, cursor);
        cursor = allowableEngagementPercentage.encode(data, cursor);
        cursor = countingPeriod.encode(data, cursor);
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
            case "ClientMessageId" -> Optional.of(clientMessageId);
            case "Mpid" -> Optional.of(mpid);
            case "Action" -> Optional.of(action);
            case "UnderlyingSymbol" -> Optional.of(underlyingSymbol);
            case "AllowableEngagementPercentage" -> Optional.of(allowableEngagementPercentage);
            case "CountingPeriod" -> Optional.of(countingPeriod);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SimpleArmSettingsUpdateRequest message)) {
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
        if (!(other instanceof SimpleArmSettingsUpdateRequest message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
