package omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.messages.application;

import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.groups.LegGroupEntry;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.groups.LegGroupList;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.types.Codec;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.types.Flyweight;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.types.Message;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.types.TextView;

/**
 * Represents the ComplexInstrumentDefinitionMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * Complex Instrument Definition Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexInstrumentDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Instrument Definition Message";

    /**
     * The least length of the message in bytes, with no Leg Group entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 19;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #complexInstrumentId()} starts, from the message's start.
     */
    public static final int COMPLEX_INSTRUMENT_ID_OFFSET = 4;

    /**
     * Where {@link #referencePrice()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_OFFSET = 10;

    /**
     * The decimal places of {@link #referencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int REFERENCE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #legCount()} starts, from the message's start.
     */
    public static final int LEG_COUNT_OFFSET = 18;

    /**
     * Where {@link #legGroup()} starts, from the message's start.
     */
    public static final int LEG_GROUP_OFFSET = 19;

    private final TextView complexInstrumentIdView = new TextView(6, (byte) ' ', false, true);

    private final LegGroupList legGroupList = new LegGroupList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexInstrumentDefinitionMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Leg Group entries as {@link #legCount()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = LEG_GROUP_OFFSET + (long) legCount() * LegGroupEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Nanosecond offset from last unit timestamp
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Complex Instrument Id right padded with spaces
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView complexInstrumentId() {
        return complexInstrumentIdView.wrap(buffer, offset + COMPLEX_INSTRUMENT_ID_OFFSET);
    }

    /**
     * Complex Instrument Id right padded with spaces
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
     * Collared VMIM price
     *
     * @return the raw integer, the value times ten to the power of REFERENCE_PRICE_DECIMALS
     */
    public long referencePrice() {
        return Codec.getLongLE(buffer, offset + REFERENCE_PRICE_OFFSET);
    }

    /**
     * The number of legs in the complex instrument. The maximum number is 12.
     *
     * @return the value
     */
    public short legCount() {
        return (short) (buffer.getByte(offset + LEG_COUNT_OFFSET) & 0xFF);
    }

    /**
     * Leg Group
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #legCount()} counts
     */
    public LegGroupList legGroup() {
        return legGroupList.wrap(buffer, offset + LEG_GROUP_OFFSET, (int) legCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", complexInstrumentId=").append(complexInstrumentId());
        builder.append(", referencePrice=").append(referencePrice());
        builder.append(", legCount=").append(legCount());
        builder.append(", legGroup=[");
        LegGroupList entries = legGroup();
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
