package omi.flyweights.siac.cts.input.cta.v2_8_b.messages.application;

import omi.flyweights.siac.cts.input.cta.v2_8_b.types.Codec;
import omi.flyweights.siac.cts.input.cta.v2_8_b.types.Flyweight;
import omi.flyweights.siac.cts.input.cta.v2_8_b.types.Message;

/**
 * Represents the ApproximateTradesAndTotalDollarValueMessage message from the Input protocol.
 *
 * <p>
 * Allows a Participant to report the total trades and total dollar value of trades at their respective market centers.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ApproximateTradesAndTotalDollarValueMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Approximate Trades And Total Dollar Value Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #totalTrades()} starts, from the message's start.
     */
    public static final int TOTAL_TRADES_OFFSET = 0;

    /**
     * Where {@link #dollarValue()} starts, from the message's start.
     */
    public static final int DOLLAR_VALUE_OFFSET = 4;

    /**
     * The decimal places of {@link #dollarValue()}: its raw integer is the value times ten to this power.
     */
    public static final int DOLLAR_VALUE_DECIMALS = 6;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ApproximateTradesAndTotalDollarValueMessage() {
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
     * Total number of trade transactions executed from a Participant. Optional set to zero
     *
     * @return the value
     */
    public long totalTrades() {
        return Codec.getIntBE(buffer, offset + TOTAL_TRADES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total dollar worth of the daily trade transactions. Implied 6 decimal places. Optional set to zero
     *
     * @return the raw integer, the value times ten to the power of DOLLAR_VALUE_DECIMALS
     */
    public long dollarValue() {
        return Codec.getLongBE(buffer, offset + DOLLAR_VALUE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("totalTrades=").append(totalTrades());
        builder.append(", dollarValue=").append(Long.toUnsignedString(dollarValue()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
