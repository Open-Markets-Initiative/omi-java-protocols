package omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_4.messages.application;

import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_4.types.Codec;
import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_4.types.Flyweight;
import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_4.types.Message;

/**
 * Represents the BcastFailoverContMsgMessage message from the OrderEntry protocol.
 *
 * <p>
 * 29024 MS_BCAST_CONT_MESSAGE 244 B/I, carried in the MS_BCAST_CONT_MESSAGE structure
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BcastFailoverContMsgMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bcast Failover Cont Msg Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 204;

    /**
     * Where {@link #streamNumber()} starts, from the message's start.
     */
    public static final int STREAM_NUMBER_OFFSET = 0;

    /**
     * Where {@link #status()} starts, from the message's start.
     */
    public static final int STATUS_OFFSET = 2;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BcastFailoverContMsgMessage() {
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
     * 0 – All streams are impacted or impacted stream number (eg 1, 2, 3, 4…)
     *
     * @return the value
     */
    public short streamNumber() {
        return Codec.getShortBE(buffer, offset + STREAM_NUMBER_OFFSET);
    }

    /**
     * 1 – Start of outage 0 – End of outage
     *
     * @return the value
     */
    public short status() {
        return Codec.getShortBE(buffer, offset + STATUS_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("streamNumber=").append(streamNumber());
        builder.append(", status=").append(status());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
