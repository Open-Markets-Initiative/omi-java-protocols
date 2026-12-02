package omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.messages.application;

import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.groups.ComplexDirectoryLegsEntry;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.groups.ComplexDirectoryLegsList;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.types.Message;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.types.TextView;

/**
 * Represents the ComplexInstrumentDirectoryMessage message from the Otto protocol.
 *
 * <p>
 * This message is sent whenever new complex strategy is created on the system. InstrumentId of a complex strategy is unique for the trading day across both simple and complex instruments.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexInstrumentDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Instrument Directory Message";

    /**
     * The least length of the message in bytes, with no Complex Directory Legs entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 29;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 8;

    /**
     * Where {@link #productName()} starts, from the message's start.
     */
    public static final int PRODUCT_NAME_OFFSET = 10;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 23;

    /**
     * Where {@link #numLegs()} starts, from the message's start.
     */
    public static final int NUM_LEGS_OFFSET = 28;

    /**
     * Where {@link #complexDirectoryLegs()} starts, from the message's start.
     */
    public static final int COMPLEX_DIRECTORY_LEGS_OFFSET = 29;

    private final TextView productNameView = new TextView(13, (byte) ' ', false, true);

    private final ComplexDirectoryLegsList complexDirectoryLegsList = new ComplexDirectoryLegsList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexInstrumentDirectoryMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Complex Directory Legs entries as {@link #numLegs()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = COMPLEX_DIRECTORY_LEGS_OFFSET + (long) numLegs() * ComplexDirectoryLegsEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Nanoseconds since midnight
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Product (Underlying) ID, as specified by Option Directory notifications. Must be populated if Scope=P and UnderlyingSymbol not populated.
     *
     * @return the value
     */
    public int productId() {
        return Codec.getShortBE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Product (Underlying) name; must be provided if ProductID = 0
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productName() {
        return productNameView.wrap(buffer, offset + PRODUCT_NAME_OFFSET);
    }

    /**
     * Instrument ID, as specified by Option Directory notifications
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of legs (2-10)
     *
     * @return the value
     */
    public short numLegs() {
        return (short) (buffer.getByte(offset + NUM_LEGS_OFFSET) & 0xFF);
    }

    /**
     * Leg Definitions (2-10) of Complex Instrument Directory
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numLegs()} counts
     */
    public ComplexDirectoryLegsList complexDirectoryLegs() {
        return complexDirectoryLegsList.wrap(buffer, offset + COMPLEX_DIRECTORY_LEGS_OFFSET, (int) numLegs());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", productId=").append(productId());
        builder.append(", productName=").append(productName());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", numLegs=").append(numLegs());
        builder.append(", complexDirectoryLegs=[");
        ComplexDirectoryLegsList entries = complexDirectoryLegs();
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
