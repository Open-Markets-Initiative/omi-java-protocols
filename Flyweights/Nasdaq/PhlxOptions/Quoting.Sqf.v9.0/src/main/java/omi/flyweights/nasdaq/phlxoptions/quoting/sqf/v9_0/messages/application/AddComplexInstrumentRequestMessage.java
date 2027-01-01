package omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application;

import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.groups.ComplexLegsEntry;
import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.groups.ComplexLegsList;
import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.types.Message;
import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.types.TextView;

/**
 * Represents the AddComplexInstrumentRequestMessage message from the Quoting protocol.
 *
 * <p>
 * Defines a new complex instrument. A valid request results in an Add Complex Instrument Reply with Status Code space and a Complex Instrument Directory message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddComplexInstrumentRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Complex Instrument Request Message";

    /**
     * The least length of the message in bytes, with no Complex Legs entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 26;

    /**
     * Where {@link #badge()} starts, from the message's start.
     */
    public static final int BADGE_OFFSET = 0;

    /**
     * Where {@link #messageId()} starts, from the message's start.
     */
    public static final int MESSAGE_ID_OFFSET = 4;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 12;

    /**
     * Where {@link #numberOfLegs()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LEGS_OFFSET = 25;

    /**
     * Where {@link #complexLegs()} starts, from the message's start.
     */
    public static final int COMPLEX_LEGS_OFFSET = 26;

    private final TextView badgeView = new TextView(4, (byte) ' ', false, true);

    private final TextView underlyingSymbolView = new TextView(13, (byte) ' ', false, true);

    private final ComplexLegsList complexLegsList = new ComplexLegsList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddComplexInstrumentRequestMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Complex Legs entries as {@link #numberOfLegs()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = COMPLEX_LEGS_OFFSET + (long) numberOfLegs() * ComplexLegsEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Participant identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView badge() {
        return badgeView.wrap(buffer, offset + BADGE_OFFSET);
    }

    /**
     * Participant identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long badgeRaw() {
        return (Codec.getIntBE(buffer, offset + BADGE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Message ID. Binary data type: any combination of bits.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long messageId() {
        return Codec.getLongBE(buffer, offset + MESSAGE_ID_OFFSET);
    }

    /**
     * Denotes the unique underlying stock symbol for the option symbol. Normally matches the stock symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * Number of legs in the combo.
     *
     * @return the value
     */
    public short numberOfLegs() {
        return (short) (buffer.getByte(offset + NUMBER_OF_LEGS_OFFSET) & 0xFF);
    }

    /**
     * Leg Definitions, Repeated Number Of Legs times
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfLegs()} counts
     */
    public ComplexLegsList complexLegs() {
        return complexLegsList.wrap(buffer, offset + COMPLEX_LEGS_OFFSET, (int) numberOfLegs());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("badge=").append(badge());
        builder.append(", messageId=").append(Long.toUnsignedString(messageId()));
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        builder.append(", numberOfLegs=").append(numberOfLegs());
        builder.append(", complexLegs=[");
        ComplexLegsList entries = complexLegs();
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
