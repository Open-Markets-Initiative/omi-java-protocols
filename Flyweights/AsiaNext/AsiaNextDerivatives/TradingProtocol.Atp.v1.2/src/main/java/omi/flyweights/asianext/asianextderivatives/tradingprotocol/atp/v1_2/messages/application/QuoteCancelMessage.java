package omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application;

import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Codec;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Flyweight;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Message;

/**
 * Represents the QuoteCancelMessage message from the TradingProtocol protocol.
 *
 * <p>
 * Quote Cancel Message is used to disseminate any quote cancelation messages submitted by the market makers to the RFQ session requestor.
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
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #aqxOrderId()} starts, from the message's start.
     */
    public static final int AQX_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #securityIdShort()} starts, from the message's start.
     */
    public static final int SECURITY_ID_SHORT_OFFSET = 8;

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
     * Unique Quote ID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long aqxOrderId() {
        return Codec.getLongLE(buffer, offset + AQX_ORDER_ID_OFFSET);
    }

    /**
     * Numeric security identifier
     *
     * @return the value
     */
    public int securityIdShort() {
        return Codec.getShortLE(buffer, offset + SECURITY_ID_SHORT_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("aqxOrderId=").append(Long.toUnsignedString(aqxOrderId()));
        builder.append(", securityIdShort=").append(securityIdShort());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
