package omi.flyweights.cboe.edgxoptions.complex.pitch.v2_1_74.messages.application;

import omi.flyweights.cboe.edgxoptions.complex.pitch.v2_1_74.groups.ComplexLegEntry;
import omi.flyweights.cboe.edgxoptions.complex.pitch.v2_1_74.groups.ComplexLegList;
import omi.flyweights.cboe.edgxoptions.complex.pitch.v2_1_74.types.Codec;
import omi.flyweights.cboe.edgxoptions.complex.pitch.v2_1_74.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.complex.pitch.v2_1_74.types.Message;
import omi.flyweights.cboe.edgxoptions.complex.pitch.v2_1_74.types.TextView;

/**
 * Represents the ComplexInstrumentDefinitionExpandedMessage message from the Complex protocol.
 *
 * <p>
 * A Complex Instrument Definition Expanded message represents a complex instrument that is available to place orders. It is sent as a sequenced message the first time a Complex Instrument Definition Expanded message is sent for a symbol. These messages will also be sent continuously through the day as an unsequenced message (sequence = 0) at variable rates as bandwidth allows. The Time offset field should be ignored on an unsequenced Complex Instrument Definition Expanded message. The Complex Instrument Definition Expanded message will contain two or more repeating groups of leg definitions. There is a limit of 16 leg definitions, one of which may be an equity leg.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexInstrumentDefinitionExpandedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Instrument Definition Expanded Message";

    /**
     * The least length of the message in bytes, with no Complex Leg entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 23;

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
     * Where {@link #complexLeg()} starts, from the message's start.
     */
    public static final int COMPLEX_LEG_OFFSET = 23;

    private final TextView complexInstrumentIdShortView = new TextView(6, (byte) ' ', false, true);

    private final TextView complexInstrumentUnderlyingView = new TextView(8, (byte) ' ', false, true);

    private final TextView complexInstrumentTypeView = new TextView(4, (byte) ' ', false, true);

    private final ComplexLegList complexLegList = new ComplexLegList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexInstrumentDefinitionExpandedMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Complex Leg entries as {@link #legCount()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = COMPLEX_LEG_OFFSET + (long) legCount() * ComplexLegEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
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
     * 4 character field; each field describes a characteristic. Character 1: Complex Option Type. O = All legs are options, E = One leg is an equity leg. Characters 2-4: Reserved.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView complexInstrumentType() {
        return complexInstrumentTypeView.wrap(buffer, offset + COMPLEX_INSTRUMENT_TYPE_OFFSET);
    }

    /**
     * 4 character field; each field describes a characteristic. Character 1: Complex Option Type. O = All legs are options, E = One leg is an equity leg. Characters 2-4: Reserved.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long complexInstrumentTypeRaw() {
        return (Codec.getIntBE(buffer, offset + COMPLEX_INSTRUMENT_TYPE_OFFSET) & 0xFFFFFFFFL);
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
     * Repeating leg definition group inside the Complex Instrument Definition Expanded message. Repeats Leg Count times.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #legCount()} counts
     */
    public ComplexLegList complexLeg() {
        return complexLegList.wrap(buffer, offset + COMPLEX_LEG_OFFSET, (int) legCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", complexInstrumentIdShort=").append(complexInstrumentIdShort());
        builder.append(", complexInstrumentUnderlying=").append(complexInstrumentUnderlying());
        builder.append(", complexInstrumentType=").append(complexInstrumentType());
        builder.append(", legCount=").append(legCount());
        builder.append(", complexLeg=[");
        ComplexLegList entries = complexLeg();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
