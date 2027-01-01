package omi.flyweights.cboe.c1options.complex.pitch.v2_1_74.messages.application;

import omi.flyweights.cboe.c1options.complex.pitch.v2_1_74.groups.EdcidLegEntry;
import omi.flyweights.cboe.c1options.complex.pitch.v2_1_74.groups.EdcidLegList;
import omi.flyweights.cboe.c1options.complex.pitch.v2_1_74.types.Codec;
import omi.flyweights.cboe.c1options.complex.pitch.v2_1_74.types.Flyweight;
import omi.flyweights.cboe.c1options.complex.pitch.v2_1_74.types.Message;
import omi.flyweights.cboe.c1options.complex.pitch.v2_1_74.types.TextView;

/**
 * Represents the ExchangeDesignatedComplexInstrumentDefinitionMessage message from the Complex protocol.
 *
 * <p>
 * C1 Options Only. The Exchange Designated Complex Instrument Definition (EDCID) message represents supplemental information associated with an exchange-designated complex instrument and is sent as a sequenced message the first time it is sent. These messages are also sent continuously throughout the day as an unsequenced message (sequence = 0) at variable rates as bandwidth allows. The Time offset field should be ignored on unsequenced EDCID messages. This message is sent in addition to a Complex Instrument Definition Expanded message for each exchange-designated complex instrument. The EDCID message contains two or more repeating groups of leg definitions. There is a limit of 16 leg definitions.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExchangeDesignatedComplexInstrumentDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Exchange Designated Complex Instrument Definition Message";

    /**
     * The least length of the message in bytes, with no Edcid Leg entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 61;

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
     * Where {@link #edciType()} starts, from the message's start.
     */
    public static final int EDCI_TYPE_OFFSET = 18;

    /**
     * Where {@link #edciSubtype()} starts, from the message's start.
     */
    public static final int EDCI_SUBTYPE_OFFSET = 38;

    /**
     * Where {@link #legCount()} starts, from the message's start.
     */
    public static final int LEG_COUNT_OFFSET = 60;

    /**
     * Where {@link #edcidLeg()} starts, from the message's start.
     */
    public static final int EDCID_LEG_OFFSET = 61;

    private final TextView complexInstrumentIdShortView = new TextView(6, (byte) ' ', false, true);

    private final TextView complexInstrumentUnderlyingView = new TextView(8, (byte) ' ', false, true);

    private final TextView edciTypeView = new TextView(20, (byte) ' ', false, true);

    private final TextView edciSubtypeView = new TextView(20, (byte) ' ', false, true);

    private final EdcidLegList edcidLegList = new EdcidLegList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExchangeDesignatedComplexInstrumentDefinitionMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Edcid Leg entries as {@link #legCount()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = EDCID_LEG_OFFSET + (long) legCount() * EdcidLegEntry.BYTE_LENGTH;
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
     * Exchange Designated Complex Instrument type right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView edciType() {
        return edciTypeView.wrap(buffer, offset + EDCI_TYPE_OFFSET);
    }

    /**
     * Exchange Designated Complex Instrument subtype right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView edciSubtype() {
        return edciSubtypeView.wrap(buffer, offset + EDCI_SUBTYPE_OFFSET);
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
     * Repeating leg definition group inside the Exchange Designated Complex Instrument Definition message. Repeats Leg Count times.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #legCount()} counts
     */
    public EdcidLegList edcidLeg() {
        return edcidLegList.wrap(buffer, offset + EDCID_LEG_OFFSET, (int) legCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", complexInstrumentIdShort=").append(complexInstrumentIdShort());
        builder.append(", complexInstrumentUnderlying=").append(complexInstrumentUnderlying());
        builder.append(", edciType=").append(edciType());
        builder.append(", edciSubtype=").append(edciSubtype());
        builder.append(", legCount=").append(legCount());
        builder.append(", edcidLeg=[");
        EdcidLegList entries = edcidLeg();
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
