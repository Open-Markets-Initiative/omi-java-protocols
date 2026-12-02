package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_4.messages.application;

import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_4.enums.IsAggressor;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_4.types.Codec;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_4.types.Flyweight;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_4.types.Message;

/**
 * Represents the SpreadOrderFilledMessage message from the OrdersApi protocol.
 *
 * <p>
 * SpreadOrderFilledMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SpreadOrderFilledMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Spread Order Filled Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 97;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 8;

    /**
     * Where {@link #matchId()} starts, from the message's start.
     */
    public static final int MATCH_ID_OFFSET = 16;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 24;

    /**
     * Where {@link #correlationId()} starts, from the message's start.
     */
    public static final int CORRELATION_ID_OFFSET = 32;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 40;

    /**
     * Where {@link #filledVwap()} starts, from the message's start.
     */
    public static final int FILLED_VWAP_OFFSET = 48;

    /**
     * The decimal places of {@link #filledVwap()}: its raw integer is the value times ten to this power.
     */
    public static final int FILLED_VWAP_DECIMALS = 9;

    /**
     * Where {@link #totalFilled()} starts, from the message's start.
     */
    public static final int TOTAL_FILLED_OFFSET = 56;

    /**
     * Where {@link #availableQty()} starts, from the message's start.
     */
    public static final int AVAILABLE_QTY_OFFSET = 60;

    /**
     * Where {@link #fillPrice()} starts, from the message's start.
     */
    public static final int FILL_PRICE_OFFSET = 64;

    /**
     * The decimal places of {@link #fillPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FILL_PRICE_DECIMALS = 9;

    /**
     * Where {@link #leg1FillPrice()} starts, from the message's start.
     */
    public static final int LEG_1_FILL_PRICE_OFFSET = 72;

    /**
     * The decimal places of {@link #leg1FillPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_1_FILL_PRICE_DECIMALS = 9;

    /**
     * Where {@link #leg2FillPrice()} starts, from the message's start.
     */
    public static final int LEG_2_FILL_PRICE_OFFSET = 80;

    /**
     * The decimal places of {@link #leg2FillPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_2_FILL_PRICE_DECIMALS = 9;

    /**
     * Where {@link #fillQty()} starts, from the message's start.
     */
    public static final int FILL_QTY_OFFSET = 88;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 92;

    /**
     * Where {@link #isAggressor()} starts, from the message's start.
     */
    public static final int IS_AGGRESSOR_OFFSET = 96;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SpreadOrderFilledMessage() {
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
     * Nanoseconds since epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * execId
     *
     * @return the value
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * matchId
     *
     * @return the value
     */
    public long matchId() {
        return Codec.getLongLE(buffer, offset + MATCH_ID_OFFSET);
    }

    /**
     * clientOrderId
     *
     * @return the value
     */
    public long clientOrderId() {
        return Codec.getLongLE(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * correlationId
     *
     * @return the value
     */
    public long correlationId() {
        return Codec.getLongLE(buffer, offset + CORRELATION_ID_OFFSET);
    }

    /**
     * orderId
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * filledVwap
     *
     * @return the raw integer, the value times ten to the power of FILLED_VWAP_DECIMALS
     */
    public long filledVwap() {
        return Codec.getLongLE(buffer, offset + FILLED_VWAP_OFFSET);
    }

    /**
     * totalFilled
     *
     * @return the value
     */
    public int totalFilled() {
        return Codec.getIntLE(buffer, offset + TOTAL_FILLED_OFFSET);
    }

    /**
     * availableQty
     *
     * @return the value
     */
    public int availableQty() {
        return Codec.getIntLE(buffer, offset + AVAILABLE_QTY_OFFSET);
    }

    /**
     * fillPrice
     *
     * @return the raw integer, the value times ten to the power of FILL_PRICE_DECIMALS
     */
    public long fillPrice() {
        return Codec.getLongLE(buffer, offset + FILL_PRICE_OFFSET);
    }

    /**
     * leg1FillPrice
     *
     * @return the raw integer, the value times ten to the power of LEG_1_FILL_PRICE_DECIMALS
     */
    public long leg1FillPrice() {
        return Codec.getLongLE(buffer, offset + LEG_1_FILL_PRICE_OFFSET);
    }

    /**
     * leg2FillPrice
     *
     * @return the raw integer, the value times ten to the power of LEG_2_FILL_PRICE_DECIMALS
     */
    public long leg2FillPrice() {
        return Codec.getLongLE(buffer, offset + LEG_2_FILL_PRICE_OFFSET);
    }

    /**
     * fillQty
     *
     * @return the value
     */
    public int fillQty() {
        return Codec.getIntLE(buffer, offset + FILL_QTY_OFFSET);
    }

    /**
     * instrumentId
     *
     * @return the value
     */
    public int instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * isAggressor
     *
     * @return the value, or null when the protocol declares none for {@link #isAggressorRaw()}
     */
    public IsAggressor isAggressor() {
        return IsAggressor.get(isAggressorRaw());
    }

    /**
     * isAggressor
     *
     * @return the value as it was sent
     */
    public byte isAggressorRaw() {
        return buffer.getByte(offset + IS_AGGRESSOR_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", execId=").append(execId());
        builder.append(", matchId=").append(matchId());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", correlationId=").append(correlationId());
        builder.append(", orderId=").append(orderId());
        builder.append(", filledVwap=").append(filledVwap());
        builder.append(", totalFilled=").append(totalFilled());
        builder.append(", availableQty=").append(availableQty());
        builder.append(", fillPrice=").append(fillPrice());
        builder.append(", leg1FillPrice=").append(leg1FillPrice());
        builder.append(", leg2FillPrice=").append(leg2FillPrice());
        builder.append(", fillQty=").append(fillQty());
        builder.append(", instrumentId=").append(instrumentId());
        IsAggressor isAggressor = isAggressor();
        if (isAggressor == null) {
            builder.append(", isAggressor=").append(isAggressorRaw());
        }
        else {
            builder.append(", isAggressor=").append(isAggressor.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
