package omi.flyweights.txse.txseequities.bale.rake.v1_0.messages.application;

import omi.flyweights.txse.txseequities.bale.rake.v1_0.types.Codec;
import omi.flyweights.txse.txseequities.bale.rake.v1_0.types.Flyweight;
import omi.flyweights.txse.txseequities.bale.rake.v1_0.types.Message;

/**
 * Represents the TopOfBookMessage message from the Bale protocol.
 *
 * <p>
 * Current best bid and offer for a symbol. The BBO is the most aggressive price at which cumulative displayed liquidity reaches a round lot. Quantity is the total displayed shares at the BBO price combined with any displayed shares at more aggressive prices on that side. Price and quantity are zero when cumulative displayed liquidity does not reach a round lot. A TopOfBook is published whenever a depth change occurs at or inside the current BBO on the affected side. A TopOfBook may be published with values identical to the previous one if the net result for the BBO happens to be unchanged after a relevant quantity change. When an execution causes both Trade and TopOfBook messages, all Trade messages from that execution event are delivered before the TopOfBook that reflects the resulting depth change.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TopOfBookMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Top Of Book Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 8;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 10;

    /**
     * The decimal places of {@link #bidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_DECIMALS = 8;

    /**
     * Where {@link #bidQty()} starts, from the message's start.
     */
    public static final int BID_QTY_OFFSET = 18;

    /**
     * Where {@link #askPrice()} starts, from the message's start.
     */
    public static final int ASK_PRICE_OFFSET = 22;

    /**
     * The decimal places of {@link #askPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_DECIMALS = 8;

    /**
     * Where {@link #askQty()} starts, from the message's start.
     */
    public static final int ASK_QTY_OFFSET = 30;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TopOfBookMessage() {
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
     * Transaction time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Symbol identifier
     *
     * @return the value
     */
    public short symbolId() {
        return Codec.getShortLE(buffer, offset + SYMBOL_ID_OFFSET);
    }

    /**
     * Best bid price. Zero when cumulative displayed bid liquidity does not reach a round lot.
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_DECIMALS
     */
    public long bidPrice() {
        return Codec.getLongLE(buffer, offset + BID_PRICE_OFFSET);
    }

    /**
     * Total cumulative displayed quantity at the BBO bid price and all more aggressive bid prices. Zero when cumulative displayed bid liquidity does not reach a round lot. Capped at the maximum value of a 32-bit signed integer; when the cumulative displayed quantity reaches this cap, the field indicates at least that many shares rather than an exact count.
     *
     * @return the value
     */
    public int bidQty() {
        return Codec.getIntLE(buffer, offset + BID_QTY_OFFSET);
    }

    /**
     * Best ask price. Zero when cumulative displayed ask liquidity does not reach a round lot.
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_DECIMALS
     */
    public long askPrice() {
        return Codec.getLongLE(buffer, offset + ASK_PRICE_OFFSET);
    }

    /**
     * Total cumulative displayed quantity at the BBO ask price and all more aggressive ask prices. Zero when cumulative displayed ask liquidity does not reach a round lot. Capped at the maximum value of a 32-bit signed integer; when the cumulative displayed quantity reaches this cap, the field indicates at least that many shares rather than an exact count.
     *
     * @return the value
     */
    public int askQty() {
        return Codec.getIntLE(buffer, offset + ASK_QTY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", bidPrice=").append(bidPrice());
        builder.append(", bidQty=").append(bidQty());
        builder.append(", askPrice=").append(askPrice());
        builder.append(", askQty=").append(askQty());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
