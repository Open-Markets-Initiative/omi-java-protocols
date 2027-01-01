package omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application;

import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.types.Codec;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.types.Flyweight;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.types.Message;

/**
 * Represents the SecureBoxRegistrationRequestMessage message from the OrderEntry protocol.
 *
 * <p>
 * Sent as SECURE_BOX_REGISTRATION_REQUE
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecureBoxRegistrationRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Secure Box Registration Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * Where {@link #boxId()} starts, from the message's start.
     */
    public static final int BOX_ID_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecureBoxRegistrationRequestMessage() {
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
     * Exchange provided Box ID to be used for this connection 165 SECURE_BOX_REGISTRATION_RESPONSE Exchange provided Box ID to be used for this connection 166 Exchange provided Box ID used for this connection Exchange provided Box ID used for this connection 170
     *
     * @return the value
     */
    public short boxId() {
        return Codec.getShortBE(buffer, offset + BOX_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("boxId=").append(boxId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
