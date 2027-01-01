package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.groups;

import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums.LimitResetIntervalResolution;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums.LimitType;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Codec;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Limit Indicators Group.
 *
 * <p>
 * LimitIndicators
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class LimitIndicatorsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #limitType()} starts, from the entry's start.
     */
    public static final int LIMIT_TYPE_OFFSET = 0;

    /**
     * Where {@link #limitCount()} starts, from the entry's start.
     */
    public static final int LIMIT_COUNT_OFFSET = 1;

    /**
     * Where {@link #limitMax()} starts, from the entry's start.
     */
    public static final int LIMIT_MAX_OFFSET = 9;

    /**
     * Where {@link #limitResetInterval()} starts, from the entry's start.
     */
    public static final int LIMIT_RESET_INTERVAL_OFFSET = 17;

    /**
     * Where {@link #limitResetIntervalResolution()} starts, from the entry's start.
     */
    public static final int LIMIT_RESET_INTERVAL_RESOLUTION_OFFSET = 21;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public LimitIndicatorsGroupEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * LimitType
     *
     * @return the value, or null when the protocol declares none for {@link #limitTypeRaw()}
     */
    public LimitType limitType() {
        return LimitType.get(limitTypeRaw());
    }

    /**
     * LimitType
     *
     * @return the value as it was sent
     */
    public char limitTypeRaw() {
        return (char) (buffer.getByte(offset + LIMIT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * LimitCount
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long limitCount() {
        return Codec.getLongLE(buffer, offset + LIMIT_COUNT_OFFSET);
    }

    /**
     * LimitMax
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long limitMax() {
        return Codec.getLongLE(buffer, offset + LIMIT_MAX_OFFSET);
    }

    /**
     * LimitResetInterval
     *
     * @return the value
     */
    public long limitResetInterval() {
        return Codec.getIntLE(buffer, offset + LIMIT_RESET_INTERVAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * LimitResetIntervalResolution
     *
     * @return the value, or null when the protocol declares none for {@link #limitResetIntervalResolutionRaw()}
     */
    public LimitResetIntervalResolution limitResetIntervalResolution() {
        return LimitResetIntervalResolution.get(limitResetIntervalResolutionRaw());
    }

    /**
     * LimitResetIntervalResolution
     *
     * @return the value as it was sent
     */
    public char limitResetIntervalResolutionRaw() {
        return (char) (buffer.getByte(offset + LIMIT_RESET_INTERVAL_RESOLUTION_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        LimitType limitType = limitType();
        if (limitType == null) {
            builder.append("limitType=").append(limitTypeRaw());
        }
        else {
            builder.append("limitType=").append(limitType.name());
        }
        builder.append(", limitCount=").append(Long.toUnsignedString(limitCount()));
        builder.append(", limitMax=").append(Long.toUnsignedString(limitMax()));
        builder.append(", limitResetInterval=").append(limitResetInterval());
        LimitResetIntervalResolution limitResetIntervalResolution = limitResetIntervalResolution();
        if (limitResetIntervalResolution == null) {
            builder.append(", limitResetIntervalResolution=").append(limitResetIntervalResolutionRaw());
        }
        else {
            builder.append(", limitResetIntervalResolution=").append(limitResetIntervalResolution.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
