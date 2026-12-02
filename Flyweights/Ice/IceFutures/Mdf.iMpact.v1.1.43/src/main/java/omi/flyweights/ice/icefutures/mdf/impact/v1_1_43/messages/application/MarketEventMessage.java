package omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.enums.EventType;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.types.Message;

/**
 * Represents the MarketEventMessage message from the Mdf protocol.
 *
 * <p>
 * End of Day Market Summary Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketEventMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Event Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #eventType()} starts, from the message's start.
     */
    public static final int EVENT_TYPE_OFFSET = 4;

    /**
     * Where {@link #messageDateTime()} starts, from the message's start.
     */
    public static final int MESSAGE_DATE_TIME_OFFSET = 5;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketEventMessage() {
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
     * Market Id
     *
     * @return the value
     */
    public int marketId() {
        return Codec.getIntBE(buffer, offset + MARKET_ID_OFFSET);
    }

    /**
     * ‘A’ – Implication Disabled for the Market
     *
     * @return the value, or null when the protocol declares none for {@link #eventTypeRaw()}
     */
    public EventType eventType() {
        return EventType.get(eventTypeRaw());
    }

    /**
     * ‘A’ – Implication Disabled for the Market
     *
     * @return the value as it was sent
     */
    public char eventTypeRaw() {
        return (char) (buffer.getByte(offset + EVENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Date time the trade was investigated
     *
     * @return the value
     */
    public long messageDateTime() {
        return Codec.getLongBE(buffer, offset + MESSAGE_DATE_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        EventType eventType = eventType();
        if (eventType == null) {
            builder.append(", eventType=").append(eventTypeRaw());
        }
        else {
            builder.append(", eventType=").append(eventType.name());
        }
        builder.append(", messageDateTime=").append(messageDateTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
