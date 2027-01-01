package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application;

import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.groups.LegEntry;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.groups.LegList;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Codec;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Flyweight;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Message;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.TextView;

/**
 * Represents the ComplexNonFlexInstrumentMessage message from the BinaryRetransmission protocol.
 *
 * <p>
 * Complex Instrument with Non-FLEX Legs
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexNonFlexInstrumentMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Non Flex Instrument Message";

    /**
     * The least length of the message in bytes, with no Leg entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 64;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 0;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 4;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 6;

    /**
     * Where {@link #complexInstrumentSymbol()} starts, from the message's start.
     */
    public static final int COMPLEX_INSTRUMENT_SYMBOL_OFFSET = 10;

    /**
     * Where {@link #minimumPriceLimit()} starts, from the message's start.
     */
    public static final int MINIMUM_PRICE_LIMIT_OFFSET = 40;

    /**
     * The decimal places of {@link #minimumPriceLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int MINIMUM_PRICE_LIMIT_DECIMALS = 4;

    /**
     * Where {@link #maximumPriceLimit()} starts, from the message's start.
     */
    public static final int MAXIMUM_PRICE_LIMIT_OFFSET = 48;

    /**
     * The decimal places of {@link #maximumPriceLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int MAXIMUM_PRICE_LIMIT_DECIMALS = 4;

    /**
     * Where {@link #tickIncrementIndicator()} starts, from the message's start.
     */
    public static final int TICK_INCREMENT_INDICATOR_OFFSET = 56;

    /**
     * Where {@link #numberOfLegs()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LEGS_OFFSET = 63;

    /**
     * Where {@link #leg()} starts, from the message's start.
     */
    public static final int LEG_OFFSET = 64;

    private final TextView groupView = new TextView(2, (byte) '0', true, false);

    private final TextView instrumentIdView = new TextView(4, (byte) '0', true, false);

    private final TextView complexInstrumentSymbolView = new TextView(30, (byte) ' ', false, true);

    private final TextView tickIncrementIndicatorView = new TextView(2, (byte) '0', true, false);

    private final LegList legList = new LegList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexNonFlexInstrumentMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Leg entries as {@link #numberOfLegs()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = LEG_OFFSET + (long) numberOfLegs() * LegEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * System-wide unique identifier for the instrument
     *
     * @return the value
     */
    public long productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Group identification within the Trading Slice
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Group identification within the Trading Slice
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupRaw() {
        return (Codec.getShortBE(buffer, offset + GROUP_OFFSET) & 0xFFFFL);
    }

    /**
     * Exchange code Identifying the instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentId() {
        return instrumentIdView.wrap(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * Exchange code Identifying the instrument
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentIdRaw() {
        return (Codec.getIntBE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Exchange defined Complex Instrument Symbology
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView complexInstrumentSymbol() {
        return complexInstrumentSymbolView.wrap(buffer, offset + COMPLEX_INSTRUMENT_SYMBOL_OFFSET);
    }

    /**
     * Minimum price authorized for the complex order instrument
     *
     * @return the raw integer, the value times ten to the power of MINIMUM_PRICE_LIMIT_DECIMALS
     */
    public long minimumPriceLimit() {
        return Codec.getLongLE(buffer, offset + MINIMUM_PRICE_LIMIT_OFFSET);
    }

    /**
     * Maximum price authorized for the complex order instrument
     *
     * @return the raw integer, the value times ten to the power of MAXIMUM_PRICE_LIMIT_DECIMALS
     */
    public long maximumPriceLimit() {
        return Codec.getLongLE(buffer, offset + MAXIMUM_PRICE_LIMIT_OFFSET);
    }

    /**
     * Defined in Tick Table (refer to Section 5.1)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tickIncrementIndicator() {
        return tickIncrementIndicatorView.wrap(buffer, offset + TICK_INCREMENT_INDICATOR_OFFSET);
    }

    /**
     * Defined in Tick Table (refer to Section 5.1)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tickIncrementIndicatorRaw() {
        return (Codec.getShortBE(buffer, offset + TICK_INCREMENT_INDICATOR_OFFSET) & 0xFFFFL);
    }

    /**
     * Number of legs of complex order instrument. Range from 2 to 16
     *
     * @return the value
     */
    public short numberOfLegs() {
        return (short) (buffer.getByte(offset + NUMBER_OF_LEGS_OFFSET) & 0xFF);
    }

    /**
     * Leg
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfLegs()} counts
     */
    public LegList leg() {
        return legList.wrap(buffer, offset + LEG_OFFSET, (int) numberOfLegs());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("productId=").append(productId());
        builder.append(", group=").append(group());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", complexInstrumentSymbol=").append(complexInstrumentSymbol());
        builder.append(", minimumPriceLimit=").append(minimumPriceLimit());
        builder.append(", maximumPriceLimit=").append(maximumPriceLimit());
        builder.append(", tickIncrementIndicator=").append(tickIncrementIndicator());
        builder.append(", numberOfLegs=").append(numberOfLegs());
        builder.append(", leg=[");
        LegList entries = leg();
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
