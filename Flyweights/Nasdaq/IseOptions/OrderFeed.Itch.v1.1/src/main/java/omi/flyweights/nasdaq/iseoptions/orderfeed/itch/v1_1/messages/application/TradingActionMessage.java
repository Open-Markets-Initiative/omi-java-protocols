package omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.messages.application;

import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.enums.CurrentTradingState;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.types.Codec;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.types.Flyweight;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.types.Message;

/**
 * Represents the TradingActionMessage message from the OrderFeed protocol.
 *
 * <p>
 * The options system uses this administrative message to indicate the current trading status of an index or equity option within the options market.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingActionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Action Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 11;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #optionId()} starts, from the message's start.
     */
    public static final int OPTION_ID_OFFSET = 6;

    /**
     * Where {@link #currentTradingState()} starts, from the message's start.
     */
    public static final int CURRENT_TRADING_STATE_OFFSET = 10;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingActionMessage() {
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
     * The time, expressed as the number of nanoseconds after midnight.
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getUnsignedBE(buffer, offset + TIMESTAMP_OFFSET, 6);
    }

    /**
     * Option ID for this option, assigned daily, valid for trading day.
     *
     * @return the value
     */
    public long optionId() {
        return Codec.getIntBE(buffer, offset + OPTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reflects the current trading state for the options security in the options market.
     *
     * @return the value, or null when the protocol declares none for {@link #currentTradingStateRaw()}
     */
    public CurrentTradingState currentTradingState() {
        return CurrentTradingState.get(currentTradingStateRaw());
    }

    /**
     * Reflects the current trading state for the options security in the options market.
     *
     * @return the value as it was sent
     */
    public char currentTradingStateRaw() {
        return (char) (buffer.getByte(offset + CURRENT_TRADING_STATE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", optionId=").append(optionId());
        CurrentTradingState currentTradingState = currentTradingState();
        if (currentTradingState == null) {
            builder.append(", currentTradingState=").append(currentTradingStateRaw());
        }
        else {
            builder.append(", currentTradingState=").append(currentTradingState.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
