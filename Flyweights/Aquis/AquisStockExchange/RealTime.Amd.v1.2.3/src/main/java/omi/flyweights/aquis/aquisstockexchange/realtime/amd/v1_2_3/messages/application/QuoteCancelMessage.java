package omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.messages.application;

import omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.types.Codec;
import omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.types.Flyweight;
import omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.types.Message;

/**
 * Represents the QuoteCancelMessage message from the RealTime protocol.
 *
 * <p>
 * The Quote Cancel message is published when a quote is removed for a particular security. The quote may have been cancelled by the trading Member or by the Aquis support team or the market may have closed.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteCancelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Cancel Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 0;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 2;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteCancelMessage() {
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
     * Numeric identifier of the market maker quoting
     *
     * @return the value
     */
    public int traderId() {
        return Codec.getShortLE(buffer, offset + TRADER_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Numeric identifier of the relevant security
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getShortLE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Timestamp of this market data event
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("traderId=").append(traderId());
        builder.append(", securityId=").append(securityId());
        builder.append(", timestamp=").append(timestamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
