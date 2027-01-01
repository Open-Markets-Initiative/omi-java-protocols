package omi.flyweights.cboe.cfefutures.oofmulticasttop.pitch.v1_0_8.messages.application;

import omi.flyweights.cboe.cfefutures.oofmulticasttop.pitch.v1_0_8.types.Codec;
import omi.flyweights.cboe.cfefutures.oofmulticasttop.pitch.v1_0_8.types.Flyweight;
import omi.flyweights.cboe.cfefutures.oofmulticasttop.pitch.v1_0_8.types.Message;
import omi.flyweights.cboe.cfefutures.oofmulticasttop.pitch.v1_0_8.types.TextView;

/**
 * Represents the TwoSideUpdateShortMessage message from the OofMulticastTop protocol.
 *
 * <p>
 * Two Side Update messages provide an updated price and size for both sides of a Symbol. One Two Side Update message may reflect one or more updates to the inside book that were processed at the same time, but will only be done so in a way that can be arbitrated between A/B feeds. Two Side Update messages come in two variants: Two Side Update (Long) message and Two Side Update (Short) message. The Two Side Update (Short) message is used whenever possible, but the Two Side Update (Long) message is used whenever the Price cannot be represented by a Binary Short Price or the Quantity cannot be represented by an unsigned 16-bit integer.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TwoSideUpdateShortMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Two Side Update Short Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 18;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #bidPriceShort()} starts, from the message's start.
     */
    public static final int BID_PRICE_SHORT_OFFSET = 10;

    /**
     * The decimal places of {@link #bidPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #bidQuantityShort()} starts, from the message's start.
     */
    public static final int BID_QUANTITY_SHORT_OFFSET = 12;

    /**
     * Where {@link #askPriceShort()} starts, from the message's start.
     */
    public static final int ASK_PRICE_SHORT_OFFSET = 14;

    /**
     * The decimal places of {@link #askPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #askQuantityShort()} starts, from the message's start.
     */
    public static final int ASK_QUANTITY_SHORT_OFFSET = 16;

    private final TextView symbolView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TwoSideUpdateShortMessage() {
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
     * Nanosecond offset from last unit timestamp.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Six character, base 62.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Six character, base 62.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Bid price (may be a zero or negative price for some instruments).
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_SHORT_DECIMALS
     */
    public short bidPriceShort() {
        return Codec.getShortLE(buffer, offset + BID_PRICE_SHORT_OFFSET);
    }

    /**
     * Number of contracts on the bid side of the inside book (a zero value denotes the Bid Price is invalid).
     *
     * @return the value
     */
    public int bidQuantityShort() {
        return Codec.getShortLE(buffer, offset + BID_QUANTITY_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Ask price (may be a zero or negative price for some instruments).
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_SHORT_DECIMALS
     */
    public short askPriceShort() {
        return Codec.getShortLE(buffer, offset + ASK_PRICE_SHORT_OFFSET);
    }

    /**
     * Number of contracts on the ask side of the inside book (a zero value denotes the Ask Price is invalid).
     *
     * @return the value
     */
    public int askQuantityShort() {
        return Codec.getShortLE(buffer, offset + ASK_QUANTITY_SHORT_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", symbol=").append(symbol());
        builder.append(", bidPriceShort=").append(bidPriceShort());
        builder.append(", bidQuantityShort=").append(bidQuantityShort());
        builder.append(", askPriceShort=").append(askPriceShort());
        builder.append(", askQuantityShort=").append(askQuantityShort());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
