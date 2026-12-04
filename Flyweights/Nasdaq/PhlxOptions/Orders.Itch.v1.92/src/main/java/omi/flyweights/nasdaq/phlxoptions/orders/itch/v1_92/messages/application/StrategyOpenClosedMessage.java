package omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92.messages.application;

import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92.enums.OpenState;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92.types.Message;

/**
 * Represents the StrategyOpenClosedMessage message from the Orders protocol.
 *
 * <p>
 * PHLX uses this administrative message to indicate when a strategy has completed the opening process or when the strategy has closed and is no longer available for auto execution.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StrategyOpenClosedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Strategy Open Closed Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 0;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 4;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 8;

    /**
     * Where {@link #openState()} starts, from the message's start.
     */
    public static final int OPEN_STATE_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StrategyOpenClosedMessage() {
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
     * Seconds portion of the timestamp
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntBE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanoseconds portion of the timestamp
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * PHLX Strategy ID assigned daily, valid while there are any open complex orders for the day
     *
     * @return the value
     */
    public long strategyId() {
        return Codec.getIntBE(buffer, offset + STRATEGY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reflects the current eligibility for auto execution of the options security on the PHLX. The allowable values are:
     *
     * @return the value, or null when the protocol declares none for {@link #openStateRaw()}
     */
    public OpenState openState() {
        return OpenState.get(openStateRaw());
    }

    /**
     * Reflects the current eligibility for auto execution of the options security on the PHLX. The allowable values are:
     *
     * @return the value as it was sent
     */
    public char openStateRaw() {
        return (char) (buffer.getByte(offset + OPEN_STATE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
        builder.append(", strategyId=").append(strategyId());
        OpenState openState = openState();
        if (openState == null) {
            builder.append(", openState=").append(openStateRaw());
        }
        else {
            builder.append(", openState=").append(openState.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
