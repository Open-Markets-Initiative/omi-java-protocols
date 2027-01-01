package omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.messages.application;

import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.enums.ComplexInstrumentType;
import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.groups.ComplexLegEntry;
import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.groups.ComplexLegList;
import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.groups.FuturesPriceLegEntry;
import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.groups.FuturesPriceLegList;
import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.Codec;
import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.Flyweight;
import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.Message;
import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.TextView;

/**
 * Represents the ComplexOptionsFuturesInstrumentDefinitionMessage message from the ComplexOptionsFutures protocol.
 *
 * <p>
 * A Complex Options Futures Instrument Definition message represents a complex instrument that is available to place orders. It is sent as a sequenced message the first time a Complex Options Futures Instrument Definition message is sent for a symbol. These messages will also be sent continuously through the day as an unsequenced message (sequence = 0) at variable rates as bandwidth allows. The Time offset field should be ignored on an unsequenced Complex Options Futures Instrument Definition message. The Complex Options Futures Instrument Definition message will contain two or more repeating groups of leg definitions. There is a limit of 16 leg definitions, one of which is a futures leg.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexOptionsFuturesInstrumentDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Options Futures Instrument Definition Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 24;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #complexInstrumentIdShort()} starts, from the message's start.
     */
    public static final int COMPLEX_INSTRUMENT_ID_SHORT_OFFSET = 4;

    /**
     * Where {@link #complexInstrumentUnderlying()} starts, from the message's start.
     */
    public static final int COMPLEX_INSTRUMENT_UNDERLYING_OFFSET = 10;

    /**
     * Where {@link #complexInstrumentType()} starts, from the message's start.
     */
    public static final int COMPLEX_INSTRUMENT_TYPE_OFFSET = 18;

    /**
     * Where {@link #legCount()} starts, from the message's start.
     */
    public static final int LEG_COUNT_OFFSET = 22;

    /**
     * Where {@link #futuresPriceLegCount()} starts, from the message's start.
     */
    public static final int FUTURES_PRICE_LEG_COUNT_OFFSET = 23;

    /**
     * Where {@link #complexLeg()} starts, from the message's start.
     */
    public static final int COMPLEX_LEG_OFFSET = 24;

    private final TextView complexInstrumentIdShortView = new TextView(6, (byte) ' ', false, true);

    private final TextView complexInstrumentUnderlyingView = new TextView(8, (byte) ' ', false, true);

    private final ComplexLegList complexLegList = new ComplexLegList();

    private final FuturesPriceLegList futuresPriceLegList = new FuturesPriceLegList();

    private int complexLegStart;

    private int complexLegCount;

    private int complexLegStride;

    private int complexLegEnd;

    private int futuresPriceLegStart;

    private int futuresPriceLegCount;

    private int futuresPriceLegStride;

    private int futuresPriceLegEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexOptionsFuturesInstrumentDefinitionMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = COMPLEX_LEG_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = legCount();
        stride = ComplexLegEntry.BYTE_LENGTH;
        complexLegStart = (int) at;
        complexLegCount = (int) count;
        complexLegStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        complexLegEnd = (int) at;

        at = complexLegEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = futuresPriceLegCount();
        stride = FuturesPriceLegEntry.BYTE_LENGTH;
        futuresPriceLegStart = (int) at;
        futuresPriceLegCount = (int) count;
        futuresPriceLegStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        futuresPriceLegEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * Complex Instrument Id right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView complexInstrumentIdShort() {
        return complexInstrumentIdShortView.wrap(buffer, offset + COMPLEX_INSTRUMENT_ID_SHORT_OFFSET);
    }

    /**
     * Complex Instrument Id right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long complexInstrumentIdShortRaw() {
        return Codec.getUnsigned6BE(buffer, offset + COMPLEX_INSTRUMENT_ID_SHORT_OFFSET);
    }

    /**
     * Complex Instrument Underlying right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView complexInstrumentUnderlying() {
        return complexInstrumentUnderlyingView.wrap(buffer, offset + COMPLEX_INSTRUMENT_UNDERLYING_OFFSET);
    }

    /**
     * Complex Instrument Underlying right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long complexInstrumentUnderlyingRaw() {
        return Codec.getLongBE(buffer, offset + COMPLEX_INSTRUMENT_UNDERLYING_OFFSET);
    }

    /**
     * Complex Option Type F = One leg is a futures leg
     *
     * @return the value, or null when the protocol declares none for {@link #complexInstrumentTypeRaw()}
     */
    public ComplexInstrumentType complexInstrumentType() {
        return ComplexInstrumentType.get(complexInstrumentTypeRaw());
    }

    /**
     * Complex Option Type F = One leg is a futures leg
     *
     * @return the value as it was sent
     */
    public char complexInstrumentTypeRaw() {
        return (char) (buffer.getByte(offset + COMPLEX_INSTRUMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The number of legs in the complex instrument. The maximum number of legs is 16.
     *
     * @return the value
     */
    public short legCount() {
        return (short) (buffer.getByte(offset + LEG_COUNT_OFFSET) & 0xFF);
    }

    /**
     * The number of futures leg prices. This must match the number of futures legs.
     *
     * @return the value
     */
    public short futuresPriceLegCount() {
        return (short) (buffer.getByte(offset + FUTURES_PRICE_LEG_COUNT_OFFSET) & 0xFF);
    }

    /**
     * The following fields repeat Leg Count times for multi-leg strategies. Leg Index is zero-based.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #legCount()} counts
     */
    public ComplexLegList complexLeg() {
        return complexLegList.wrap(buffer, offset + complexLegStart, complexLegCount);
    }

    /**
     * The following fields repeat Futures Leg Price Count times. Futures Price Leg Index is zero-based.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #futuresPriceLegCount()} counts
     */
    public FuturesPriceLegList futuresPriceLeg() {
        return futuresPriceLegList.wrap(buffer, offset + futuresPriceLegStart, futuresPriceLegCount);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", complexInstrumentIdShort=").append(complexInstrumentIdShort());
        builder.append(", complexInstrumentUnderlying=").append(complexInstrumentUnderlying());
        ComplexInstrumentType complexInstrumentType = complexInstrumentType();
        if (complexInstrumentType == null) {
            builder.append(", complexInstrumentType=").append(complexInstrumentTypeRaw());
        }
        else {
            builder.append(", complexInstrumentType=").append(complexInstrumentType.name());
        }
        builder.append(", legCount=").append(legCount());
        builder.append(", futuresPriceLegCount=").append(futuresPriceLegCount());
        builder.append(", complexLeg=[");
        ComplexLegList entries = complexLeg();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", futuresPriceLeg=[");
        FuturesPriceLegList entries1 = futuresPriceLeg();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
