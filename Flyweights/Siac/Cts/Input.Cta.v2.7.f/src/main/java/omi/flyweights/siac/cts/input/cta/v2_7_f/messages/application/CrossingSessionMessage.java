package omi.flyweights.siac.cts.input.cta.v2_7_f.messages.application;

import omi.flyweights.siac.cts.input.cta.v2_7_f.types.Codec;
import omi.flyweights.siac.cts.input.cta.v2_7_f.types.Flyweight;
import omi.flyweights.siac.cts.input.cta.v2_7_f.types.Message;

/**
 * Represents the CrossingSessionMessage message from the Input protocol.
 *
 * <p>
 * Used to report the total volume and dollar value of trades transacted after the close of a Participant's regular session.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CrossingSessionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Crossing Session Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #crossingSessionITotalTradesVolume()} starts, from the message's start.
     */
    public static final int CROSSING_SESSION_I_TOTAL_TRADES_VOLUME_OFFSET = 0;

    /**
     * Where {@link #crossingSessionIiDollarValue()} starts, from the message's start.
     */
    public static final int CROSSING_SESSION_II_DOLLAR_VALUE_OFFSET = 8;

    /**
     * The decimal places of {@link #crossingSessionIiDollarValue()}: its raw integer is the value times ten to this power.
     */
    public static final int CROSSING_SESSION_II_DOLLAR_VALUE_DECIMALS = 6;

    /**
     * Where {@link #crossingSessionIiTotalTradesVolume()} starts, from the message's start.
     */
    public static final int CROSSING_SESSION_II_TOTAL_TRADES_VOLUME_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CrossingSessionMessage() {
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
     * Shares traded at the Participant's close price after the close of the Participant's regular session. Optional set to zero
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long crossingSessionITotalTradesVolume() {
        return Codec.getLongBE(buffer, offset + CROSSING_SESSION_I_TOTAL_TRADES_VOLUME_OFFSET);
    }

    /**
     * Dollar Value traded after the close of the Participant's regular session. Implied 6 decimal places. Optional set to zero
     *
     * @return the raw integer, the value times ten to the power of CROSSING_SESSION_II_DOLLAR_VALUE_DECIMALS
     */
    public long crossingSessionIiDollarValue() {
        return Codec.getLongBE(buffer, offset + CROSSING_SESSION_II_DOLLAR_VALUE_OFFSET);
    }

    /**
     * Shares traded after the close of the Participant's regular session. Optional set to zero
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long crossingSessionIiTotalTradesVolume() {
        return Codec.getLongBE(buffer, offset + CROSSING_SESSION_II_TOTAL_TRADES_VOLUME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("crossingSessionITotalTradesVolume=").append(Long.toUnsignedString(crossingSessionITotalTradesVolume()));
        builder.append(", crossingSessionIiDollarValue=").append(Long.toUnsignedString(crossingSessionIiDollarValue()));
        builder.append(", crossingSessionIiTotalTradesVolume=").append(Long.toUnsignedString(crossingSessionIiTotalTradesVolume()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
