package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application;

import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Codec;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Flyweight;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Message;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.TextView;

/**
 * Represents the OrderbookRetransmissionDelimiterMessage message from the MarketData protocol.
 *
 * <p>
 * An Orderbook Retransmission Delimiter message delimits the retransmission of a market sheet, so that the order book is cleaned before the orders that follow are applied.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderbookRetransmissionDelimiterMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Orderbook Retransmission Delimiter Message";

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
     * Where {@link #tradingEngineId()} starts, from the message's start.
     */
    public static final int TRADING_ENGINE_ID_OFFSET = 8;

    /**
     * Where {@link #instanceId()} starts, from the message's start.
     */
    public static final int INSTANCE_ID_OFFSET = 10;

    /**
     * Where {@link #retransmissionIndicator()} starts, from the message's start.
     */
    public static final int RETRANSMISSION_INDICATOR_OFFSET = 11;

    private final TextView tradingEngineIdView = new TextView(2, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderbookRetransmissionDelimiterMessage() {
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
     * This field specifies the message generation time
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
     * Code identifying the trading engine
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingEngineId() {
        return tradingEngineIdView.wrap(buffer, offset + TRADING_ENGINE_ID_OFFSET);
    }

    /**
     * Code identifying the trading engine
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingEngineIdRaw() {
        return (Codec.getShortBE(buffer, offset + TRADING_ENGINE_ID_OFFSET) & 0xFFFFL);
    }

    /**
     * Indicates the number of instances for a given trading engine rebroadcasting orderbooks
     *
     * @return the value
     */
    public short instanceId() {
        return (short) (buffer.getByte(offset + INSTANCE_ID_OFFSET) & 0xFF);
    }

    /**
     * Indicates the status of the retransmission for the instance of the trading engine: 'B' Beginning of the retransmission 'E' End of the retransmission
     *
     * @return the character
     */
    public char retransmissionIndicator() {
        return (char) (buffer.getByte(offset + RETRANSMISSION_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTime=").append(sourceTime());
        builder.append(", sourceSeqNum=").append(sourceSeqNum());
        builder.append(", tradingEngineId=").append(tradingEngineId());
        builder.append(", instanceId=").append(instanceId());
        builder.append(", retransmissionIndicator=").append(retransmissionIndicator());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
