package omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.messages.application;

import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.groups.ComplexFlexLegEntry;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.groups.ComplexFlexLegList;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.types.Codec;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.types.Flyweight;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.types.Message;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.types.TextView;

/**
 * Represents the ComplexFlexInstrumentDefinitionMessage message from the Flex protocol.
 *
 * <p>
 * A Complex FLEX Instrument Definition message represents a complex instrument that is available to place orders.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexFlexInstrumentDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Flex Instrument Definition Message";

    /**
     * The least length of the message in bytes, with no Complex Flex Leg entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 26;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #complexInstrumentId()} starts, from the message's start.
     */
    public static final int COMPLEX_INSTRUMENT_ID_OFFSET = 4;

    /**
     * Where {@link #underlying()} starts, from the message's start.
     */
    public static final int UNDERLYING_OFFSET = 10;

    /**
     * Where {@link #complexInstrumentType()} starts, from the message's start.
     */
    public static final int COMPLEX_INSTRUMENT_TYPE_OFFSET = 18;

    /**
     * Where {@link #legCount()} starts, from the message's start.
     */
    public static final int LEG_COUNT_OFFSET = 22;

    /**
     * Where {@link #messageCount()} starts, from the message's start.
     */
    public static final int MESSAGE_COUNT_OFFSET = 23;

    /**
     * Where {@link #messageNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_NUMBER_OFFSET = 24;

    /**
     * Where {@link #messageLegCount()} starts, from the message's start.
     */
    public static final int MESSAGE_LEG_COUNT_OFFSET = 25;

    /**
     * Where {@link #complexFlexLeg()} starts, from the message's start.
     */
    public static final int COMPLEX_FLEX_LEG_OFFSET = 26;

    private final TextView complexInstrumentIdView = new TextView(6, (byte) ' ', false, true);

    private final TextView underlyingView = new TextView(8, (byte) ' ', false, true);

    private final TextView complexInstrumentTypeView = new TextView(4, (byte) ' ', false, true);

    private final ComplexFlexLegList complexFlexLegList = new ComplexFlexLegList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexFlexInstrumentDefinitionMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Complex Flex Leg entries as {@link #messageLegCount()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = COMPLEX_FLEX_LEG_OFFSET + (long) messageLegCount() * ComplexFlexLegEntry.BYTE_LENGTH;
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
     * Complex Instrument ID right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView complexInstrumentId() {
        return complexInstrumentIdView.wrap(buffer, offset + COMPLEX_INSTRUMENT_ID_OFFSET);
    }

    /**
     * Complex Instrument ID right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long complexInstrumentIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + COMPLEX_INSTRUMENT_ID_OFFSET);
    }

    /**
     * Symbol of underlying equity right padded with spaces. All spaces if not available or not applicable.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlying() {
        return underlyingView.wrap(buffer, offset + UNDERLYING_OFFSET);
    }

    /**
     * Symbol of underlying equity right padded with spaces. All spaces if not available or not applicable.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingRaw() {
        return Codec.getLongBE(buffer, offset + UNDERLYING_OFFSET);
    }

    /**
     * 4 character field. Character 1: Complex Option Type. Characters 2-4: Reserved.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView complexInstrumentType() {
        return complexInstrumentTypeView.wrap(buffer, offset + COMPLEX_INSTRUMENT_TYPE_OFFSET);
    }

    /**
     * 4 character field. Character 1: Complex Option Type. Characters 2-4: Reserved.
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
     * The number of legs in the complex instrument. The maximum number of legs is 100.
     *
     * @return the value
     */
    public short legCount() {
        return (short) (buffer.getByte(offset + LEG_COUNT_OFFSET) & 0xFF);
    }

    /**
     * Number of messages required to define the complex instrument.
     *
     * @return the value
     */
    public short messageCount() {
        return (short) (buffer.getByte(offset + MESSAGE_COUNT_OFFSET) & 0xFF);
    }

    /**
     * Message number of the message count, e.g. 1 of 5.
     *
     * @return the value
     */
    public short messageNumber() {
        return (short) (buffer.getByte(offset + MESSAGE_NUMBER_OFFSET) & 0xFF);
    }

    /**
     * The number of legs in this message.
     *
     * @return the value
     */
    public short messageLegCount() {
        return (short) (buffer.getByte(offset + MESSAGE_LEG_COUNT_OFFSET) & 0xFF);
    }

    /**
     * Repeating leg definition for complex FLEX instruments. Repeats Message Leg Count times.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #messageLegCount()} counts
     */
    public ComplexFlexLegList complexFlexLeg() {
        return complexFlexLegList.wrap(buffer, offset + COMPLEX_FLEX_LEG_OFFSET, (int) messageLegCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", complexInstrumentId=").append(complexInstrumentId());
        builder.append(", underlying=").append(underlying());
        builder.append(", complexInstrumentType=").append(complexInstrumentType());
        builder.append(", legCount=").append(legCount());
        builder.append(", messageCount=").append(messageCount());
        builder.append(", messageNumber=").append(messageNumber());
        builder.append(", messageLegCount=").append(messageLegCount());
        builder.append(", complexFlexLeg=[");
        ComplexFlexLegList entries = complexFlexLeg();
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
