package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.messages.application;

import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums.MissedMessageRequestAckResponseType;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.types.Flyweight;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.types.Message;

/**
 * Represents the MissedMessageRequestAckMessage message from the NativeTradingGatewayRecovery protocol.
 *
 * <p>
 * Allows the server to acknowledge a client's Missed Message Request.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MissedMessageRequestAckMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Missed Message Request Ack Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #missedMessageRequestAckResponseType()} starts, from the message's start.
     */
    public static final int MISSED_MESSAGE_REQUEST_ACK_RESPONSE_TYPE_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MissedMessageRequestAckMessage() {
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
     * Missed Message Request Ack Response Type
     *
     * @return the value, or null when the protocol declares none for {@link #missedMessageRequestAckResponseTypeRaw()}
     */
    public MissedMessageRequestAckResponseType missedMessageRequestAckResponseType() {
        return MissedMessageRequestAckResponseType.get(missedMessageRequestAckResponseTypeRaw());
    }

    /**
     * Missed Message Request Ack Response Type
     *
     * @return the value as it was sent
     */
    public short missedMessageRequestAckResponseTypeRaw() {
        return (short) (buffer.getByte(offset + MISSED_MESSAGE_REQUEST_ACK_RESPONSE_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MissedMessageRequestAckResponseType missedMessageRequestAckResponseType = missedMessageRequestAckResponseType();
        if (missedMessageRequestAckResponseType == null) {
            builder.append("missedMessageRequestAckResponseType=").append(missedMessageRequestAckResponseTypeRaw());
        }
        else {
            builder.append("missedMessageRequestAckResponseType=").append(missedMessageRequestAckResponseType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
