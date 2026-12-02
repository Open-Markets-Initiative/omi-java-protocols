package omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.messages.application;

import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.types.Codec;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.types.Flyweight;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.types.Message;

/**
 * Represents the BrokenTradeReportMessage message from the TopOfMarket protocol.
 *
 * <p>
 * The following message is used in the event that an options trade transaction is broken on the same business day that it is reported.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BrokenTradeReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Broken Trade Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #optionId()} starts, from the message's start.
     */
    public static final int OPTION_ID_OFFSET = 4;

    /**
     * Where {@link #originalCrossId()} starts, from the message's start.
     */
    public static final int ORIGINAL_CROSS_ID_OFFSET = 8;

    /**
     * Where {@link #originalPrice()} starts, from the message's start.
     */
    public static final int ORIGINAL_PRICE_OFFSET = 12;

    /**
     * The decimal places of {@link #originalPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_PRICE_DECIMALS = 4;

    /**
     * Where {@link #originalVolume()} starts, from the message's start.
     */
    public static final int ORIGINAL_VOLUME_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BrokenTradeReportMessage() {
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
     * The sub-second portion of the time, in nanoseconds (0-999999999). The second portion of the time is obtained from the most recent timestamp message.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Option ID for this option, assigned daily, valid for trading day.
     *
     * @return the value
     */
    public long optionId() {
        return Codec.getIntBE(buffer, offset + OPTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the original internal control number (cross id) associated with the given trade transaction in the options market system.
     *
     * @return the value
     */
    public long originalCrossId() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_CROSS_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reported Premium Price of an option contract in the original trade report message on this feed.
     *
     * @return the raw integer, the value times ten to the power of ORIGINAL_PRICE_DECIMALS
     */
    public long originalPrice() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reported number of contracts in the original trade report message on this feed.
     *
     * @return the value
     */
    public long originalVolume() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", optionId=").append(optionId());
        builder.append(", originalCrossId=").append(originalCrossId());
        builder.append(", originalPrice=").append(originalPrice());
        builder.append(", originalVolume=").append(originalVolume());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
