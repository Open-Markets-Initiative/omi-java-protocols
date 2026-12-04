package omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.messages.public_;

import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.enums.Resendstatus;
import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.enums.Resendtype;
import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.enums.RetransmissionMessageChannelno;
import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.types.Codec;
import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.types.Flyweight;
import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.types.Message;
import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.types.TextView;

/**
 * Represents the RetransmissionMessage message from the Mdgw protocol.
 *
 * <p>
 * The retransmission message is used to request market data on a channel that supports retransmission. For application messages that can be retransmitted (all types of tick-by-tick market data messages), if application messages are missing, the user can send a retransmission message upstream, which represents a retransmission request. The upstream handles retransmission requests in a "request–reply" manner: it returns the data to be retransmitted according to the start and end sequence numbers specified in the retransmission message, and after the retransmission is complete it returns a retransmission message reporting that the retransmission is complete; if the retransmission fails, it returns a retransmission message reporting that the retransmission failed. The upstream system supports retransmission of only one message gap at a time; when the upstream receives multiple retransmission requests, it returns a retransmission failure for the other request messages. For tick-by-tick market data, the channel code and the message record number can be used to determine whether messages have been lost. When the message record number received is &lt;= the largest message record number already received on this channel, the message has already been received and should be ignored. When the message record number received is &gt; the largest message record number already received +1 (for example, the largest message record number received is 100 and the new message record number is 102), messages have been lost, and the lost data should be recovered by sending a retransmission request.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RetransmissionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Retransmission Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #retransmissionMessageChannelno()} starts, from the message's start.
     */
    public static final int RETRANSMISSION_MESSAGE_CHANNELNO_OFFSET = 0;

    /**
     * Where {@link #resendtype()} starts, from the message's start.
     */
    public static final int RESENDTYPE_OFFSET = 2;

    /**
     * Where {@link #applbegseqnum()} starts, from the message's start.
     */
    public static final int APPLBEGSEQNUM_OFFSET = 3;

    /**
     * Where {@link #applendseqnum()} starts, from the message's start.
     */
    public static final int APPLENDSEQNUM_OFFSET = 11;

    /**
     * Where {@link #resendstatus()} starts, from the message's start.
     */
    public static final int RESENDSTATUS_OFFSET = 19;

    /**
     * Where {@link #rejecttext()} starts, from the message's start.
     */
    public static final int REJECTTEXT_OFFSET = 20;

    private final TextView rejecttextView = new TextView(32, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RetransmissionMessage() {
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
     * Channel number
     *
     * @return the value, or null when the protocol declares none for {@link #retransmissionMessageChannelnoRaw()}
     */
    public RetransmissionMessageChannelno retransmissionMessageChannelno() {
        return RetransmissionMessageChannelno.get(retransmissionMessageChannelnoRaw());
    }

    /**
     * Channel number
     *
     * @return the value as it was sent
     */
    public int retransmissionMessageChannelnoRaw() {
        return Codec.getShortBE(buffer, offset + RETRANSMISSION_MESSAGE_CHANNELNO_OFFSET) & 0xFFFF;
    }

    /**
     * Retransmission category
     *
     * @return the value, or null when the protocol declares none for {@link #resendtypeRaw()}
     */
    public Resendtype resendtype() {
        return Resendtype.get(resendtypeRaw());
    }

    /**
     * Retransmission category
     *
     * @return the value as it was sent
     */
    public short resendtypeRaw() {
        return (short) (buffer.getByte(offset + RESENDTYPE_OFFSET) & 0xFF);
    }

    /**
     * Retransmission start message record number. The value is greater than 0.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long applbegseqnum() {
        return Codec.getLongBE(buffer, offset + APPLBEGSEQNUM_OFFSET);
    }

    /**
     * Retransmission end message record number. When the value is 0, the exchange sets this field to the largest message record number published on this channel; in a reply, the value is the largest message record number actually transmitted.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long applendseqnum() {
        return Codec.getLongBE(buffer, offset + APPLENDSEQNUM_OFFSET);
    }

    /**
     * Valid only in retransmission reply messages.
     *
     * @return the value, or null when the protocol declares none for {@link #resendstatusRaw()}
     */
    public Resendstatus resendstatus() {
        return Resendstatus.get(resendstatusRaw());
    }

    /**
     * Valid only in retransmission reply messages.
     *
     * @return the value as it was sent
     */
    public short resendstatusRaw() {
        return (short) (buffer.getByte(offset + RESENDSTATUS_OFFSET) & 0xFF);
    }

    /**
     * Valid only in retransmission reply messages. Gives the reason the retransmission was rejected (if any).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rejecttext() {
        return rejecttextView.wrap(buffer, offset + REJECTTEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        RetransmissionMessageChannelno retransmissionMessageChannelno = retransmissionMessageChannelno();
        if (retransmissionMessageChannelno == null) {
            builder.append("retransmissionMessageChannelno=").append(retransmissionMessageChannelnoRaw());
        }
        else {
            builder.append("retransmissionMessageChannelno=").append(retransmissionMessageChannelno.name());
        }
        Resendtype resendtype = resendtype();
        if (resendtype == null) {
            builder.append(", resendtype=").append(resendtypeRaw());
        }
        else {
            builder.append(", resendtype=").append(resendtype.name());
        }
        builder.append(", applbegseqnum=").append(Long.toUnsignedString(applbegseqnum()));
        builder.append(", applendseqnum=").append(Long.toUnsignedString(applendseqnum()));
        Resendstatus resendstatus = resendstatus();
        if (resendstatus == null) {
            builder.append(", resendstatus=").append(resendstatusRaw());
        }
        else {
            builder.append(", resendstatus=").append(resendstatus.name());
        }
        builder.append(", rejecttext=").append(rejecttext());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
