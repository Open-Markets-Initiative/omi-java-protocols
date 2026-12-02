package omi.flyweights.a2x.a2xequities.rtmdf.amd.v1_3_2.messages.application;

import omi.flyweights.a2x.a2xequities.rtmdf.amd.v1_3_2.enums.TradeType;
import omi.flyweights.a2x.a2xequities.rtmdf.amd.v1_3_2.types.Codec;
import omi.flyweights.a2x.a2xequities.rtmdf.amd.v1_3_2.types.Flyweight;
import omi.flyweights.a2x.a2xequities.rtmdf.amd.v1_3_2.types.Message;

/**
 * Represents the TradeMessage message from the Rtmdf protocol.
 *
 * <p>
 * Whenever an order trades, partially or fully, a Trade message is published.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 31;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 2;

    /**
     * Where {@link #tradedQuantity()} starts, from the message's start.
     */
    public static final int TRADED_QUANTITY_OFFSET = 3;

    /**
     * Where {@link #executionPrice()} starts, from the message's start.
     */
    public static final int EXECUTION_PRICE_OFFSET = 7;

    /**
     * The decimal places of {@link #executionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXECUTION_PRICE_DECIMALS = 5;

    /**
     * Where {@link #orderRef()} starts, from the message's start.
     */
    public static final int ORDER_REF_OFFSET = 15;

    /**
     * Where {@link #tradeRef()} starts, from the message's start.
     */
    public static final int TRADE_REF_OFFSET = 19;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 23;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeMessage() {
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
     * Numeric identifier of the relevant security
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getShortLE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Code identifying type of trade
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * Code identifying type of trade
     *
     * @return the value as it was sent
     */
    public short tradeTypeRaw() {
        return (short) (buffer.getByte(offset + TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Number of shares traded
     *
     * @return the value
     */
    public long tradedQuantity() {
        return Codec.getIntLE(buffer, offset + TRADED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The execution price
     *
     * @return the raw integer, the value times ten to the power of EXECUTION_PRICE_DECIMALS
     */
    public long executionPrice() {
        return Codec.getLongLE(buffer, offset + EXECUTION_PRICE_OFFSET);
    }

    /**
     * Order reference number
     *
     * @return the value
     */
    public long orderRef() {
        return Codec.getIntLE(buffer, offset + ORDER_REF_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade reference number
     *
     * @return the value
     */
    public long tradeRef() {
        return Codec.getIntLE(buffer, offset + TRADE_REF_OFFSET) & 0xFFFFFFFFL;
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
        builder.append("securityId=").append(securityId());
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        builder.append(", tradedQuantity=").append(tradedQuantity());
        builder.append(", executionPrice=").append(Long.toUnsignedString(executionPrice()));
        builder.append(", orderRef=").append(orderRef());
        builder.append(", tradeRef=").append(tradeRef());
        builder.append(", timestamp=").append(timestamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
