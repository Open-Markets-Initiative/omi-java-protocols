package omi.flyweights.imperative.intelligentcross.depthofbook.aspen.v1_11.messages.application;

import omi.flyweights.imperative.intelligentcross.depthofbook.aspen.v1_11.enums.Event;
import omi.flyweights.imperative.intelligentcross.depthofbook.aspen.v1_11.types.Codec;
import omi.flyweights.imperative.intelligentcross.depthofbook.aspen.v1_11.types.Flyweight;
import omi.flyweights.imperative.intelligentcross.depthofbook.aspen.v1_11.types.Message;
import omi.flyweights.imperative.intelligentcross.depthofbook.aspen.v1_11.types.TextView;

/**
 * Represents the MarketEventMessage message from the DepthOfBook protocol.
 *
 * <p>
 * This message appears on all quote channels and indicates the beginning of a spin message cycle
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
    public static final int BYTE_LENGTH = 11;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #event()} starts, from the message's start.
     */
    public static final int EVENT_OFFSET = 10;

    private final TextView reservedView = new TextView(2, (byte) ' ', false, true);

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
     * Reserved for future use
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reserved() {
        return reservedView.wrap(buffer, offset + RESERVED_OFFSET);
    }

    /**
     * Reserved for future use
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reservedRaw() {
        return (Codec.getShortBE(buffer, offset + RESERVED_OFFSET) & 0xFFFFL);
    }

    /**
     * Nanoseconds Since Epoch (UTC)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Event Values
     *
     * @return the value, or null when the protocol declares none for {@link #eventRaw()}
     */
    public Event event() {
        return Event.get(eventRaw());
    }

    /**
     * Event Values
     *
     * @return the value as it was sent
     */
    public char eventRaw() {
        return (char) (buffer.getByte(offset + EVENT_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reserved=").append(reserved());
        builder.append(", timestamp=").append(timestamp());
        Event event = event();
        if (event == null) {
            builder.append(", event=").append(eventRaw());
        }
        else {
            builder.append(", event=").append(event.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
