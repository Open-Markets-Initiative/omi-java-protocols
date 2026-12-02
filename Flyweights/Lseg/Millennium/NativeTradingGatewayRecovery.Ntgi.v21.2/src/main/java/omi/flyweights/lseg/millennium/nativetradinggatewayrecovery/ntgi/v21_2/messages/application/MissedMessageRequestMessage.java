package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.messages.application;

import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums.AppId;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.types.Codec;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.types.Flyweight;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.types.Message;

/**
 * Represents the MissedMessageRequestMessage message from the NativeTradingGatewayRecovery protocol.
 *
 * <p>
 * Allows the client to subscribe to missed messages through the Recovery Channel.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MissedMessageRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Missed Message Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 5;

    /**
     * Where {@link #appId()} starts, from the message's start.
     */
    public static final int APP_ID_OFFSET = 0;

    /**
     * Where {@link #lastMsgSeqNum()} starts, from the message's start.
     */
    public static final int LAST_MSG_SEQ_NUM_OFFSET = 1;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MissedMessageRequestMessage() {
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
     * App ID this message relates to.
     *
     * @return the value, or null when the protocol declares none for {@link #appIdRaw()}
     */
    public AppId appId() {
        return AppId.get(appIdRaw());
    }

    /**
     * App ID this message relates to.
     *
     * @return the value as it was sent
     */
    public short appIdRaw() {
        return (short) (buffer.getByte(offset + APP_ID_OFFSET) & 0xFF);
    }

    /**
     * Last received Sequence No.
     *
     * @return the value
     */
    public int lastMsgSeqNum() {
        return Codec.getIntLE(buffer, offset + LAST_MSG_SEQ_NUM_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        AppId appId = appId();
        if (appId == null) {
            builder.append("appId=").append(appIdRaw());
        }
        else {
            builder.append("appId=").append(appId.name());
        }
        builder.append(", lastMsgSeqNum=").append(lastMsgSeqNum());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
