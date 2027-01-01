package omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_5.messages.application;

import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_5.types.Codec;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_5.types.Flyweight;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_5.types.Message;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_5.types.TextView;

/**
 * Represents the GrResponseMessage message from the OrderEntry protocol.
 *
 * <p>
 * 2401 MS_GR_RESPONSE 124 I, carried in the MS_GR_RESPONSE structure
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class GrResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Gr Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 84;

    /**
     * Where {@link #boxId()} starts, from the message's start.
     */
    public static final int BOX_ID_OFFSET = 0;

    /**
     * Where {@link #brokerId()} starts, from the message's start.
     */
    public static final int BROKER_ID_OFFSET = 2;

    /**
     * Where {@link #ipAddress()} starts, from the message's start.
     */
    public static final int IP_ADDRESS_OFFSET = 8;

    /**
     * Where {@link #port()} starts, from the message's start.
     */
    public static final int PORT_OFFSET = 24;

    /**
     * Where {@link #sessionKey()} starts, from the message's start.
     */
    public static final int SESSION_KEY_OFFSET = 28;

    /**
     * Where {@link #cryptographicKey()} starts, from the message's start.
     */
    public static final int CRYPTOGRAPHIC_KEY_OFFSET = 36;

    /**
     * Where {@link #cryptographicIv()} starts, from the message's start.
     */
    public static final int CRYPTOGRAPHIC_IV_OFFSET = 68;

    private final TextView brokerIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView ipAddressView = new TextView(16, (byte) ' ', false, true);

    private final TextView sessionKeyView = new TextView(8, (byte) ' ', false, true);

    private final TextView cryptographicKeyView = new TextView(32, (byte) ' ', false, true);

    private final TextView cryptographicIvView = new TextView(16, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public GrResponseMessage() {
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
     * Exchange provided Box ID to be used for this connection
     *
     * @return the value
     */
    public short boxId() {
        return Codec.getShortBE(buffer, offset + BOX_ID_OFFSET);
    }

    /**
     * This field should contain the trading member ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView brokerId() {
        return brokerIdView.wrap(buffer, offset + BROKER_ID_OFFSET);
    }

    /**
     * This field should contain the trading member ID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long brokerIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + BROKER_ID_OFFSET);
    }

    /**
     * IP address assigned by exchange
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ipAddress() {
        return ipAddressView.wrap(buffer, offset + IP_ADDRESS_OFFSET);
    }

    /**
     * Port Number given by exchange Confidential Commodity Derivatives Trading System - Protocol for Non-Neat Front End
     *
     * @return the value
     */
    public int port() {
        return Codec.getIntBE(buffer, offset + PORT_OFFSET);
    }

    /**
     * Session key to be used for authentication
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sessionKey() {
        return sessionKeyView.wrap(buffer, offset + SESSION_KEY_OFFSET);
    }

    /**
     * Session key to be used for authentication
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sessionKeyRaw() {
        return Codec.getLongBE(buffer, offset + SESSION_KEY_OFFSET);
    }

    /**
     * Cryptographic key for both the encryption and decryption of all messages between member application and allocated Gateway Server
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cryptographicKey() {
        return cryptographicKeyView.wrap(buffer, offset + CRYPTOGRAPHIC_KEY_OFFSET);
    }

    /**
     * Cryptographic IV (Initialization Vector) for both the encryption and (Initialization decryption of all messages between member application and Vector) allocated Gateway Server
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cryptographicIv() {
        return cryptographicIvView.wrap(buffer, offset + CRYPTOGRAPHIC_IV_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("boxId=").append(boxId());
        builder.append(", brokerId=").append(brokerId());
        builder.append(", ipAddress=").append(ipAddress());
        builder.append(", port=").append(port());
        builder.append(", sessionKey=").append(sessionKey());
        builder.append(", cryptographicKey=").append(cryptographicKey());
        builder.append(", cryptographicIv=").append(cryptographicIv());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
