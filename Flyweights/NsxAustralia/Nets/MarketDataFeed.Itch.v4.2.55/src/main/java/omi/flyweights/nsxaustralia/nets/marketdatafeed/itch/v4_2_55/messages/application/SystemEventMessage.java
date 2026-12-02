package omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application;

import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.enums.EventStatus;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Codec;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Flyweight;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Message;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.TextView;

/**
 * Represents the SystemEventMessage message from the MarketDataFeed protocol.
 *
 * <p>
 * This message will be sent to provide information about events that are scheduled or triggered by the system. Events may occur at Orderbook, Board, Board+Product or System level.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SystemEventMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "System Event Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 61;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 4;

    /**
     * Where {@link #product()} starts, from the message's start.
     */
    public static final int PRODUCT_OFFSET = 24;

    /**
     * Where {@link #orderbook()} starts, from the message's start.
     */
    public static final int ORDERBOOK_OFFSET = 36;

    /**
     * Where {@link #eventCode()} starts, from the message's start.
     */
    public static final int EVENT_CODE_OFFSET = 40;

    /**
     * Where {@link #eventStatus()} starts, from the message's start.
     */
    public static final int EVENT_STATUS_OFFSET = 52;

    /**
     * Where {@link #scheduledTime()} starts, from the message's start.
     */
    public static final int SCHEDULED_TIME_OFFSET = 53;

    private final TextView groupView = new TextView(20, (byte) ' ', false, true);

    private final TextView productView = new TextView(12, (byte) ' ', false, true);

    private final TextView eventCodeView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SystemEventMessage() {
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
     * Nanoseconds since last ITCH Timestamp "T" message.
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies the Board for which this event applies. Left blank if not at Board level.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Identifies the Product for which this event applies. Left blank if not at Product level.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView product() {
        return productView.wrap(buffer, offset + PRODUCT_OFFSET);
    }

    /**
     * Identifies the Orderbook for which this event applies. Set to 0 if not at Orderbook level.
     *
     * @return the value
     */
    public long orderbook() {
        return Codec.getIntBE(buffer, offset + ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Text identifier for the event.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView eventCode() {
        return eventCodeView.wrap(buffer, offset + EVENT_CODE_OFFSET);
    }

    /**
     * Current status of the event.
     *
     * @return the value, or null when the protocol declares none for {@link #eventStatusRaw()}
     */
    public EventStatus eventStatus() {
        return EventStatus.get(eventStatusRaw());
    }

    /**
     * Current status of the event.
     *
     * @return the value as it was sent
     */
    public char eventStatusRaw() {
        return (char) (buffer.getByte(offset + EVENT_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Event trigger time in nanoseconds since Epoch (UTC).
     *
     * @return nanoseconds since the Unix epoch
     */
    public long scheduledTime() {
        return Codec.getLongBE(buffer, offset + SCHEDULED_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", group=").append(group());
        builder.append(", product=").append(product());
        builder.append(", orderbook=").append(orderbook());
        builder.append(", eventCode=").append(eventCode());
        EventStatus eventStatus = eventStatus();
        if (eventStatus == null) {
            builder.append(", eventStatus=").append(eventStatusRaw());
        }
        else {
            builder.append(", eventStatus=").append(eventStatus.name());
        }
        builder.append(", scheduledTime=").append(scheduledTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
