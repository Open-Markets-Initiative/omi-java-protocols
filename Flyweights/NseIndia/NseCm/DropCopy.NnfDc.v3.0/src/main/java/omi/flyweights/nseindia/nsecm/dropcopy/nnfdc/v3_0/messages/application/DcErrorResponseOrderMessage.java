package omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.messages.application;

import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.types.Flyweight;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.types.Message;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.types.TextView;

/**
 * Represents the DcErrorResponseOrderMessage message from the DropCopy protocol.
 *
 * <p>
 * Rejects an order and trade request, the reason given in the Error Code of the Message Header
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DcErrorResponseOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Dc Error Response Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 128;

    /**
     * Where {@link #errorMessage()} starts, from the message's start.
     */
    public static final int ERROR_MESSAGE_OFFSET = 0;

    private final TextView errorMessageView = new TextView(128, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DcErrorResponseOrderMessage() {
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
     * The error message describing the error received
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
        builder.append("errorMessage=").append(errorMessage());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
