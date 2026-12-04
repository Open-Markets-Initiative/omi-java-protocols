package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Message;

/**
 * Represents the NewQuoteMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Message sent by the client application to create a new quote. A new quote by the same user on the same SecurityCode and with the same ClientDataID cancels the previous one
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Quote Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #requestId()} starts, from the message's start.
     */
    public static final int REQUEST_ID_OFFSET = 0;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 4;

    /**
     * Where {@link #clientDataId()} starts, from the message's start.
     */
    public static final int CLIENT_DATA_ID_OFFSET = 8;

    /**
     * Where {@link #bidSize()} starts, from the message's start.
     */
    public static final int BID_SIZE_OFFSET = 10;

    /**
     * Where {@link #bidPx()} starts, from the message's start.
     */
    public static final int BID_PX_OFFSET = 14;

    /**
     * The decimal places of {@link #bidPx()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PX_DECIMALS = 6;

    /**
     * Where {@link #askSize()} starts, from the message's start.
     */
    public static final int ASK_SIZE_OFFSET = 22;

    /**
     * Where {@link #askPx()} starts, from the message's start.
     */
    public static final int ASK_PX_OFFSET = 26;

    /**
     * The decimal places of {@link #askPx()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PX_DECIMALS = 6;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewQuoteMessage() {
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
     * Request ID (for application feedback)
     *
     * @return the value
     */
    public long requestId() {
        return Codec.getIntLE(buffer, offset + REQUEST_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument (or Book) code
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Client Data ID (to be used as a shortcode in orders and quotes). Valid values: 1-65535 (in response messages, 0 means no ClientDataID used)
     *
     * @return the value
     */
    public int clientDataId() {
        return Codec.getShortLE(buffer, offset + CLIENT_DATA_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Buy volume
     *
     * @return the value
     */
    public long bidSize() {
        return Codec.getIntLE(buffer, offset + BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Buy price
     *
     * @return the raw integer, the value times ten to the power of BID_PX_DECIMALS
     */
    public long bidPx() {
        return Codec.getLongLE(buffer, offset + BID_PX_OFFSET);
    }

    /**
     * Sell volume
     *
     * @return the value
     */
    public long askSize() {
        return Codec.getIntLE(buffer, offset + ASK_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sell price
     *
     * @return the raw integer, the value times ten to the power of ASK_PX_DECIMALS
     */
    public long askPx() {
        return Codec.getLongLE(buffer, offset + ASK_PX_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestId=").append(requestId());
        builder.append(", securityCode=").append(securityCode());
        builder.append(", clientDataId=").append(clientDataId());
        builder.append(", bidSize=").append(bidSize());
        builder.append(", bidPx=").append(bidPx());
        builder.append(", askSize=").append(askSize());
        builder.append(", askPx=").append(askPx());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
