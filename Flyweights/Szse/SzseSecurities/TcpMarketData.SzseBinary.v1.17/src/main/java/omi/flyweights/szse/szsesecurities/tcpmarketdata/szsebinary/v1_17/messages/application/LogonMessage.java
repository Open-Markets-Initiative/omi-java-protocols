package omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application;

import omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.types.Codec;
import omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.types.Flyweight;
import omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.types.Message;
import omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.types.TextView;

/**
 * Represents the LogonMessage message from the TcpMarketData protocol.
 *
 * <p>
 * Logon message is the first message sent out to Market Data GateWay by Vendor Supplied System. Vendor Supplied System sets up a connection with Market Data GateWay through a logon message, and Market Data GateWay confirms the logon success through a logon message of its own, so both sides transmit this message type.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogonMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logon Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 92;

    /**
     * Where {@link #senderCompId()} starts, from the message's start.
     */
    public static final int SENDER_COMP_ID_OFFSET = 0;

    /**
     * Where {@link #targetCompId()} starts, from the message's start.
     */
    public static final int TARGET_COMP_ID_OFFSET = 20;

    /**
     * Where {@link #heartBtInt()} starts, from the message's start.
     */
    public static final int HEART_BT_INT_OFFSET = 40;

    /**
     * Where {@link #password()} starts, from the message's start.
     */
    public static final int PASSWORD_OFFSET = 44;

    /**
     * Where {@link #defaultApplVerId()} starts, from the message's start.
     */
    public static final int DEFAULT_APPL_VER_ID_OFFSET = 60;

    private final TextView senderCompIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView targetCompIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView passwordView = new TextView(16, (byte) ' ', false, true);

    private final TextView defaultApplVerIdView = new TextView(32, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogonMessage() {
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
     * ID number of the sender
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView senderCompId() {
        return senderCompIdView.wrap(buffer, offset + SENDER_COMP_ID_OFFSET);
    }

    /**
     * ID number of the receiver
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView targetCompId() {
        return targetCompIdView.wrap(buffer, offset + TARGET_COMP_ID_OFFSET);
    }

    /**
     * Interval of heartbeats, in seconds, provided to Market Data GateWay by Vendor Supplied System upon a logon
     *
     * @return the value
     */
    public int heartBtInt() {
        return Codec.getIntBE(buffer, offset + HEART_BT_INT_OFFSET);
    }

    /**
     * Pass word
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView password() {
        return passwordView.wrap(buffer, offset + PASSWORD_OFFSET);
    }

    /**
     * Binary protocol version, in the form n.xy; the communication version of this specification is 1.02
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView defaultApplVerId() {
        return defaultApplVerIdView.wrap(buffer, offset + DEFAULT_APPL_VER_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("senderCompId=").append(senderCompId());
        builder.append(", targetCompId=").append(targetCompId());
        builder.append(", heartBtInt=").append(heartBtInt());
        builder.append(", password=").append(password());
        builder.append(", defaultApplVerId=").append(defaultApplVerId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
