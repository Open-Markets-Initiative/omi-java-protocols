package omi.flyweights.eurex.t7.xti.fbe.v10_0.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v10_0.enums.MarketId;
import omi.flyweights.eurex.t7.xti.fbe.v10_0.enums.TradSesMode;
import omi.flyweights.eurex.t7.xti.fbe.v10_0.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v10_0.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v10_0.types.Message;
import omi.flyweights.eurex.t7.xti.fbe.v10_0.types.TextView;

/**
 * Represents the LogonResponse message from the Xti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogonResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logon Response";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 90;

    /**
     * Where {@link #requestTime()} starts, from the message's start.
     */
    public static final int REQUEST_TIME_OFFSET = 2;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 10;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 18;

    /**
     * Where {@link #throttleTimeInterval()} starts, from the message's start.
     */
    public static final int THROTTLE_TIME_INTERVAL_OFFSET = 26;

    /**
     * Where {@link #throttleNoMsgs()} starts, from the message's start.
     */
    public static final int THROTTLE_NO_MSGS_OFFSET = 34;

    /**
     * Where {@link #throttleDisconnectLimit()} starts, from the message's start.
     */
    public static final int THROTTLE_DISCONNECT_LIMIT_OFFSET = 38;

    /**
     * Where {@link #heartBtInt()} starts, from the message's start.
     */
    public static final int HEART_BT_INT_OFFSET = 42;

    /**
     * Where {@link #sessionInstanceId()} starts, from the message's start.
     */
    public static final int SESSION_INSTANCE_ID_OFFSET = 46;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 50;

    /**
     * Where {@link #tradSesMode()} starts, from the message's start.
     */
    public static final int TRAD_SES_MODE_OFFSET = 52;

    /**
     * Where {@link #defaultCstmApplVerId()} starts, from the message's start.
     */
    public static final int DEFAULT_CSTM_APPL_VER_ID_OFFSET = 53;

    /**
     * Where {@link #defaultCstmApplVerSubId()} starts, from the message's start.
     */
    public static final int DEFAULT_CSTM_APPL_VER_SUB_ID_OFFSET = 83;

    private final TextView defaultCstmApplVerIdView = new TextView(30, (byte) '\u0000', false, true);

    private final TextView defaultCstmApplVerSubIdView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogonResponse() {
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
     * Request Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIME_OFFSET);
    }

    /**
     * Sending Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * Msg Seq Num
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Throttle Time Interval
     *
     * @return the value
     */
    public long throttleTimeInterval() {
        return Codec.getLongLE(buffer, offset + THROTTLE_TIME_INTERVAL_OFFSET);
    }

    /**
     * Throttle No Msgs
     *
     * @return the value
     */
    public long throttleNoMsgs() {
        return Codec.getIntLE(buffer, offset + THROTTLE_NO_MSGS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Throttle Disconnect Limit
     *
     * @return the value
     */
    public long throttleDisconnectLimit() {
        return Codec.getIntLE(buffer, offset + THROTTLE_DISCONNECT_LIMIT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Heart Bt Int
     *
     * @return the value
     */
    public long heartBtInt() {
        return Codec.getIntLE(buffer, offset + HEART_BT_INT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Session Instance Id
     *
     * @return the value
     */
    public long sessionInstanceId() {
        return Codec.getIntLE(buffer, offset + SESSION_INSTANCE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Market Id
     *
     * @return the value, or null when the protocol declares none for {@link #marketIdRaw()}
     */
    public MarketId marketId() {
        return MarketId.get(marketIdRaw());
    }

    /**
     * Market Id
     *
     * @return the value as it was sent
     */
    public int marketIdRaw() {
        return Codec.getShortLE(buffer, offset + MARKET_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Trad Ses Mode
     *
     * @return the value, or null when the protocol declares none for {@link #tradSesModeRaw()}
     */
    public TradSesMode tradSesMode() {
        return TradSesMode.get(tradSesModeRaw());
    }

    /**
     * Trad Ses Mode
     *
     * @return the value as it was sent
     */
    public short tradSesModeRaw() {
        return (short) (buffer.getByte(offset + TRAD_SES_MODE_OFFSET) & 0xFF);
    }

    /**
     * Default Cstm Appl Ver Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView defaultCstmApplVerId() {
        return defaultCstmApplVerIdView.wrap(buffer, offset + DEFAULT_CSTM_APPL_VER_ID_OFFSET);
    }

    /**
     * Default Cstm Appl Ver Sub Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView defaultCstmApplVerSubId() {
        return defaultCstmApplVerSubIdView.wrap(buffer, offset + DEFAULT_CSTM_APPL_VER_SUB_ID_OFFSET);
    }

    /**
     * Default Cstm Appl Ver Sub Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long defaultCstmApplVerSubIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + DEFAULT_CSTM_APPL_VER_SUB_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestTime=").append(requestTime());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", throttleTimeInterval=").append(throttleTimeInterval());
        builder.append(", throttleNoMsgs=").append(throttleNoMsgs());
        builder.append(", throttleDisconnectLimit=").append(throttleDisconnectLimit());
        builder.append(", heartBtInt=").append(heartBtInt());
        builder.append(", sessionInstanceId=").append(sessionInstanceId());
        MarketId marketId = marketId();
        if (marketId == null) {
            builder.append(", marketId=").append(marketIdRaw());
        }
        else {
            builder.append(", marketId=").append(marketId.name());
        }
        TradSesMode tradSesMode = tradSesMode();
        if (tradSesMode == null) {
            builder.append(", tradSesMode=").append(tradSesModeRaw());
        }
        else {
            builder.append(", tradSesMode=").append(tradSesMode.name());
        }
        builder.append(", defaultCstmApplVerId=").append(defaultCstmApplVerId());
        builder.append(", defaultCstmApplVerSubId=").append(defaultCstmApplVerSubId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
