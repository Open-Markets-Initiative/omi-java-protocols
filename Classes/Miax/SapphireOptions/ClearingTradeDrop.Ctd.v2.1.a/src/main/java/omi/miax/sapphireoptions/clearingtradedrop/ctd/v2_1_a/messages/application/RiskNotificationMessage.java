package omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.ConfiguredCountingTimePeriodField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.ConfiguredMaxQuantityField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.CurrentQuantityField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.EventIdField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.EventTypeField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.MaxPeakQuantityField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.MetricIdField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.MetricTypeField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.MpidGroupIdField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.PercentageLevelField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.ProcessingTimeField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.ProtectionTypeField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.RouteIdField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.types.Field;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.types.Message;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.types.PrintOptions;

/**
 * Represents the RiskNotificationMessage message from the ClearingTradeDrop protocol.
 *
 * <p>Firms configured to use Risk Protection Monitoring will receive User Notification communicating the status of Risk checks. Field Event Type is used to determine the reason for the notification. The following message will be used to disseminate all Sapphire Risk Protection Monitor (RPM) related notifications. Sequenced and UnSequenced Pkt based on Event Type: solicited event types (T, R, W, D, A, P, U) are Sequenced messages at the SesM protocol level and recoverable; unsolicited (S) are Unsequenced and not recoverable.</p>
 */
public final class RiskNotificationMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'R';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 160;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Risk Notification Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 128, 32 };

    /**
     * Time at which Sapphire system (Matching Engine) processed this trade.
     */
    private final ProcessingTimeField processingTime = new ProcessingTimeField();

    /**
     * Firm Assigned Group ID
     */
    private final MpidGroupIdField mpidGroupId = new MpidGroupIdField();

    /**
     * Metric ID for the group
     */
    private final MetricIdField metricId = new MetricIdField();

    /**
     * ID used to route to this session.
     */
    private final RouteIdField routeId = new RouteIdField();

    /**
     * Metric Type
     */
    private final MetricTypeField metricType = new MetricTypeField();

    /**
     * Protection Type
     */
    private final ProtectionTypeField protectionType = new ProtectionTypeField();

    /**
     * Event Type
     */
    private final EventTypeField eventType = new EventTypeField();

    /**
     * Unique ID assigned by Sapphire for this event. Can be used to order events. Event Type S Event ID will equal zero
     */
    private final EventIdField eventId = new EventIdField();

    /**
     * Configured time period in milliseconds which is used to consider events for this Metric ID
     */
    private final ConfiguredCountingTimePeriodField configuredCountingTimePeriod = new ConfiguredCountingTimePeriodField();

    /**
     * Configured max threshold of counted items for the Configured Counting Time interval for this Metric ID. Defines rate for the counting time period.
     */
    private final ConfiguredMaxQuantityField configuredMaxQuantity = new ConfiguredMaxQuantityField();

    /**
     * Current counted quantity at the time of the event for this Metric ID.
     */
    private final CurrentQuantityField currentQuantity = new CurrentQuantityField();

    /**
     * Max peak for Current Quantity during pulse interval
     */
    private final MaxPeakQuantityField maxPeakQuantity = new MaxPeakQuantityField();

    /**
     * Current Percentage for the Counted Quantity in relationship to Configured Max Quantity. Valid values from 0 to 255%. Actual percentages greater than 255 will be reported as the max (255)
     */
    private final PercentageLevelField percentageLevel = new PercentageLevelField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(processingTime, mpidGroupId, metricId, routeId, metricType, protectionType, eventType, eventId, configuredCountingTimePeriod, configuredMaxQuantity, currentQuantity, maxPeakQuantity, percentageLevel);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Time at which Sapphire system (Matching Engine) processed this trade.
     *
     * @return the ProcessingTime field
     */
    public ProcessingTimeField processingTime() {
        return processingTime;
    }

    /**
     * Firm Assigned Group ID
     *
     * @return the MpidGroupId field
     */
    public MpidGroupIdField mpidGroupId() {
        return mpidGroupId;
    }

    /**
     * Metric ID for the group
     *
     * @return the MetricId field
     */
    public MetricIdField metricId() {
        return metricId;
    }

    /**
     * ID used to route to this session.
     *
     * @return the RouteId field
     */
    public RouteIdField routeId() {
        return routeId;
    }

    /**
     * Metric Type
     *
     * @return the MetricType field
     */
    public MetricTypeField metricType() {
        return metricType;
    }

    /**
     * Protection Type
     *
     * @return the ProtectionType field
     */
    public ProtectionTypeField protectionType() {
        return protectionType;
    }

    /**
     * Event Type
     *
     * @return the EventType field
     */
    public EventTypeField eventType() {
        return eventType;
    }

    /**
     * Unique ID assigned by Sapphire for this event. Can be used to order events. Event Type S Event ID will equal zero
     *
     * @return the EventId field
     */
    public EventIdField eventId() {
        return eventId;
    }

    /**
     * Configured time period in milliseconds which is used to consider events for this Metric ID
     *
     * @return the ConfiguredCountingTimePeriod field
     */
    public ConfiguredCountingTimePeriodField configuredCountingTimePeriod() {
        return configuredCountingTimePeriod;
    }

    /**
     * Configured max threshold of counted items for the Configured Counting Time interval for this Metric ID. Defines rate for the counting time period.
     *
     * @return the ConfiguredMaxQuantity field
     */
    public ConfiguredMaxQuantityField configuredMaxQuantity() {
        return configuredMaxQuantity;
    }

    /**
     * Current counted quantity at the time of the event for this Metric ID.
     *
     * @return the CurrentQuantity field
     */
    public CurrentQuantityField currentQuantity() {
        return currentQuantity;
    }

    /**
     * Max peak for Current Quantity during pulse interval
     *
     * @return the MaxPeakQuantity field
     */
    public MaxPeakQuantityField maxPeakQuantity() {
        return maxPeakQuantity;
    }

    /**
     * Current Percentage for the Counted Quantity in relationship to Configured Max Quantity. Valid values from 0 to 255%. Actual percentages greater than 255 will be reported as the max (255)
     *
     * @return the PercentageLevel field
     */
    public PercentageLevelField percentageLevel() {
        return percentageLevel;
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
        if (!processingTime.parse(data, cursor)) {
            return false;
        }
        cursor += ProcessingTimeField.BYTE_LENGTH;
        if (!mpidGroupId.parse(data, cursor)) {
            return false;
        }
        cursor += MpidGroupIdField.BYTE_LENGTH;
        if (!metricId.parse(data, cursor)) {
            return false;
        }
        cursor += MetricIdField.BYTE_LENGTH;
        if (!routeId.parse(data, cursor)) {
            return false;
        }
        cursor += RouteIdField.BYTE_LENGTH;
        if (!metricType.parse(data, cursor)) {
            return false;
        }
        cursor += MetricTypeField.BYTE_LENGTH;
        if (!protectionType.parse(data, cursor)) {
            return false;
        }
        cursor += ProtectionTypeField.BYTE_LENGTH;
        if (!eventType.parse(data, cursor)) {
            return false;
        }
        cursor += EventTypeField.BYTE_LENGTH;
        if (!eventId.parse(data, cursor)) {
            return false;
        }
        cursor += EventIdField.BYTE_LENGTH;
        if (!configuredCountingTimePeriod.parse(data, cursor)) {
            return false;
        }
        cursor += ConfiguredCountingTimePeriodField.BYTE_LENGTH;
        if (!configuredMaxQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += ConfiguredMaxQuantityField.BYTE_LENGTH;
        if (!currentQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += CurrentQuantityField.BYTE_LENGTH;
        if (!maxPeakQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += MaxPeakQuantityField.BYTE_LENGTH;
        if (!percentageLevel.parse(data, cursor)) {
            return false;
        }
        cursor += PercentageLevelField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = processingTime.encode(data, cursor);
        cursor = mpidGroupId.encode(data, cursor);
        cursor = metricId.encode(data, cursor);
        cursor = routeId.encode(data, cursor);
        cursor = metricType.encode(data, cursor);
        cursor = protectionType.encode(data, cursor);
        cursor = eventType.encode(data, cursor);
        cursor = eventId.encode(data, cursor);
        cursor = configuredCountingTimePeriod.encode(data, cursor);
        cursor = configuredMaxQuantity.encode(data, cursor);
        cursor = currentQuantity.encode(data, cursor);
        cursor = maxPeakQuantity.encode(data, cursor);
        cursor = percentageLevel.encode(data, cursor);
        if (buffer != null && buffer.length >= 160) {
            System.arraycopy(buffer, 128, data, cursor, 32); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 32, (byte) 0); // padding
        }
        cursor += 32;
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
            case "ProcessingTime" -> Optional.of(processingTime);
            case "MpidGroupId" -> Optional.of(mpidGroupId);
            case "MetricId" -> Optional.of(metricId);
            case "RouteId" -> Optional.of(routeId);
            case "MetricType" -> Optional.of(metricType);
            case "ProtectionType" -> Optional.of(protectionType);
            case "EventType" -> Optional.of(eventType);
            case "EventId" -> Optional.of(eventId);
            case "ConfiguredCountingTimePeriod" -> Optional.of(configuredCountingTimePeriod);
            case "ConfiguredMaxQuantity" -> Optional.of(configuredMaxQuantity);
            case "CurrentQuantity" -> Optional.of(currentQuantity);
            case "MaxPeakQuantity" -> Optional.of(maxPeakQuantity);
            case "PercentageLevel" -> Optional.of(percentageLevel);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof RiskNotificationMessage message)) {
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
        if (!(other instanceof RiskNotificationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
