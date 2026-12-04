package omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application;

import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Codec;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Flyweight;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Message;

/**
 * Represents the QuoteModifyMessage message from the TradingProtocol protocol.
 *
 * <p>
 * Quote Modify Message is used to disseminate any quote modification submitted by the market makers to the RFQ session requestor.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteModifyMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Modify Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #aqxOrderId()} starts, from the message's start.
     */
    public static final int AQX_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #securityIdShort()} starts, from the message's start.
     */
    public static final int SECURITY_ID_SHORT_OFFSET = 8;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 10;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 14;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 5;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteModifyMessage() {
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

    /**
     * Number of contracts
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntLE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Limit price of the order
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("aqxOrderId=").append(Long.toUnsignedString(aqxOrderId()));
        builder.append(", securityIdShort=").append(securityIdShort());
        builder.append(", quantity=").append(quantity());
        builder.append(", price=").append(Long.toUnsignedString(price()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
