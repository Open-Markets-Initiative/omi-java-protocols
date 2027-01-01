package omi.flyweights.gpw.wse.orderbook.xdp.v6_8.messages.application;

import omi.flyweights.gpw.wse.orderbook.xdp.v6_8.enums.RetransmissionIndicator;
import omi.flyweights.gpw.wse.orderbook.xdp.v6_8.types.Codec;
import omi.flyweights.gpw.wse.orderbook.xdp.v6_8.types.Flyweight;
import omi.flyweights.gpw.wse.orderbook.xdp.v6_8.types.Message;
import omi.flyweights.gpw.wse.orderbook.xdp.v6_8.types.TextView;

/**
 * Represents the OrderBookRetransmissionDelimiterMessage message from the OrderBook protocol.
 *
 * <p>
 * The Orderbook retransmission delimiter message is set to clean then update the market sheet with the orders from previous days still remaining in the order book
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderBookRetransmissionDelimiterMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Book Retransmission Delimiter Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 0;

    /**
     * Where {@link #sourceSeqNum()} starts, from the message's start.
     */
    public static final int SOURCE_SEQ_NUM_OFFSET = 4;

    /**
     * Where {@link #applicationId()} starts, from the message's start.
     */
    public static final int APPLICATION_ID_OFFSET = 8;

    /**
     * Where {@link #instanceNum()} starts, from the message's start.
     */
    public static final int INSTANCE_NUM_OFFSET = 10;

    /**
     * Where {@link #retransmissionIndicator()} starts, from the message's start.
     */
    public static final int RETRANSMISSION_INDICATOR_OFFSET = 11;

    private final TextView applicationIdView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderBookRetransmissionDelimiterMessage() {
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
     * This field specifies the time when the Order Update is generated
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntBE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the value
     */
    public long sourceSeqNum() {
        return Codec.getIntBE(buffer, offset + SOURCE_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Code identifying the application where the orderbooks are retransmitted
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView applicationId() {
        return applicationIdView.wrap(buffer, offset + APPLICATION_ID_OFFSET);
    }

    /**
     * Code identifying the application where the orderbooks are retransmitted
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long applicationIdRaw() {
        return (Codec.getShortBE(buffer, offset + APPLICATION_ID_OFFSET) & 0xFFFFL);
    }

    /**
     * Indicates the number of trading units for which the orderbooks are rebroadcast
     *
     * @return the value
     */
    public short instanceNum() {
        return (short) (buffer.getByte(offset + INSTANCE_NUM_OFFSET) & 0xFF);
    }

    /**
     * Indicates the status of the retransmission for the instance of the trading engine
     *
     * @return the value, or null when the protocol declares none for {@link #retransmissionIndicatorRaw()}
     */
    public RetransmissionIndicator retransmissionIndicator() {
        return RetransmissionIndicator.get(retransmissionIndicatorRaw());
    }

    /**
     * Indicates the status of the retransmission for the instance of the trading engine
     *
     * @return the value as it was sent
     */
    public char retransmissionIndicatorRaw() {
        return (char) (buffer.getByte(offset + RETRANSMISSION_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTime=").append(sourceTime());
        builder.append(", sourceSeqNum=").append(sourceSeqNum());
        builder.append(", applicationId=").append(applicationId());
        builder.append(", instanceNum=").append(instanceNum());
        RetransmissionIndicator retransmissionIndicator = retransmissionIndicator();
        if (retransmissionIndicator == null) {
            builder.append(", retransmissionIndicator=").append(retransmissionIndicatorRaw());
        }
        else {
            builder.append(", retransmissionIndicator=").append(retransmissionIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
