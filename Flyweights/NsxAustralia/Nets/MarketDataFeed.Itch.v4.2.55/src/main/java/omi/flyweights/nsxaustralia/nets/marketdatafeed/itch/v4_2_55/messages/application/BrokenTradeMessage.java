package omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application;

import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.enums.Reason;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Codec;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Flyweight;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Message;

/**
 * Represents the BrokenTradeMessage message from the MarketDataFeed protocol.
 *
 * <p>
 * This message is sent when a trade is cancelled.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BrokenTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Broken Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 4;

    /**
     * Where {@link #reason()} starts, from the message's start.
     */
    public static final int REASON_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BrokenTradeMessage() {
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
     * The day unique match identifier.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long matchNumber() {
        return Codec.getLongBE(buffer, offset + MATCH_NUMBER_OFFSET);
    }

    /**
     * Trading state reason. Blank if not applicable.
     *
     * @return the value, or null when the protocol declares none for {@link #reasonRaw()}
     */
    public Reason reason() {
        return Reason.get(reasonRaw());
    }

    /**
     * Trading state reason. Blank if not applicable.
     *
     * @return the value as it was sent
     */
    public char reasonRaw() {
        return (char) (buffer.getByte(offset + REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", matchNumber=").append(Long.toUnsignedString(matchNumber()));
        Reason reason = reason();
        if (reason == null) {
            builder.append(", reason=").append(reasonRaw());
        }
        else {
            builder.append(", reason=").append(reason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
