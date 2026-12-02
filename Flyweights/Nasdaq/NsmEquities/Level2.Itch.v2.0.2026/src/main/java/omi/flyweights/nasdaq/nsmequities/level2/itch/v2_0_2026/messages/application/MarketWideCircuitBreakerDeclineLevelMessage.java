package omi.flyweights.nasdaq.nsmequities.level2.itch.v2_0_2026.messages.application;

import omi.flyweights.nasdaq.nsmequities.level2.itch.v2_0_2026.types.Codec;
import omi.flyweights.nasdaq.nsmequities.level2.itch.v2_0_2026.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.level2.itch.v2_0_2026.types.Message;

/**
 * Represents the MarketWideCircuitBreakerDeclineLevelMessage message from the Level2 protocol.
 *
 * <p>
 * Informs data recipients what the daily MWCB breach points are set to for the current trading day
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
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #level1()} starts, from the message's start.
     */
    public static final int LEVEL_1_OFFSET = 8;

    /**
     * The decimal places of {@link #level1()}: its raw integer is the value times ten to this power.
     */
    public static final int LEVEL_1_DECIMALS = 8;

    /**
     * Where {@link #level2()} starts, from the message's start.
     */
    public static final int LEVEL_2_OFFSET = 16;

    /**
     * The decimal places of {@link #level2()}: its raw integer is the value times ten to this power.
     */
    public static final int LEVEL_2_DECIMALS = 8;

    /**
     * Where {@link #level3()} starts, from the message's start.
     */
    public static final int LEVEL_3_OFFSET = 24;

    /**
     * The decimal places of {@link #level3()}: its raw integer is the value times ten to this power.
     */
    public static final int LEVEL_3_DECIMALS = 8;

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
     * Nasdaq internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Time at which the Operational Halt message was generated
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getUnsignedBE(buffer, offset + TIMESTAMP_OFFSET, 6);
    }

    /**
     * Denotes the MWCB Level 1 Value
     *
     * @return the raw integer, the value times ten to the power of LEVEL_1_DECIMALS
     */
    public long level1() {
        return Codec.getLongBE(buffer, offset + LEVEL_1_OFFSET);
    }

    /**
     * Denotes the MWCB Level 2 Value
     *
     * @return the raw integer, the value times ten to the power of LEVEL_2_DECIMALS
     */
    public long level2() {
        return Codec.getLongBE(buffer, offset + LEVEL_2_OFFSET);
    }

    /**
     * Denotes the MWCB Level 3 Value
     *
     * @return the raw integer, the value times ten to the power of LEVEL_3_DECIMALS
     */
    public long level3() {
        return Codec.getLongBE(buffer, offset + LEVEL_3_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", level1=").append(Long.toUnsignedString(level1()));
        builder.append(", level2=").append(Long.toUnsignedString(level2()));
        builder.append(", level3=").append(Long.toUnsignedString(level3()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
