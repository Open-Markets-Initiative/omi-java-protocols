package omi.flyweights.bjse.bjsesecurities.tcpmarketdata.bjsebinary.v1_1.messages.application;

import omi.flyweights.bjse.bjsesecurities.tcpmarketdata.bjsebinary.v1_1.types.Codec;
import omi.flyweights.bjse.bjsesecurities.tcpmarketdata.bjsebinary.v1_1.types.Flyweight;
import omi.flyweights.bjse.bjsesecurities.tcpmarketdata.bjsebinary.v1_1.types.Message;
import omi.flyweights.bjse.bjsesecurities.tcpmarketdata.bjsebinary.v1_1.types.TextView;

/**
 * Represents the LogonMessage message from the TcpMarketData protocol.
 *
 * <p>
 * The first message the Vendor Supplied System sends to the market quotation gateway, which confirms a successful logon with a Logon of its own, so both sides transmit this message type.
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
     * Sender code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView senderCompId() {
        return senderCompIdView.wrap(buffer, offset + SENDER_COMP_ID_OFFSET);
    }

    /**
     * Receiver code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView targetCompId() {
        return targetCompIdView.wrap(buffer, offset + TARGET_COMP_ID_OFFSET);
    }

    /**
     * Heartbeat interval in seconds, provided to the gateway by the Vendor Supplied System at logon
     *
     * @return the value
     */
    public int heartBtInt() {
        return Codec.getIntBE(buffer, offset + HEART_BT_INT_OFFSET);
    }

    /**
     * Password
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView password() {
        return passwordView.wrap(buffer, offset + PASSWORD_OFFSET);
    }

    /**
     * Binary protocol version, in the form n.xy; the communication version of this specification is 1.00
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
