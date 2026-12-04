package omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.fields.BreachIdOptionalField;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.fields.EfidOptionalField;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.fields.LatestPercentageField;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.fields.RiskGroupIdField;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.fields.RuleTypeField;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.fields.TransactTimeField;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.fields.UnderlierOptionalField;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.types.Field;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.types.Message;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.types.PrintOptions;

/**
 * Represents the PassiveRiskThresholdNotificationMessage message from the RiskControl protocol.
 *
 * <p>PassiveRiskThresholdNotificationMessage</p>
 */
public final class PassiveRiskThresholdNotificationMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '+';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Passive Risk Threshold Notification Message";

    /**
     * Underlier
     */
    private final UnderlierOptionalField underlierOptional = new UnderlierOptionalField();

    /**
     * EFID
     */
    private final EfidOptionalField efidOptional = new EfidOptionalField();

    /**
     * RiskGroupID
     */
    private final RiskGroupIdField riskGroupId = new RiskGroupIdField();

    /**
     * RuleType
     */
    private final RuleTypeField ruleType = new RuleTypeField();

    /**
     * LatestPercentage
     */
    private final LatestPercentageField latestPercentage = new LatestPercentageField();

    /**
     * BreachID
     */
    private final BreachIdOptionalField breachIdOptional = new BreachIdOptionalField();

    /**
     * TransactTime
     */
    private final TransactTimeField transactTime = new TransactTimeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(underlierOptional, efidOptional, riskGroupId, ruleType, latestPercentage, breachIdOptional, transactTime);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Underlier
     *
     * @return the UnderlierOptional field
     */
    public UnderlierOptionalField underlierOptional() {
        return underlierOptional;
    }

    /**
     * EFID
     *
     * @return the EfidOptional field
     */
    public EfidOptionalField efidOptional() {
        return efidOptional;
    }

    /**
     * RiskGroupID
     *
     * @return the RiskGroupId field
     */
    public RiskGroupIdField riskGroupId() {
        return riskGroupId;
    }

    /**
     * RuleType
     *
     * @return the RuleType field
     */
    public RuleTypeField ruleType() {
        return ruleType;
    }

    /**
     * LatestPercentage
     *
     * @return the LatestPercentage field
     */
    public LatestPercentageField latestPercentage() {
        return latestPercentage;
    }

    /**
     * BreachID
     *
     * @return the BreachIdOptional field
     */
    public BreachIdOptionalField breachIdOptional() {
        return breachIdOptional;
    }

    /**
     * TransactTime
     *
     * @return the TransactTime field
     */
    public TransactTimeField transactTime() {
        return transactTime;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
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
        return Optional.ofNullable(transactTime.value());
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
        if (!underlierOptional.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlierOptionalField.BYTE_LENGTH;
        if (!efidOptional.parse(data, cursor)) {
            return false;
        }
        cursor += EfidOptionalField.BYTE_LENGTH;
        if (!riskGroupId.parse(data, cursor)) {
            return false;
        }
        cursor += RiskGroupIdField.BYTE_LENGTH;
        if (!ruleType.parse(data, cursor)) {
            return false;
        }
        cursor += RuleTypeField.BYTE_LENGTH;
        if (!latestPercentage.parse(data, cursor)) {
            return false;
        }
        cursor += LatestPercentageField.BYTE_LENGTH;
        if (!breachIdOptional.parse(data, cursor)) {
            return false;
        }
        cursor += BreachIdOptionalField.BYTE_LENGTH;
        return transactTime.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = underlierOptional.encode(data, cursor);
        cursor = efidOptional.encode(data, cursor);
        cursor = riskGroupId.encode(data, cursor);
        cursor = ruleType.encode(data, cursor);
        cursor = latestPercentage.encode(data, cursor);
        cursor = breachIdOptional.encode(data, cursor);
        cursor = transactTime.encode(data, cursor);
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
            case "UnderlierOptional" -> Optional.of(underlierOptional);
            case "EfidOptional" -> Optional.of(efidOptional);
            case "RiskGroupId" -> Optional.of(riskGroupId);
            case "RuleType" -> Optional.of(ruleType);
            case "LatestPercentage" -> Optional.of(latestPercentage);
            case "BreachIdOptional" -> Optional.of(breachIdOptional);
            case "TransactTime" -> Optional.of(transactTime);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof PassiveRiskThresholdNotificationMessage message)) {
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
        if (!(other instanceof PassiveRiskThresholdNotificationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
