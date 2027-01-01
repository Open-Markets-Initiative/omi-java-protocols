package omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_5.messages.application;

import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_5.types.Flyweight;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_5.types.Message;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_5.types.TextView;

/**
 * Represents the ErrorResponseOutMessage message from the OrderEntry protocol.
 *
 * <p>
 * 2302 MS_ERROR_RESPONSE 182 I, carried in the MS_ERROR_RESPONSE structure
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ErrorResponseOutMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Error Response Out Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 142;

    /**
     * Where {@link #key()} starts, from the message's start.
     */
    public static final int KEY_OFFSET = 0;

    /**
     * Where {@link #errorMessage()} starts, from the message's start.
     */
    public static final int ERROR_MESSAGE_OFFSET = 14;

    private final TextView keyView = new TextView(14, (byte) ' ', false, true);

    private final TextView errorMessageView = new TextView(128, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ErrorResponseOutMessage() {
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
     * This field contains the token number of the Contract
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView key() {
        return keyView.wrap(buffer, offset + KEY_OFFSET);
    }

    /**
     * This field contains the error message
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView errorMessage() {
        return errorMessageView.wrap(buffer, offset + ERROR_MESSAGE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("key=").append(key());
        builder.append(", errorMessage=").append(errorMessage());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
