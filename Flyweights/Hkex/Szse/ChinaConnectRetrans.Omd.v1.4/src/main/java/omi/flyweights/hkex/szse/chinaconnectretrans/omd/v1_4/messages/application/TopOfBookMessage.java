package omi.flyweights.hkex.szse.chinaconnectretrans.omd.v1_4.messages.application;

import omi.flyweights.hkex.szse.chinaconnectretrans.omd.v1_4.types.Codec;
import omi.flyweights.hkex.szse.chinaconnectretrans.omd.v1_4.types.Flyweight;
import omi.flyweights.hkex.szse.chinaconnectretrans.omd.v1_4.types.Message;

/**
 * Represents the TopOfBookMessage message from the ChinaConnectRetrans protocol.
 *
 * <p>
 * The Top Of Book (TOB) message is generated when the top price level has been modified. TOB messages for different markets (SSE and SZSE) are sent via different channels.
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
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 0;

    /**
     * Where {@link #aggregateBidQuantity()} starts, from the message's start.
     */
    public static final int AGGREGATE_BID_QUANTITY_OFFSET = 4;

    /**
     * Where {@link #aggregateAskQuantity()} starts, from the message's start.
     */
    public static final int AGGREGATE_ASK_QUANTITY_OFFSET = 12;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #bidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_DECIMALS = 3;

    /**
     * Where {@link #askPrice()} starts, from the message's start.
     */
    public static final int ASK_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #askPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_DECIMALS = 3;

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
     * Uniquely identifies a security available for trading. 6 digit security codes with possible values 1 to 999999.
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Aggregated number of shares on the bid side. Provides Virtual Auction Volume during Call Auction period.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long aggregateBidQuantity() {
        return Codec.getLongLE(buffer, offset + AGGREGATE_BID_QUANTITY_OFFSET);
    }

    /**
     * Aggregated number of shares on the ask side. Provides Virtual Auction Volume during Call Auction period.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long aggregateAskQuantity() {
        return Codec.getLongLE(buffer, offset + AGGREGATE_ASK_QUANTITY_OFFSET);
    }

    /**
     * The bid price. Provides Virtual Auction Price during Call Auction period. 3 implied decimal places. 0 means N/A.
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_DECIMALS
     */
    public int bidPrice() {
        return Codec.getIntLE(buffer, offset + BID_PRICE_OFFSET);
    }

    /**
     * The ask price. Provides Virtual Auction Price during Call Auction period. 3 implied decimal places. 0 means N/A.
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_DECIMALS
     */
    public int askPrice() {
        return Codec.getIntLE(buffer, offset + ASK_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityCode=").append(securityCode());
        builder.append(", aggregateBidQuantity=").append(Long.toUnsignedString(aggregateBidQuantity()));
        builder.append(", aggregateAskQuantity=").append(Long.toUnsignedString(aggregateAskQuantity()));
        builder.append(", bidPrice=").append(bidPrice());
        builder.append(", askPrice=").append(askPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
