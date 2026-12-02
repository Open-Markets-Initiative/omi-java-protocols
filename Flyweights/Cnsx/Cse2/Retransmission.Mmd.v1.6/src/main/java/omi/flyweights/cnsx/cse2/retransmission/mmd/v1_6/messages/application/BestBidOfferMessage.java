package omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.messages.application;

import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Codec;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Flyweight;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Message;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.TextView;

/**
 * Represents the BestBidOfferMessage message from the Retransmission protocol.
 *
 * <p>
 * The best bid and offer for a symbol with the quantity at each. During an auction with an indicative price set, the indicative price overwrites both sides.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BestBidOfferMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Best Bid Offer Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #bestBid()} starts, from the message's start.
     */
    public static final int BEST_BID_OFFSET = 16;

    /**
     * The decimal places of {@link #bestBid()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_BID_DECIMALS = 4;

    /**
     * Where {@link #bestBidSize()} starts, from the message's start.
     */
    public static final int BEST_BID_SIZE_OFFSET = 20;

    /**
     * Where {@link #bestOffer()} starts, from the message's start.
     */
    public static final int BEST_OFFER_OFFSET = 24;

    /**
     * The decimal places of {@link #bestOffer()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_OFFER_DECIMALS = 4;

    /**
     * Where {@link #bestOfferSize()} starts, from the message's start.
     */
    public static final int BEST_OFFER_SIZE_OFFSET = 28;

    /**
     * Where {@link #exchangeTimestamp()} starts, from the message's start.
     */
    public static final int EXCHANGE_TIMESTAMP_OFFSET = 32;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BestBidOfferMessage() {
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
     * Nanoseconds since last Timestamp-Seconds message.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntBE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Best buy price.
     *
     * @return the raw integer, the value times ten to the power of BEST_BID_DECIMALS
     */
    public long bestBid() {
        return Codec.getIntBE(buffer, offset + BEST_BID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total quantity at the best buy price.
     *
     * @return the value
     */
    public long bestBidSize() {
        return Codec.getIntBE(buffer, offset + BEST_BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Best sell price.
     *
     * @return the raw integer, the value times ten to the power of BEST_OFFER_DECIMALS
     */
    public long bestOffer() {
        return Codec.getIntBE(buffer, offset + BEST_OFFER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total quantity at the best sell price.
     *
     * @return the value
     */
    public long bestOfferSize() {
        return Codec.getIntBE(buffer, offset + BEST_OFFER_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Official exchange time. Milliseconds since EPOCH (Jan 1, 0:0:0, 1970).
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long exchangeTimestamp() {
        return Codec.getLongBE(buffer, offset + EXCHANGE_TIMESTAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", symbol=").append(symbol());
        builder.append(", bestBid=").append(bestBid());
        builder.append(", bestBidSize=").append(bestBidSize());
        builder.append(", bestOffer=").append(bestOffer());
        builder.append(", bestOfferSize=").append(bestOfferSize());
        builder.append(", exchangeTimestamp=").append(Long.toUnsignedString(exchangeTimestamp()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
