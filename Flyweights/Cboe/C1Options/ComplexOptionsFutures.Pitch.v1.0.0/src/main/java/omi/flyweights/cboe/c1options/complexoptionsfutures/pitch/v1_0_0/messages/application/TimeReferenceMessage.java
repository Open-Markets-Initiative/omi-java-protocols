package omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.messages.application;

import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.Codec;
import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.Flyweight;
import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.Message;

/**
 * Represents the TimeReferenceMessage message from the ComplexOptionsFutures protocol.
 *
 * <p>
 * Sent when the trading day crosses the midnight ET boundary; the Time field in subsequent Time messages resets to the seconds from the most recent midnight ET. The PDF prints no field table for this message: the layout is read from the Time Reference Message Example (C1 Only), 18 bytes, with types from the Data Types section.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TimeReferenceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Time Reference Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #midnightReference()} starts, from the message's start.
     */
    public static final int MIDNIGHT_REFERENCE_OFFSET = 0;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 4;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 8;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TimeReferenceMessage() {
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
     * Midnight Eastern reference, in seconds since the Epoch (example: 1614056400 = 2021-02-23 00:00:00 Eastern).
     *
     * @return the value
     */
    public long midnightReference() {
        return Codec.getIntLE(buffer, offset + MIDNIGHT_REFERENCE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of whole seconds from midnight Eastern Time (example: 16:00:00).
     *
     * @return the value
     */
    public long time() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanosecond offset from last unit timestamp.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Date (example: 2021-02-23).
     *
     * @return the value
     */
    public long tradeDate() {
        return Codec.getIntLE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("midnightReference=").append(midnightReference());
        builder.append(", time=").append(time());
        builder.append(", timeOffset=").append(timeOffset());
        builder.append(", tradeDate=").append(tradeDate());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
