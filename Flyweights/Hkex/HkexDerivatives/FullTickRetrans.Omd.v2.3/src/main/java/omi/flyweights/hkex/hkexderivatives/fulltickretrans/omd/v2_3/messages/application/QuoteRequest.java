package omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_3.messages.application;

import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_3.enums.BidAskFlag;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_3.types.Codec;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_3.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_3.types.Message;

/**
 * Represents the QuoteRequest message from the FullTickRetrans protocol.
 *
 * <p>
 * The Quote Request message is generated whenever market participants request a new quotation
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #orderbookId()} starts, from the message's start.
     */
    public static final int ORDERBOOK_ID_OFFSET = 0;

    /**
     * Where {@link #quoteQuantity()} starts, from the message's start.
     */
    public static final int QUOTE_QUANTITY_OFFSET = 4;

    /**
     * Where {@link #bidAskFlag()} starts, from the message's start.
     */
    public static final int BID_ASK_FLAG_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteRequest() {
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
     * Uniquely identifies an instrument available for trading
     *
     * @return the value
     */
    public long orderbookId() {
        return Codec.getIntLE(buffer, offset + ORDERBOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quantity
     *
     * @return the value
     */
    public int quoteQuantity() {
        return Codec.getIntLE(buffer, offset + QUOTE_QUANTITY_OFFSET);
    }

    /**
     * Indicates if the quote request is for a Bid or Ask or both
     *
     * @return the value, or null when the protocol declares none for {@link #bidAskFlagRaw()}
     */
    public BidAskFlag bidAskFlag() {
        return BidAskFlag.get(bidAskFlagRaw());
    }

    /**
     * Indicates if the quote request is for a Bid or Ask or both
     *
     * @return the value as it was sent
     */
    public short bidAskFlagRaw() {
        return (short) (buffer.getByte(offset + BID_ASK_FLAG_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderbookId=").append(orderbookId());
        builder.append(", quoteQuantity=").append(quoteQuantity());
        BidAskFlag bidAskFlag = bidAskFlag();
        if (bidAskFlag == null) {
            builder.append(", bidAskFlag=").append(bidAskFlagRaw());
        }
        else {
            builder.append(", bidAskFlag=").append(bidAskFlag.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
