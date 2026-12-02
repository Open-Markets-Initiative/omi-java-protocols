package omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.messages.application;

import omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.types.Codec;
import omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.types.Flyweight;
import omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.types.Message;

/**
 * Represents the QuoteAddReplaceMessage message from the RealTime protocol.
 *
 * <p>
 * The Quote Add/Replace message is published when a quote is available for a particular security.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteAddReplaceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Add Replace Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 0;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 2;

    /**
     * Where {@link #bidQuantity()} starts, from the message's start.
     */
    public static final int BID_QUANTITY_OFFSET = 4;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #bidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_DECIMALS = 5;

    /**
     * Where {@link #offerQuantity()} starts, from the message's start.
     */
    public static final int OFFER_QUANTITY_OFFSET = 16;

    /**
     * Where {@link #offerPrice()} starts, from the message's start.
     */
    public static final int OFFER_PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #offerPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_PRICE_DECIMALS = 5;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 28;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteAddReplaceMessage() {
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
     * Numeric identifier of the market maker quoting
     *
     * @return the value
     */
    public int traderId() {
        return Codec.getShortLE(buffer, offset + TRADER_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Numeric identifier of the relevant security
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getShortLE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Number of available bid shares
     *
     * @return the value
     */
    public long bidQuantity() {
        return Codec.getIntLE(buffer, offset + BID_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The price of the bid shares
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_DECIMALS
     */
    public long bidPrice() {
        return Codec.getLongLE(buffer, offset + BID_PRICE_OFFSET);
    }

    /**
     * Number of available offer shares
     *
     * @return the value
     */
    public long offerQuantity() {
        return Codec.getIntLE(buffer, offset + OFFER_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The price of the offer shares
     *
     * @return the raw integer, the value times ten to the power of OFFER_PRICE_DECIMALS
     */
    public long offerPrice() {
        return Codec.getLongLE(buffer, offset + OFFER_PRICE_OFFSET);
    }

    /**
     * Timestamp of this market data event
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("traderId=").append(traderId());
        builder.append(", securityId=").append(securityId());
        builder.append(", bidQuantity=").append(bidQuantity());
        builder.append(", bidPrice=").append(Long.toUnsignedString(bidPrice()));
        builder.append(", offerQuantity=").append(offerQuantity());
        builder.append(", offerPrice=").append(Long.toUnsignedString(offerPrice()));
        builder.append(", timestamp=").append(timestamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
