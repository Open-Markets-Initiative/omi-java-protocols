package omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application;

import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.types.Codec;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.types.Flyweight;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.types.Message;

/**
 * Represents the OptionsAuctionWidthUpdateMessage message from the MarketData protocol.
 *
 * <p>
 * OptionsAuctionWidthUpdateMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionsAuctionWidthUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Options Auction Width Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 0;

    /**
     * Where {@link #underlyingId()} starts, from the message's start.
     */
    public static final int UNDERLYING_ID_OFFSET = 8;

    /**
     * Where {@link #quoteReliefMultiplier()} starts, from the message's start.
     */
    public static final int QUOTE_RELIEF_MULTIPLIER_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionsAuctionWidthUpdateMessage() {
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
     * time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long time() {
        return Codec.getLongLE(buffer, offset + TIME_OFFSET);
    }

    /**
     * underlyingId
     *
     * @return the value
     */
    public long underlyingId() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * quoteReliefMultiplier
     *
     * @return the value
     */
    public short quoteReliefMultiplier() {
        return (short) (buffer.getByte(offset + QUOTE_RELIEF_MULTIPLIER_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("time=").append(time());
        builder.append(", underlyingId=").append(underlyingId());
        builder.append(", quoteReliefMultiplier=").append(quoteReliefMultiplier());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
