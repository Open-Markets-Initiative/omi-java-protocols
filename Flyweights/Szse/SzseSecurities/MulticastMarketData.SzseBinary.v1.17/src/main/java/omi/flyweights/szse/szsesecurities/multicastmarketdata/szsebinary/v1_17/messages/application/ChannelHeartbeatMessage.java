package omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.messages.application;

import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Codec;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Flyweight;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Message;

/**
 * Represents the ChannelHeartbeatMessage message from the MulticastMarketData protocol.
 *
 * <p>
 * Sent on a market data channel every 3 seconds, carrying the sequence number of the last market data message on the channel.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ChannelHeartbeatMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Channel Heartbeat Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #channelNo()} starts, from the message's start.
     */
    public static final int CHANNEL_NO_OFFSET = 0;

    /**
     * Where {@link #applLastSeqNum()} starts, from the message's start.
     */
    public static final int APPL_LAST_SEQ_NUM_OFFSET = 2;

    /**
     * Where {@link #endOfChannel()} starts, from the message's start.
     */
    public static final int END_OF_CHANNEL_OFFSET = 10;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ChannelHeartbeatMessage() {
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
     * Channel code
     *
     * @return the value
     */
    public int channelNo() {
        return Codec.getShortBE(buffer, offset + CHANNEL_NO_OFFSET) & 0xFFFF;
    }

    /**
     * Sequence number of the last market data message
     *
     * @return the value
     */
    public long applLastSeqNum() {
        return Codec.getLongBE(buffer, offset + APPL_LAST_SEQ_NUM_OFFSET);
    }

    /**
     * Ending remark of channel
     *
     * @return the value
     */
    public int endOfChannel() {
        return Codec.getShortBE(buffer, offset + END_OF_CHANNEL_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("channelNo=").append(channelNo());
        builder.append(", applLastSeqNum=").append(applLastSeqNum());
        builder.append(", endOfChannel=").append(endOfChannel());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
