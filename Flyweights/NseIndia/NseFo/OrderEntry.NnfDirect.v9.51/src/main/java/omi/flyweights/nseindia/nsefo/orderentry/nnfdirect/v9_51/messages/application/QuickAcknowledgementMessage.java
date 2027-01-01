package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application;

import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51.enums.ErrorCode;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51.types.Codec;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51.types.Flyweight;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51.types.Message;

/**
 * Represents the QuickAcknowledgementMessage message from the OrderEntry protocol.
 *
 * <p>
 * Immediate acknowledgement that an order related request reached the exchange
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuickAcknowledgementMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quick Acknowledgement Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 4;

    /**
     * Where {@link #referenceLong()} starts, from the message's start.
     */
    public static final int REFERENCE_LONG_OFFSET = 12;

    /**
     * Where {@link #errorCode()} starts, from the message's start.
     */
    public static final int ERROR_CODE_OFFSET = 16;

    /**
     * Where {@link #messageLength()} starts, from the message's start.
     */
    public static final int MESSAGE_LENGTH_OFFSET = 18;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuickAcknowledgementMessage() {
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
     * Trader Id of the connected user
     *
     * @return the value
     */
    public int traderId() {
        return Codec.getIntBE(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Time the record was generated
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Reference supplied with the request
     *
     * @return the value
     */
    public int referenceLong() {
        return Codec.getIntBE(buffer, offset + REFERENCE_LONG_OFFSET);
    }

    /**
     * Error code of the record
     *
     * @return the value, or null when the protocol declares none for {@link #errorCodeRaw()}
     */
    public ErrorCode errorCode() {
        return ErrorCode.get(errorCodeRaw());
    }

    /**
     * Error code of the record
     *
     * @return the value as it was sent
     */
    public short errorCodeRaw() {
        return Codec.getShortBE(buffer, offset + ERROR_CODE_OFFSET);
    }

    /**
     * Length of the record including this header
     *
     * @return the value
     */
    public short messageLength() {
        return Codec.getShortBE(buffer, offset + MESSAGE_LENGTH_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("traderId=").append(traderId());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", referenceLong=").append(referenceLong());
        ErrorCode errorCode = errorCode();
        if (errorCode == null) {
            builder.append(", errorCode=").append(errorCodeRaw());
        }
        else {
            builder.append(", errorCode=").append(errorCode.name());
        }
        builder.append(", messageLength=").append(messageLength());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
