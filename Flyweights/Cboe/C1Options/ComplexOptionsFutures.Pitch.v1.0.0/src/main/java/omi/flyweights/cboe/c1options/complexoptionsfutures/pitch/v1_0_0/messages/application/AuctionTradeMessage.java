package omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.messages.application;

import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.Codec;
import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.Flyweight;
import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.Message;

/**
 * Represents the AuctionTradeMessage message from the ComplexOptionsFutures protocol.
 *
 * <p>
 * Auction Trade messages are used to disseminate executions resulting from a complex auction.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 4;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 12;

    /**
     * Where {@link #signedPriceLong()} starts, from the message's start.
     */
    public static final int SIGNED_PRICE_LONG_OFFSET = 20;

    /**
     * The decimal places of {@link #signedPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int SIGNED_PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #quantityLong()} starts, from the message's start.
     */
    public static final int QUANTITY_LONG_OFFSET = 28;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionTradeMessage() {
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
     * Day specific identifier assigned to this auction.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long auctionId() {
        return Codec.getLongLE(buffer, offset + AUCTION_ID_OFFSET);
    }

    /**
     * Cboe generated day-unique execution identifier of this execution.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executionId() {
        return Codec.getLongLE(buffer, offset + EXECUTION_ID_OFFSET);
    }

    /**
     * The limit order price. This is the price of the option legs only and does not include the futures leg price.
     *
     * @return the raw integer, the value times ten to the power of SIGNED_PRICE_LONG_DECIMALS
     */
    public long signedPriceLong() {
        return Codec.getLongLE(buffer, offset + SIGNED_PRICE_LONG_OFFSET);
    }

    /**
     * Instrument quantity added to the complex book (may be less than the number entered).
     *
     * @return the value
     */
    public long quantityLong() {
        return Codec.getIntLE(buffer, offset + QUANTITY_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", auctionId=").append(Long.toUnsignedString(auctionId()));
        builder.append(", executionId=").append(Long.toUnsignedString(executionId()));
        builder.append(", signedPriceLong=").append(signedPriceLong());
        builder.append(", quantityLong=").append(quantityLong());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
