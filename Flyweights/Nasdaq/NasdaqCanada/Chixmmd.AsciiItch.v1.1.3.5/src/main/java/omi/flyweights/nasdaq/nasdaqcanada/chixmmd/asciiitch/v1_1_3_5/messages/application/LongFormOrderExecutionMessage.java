package omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.messages.application;

import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.enums.TradeAttribute;
import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.types.Codec;
import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.types.Flyweight;
import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.types.Message;

/**
 * Represents the LongFormOrderExecutionMessage message from the Chixmmd protocol.
 *
 * <p>
 * An Order Execution Message is sent whenever an order on the book is executed in whole or in part. Not applicable to CXD. Long form messages are used when either the price or size is larger than the standard messages can permit.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LongFormOrderExecutionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Long Form Order Execution Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 44;

    /**
     * Where {@link #orderReference()} starts, from the message's start.
     */
    public static final int ORDER_REFERENCE_OFFSET = 0;

    /**
     * Where {@link #longExecutedShares()} starts, from the message's start.
     */
    public static final int LONG_EXECUTED_SHARES_OFFSET = 9;

    /**
     * Where {@link #tradeReference()} starts, from the message's start.
     */
    public static final int TRADE_REFERENCE_OFFSET = 19;

    /**
     * Where {@link #contraOrderReference()} starts, from the message's start.
     */
    public static final int CONTRA_ORDER_REFERENCE_OFFSET = 28;

    /**
     * Where {@link #tradeAttribute()} starts, from the message's start.
     */
    public static final int TRADE_ATTRIBUTE_OFFSET = 37;

    /**
     * Where {@link #broker()} starts, from the message's start.
     */
    public static final int BROKER_OFFSET = 38;

    /**
     * Where {@link #contraBroker()} starts, from the message's start.
     */
    public static final int CONTRA_BROKER_OFFSET = 41;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LongFormOrderExecutionMessage() {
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
     * Day unique order reference number
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long orderReference() {
        return Codec.getDigits(buffer, offset + ORDER_REFERENCE_OFFSET, 9);
    }

    /**
     * The number of shares executed on this trade
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long longExecutedShares() {
        return Codec.getDigits(buffer, offset + LONG_EXECUTED_SHARES_OFFSET, 10);
    }

    /**
     * Day unique trade reference number
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long tradeReference() {
        return Codec.getDigits(buffer, offset + TRADE_REFERENCE_OFFSET, 9);
    }

    /**
     * The reference key of the contra-order that was executed.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long contraOrderReference() {
        return Codec.getDigits(buffer, offset + CONTRA_ORDER_REFERENCE_OFFSET, 9);
    }

    /**
     * C = Market On Close
     *
     * @return the value, or null when the protocol declares none for {@link #tradeAttributeRaw()}
     */
    public TradeAttribute tradeAttribute() {
        return TradeAttribute.get(tradeAttributeRaw());
    }

    /**
     * C = Market On Close
     *
     * @return the value as it was sent
     */
    public char tradeAttributeRaw() {
        return (char) (buffer.getByte(offset + TRADE_ATTRIBUTE_OFFSET) & 0xFF);
    }

    /**
     * The three digit numeric TSX Broker Number or 001 for anonymous.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long broker() {
        return Codec.getDigits(buffer, offset + BROKER_OFFSET, 3);
    }

    /**
     * The three digit numeric TSX Broker Number of the contra order or 001 for anonymous.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long contraBroker() {
        return Codec.getDigits(buffer, offset + CONTRA_BROKER_OFFSET, 3);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderReference=");
        Codec.appendText(builder, buffer, offset + ORDER_REFERENCE_OFFSET, 9);
        builder.append(", longExecutedShares=");
        Codec.appendText(builder, buffer, offset + LONG_EXECUTED_SHARES_OFFSET, 10);
        builder.append(", tradeReference=");
        Codec.appendText(builder, buffer, offset + TRADE_REFERENCE_OFFSET, 9);
        builder.append(", contraOrderReference=");
        Codec.appendText(builder, buffer, offset + CONTRA_ORDER_REFERENCE_OFFSET, 9);
        TradeAttribute tradeAttribute = tradeAttribute();
        if (tradeAttribute == null) {
            builder.append(", tradeAttribute=").append(tradeAttributeRaw());
        }
        else {
            builder.append(", tradeAttribute=").append(tradeAttribute.name());
        }
        builder.append(", broker=");
        Codec.appendText(builder, buffer, offset + BROKER_OFFSET, 3);
        builder.append(", contraBroker=");
        Codec.appendText(builder, buffer, offset + CONTRA_BROKER_OFFSET, 3);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
