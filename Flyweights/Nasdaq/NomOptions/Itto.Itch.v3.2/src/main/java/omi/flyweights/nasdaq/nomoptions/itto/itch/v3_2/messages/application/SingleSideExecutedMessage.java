package omi.flyweights.nasdaq.nomoptions.itto.itch.v3_2.messages.application;

import omi.flyweights.nasdaq.nomoptions.itto.itch.v3_2.types.Codec;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v3_2.types.Flyweight;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v3_2.types.Message;

/**
 * Represents the SingleSideExecutedMessage message from the Itto protocol.
 *
 * <p>
 * Sent whenever a Side order, an order or one side of a quote, is executed in whole or in part. Several of these messages may be received for the same Side order when it is executed in several parts, and they are cumulative.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SingleSideExecutedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Single Side Executed Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #referenceNumberDelta()} starts, from the message's start.
     */
    public static final int REFERENCE_NUMBER_DELTA_OFFSET = 4;

    /**
     * Where {@link #executedContracts()} starts, from the message's start.
     */
    public static final int EXECUTED_CONTRACTS_OFFSET = 8;

    /**
     * Where {@link #crossNumber()} starts, from the message's start.
     */
    public static final int CROSS_NUMBER_OFFSET = 12;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SingleSideExecutedMessage() {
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
     * Nanoseconds portion of timestamp
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The order/quote reference number delta associated with the executed order.
     *
     * @return the value
     */
    public long referenceNumberDelta() {
        return Codec.getIntBE(buffer, offset + REFERENCE_NUMBER_DELTA_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The number of contracts executed.
     *
     * @return the value
     */
    public long executedContracts() {
        return Codec.getIntBE(buffer, offset + EXECUTED_CONTRACTS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Group Id. Ties together all trades of a given atomic transaction in the matching engine.
     *
     * @return the value
     */
    public long crossNumber() {
        return Codec.getIntBE(buffer, offset + CROSS_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Execution Id. Identifies the component of an execution. Unique for a given day. The match number is also referenced in the Trade Break Message.
     *
     * @return the value
     */
    public long matchNumber() {
        return Codec.getIntBE(buffer, offset + MATCH_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", referenceNumberDelta=").append(referenceNumberDelta());
        builder.append(", executedContracts=").append(executedContracts());
        builder.append(", crossNumber=").append(crossNumber());
        builder.append(", matchNumber=").append(matchNumber());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
