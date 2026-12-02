package omi.flyweights.aquis.aquisequities.realtime.amd.v2_4_2.messages.application;

import omi.flyweights.aquis.aquisequities.realtime.amd.v2_4_2.types.Codec;
import omi.flyweights.aquis.aquisequities.realtime.amd.v2_4_2.types.Flyweight;
import omi.flyweights.aquis.aquisequities.realtime.amd.v2_4_2.types.Message;

/**
 * Represents the MacUpdateMessage message from the RealTime protocol.
 *
 * <p>
 * During the MaC this message is used to publish the indicative price from the buy and sell order totals.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MacUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mac Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #indicativePrice()} starts, from the message's start.
     */
    public static final int INDICATIVE_PRICE_OFFSET = 2;

    /**
     * The decimal places of {@link #indicativePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int INDICATIVE_PRICE_DECIMALS = 5;

    /**
     * Where {@link #closingBuyQty()} starts, from the message's start.
     */
    public static final int CLOSING_BUY_QTY_OFFSET = 10;

    /**
     * Where {@link #closingSellQty()} starts, from the message's start.
     */
    public static final int CLOSING_SELL_QTY_OFFSET = 14;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 18;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MacUpdateMessage() {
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
     * Numeric identifier of the relevant security
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getShortLE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Indicative auction price
     *
     * @return the raw integer, the value times ten to the power of INDICATIVE_PRICE_DECIMALS
     */
    public long indicativePrice() {
        return Codec.getLongLE(buffer, offset + INDICATIVE_PRICE_OFFSET);
    }

    /**
     * Total order quantity on the buy side during the closing market
     *
     * @return the value
     */
    public long closingBuyQty() {
        return Codec.getIntLE(buffer, offset + CLOSING_BUY_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total order quantity on the sell side during the closing market
     *
     * @return the value
     */
    public long closingSellQty() {
        return Codec.getIntLE(buffer, offset + CLOSING_SELL_QTY_OFFSET) & 0xFFFFFFFFL;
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
        builder.append("securityId=").append(securityId());
        builder.append(", indicativePrice=").append(Long.toUnsignedString(indicativePrice()));
        builder.append(", closingBuyQty=").append(closingBuyQty());
        builder.append(", closingSellQty=").append(closingSellQty());
        builder.append(", timestamp=").append(timestamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
