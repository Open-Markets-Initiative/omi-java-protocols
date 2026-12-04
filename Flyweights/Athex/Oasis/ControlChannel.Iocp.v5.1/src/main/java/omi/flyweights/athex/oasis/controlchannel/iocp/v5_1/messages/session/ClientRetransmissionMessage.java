package omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.messages.session;

import omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.enums.Itype;
import omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.enums.Rcateg;
import omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.enums.State;
import omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.types.Codec;
import omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.types.Flyweight;
import omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.types.Message;

/**
 * Represents the ClientRetransmissionMessage message from the ControlChannel protocol.
 *
 * <p>
 * Sent by a client to begin, or to stop and purge, a retransmission
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ClientRetransmissionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Client Retransmission Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 19;

    /**
     * Where {@link #snum()} starts, from the message's start.
     */
    public static final int SNUM_OFFSET = 0;

    /**
     * Where {@link #state()} starts, from the message's start.
     */
    public static final int STATE_OFFSET = 4;

    /**
     * Where {@link #rid()} starts, from the message's start.
     */
    public static final int RID_OFFSET = 5;

    /**
     * Where {@link #itype()} starts, from the message's start.
     */
    public static final int ITYPE_OFFSET = 9;

    /**
     * Where {@link #rcateg()} starts, from the message's start.
     */
    public static final int RCATEG_OFFSET = 10;

    /**
     * Where {@link #rrangeb()} starts, from the message's start.
     */
    public static final int RRANGEB_OFFSET = 11;

    /**
     * Where {@link #rrangee()} starts, from the message's start.
     */
    public static final int RRANGEE_OFFSET = 15;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ClientRetransmissionMessage() {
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
     * Packet's Serial number, for future use
     *
     * @return the value
     */
    public int snum() {
        return Codec.getIntLE(buffer, offset + SNUM_OFFSET);
    }

    /**
     * Transmission or retransmission state
     *
     * @return the value, or null when the protocol declares none for {@link #stateRaw()}
     */
    public State state() {
        return State.get(stateRaw());
    }

    /**
     * Transmission or retransmission state
     *
     * @return the value as it was sent
     */
    public char stateRaw() {
        return (char) (buffer.getByte(offset + STATE_OFFSET) & 0xFF);
    }

    /**
     * Retransmission ID
     *
     * @return the value
     */
    public int rid() {
        return Codec.getIntLE(buffer, offset + RID_OFFSET);
    }

    /**
     * Instrument type to retransmit: all real time data feed for a time-sensitive account, Other feeds for a relaxed one
     *
     * @return the value, or null when the protocol declares none for {@link #itypeRaw()}
     */
    public Itype itype() {
        return Itype.get(itypeRaw());
    }

    /**
     * Instrument type to retransmit: all real time data feed for a time-sensitive account, Other feeds for a relaxed one
     *
     * @return the value as it was sent
     */
    public char itypeRaw() {
        return (char) (buffer.getByte(offset + ITYPE_OFFSET) & 0xFF);
    }

    /**
     * Retransmission category
     *
     * @return the value, or null when the protocol declares none for {@link #rcategRaw()}
     */
    public Rcateg rcateg() {
        return Rcateg.get(rcategRaw());
    }

    /**
     * Retransmission category
     *
     * @return the value as it was sent
     */
    public char rcategRaw() {
        return (char) (buffer.getByte(offset + RCATEG_OFFSET) & 0xFF);
    }

    /**
     * The beginning of the retransmission range: 0 or less starts from the beginning
     *
     * @return the value
     */
    public int rrangeb() {
        return Codec.getIntLE(buffer, offset + RRANGEB_OFFSET);
    }

    /**
     * The ending of the retransmission range: 0 or less retransmits to the end of the client's list
     *
     * @return the value
     */
    public int rrangee() {
        return Codec.getIntLE(buffer, offset + RRANGEE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("snum=").append(snum());
        State state = state();
        if (state == null) {
            builder.append(", state=").append(stateRaw());
        }
        else {
            builder.append(", state=").append(state.name());
        }
        builder.append(", rid=").append(rid());
        Itype itype = itype();
        if (itype == null) {
            builder.append(", itype=").append(itypeRaw());
        }
        else {
            builder.append(", itype=").append(itype.name());
        }
        Rcateg rcateg = rcateg();
        if (rcateg == null) {
            builder.append(", rcateg=").append(rcategRaw());
        }
        else {
            builder.append(", rcateg=").append(rcateg.name());
        }
        builder.append(", rrangeb=").append(rrangeb());
        builder.append(", rrangee=").append(rrangee());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
