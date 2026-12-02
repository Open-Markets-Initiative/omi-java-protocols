package omi.flyweights.databento.marketdata.normalized.dbn.v1.messages.application;

import omi.flyweights.databento.marketdata.normalized.dbn.v1.types.Flyweight;
import omi.flyweights.databento.marketdata.normalized.dbn.v1.types.Message;
import omi.flyweights.databento.marketdata.normalized.dbn.v1.types.TextView;

/**
 * Represents the ErrorMsg message from the Normalized protocol.
 *
 * <p>
 * An error message from the Databento Live Subscription Gateway (LSG)
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ErrorMsg extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Error Msg";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 64;

    /**
     * Where {@link #err()} starts, from the message's start.
     */
    public static final int ERR_OFFSET = 0;

    private final TextView errView = new TextView(64, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ErrorMsg() {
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
     * The error message
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView err() {
        return errView.wrap(buffer, offset + ERR_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("err=").append(err());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
