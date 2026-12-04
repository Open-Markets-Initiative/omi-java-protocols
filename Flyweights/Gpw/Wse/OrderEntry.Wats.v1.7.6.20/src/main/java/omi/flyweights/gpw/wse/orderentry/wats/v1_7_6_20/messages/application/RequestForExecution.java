package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.RequestForExecutionReason;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Message;

/**
 * Represents the RequestForExecution message from the OrderEntry protocol.
 *
 * <p>
 * The information for the MM that one of the quotes has been crossed
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RequestForExecution extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Request For Execution";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 5;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #requestForExecutionReason()} starts, from the message's start.
     */
    public static final int REQUEST_FOR_EXECUTION_REASON_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RequestForExecution() {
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
     * ID of the instrument being traded
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The reason for this RFE
     *
     * @return the value, or null when the protocol declares none for {@link #requestForExecutionReasonRaw()}
     */
    public RequestForExecutionReason requestForExecutionReason() {
        return RequestForExecutionReason.get(requestForExecutionReasonRaw());
    }

    /**
     * The reason for this RFE
     *
     * @return the value as it was sent
     */
    public short requestForExecutionReasonRaw() {
        return (short) (buffer.getByte(offset + REQUEST_FOR_EXECUTION_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        RequestForExecutionReason requestForExecutionReason = requestForExecutionReason();
        if (requestForExecutionReason == null) {
            builder.append(", requestForExecutionReason=").append(requestForExecutionReasonRaw());
        }
        else {
            builder.append(", requestForExecutionReason=").append(requestForExecutionReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
