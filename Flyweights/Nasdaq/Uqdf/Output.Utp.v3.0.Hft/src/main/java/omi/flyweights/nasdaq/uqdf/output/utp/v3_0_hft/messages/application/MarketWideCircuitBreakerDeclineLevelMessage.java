package omi.flyweights.nasdaq.uqdf.output.utp.v3_0_hft.messages.application;

import omi.flyweights.nasdaq.uqdf.output.utp.v3_0_hft.types.Codec;
import omi.flyweights.nasdaq.uqdf.output.utp.v3_0_hft.types.Flyweight;
import omi.flyweights.nasdaq.uqdf.output.utp.v3_0_hft.types.Message;

/**
 * Represents the MarketWideCircuitBreakerDeclineLevelMessage message from the Output protocol.
 *
 * <p>
 * MWCB Decline Message informing participants and UTP data recipients of the daily MWCB breach points
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketWideCircuitBreakerDeclineLevelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Wide Circuit Breaker Decline Level Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #mwcbLevel1()} starts, from the message's start.
     */
    public static final int MWCB_LEVEL_1_OFFSET = 0;

    /**
     * Where {@link #mwcbLevel2()} starts, from the message's start.
     */
    public static final int MWCB_LEVEL_2_OFFSET = 8;

    /**
     * Where {@link #mwcbLevel3()} starts, from the message's start.
     */
    public static final int MWCB_LEVEL_3_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketWideCircuitBreakerDeclineLevelMessage() {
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
     * MWCB Level 1 (7% decline) price
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mwcbLevel1() {
        return Codec.getLongBE(buffer, offset + MWCB_LEVEL_1_OFFSET);
    }

    /**
     * MWCB Level 2 (13% decline) price
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mwcbLevel2() {
        return Codec.getLongBE(buffer, offset + MWCB_LEVEL_2_OFFSET);
    }

    /**
     * MWCB Level 3 (20% decline) price
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mwcbLevel3() {
        return Codec.getLongBE(buffer, offset + MWCB_LEVEL_3_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mwcbLevel1=").append(Long.toUnsignedString(mwcbLevel1()));
        builder.append(", mwcbLevel2=").append(Long.toUnsignedString(mwcbLevel2()));
        builder.append(", mwcbLevel3=").append(Long.toUnsignedString(mwcbLevel3()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
