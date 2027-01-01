package omi.flyweights.binance.binancespot.marketdata.sbe.v1_0.messages.application;

import omi.flyweights.binance.binancespot.marketdata.sbe.v1_0.types.Codec;
import omi.flyweights.binance.binancespot.marketdata.sbe.v1_0.types.DecodeException;
import omi.flyweights.binance.binancespot.marketdata.sbe.v1_0.types.Flyweight;
import omi.flyweights.binance.binancespot.marketdata.sbe.v1_0.types.Message;
import omi.flyweights.binance.binancespot.marketdata.sbe.v1_0.types.TextView;

/**
 * Represents the BestBidAskStreamEventMessage message from the MarketData protocol.
 *
 * <p>
 * BestBidAskStreamEventMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BestBidAskStreamEventMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Best Bid Ask Stream Event Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 51;

    /**
     * Where {@link #eventTime()} starts, from the message's start.
     */
    public static final int EVENT_TIME_OFFSET = 0;

    /**
     * Where {@link #bookUpdateId()} starts, from the message's start.
     */
    public static final int BOOK_UPDATE_ID_OFFSET = 8;

    /**
     * Where {@link #priceExponent()} starts, from the message's start.
     */
    public static final int PRICE_EXPONENT_OFFSET = 16;

    /**
     * Where {@link #qtyExponent()} starts, from the message's start.
     */
    public static final int QTY_EXPONENT_OFFSET = 17;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 18;

    /**
     * Where {@link #bidQty()} starts, from the message's start.
     */
    public static final int BID_QTY_OFFSET = 26;

    /**
     * Where {@link #askPrice()} starts, from the message's start.
     */
    public static final int ASK_PRICE_OFFSET = 34;

    /**
     * Where {@link #askQty()} starts, from the message's start.
     */
    public static final int ASK_QTY_OFFSET = 42;

    /**
     * Where {@link #symbolSymbolLength()} starts, from the message's start.
     */
    public static final int SYMBOL_SYMBOL_LENGTH_OFFSET = 50;

    /**
     * Where {@link #symbolData()} starts, from the message's start.
     */
    public static final int SYMBOL_DATA_OFFSET = 51;

    private final TextView symbolDataView = new TextView(0, (byte) ' ', false, false);

    private int symbolDataStart;

    private int symbolDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BestBidAskStreamEventMessage() {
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

        at = SYMBOL_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = symbolSymbolLength();
        if (count < 0) {
            throw new DecodeException("Best Bid Ask Stream Event Message states a Symbol Data of " + count + " bytes");
        }
        symbolDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        symbolDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * eventTime
     *
     * @return the value
     */
    public long eventTime() {
        return Codec.getLongLE(buffer, offset + EVENT_TIME_OFFSET);
    }

    /**
     * bookUpdateId
     *
     * @return the value
     */
    public long bookUpdateId() {
        return Codec.getLongLE(buffer, offset + BOOK_UPDATE_ID_OFFSET);
    }

    /**
     * priceExponent
     *
     * @return the value
     */
    public byte priceExponent() {
        return buffer.getByte(offset + PRICE_EXPONENT_OFFSET);
    }

    /**
     * qtyExponent
     *
     * @return the value
     */
    public byte qtyExponent() {
        return buffer.getByte(offset + QTY_EXPONENT_OFFSET);
    }

    /**
     * bidPrice
     *
     * @return the value
     */
    public long bidPrice() {
        return Codec.getLongLE(buffer, offset + BID_PRICE_OFFSET);
    }

    /**
     * bidQty
     *
     * @return the value
     */
    public long bidQty() {
        return Codec.getLongLE(buffer, offset + BID_QTY_OFFSET);
    }

    /**
     * askPrice
     *
     * @return the value
     */
    public long askPrice() {
        return Codec.getLongLE(buffer, offset + ASK_PRICE_OFFSET);
    }

    /**
     * askQty
     *
     * @return the value
     */
    public long askQty() {
        return Codec.getLongLE(buffer, offset + ASK_QTY_OFFSET);
    }

    /**
     * Symbol Length
     *
     * @return the value
     */
    public short symbolSymbolLength() {
        return (short) (buffer.getByte(offset + SYMBOL_SYMBOL_LENGTH_OFFSET) & 0xFF);
    }

    /**
     * Symbol Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView symbolData() {
        return symbolDataView.wrap(buffer, offset + SYMBOL_DATA_OFFSET, symbolDataEnd - symbolDataStart);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("eventTime=").append(eventTime());
        builder.append(", bookUpdateId=").append(bookUpdateId());
        builder.append(", priceExponent=").append(priceExponent());
        builder.append(", qtyExponent=").append(qtyExponent());
        builder.append(", bidPrice=").append(bidPrice());
        builder.append(", bidQty=").append(bidQty());
        builder.append(", askPrice=").append(askPrice());
        builder.append(", askQty=").append(askQty());
        builder.append(", symbolSymbolLength=").append(symbolSymbolLength());
        builder.append(", symbolData=").append(symbolData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
