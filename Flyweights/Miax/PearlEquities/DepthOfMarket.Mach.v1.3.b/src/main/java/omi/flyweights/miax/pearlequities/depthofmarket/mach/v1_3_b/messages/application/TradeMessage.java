package omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_b.messages.application;

import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_b.types.Codec;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_b.types.Flyweight;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_b.types.Message;

/**
 * Represents the TradeMessage message from the DepthOfMarket protocol.
 *
 * <p>
 * This message format is used to publish trade executions for orders not displayed on the book. Executions for orders routed and executed in another trading center and trade corrections are also published using this message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 4;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 8;

    /**
     * Where {@link #correctionNumber()} starts, from the message's start.
     */
    public static final int CORRECTION_NUMBER_OFFSET = 16;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 17;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #size()} starts, from the message's start.
     */
    public static final int SIZE_OFFSET = 25;

    /**
     * Where {@link #tradeFlags()} starts, from the message's start.
     */
    public static final int TRADE_FLAGS_OFFSET = 29;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeMessage() {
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
     * Nanosecond part of Matching Engine time.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol ID mapped to a given symbol. It is assigned per trading session and is valid for that session.
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique ID assigned by the Matching Engine.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongLE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * Trade correction number. Set to zero for new trades. Increments by 1 for each subsequent correction.
     *
     * @return the value
     */
    public short correctionNumber() {
        return (short) (buffer.getByte(offset + CORRECTION_NUMBER_OFFSET) & 0xFF);
    }

    /**
     * Displayed price.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Number of displayed shares of the order.
     *
     * @return the value
     */
    public long size() {
        return Codec.getIntLE(buffer, offset + SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade flags. Bit 0 indicates SIP reportability; bit 1 indicates Retail Trade participation; bits 2-7 are reserved.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte tradeFlags() {
        return buffer.getByte(offset + TRADE_FLAGS_OFFSET);
    }

    /**
     * 0 - Not reportable to the SIP; 1 - Reportable to the SIP.
     *
     * @return bit 0 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsSipReporting() {
        return (tradeFlags() & 1L) != 0L;
    }

    /**
     * 0 - Neither side is Retail; 1 - At least one side is Retail.
     *
     * @return bit 1 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsRetailTradeIndicator() {
        return ((tradeFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved for future use.
     *
     * @return bits 2 through 7 of {@link #tradeFlags()}
     */
    public int tradeFlagsReserved() {
        return (int) ((tradeFlags() >>> 2) & 0x3FL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        builder.append(", correctionNumber=").append(correctionNumber());
        builder.append(", price=").append(Long.toUnsignedString(price()));
        builder.append(", size=").append(size());
        builder.append(", tradeFlags=").append(tradeFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
