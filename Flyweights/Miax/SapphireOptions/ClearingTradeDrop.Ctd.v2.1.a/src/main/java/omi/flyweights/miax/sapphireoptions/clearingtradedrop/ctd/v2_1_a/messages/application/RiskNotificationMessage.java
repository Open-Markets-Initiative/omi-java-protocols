package omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.messages.application;

import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.EventType;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.MetricType;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.ProtectionType;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.types.Codec;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.types.Flyweight;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.types.Message;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.types.TextView;

/**
 * Represents the RiskNotificationMessage message from the ClearingTradeDrop protocol.
 *
 * <p>
 * Firms configured to use Risk Protection Monitoring will receive User Notification communicating the status of Risk checks. Field Event Type is used to determine the reason for the notification. The following message will be used to disseminate all Sapphire Risk Protection Monitor (RPM) related notifications. Sequenced and UnSequenced Pkt based on Event Type: solicited event types (T, R, W, D, A, P, U) are Sequenced messages at the SesM protocol level and recoverable; unsolicited (S) are Unsequenced and not recoverable.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RiskNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Risk Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 160;

    /**
     * Where {@link #processingTime()} starts, from the message's start.
     */
    public static final int PROCESSING_TIME_OFFSET = 0;

    /**
     * Where {@link #mpidGroupId()} starts, from the message's start.
     */
    public static final int MPID_GROUP_ID_OFFSET = 8;

    /**
     * Where {@link #metricId()} starts, from the message's start.
     */
    public static final int METRIC_ID_OFFSET = 40;

    /**
     * Where {@link #routeId()} starts, from the message's start.
     */
    public static final int ROUTE_ID_OFFSET = 72;

    /**
     * Where {@link #metricType()} starts, from the message's start.
     */
    public static final int METRIC_TYPE_OFFSET = 104;

    /**
     * Where {@link #protectionType()} starts, from the message's start.
     */
    public static final int PROTECTION_TYPE_OFFSET = 105;

    /**
     * Where {@link #eventType()} starts, from the message's start.
     */
    public static final int EVENT_TYPE_OFFSET = 106;

    /**
     * Where {@link #eventId()} starts, from the message's start.
     */
    public static final int EVENT_ID_OFFSET = 107;

    /**
     * Where {@link #configuredCountingTimePeriod()} starts, from the message's start.
     */
    public static final int CONFIGURED_COUNTING_TIME_PERIOD_OFFSET = 111;

    /**
     * Where {@link #configuredMaxQuantity()} starts, from the message's start.
     */
    public static final int CONFIGURED_MAX_QUANTITY_OFFSET = 115;

    /**
     * Where {@link #currentQuantity()} starts, from the message's start.
     */
    public static final int CURRENT_QUANTITY_OFFSET = 119;

    /**
     * Where {@link #maxPeakQuantity()} starts, from the message's start.
     */
    public static final int MAX_PEAK_QUANTITY_OFFSET = 123;

    /**
     * Where {@link #percentageLevel()} starts, from the message's start.
     */
    public static final int PERCENTAGE_LEVEL_OFFSET = 127;

    private final TextView mpidGroupIdView = new TextView(32, (byte) ' ', false, true);

    private final TextView metricIdView = new TextView(32, (byte) ' ', false, true);

    private final TextView routeIdView = new TextView(32, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RiskNotificationMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Time at which Sapphire system (Matching Engine) processed this trade.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long processingTime() {
        return Codec.getLongLE(buffer, offset + PROCESSING_TIME_OFFSET);
    }

    /**
     * Firm Assigned Group ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpidGroupId() {
        return mpidGroupIdView.wrap(buffer, offset + MPID_GROUP_ID_OFFSET);
    }

    /**
     * Metric ID for the group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView metricId() {
        return metricIdView.wrap(buffer, offset + METRIC_ID_OFFSET);
    }

    /**
     * ID used to route to this session.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView routeId() {
        return routeIdView.wrap(buffer, offset + ROUTE_ID_OFFSET);
    }

    /**
     * Metric Type
     *
     * @return the value, or null when the protocol declares none for {@link #metricTypeRaw()}
     */
    public MetricType metricType() {
        return MetricType.get(metricTypeRaw());
    }

    /**
     * Metric Type
     *
     * @return the value as it was sent
     */
    public char metricTypeRaw() {
        return (char) (buffer.getByte(offset + METRIC_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Protection Type
     *
     * @return the value, or null when the protocol declares none for {@link #protectionTypeRaw()}
     */
    public ProtectionType protectionType() {
        return ProtectionType.get(protectionTypeRaw());
    }

    /**
     * Protection Type
     *
     * @return the value as it was sent
     */
    public char protectionTypeRaw() {
        return (char) (buffer.getByte(offset + PROTECTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Event Type
     *
     * @return the value, or null when the protocol declares none for {@link #eventTypeRaw()}
     */
    public EventType eventType() {
        return EventType.get(eventTypeRaw());
    }

    /**
     * Event Type
     *
     * @return the value as it was sent
     */
    public char eventTypeRaw() {
        return (char) (buffer.getByte(offset + EVENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Unique ID assigned by Sapphire for this event. Can be used to order events. Event Type S Event ID will equal zero
     *
     * @return the value
     */
    public long eventId() {
        return Codec.getIntLE(buffer, offset + EVENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Configured time period in milliseconds which is used to consider events for this Metric ID
     *
     * @return the value
     */
    public long configuredCountingTimePeriod() {
        return Codec.getIntLE(buffer, offset + CONFIGURED_COUNTING_TIME_PERIOD_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Configured max threshold of counted items for the Configured Counting Time interval for this Metric ID. Defines rate for the counting time period.
     *
     * @return the value
     */
    public long configuredMaxQuantity() {
        return Codec.getIntLE(buffer, offset + CONFIGURED_MAX_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Current counted quantity at the time of the event for this Metric ID.
     *
     * @return the value
     */
    public long currentQuantity() {
        return Codec.getIntLE(buffer, offset + CURRENT_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Max peak for Current Quantity during pulse interval
     *
     * @return the value
     */
    public long maxPeakQuantity() {
        return Codec.getIntLE(buffer, offset + MAX_PEAK_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Current Percentage for the Counted Quantity in relationship to Configured Max Quantity. Valid values from 0 to 255%. Actual percentages greater than 255 will be reported as the max (255)
     *
     * @return the value
     */
    public short percentageLevel() {
        return (short) (buffer.getByte(offset + PERCENTAGE_LEVEL_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("processingTime=").append(Long.toUnsignedString(processingTime()));
        builder.append(", mpidGroupId=").append(mpidGroupId());
        builder.append(", metricId=").append(metricId());
        builder.append(", routeId=").append(routeId());
        MetricType metricType = metricType();
        if (metricType == null) {
            builder.append(", metricType=").append(metricTypeRaw());
        }
        else {
            builder.append(", metricType=").append(metricType.name());
        }
        ProtectionType protectionType = protectionType();
        if (protectionType == null) {
            builder.append(", protectionType=").append(protectionTypeRaw());
        }
        else {
            builder.append(", protectionType=").append(protectionType.name());
        }
        EventType eventType = eventType();
        if (eventType == null) {
            builder.append(", eventType=").append(eventTypeRaw());
        }
        else {
            builder.append(", eventType=").append(eventType.name());
        }
        builder.append(", eventId=").append(eventId());
        builder.append(", configuredCountingTimePeriod=").append(configuredCountingTimePeriod());
        builder.append(", configuredMaxQuantity=").append(configuredMaxQuantity());
        builder.append(", currentQuantity=").append(currentQuantity());
        builder.append(", maxPeakQuantity=").append(maxPeakQuantity());
        builder.append(", percentageLevel=").append(percentageLevel());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
