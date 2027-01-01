package omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application;

import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.types.Codec;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.types.DecodeException;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.types.Flyweight;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.types.Message;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.types.TextView;

/**
 * Represents the NewsMessage message from the FixApi protocol.
 *
 * <p>
 * NewsMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "News Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 2;

    /**
     * Where {@link #headlineHeadlineLength()} starts, from the message's start.
     */
    public static final int HEADLINE_HEADLINE_LENGTH_OFFSET = 0;

    /**
     * Where {@link #headlineData()} starts, from the message's start.
     */
    public static final int HEADLINE_DATA_OFFSET = 2;

    private final TextView headlineDataView = new TextView(0, (byte) ' ', false, false);

    private int headlineDataStart;

    private int headlineDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewsMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = HEADLINE_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = headlineHeadlineLength();
        if (count < 0) {
            throw new DecodeException("News Message states a Headline Data of " + count + " bytes");
        }
        headlineDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        headlineDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Headline Length
     *
     * @return the value
     */
    public int headlineHeadlineLength() {
        return Codec.getShortLE(buffer, offset + HEADLINE_HEADLINE_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Headline Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView headlineData() {
        return headlineDataView.wrap(buffer, offset + HEADLINE_DATA_OFFSET, headlineDataEnd - headlineDataStart);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("headlineHeadlineLength=").append(headlineHeadlineLength());
        builder.append(", headlineData=").append(headlineData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
