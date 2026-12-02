package omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.messages.application;

import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.enums.LiquidityFlag;
import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.types.Codec;
import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.types.Flyweight;
import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.types.Message;

/**
 * Represents the ExecutedOrderMessage message from the OrderEntry protocol.
 *
 * <p>
 * Order executed message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutedOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Executed Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 37;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderToken()} starts, from the message's start.
     */
    public static final int ORDER_TOKEN_OFFSET = 8;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 12;

    /**
     * Where {@link #executedPrice()} starts, from the message's start.
     */
    public static final int EXECUTED_PRICE_OFFSET = 20;

    /**
     * Where {@link #liquidityFlag()} starts, from the message's start.
     */
    public static final int LIQUIDITY_FLAG_OFFSET = 24;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 25;

    /**
     * Where {@link #counterPartyId()} starts, from the message's start.
     */
    public static final int COUNTER_PARTY_ID_OFFSET = 33;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutedOrderMessage() {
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
     * Number of nanoseconds past midnight
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Token must be unique for each Ouch user per trading cycle
     *
     * @return the value
     */
    public long orderToken() {
        return Codec.getIntBE(buffer, offset + ORDER_TOKEN_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Incremental quantity executed for this execution only
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executedQuantity() {
        return Codec.getLongBE(buffer, offset + EXECUTED_QUANTITY_OFFSET);
    }

    /**
     * The executed price for executed quantity
     *
     * @return the value
     */
    public long executedPrice() {
        return Codec.getIntBE(buffer, offset + EXECUTED_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Liquidity indicator for this execution
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityFlagRaw()}
     */
    public LiquidityFlag liquidityFlag() {
        return LiquidityFlag.get(liquidityFlagRaw());
    }

    /**
     * Liquidity indicator for this execution
     *
     * @return the value as it was sent
     */
    public char liquidityFlagRaw() {
        return (char) (buffer.getByte(offset + LIQUIDITY_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Match identifier for each trade, the same for buy and sell sides
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long matchNumber() {
        return Codec.getLongBE(buffer, offset + MATCH_NUMBER_OFFSET);
    }

    /**
     * Counterparty identifier, may contain a masking Ccp or a trading counterparty
     *
     * @return the value
     */
    public long counterPartyId() {
        return Codec.getIntBE(buffer, offset + COUNTER_PARTY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", orderToken=").append(orderToken());
        builder.append(", executedQuantity=").append(Long.toUnsignedString(executedQuantity()));
        builder.append(", executedPrice=").append(executedPrice());
        LiquidityFlag liquidityFlag = liquidityFlag();
        if (liquidityFlag == null) {
            builder.append(", liquidityFlag=").append(liquidityFlagRaw());
        }
        else {
            builder.append(", liquidityFlag=").append(liquidityFlag.name());
        }
        builder.append(", matchNumber=").append(Long.toUnsignedString(matchNumber()));
        builder.append(", counterPartyId=").append(counterPartyId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
