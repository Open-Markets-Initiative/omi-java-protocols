package omi.flyweights.databento.marketdata.normalized.dbn.v3.messages.application;

import omi.flyweights.databento.marketdata.normalized.dbn.v3.types.Codec;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.types.Flyweight;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.types.Message;

/**
 * Represents the OhlcvMsg message from the Normalized protocol.
 *
 * <p>
 * Open, high, low, close, and volume; the record of the ohlcv schemas
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OhlcvMsg extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Ohlcv Msg";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #open()} starts, from the message's start.
     */
    public static final int OPEN_OFFSET = 0;

    /**
     * The decimal places of {@link #open()}: its raw integer is the value times ten to this power.
     */
    public static final int OPEN_DECIMALS = 9;

    /**
     * Where {@link #high()} starts, from the message's start.
     */
    public static final int HIGH_OFFSET = 8;

    /**
     * The decimal places of {@link #high()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_DECIMALS = 9;

    /**
     * Where {@link #low()} starts, from the message's start.
     */
    public static final int LOW_OFFSET = 16;

    /**
     * The decimal places of {@link #low()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_DECIMALS = 9;

    /**
     * Where {@link #close()} starts, from the message's start.
     */
    public static final int CLOSE_OFFSET = 24;

    /**
     * The decimal places of {@link #close()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOSE_DECIMALS = 9;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 32;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OhlcvMsg() {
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
     * The open price for the bar
     *
     * @return the raw integer, the value times ten to the power of OPEN_DECIMALS
     */
    public long open() {
        return Codec.getLongLE(buffer, offset + OPEN_OFFSET);
    }

    /**
     * The high price for the bar
     *
     * @return the raw integer, the value times ten to the power of HIGH_DECIMALS
     */
    public long high() {
        return Codec.getLongLE(buffer, offset + HIGH_OFFSET);
    }

    /**
     * The low price for the bar
     *
     * @return the raw integer, the value times ten to the power of LOW_DECIMALS
     */
    public long low() {
        return Codec.getLongLE(buffer, offset + LOW_OFFSET);
    }

    /**
     * The close price for the bar
     *
     * @return the raw integer, the value times ten to the power of CLOSE_DECIMALS
     */
    public long close() {
        return Codec.getLongLE(buffer, offset + CLOSE_OFFSET);
    }

    /**
     * The total volume traded during the aggregation period
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long volume() {
        return Codec.getLongLE(buffer, offset + VOLUME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("open=").append(open());
        builder.append(", high=").append(high());
        builder.append(", low=").append(low());
        builder.append(", close=").append(close());
        builder.append(", volume=").append(Long.toUnsignedString(volume()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
