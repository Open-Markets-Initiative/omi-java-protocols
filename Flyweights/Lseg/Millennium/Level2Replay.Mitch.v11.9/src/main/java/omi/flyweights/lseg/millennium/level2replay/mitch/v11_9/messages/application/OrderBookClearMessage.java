package omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.messages.application;

import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.types.Codec;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.types.Flyweight;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.types.Message;

/**
 * Represents the OrderBookClearMessage message from the Level2Replay protocol.
 *
 * <p>
 * Sent to instruct recipients to remove all orders from the order book for the specified instrument.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderBookClearMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Book Clear Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 11;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 4;

    /**
     * Where {@link #orderBookClearFlags()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_CLEAR_FLAGS_OFFSET = 10;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderBookClearMessage() {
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
     * Nanoseconds since last message, accurate to the nearest microsecond.
     *
     * @return the value
     */
    public long nanosecond() {
        return Codec.getIntLE(buffer, offset + NANOSECOND_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument's symbol.
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order Book Clear Flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte orderBookClearFlags() {
        return buffer.getByte(offset + ORDER_BOOK_CLEAR_FLAGS_OFFSET);
    }

    /**
     * Unused
     *
     * @return bits 0 through 4 of {@link #orderBookClearFlags()}
     */
    public int orderBookClearFlagsUnused5() {
        return (int) (orderBookClearFlags() & 0x1FL);
    }

    /**
     * Firm Quote
     *
     * @return bit 5 of {@link #orderBookClearFlags()}
     */
    public boolean orderBookClearFlagsFirmQuote() {
        return ((orderBookClearFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * Private RFQ
     *
     * @return bit 6 of {@link #orderBookClearFlags()}
     */
    public boolean orderBookClearFlagsPrivateRfq() {
        return ((orderBookClearFlags() >>> 6) & 1L) != 0L;
    }

    /**
     * Unused
     *
     * @return bit 7 of {@link #orderBookClearFlags()}
     */
    public boolean orderBookClearFlagsUnused1() {
        return ((orderBookClearFlags() >>> 7) & 1L) != 0L;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", orderBookClearFlags=").append(orderBookClearFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
