package omi.flyweights.databento.marketdata.normalized.dbn.v2.messages.application;

import omi.flyweights.databento.marketdata.normalized.dbn.v2.enums.ErrorCode;
import omi.flyweights.databento.marketdata.normalized.dbn.v2.types.Flyweight;
import omi.flyweights.databento.marketdata.normalized.dbn.v2.types.Message;
import omi.flyweights.databento.marketdata.normalized.dbn.v2.types.TextView;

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
    public static final int BYTE_LENGTH = 304;

    /**
     * Where {@link #err()} starts, from the message's start.
     */
    public static final int ERR_OFFSET = 0;

    /**
     * Where {@link #errorCode()} starts, from the message's start.
     */
    public static final int ERROR_CODE_OFFSET = 302;

    /**
     * Where {@link #isLast()} starts, from the message's start.
     */
    public static final int IS_LAST_OFFSET = 303;

    private final TextView errView = new TextView(302, (byte) '\u0000', false, true);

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

    /**
     * The error code
     *
     * @return the value, or null when the protocol declares none for {@link #errorCodeRaw()}
     */
    public ErrorCode errorCode() {
        return ErrorCode.get(errorCodeRaw());
    }

    /**
     * The error code
     *
     * @return the value as it was sent
     */
    public short errorCodeRaw() {
        return (short) (buffer.getByte(offset + ERROR_CODE_OFFSET) & 0xFF);
    }

    /**
     * Sometimes multiple errors are sent together; 1 when this is the last in the series
     *
     * @return the value
     */
    public short isLast() {
        return (short) (buffer.getByte(offset + IS_LAST_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("err=").append(err());
        ErrorCode errorCode = errorCode();
        if (errorCode == null) {
            builder.append(", errorCode=").append(errorCodeRaw());
        }
        else {
            builder.append(", errorCode=").append(errorCode.name());
        }
        builder.append(", isLast=").append(isLast());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
