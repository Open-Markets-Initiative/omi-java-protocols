package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application;

import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.enums.Trigger;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Codec;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Flyweight;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Message;

/**
 * Represents the OrdersMmpTriggeredMessage message from the OrdersApi protocol.
 *
 * <p>
 * OrdersMmpTriggeredMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrdersMmpTriggeredMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Orders Mmp Triggered Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 57;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 8;

    /**
     * Where {@link #currencyPairId()} starts, from the message's start.
     */
    public static final int CURRENCY_PAIR_ID_OFFSET = 16;

    /**
     * Where {@link #frozenUntil()} starts, from the message's start.
     */
    public static final int FROZEN_UNTIL_OFFSET = 24;

    /**
     * Where {@link #quantityLevel()} starts, from the message's start.
     */
    public static final int QUANTITY_LEVEL_OFFSET = 32;

    /**
     * Where {@link #vegaLevel()} starts, from the message's start.
     */
    public static final int VEGA_LEVEL_OFFSET = 40;

    /**
     * Where {@link #deltaLevel()} starts, from the message's start.
     */
    public static final int DELTA_LEVEL_OFFSET = 48;

    /**
     * Where {@link #trigger()} starts, from the message's start.
     */
    public static final int TRIGGER_OFFSET = 56;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrdersMmpTriggeredMessage() {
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
     * timestamp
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
     * currencyPairId
     *
     * @return the value
     */
    public long currencyPairId() {
        return Codec.getLongLE(buffer, offset + CURRENCY_PAIR_ID_OFFSET);
    }

    /**
     * frozenUntil
     *
     * @return nanoseconds since the Unix epoch
     */
    public long frozenUntil() {
        return Codec.getLongLE(buffer, offset + FROZEN_UNTIL_OFFSET);
    }

    /**
     * quantityLevel
     *
     * @return the value
     */
    public double quantityLevel() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + QUANTITY_LEVEL_OFFSET));
    }

    /**
     * vegaLevel
     *
     * @return the value
     */
    public double vegaLevel() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + VEGA_LEVEL_OFFSET));
    }

    /**
     * deltaLevel
     *
     * @return the value
     */
    public double deltaLevel() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + DELTA_LEVEL_OFFSET));
    }

    /**
     * trigger
     *
     * @return the value, or null when the protocol declares none for {@link #triggerRaw()}
     */
    public Trigger trigger() {
        return Trigger.get(triggerRaw());
    }

    /**
     * trigger
     *
     * @return the value as it was sent
     */
    public byte triggerRaw() {
        return buffer.getByte(offset + TRIGGER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", execId=").append(execId());
        builder.append(", currencyPairId=").append(currencyPairId());
        builder.append(", frozenUntil=").append(frozenUntil());
        builder.append(", quantityLevel=").append(quantityLevel());
        builder.append(", vegaLevel=").append(vegaLevel());
        builder.append(", deltaLevel=").append(deltaLevel());
        Trigger trigger = trigger();
        if (trigger == null) {
            builder.append(", trigger=").append(triggerRaw());
        }
        else {
            builder.append(", trigger=").append(trigger.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
