package omi.flyweights.bruceats.bruceequities.depthofbook.itch.v1_0.messages.application;

import omi.flyweights.bruceats.bruceequities.depthofbook.itch.v1_0.types.Codec;
import omi.flyweights.bruceats.bruceequities.depthofbook.itch.v1_0.types.Flyweight;
import omi.flyweights.bruceats.bruceequities.depthofbook.itch.v1_0.types.Message;

/**
 * Represents the TradeBreakMessage message from the DepthOfBook protocol.
 *
 * <p>
 * The Broken Trade Message is sent whenever an execution on the Bruce ATS is broken.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeBreakMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Break Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 18;

    /**
     * Where {@link #stockLocate()} starts, from the message's start.
     */
    public static final int STOCK_LOCATE_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 10;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeBreakMessage() {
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
     * Always 0
     *
     * @return the value
     */
    public int stockLocate() {
        return Codec.getShortBE(buffer, offset + STOCK_LOCATE_OFFSET) & 0xFFFF;
    }

    /**
     * Time stamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * The Bruce generated day unique Match Number of this execution. The Match Number is also referenced in the Trade Break Message
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long matchNumber() {
        return Codec.getLongBE(buffer, offset + MATCH_NUMBER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stockLocate=").append(stockLocate());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", matchNumber=").append(Long.toUnsignedString(matchNumber()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
