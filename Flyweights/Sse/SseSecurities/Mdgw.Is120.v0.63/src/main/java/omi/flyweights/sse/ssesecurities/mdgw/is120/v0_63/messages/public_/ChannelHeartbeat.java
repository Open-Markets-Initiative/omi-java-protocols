package omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.messages.public_;

import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.enums.ChannelHeartbeatChannelno;
import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.enums.ChannelHeartbeatSecuritytype;
import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.enums.Endofchannel;
import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.types.Codec;
import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.types.Flyweight;
import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.types.Message;

/**
 * Represents the ChannelHeartbeat message from the Mdgw protocol.
 *
 * <p>
 * Tick-by-tick market data supports sending a heartbeat every 3 seconds during idle periods of data sending. If data sending stays busy, the channel heartbeat interval can exceed 3s.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ChannelHeartbeat extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Channel Heartbeat";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #channelHeartbeatSecuritytype()} starts, from the message's start.
     */
    public static final int CHANNEL_HEARTBEAT_SECURITYTYPE_OFFSET = 0;

    /**
     * Where {@link #channelHeartbeatChannelno()} starts, from the message's start.
     */
    public static final int CHANNEL_HEARTBEAT_CHANNELNO_OFFSET = 1;

    /**
     * Where {@link #appllastseqnum()} starts, from the message's start.
     */
    public static final int APPLLASTSEQNUM_OFFSET = 3;

    /**
     * Where {@link #endofchannel()} starts, from the message's start.
     */
    public static final int ENDOFCHANNEL_OFFSET = 11;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ChannelHeartbeat() {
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
     * Security type
     *
     * @return the value, or null when the protocol declares none for {@link #channelHeartbeatSecuritytypeRaw()}
     */
    public ChannelHeartbeatSecuritytype channelHeartbeatSecuritytype() {
        return ChannelHeartbeatSecuritytype.get(channelHeartbeatSecuritytypeRaw());
    }

    /**
     * Security type
     *
     * @return the value as it was sent
     */
    public short channelHeartbeatSecuritytypeRaw() {
        return (short) (buffer.getByte(offset + CHANNEL_HEARTBEAT_SECURITYTYPE_OFFSET) & 0xFF);
    }

    /**
     * Channel number
     *
     * @return the value, or null when the protocol declares none for {@link #channelHeartbeatChannelnoRaw()}
     */
    public ChannelHeartbeatChannelno channelHeartbeatChannelno() {
        return ChannelHeartbeatChannelno.get(channelHeartbeatChannelnoRaw());
    }

    /**
     * Channel number
     *
     * @return the value as it was sent
     */
    public int channelHeartbeatChannelnoRaw() {
        return Codec.getShortBE(buffer, offset + CHANNEL_HEARTBEAT_CHANNELNO_OFFSET) & 0xFFFF;
    }

    /**
     * Largest message record number published on this channel
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long appllastseqnum() {
        return Codec.getLongBE(buffer, offset + APPLLASTSEQNUM_OFFSET);
    }

    /**
     * Channel end flag
     *
     * @return the value, or null when the protocol declares none for {@link #endofchannelRaw()}
     */
    public Endofchannel endofchannel() {
        return Endofchannel.get(endofchannelRaw());
    }

    /**
     * Channel end flag
     *
     * @return the value as it was sent
     */
    public char endofchannelRaw() {
        return (char) (buffer.getByte(offset + ENDOFCHANNEL_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        ChannelHeartbeatSecuritytype channelHeartbeatSecuritytype = channelHeartbeatSecuritytype();
        if (channelHeartbeatSecuritytype == null) {
            builder.append("channelHeartbeatSecuritytype=").append(channelHeartbeatSecuritytypeRaw());
        }
        else {
            builder.append("channelHeartbeatSecuritytype=").append(channelHeartbeatSecuritytype.name());
        }
        ChannelHeartbeatChannelno channelHeartbeatChannelno = channelHeartbeatChannelno();
        if (channelHeartbeatChannelno == null) {
            builder.append(", channelHeartbeatChannelno=").append(channelHeartbeatChannelnoRaw());
        }
        else {
            builder.append(", channelHeartbeatChannelno=").append(channelHeartbeatChannelno.name());
        }
        builder.append(", appllastseqnum=").append(Long.toUnsignedString(appllastseqnum()));
        Endofchannel endofchannel = endofchannel();
        if (endofchannel == null) {
            builder.append(", endofchannel=").append(endofchannelRaw());
        }
        else {
            builder.append(", endofchannel=").append(endofchannel.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
