package omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application;

import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.types.Codec;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.types.Flyweight;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.types.Message;

/**
 * Represents the TradeAmendMessage message from the MulticastLevel2 protocol.
 *
 * <p>
 * The Trade Amend/Correction message is sent whenever an execution on Omega ATS or Lynx ATS is amended.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeAmendMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Amend Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 39;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 1;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 3;

    /**
     * Where {@link #originalTradeId()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_ID_OFFSET = 11;

    /**
     * Where {@link #originalTradePrice()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_PRICE_OFFSET = 15;

    /**
     * The decimal places of {@link #originalTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_TRADE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #originalTradeSize()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_SIZE_OFFSET = 23;

    /**
     * Where {@link #correctedTradePrice()} starts, from the message's start.
     */
    public static final int CORRECTED_TRADE_PRICE_OFFSET = 27;

    /**
     * The decimal places of {@link #correctedTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CORRECTED_TRADE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #correctedTradeSize()} starts, from the message's start.
     */
    public static final int CORRECTED_TRADE_SIZE_OFFSET = 35;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeAmendMessage() {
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
     * Internal instrument identifier for Omega ATS and Lynx ATS
     *
     * @return the value
     */
    public int instrumentId() {
        return Codec.getShortBE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Nanoseconds since midnight.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Original internal number of the given trade transaction
     *
     * @return the value
     */
    public long originalTradeId() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Original price associated with the trade transaction
     *
     * @return the raw integer, the value times ten to the power of ORIGINAL_TRADE_PRICE_DECIMALS
     */
    public long originalTradePrice() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_TRADE_PRICE_OFFSET);
    }

    /**
     * Trade Size reported on the original trade transaction
     *
     * @return the value
     */
    public long originalTradeSize() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_TRADE_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price associated with the trade correction reported
     *
     * @return the raw integer, the value times ten to the power of CORRECTED_TRADE_PRICE_DECIMALS
     */
    public long correctedTradePrice() {
        return Codec.getLongBE(buffer, offset + CORRECTED_TRADE_PRICE_OFFSET);
    }

    /**
     * Number of shares with the trade correction
     *
     * @return the value
     */
    public long correctedTradeSize() {
        return Codec.getIntBE(buffer, offset + CORRECTED_TRADE_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        builder.append(", timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", originalTradeId=").append(originalTradeId());
        builder.append(", originalTradePrice=").append(Long.toUnsignedString(originalTradePrice()));
        builder.append(", originalTradeSize=").append(originalTradeSize());
        builder.append(", correctedTradePrice=").append(Long.toUnsignedString(correctedTradePrice()));
        builder.append(", correctedTradeSize=").append(correctedTradeSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
