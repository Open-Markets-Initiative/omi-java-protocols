package omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.messages.session;

import omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.enums.Notifid;
import omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.enums.Notiftype;
import omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.types.Codec;
import omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.types.Flyweight;
import omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.types.Message;

/**
 * Represents the ServerGeneralNotificationMessage message from the ControlChannel protocol.
 *
 * <p>
 * Sent by the Iocp when a systemic or transaction notification occurs
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ServerGeneralNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Server General Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 11;

    /**
     * Where {@link #snum()} starts, from the message's start.
     */
    public static final int SNUM_OFFSET = 0;

    /**
     * Where {@link #notiftype()} starts, from the message's start.
     */
    public static final int NOTIFTYPE_OFFSET = 4;

    /**
     * Where {@link #notifid()} starts, from the message's start.
     */
    public static final int NOTIFID_OFFSET = 5;

    /**
     * Where {@link #retrid()} starts, from the message's start.
     */
    public static final int RETRID_OFFSET = 7;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ServerGeneralNotificationMessage() {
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
     * The notification type
     *
     * @return the value, or null when the protocol declares none for {@link #notiftypeRaw()}
     */
    public Notiftype notiftype() {
        return Notiftype.get(notiftypeRaw());
    }

    /**
     * The notification type
     *
     * @return the value as it was sent
     */
    public char notiftypeRaw() {
        return (char) (buffer.getByte(offset + NOTIFTYPE_OFFSET) & 0xFF);
    }

    /**
     * The notification ID
     *
     * @return the value, or null when the protocol declares none for {@link #notifidRaw()}
     */
    public Notifid notifid() {
        return Notifid.get(notifidRaw());
    }

    /**
     * The notification ID
     *
     * @return the value as it was sent
     */
    public short notifidRaw() {
        return Codec.getShortLE(buffer, offset + NOTIFID_OFFSET);
    }

    /**
     * The retransmission ID if notifID is 6, otherwise -1
     *
     * @return the value
     */
    public int retrid() {
        return Codec.getIntLE(buffer, offset + RETRID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("snum=").append(snum());
        Notiftype notiftype = notiftype();
        if (notiftype == null) {
            builder.append(", notiftype=").append(notiftypeRaw());
        }
        else {
            builder.append(", notiftype=").append(notiftype.name());
        }
        Notifid notifid = notifid();
        if (notifid == null) {
            builder.append(", notifid=").append(notifidRaw());
        }
        else {
            builder.append(", notifid=").append(notifid.name());
        }
        builder.append(", retrid=").append(retrid());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
