package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.groups.NewComplexOrderInstrumentAcknowledgementOccurrenceEntry;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.groups.NewComplexOrderInstrumentAcknowledgementOccurrenceList;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Codec;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.DecodeException;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Flyweight;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Message;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.TextView;

/**
 * Represents the NewComplexOrderInstrumentAcknowledgement message from the SolaOrderEntry protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewComplexOrderInstrumentAcknowledgement extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Complex Order Instrument Acknowledgement";

    /**
     * The least length of the message in bytes, with no New Complex Order Instrument Acknowledgement Occurrence entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 9;

    /**
     * Where {@link #strategyGroup()} starts, from the message's start.
     */
    public static final int STRATEGY_GROUP_OFFSET = 0;

    /**
     * Where {@link #strategyInstrumentId()} starts, from the message's start.
     */
    public static final int STRATEGY_INSTRUMENT_ID_OFFSET = 2;

    /**
     * Where {@link #creationStatus()} starts, from the message's start.
     */
    public static final int CREATION_STATUS_OFFSET = 6;

    /**
     * Where {@link #numberOfLegs()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LEGS_OFFSET = 7;

    /**
     * Where {@link #newComplexOrderInstrumentAcknowledgementOccurrence()} starts, from the message's start.
     */
    public static final int NEW_COMPLEX_ORDER_INSTRUMENT_ACKNOWLEDGEMENT_OCCURRENCE_OFFSET = 9;

    private final TextView strategyGroupView = new TextView(2, (byte) '0', true, false);

    private final TextView strategyInstrumentIdView = new TextView(4, (byte) '0', true, false);

    private final NewComplexOrderInstrumentAcknowledgementOccurrenceList newComplexOrderInstrumentAcknowledgementOccurrenceList = new NewComplexOrderInstrumentAcknowledgementOccurrenceList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewComplexOrderInstrumentAcknowledgement() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many New Complex Order Instrument Acknowledgement Occurrence entries as {@link #numberOfLegs()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     * @throws DecodeException when the count is not digits
     */
    @Override
    public int byteLength() {
        long length = NEW_COMPLEX_ORDER_INSTRUMENT_ACKNOWLEDGEMENT_OCCURRENCE_OFFSET + newComplexOrderInstrumentAcknowledgementOccurrenceCount() * NewComplexOrderInstrumentAcknowledgementOccurrenceEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    private long newComplexOrderInstrumentAcknowledgementOccurrenceCount() {
        long count = numberOfLegs();
        if (count < 0) {
            throw new DecodeException("New Complex Order Instrument Acknowledgement counts its New Complex Order Instrument Acknowledgement Occurrence entries in characters that are not digits");
        }
        return count;
    }

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView strategyGroup() {
        return strategyGroupView.wrap(buffer, offset + STRATEGY_GROUP_OFFSET);
    }

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long strategyGroupRaw() {
        return (Codec.getShortBE(buffer, offset + STRATEGY_GROUP_OFFSET) & 0xFFFFL);
    }

    /**
     * Instrument identification within a Group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView strategyInstrumentId() {
        return strategyInstrumentIdView.wrap(buffer, offset + STRATEGY_INSTRUMENT_ID_OFFSET);
    }

    /**
     * Instrument identification within a Group
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long strategyInstrumentIdRaw() {
        return (Codec.getIntBE(buffer, offset + STRATEGY_INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Stated inline as String (1)
     *
     * @return the character
     */
    public char creationStatus() {
        return (char) (buffer.getByte(offset + CREATION_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Stated inline as Numeric (2)
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfLegs() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_LEGS_OFFSET, 2);
    }

    /**
     * The guide states this block as 2 to 16 occurrences.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfLegs()} counts
     */
    public NewComplexOrderInstrumentAcknowledgementOccurrenceList newComplexOrderInstrumentAcknowledgementOccurrence() {
        return newComplexOrderInstrumentAcknowledgementOccurrenceList.wrap(buffer, offset + NEW_COMPLEX_ORDER_INSTRUMENT_ACKNOWLEDGEMENT_OCCURRENCE_OFFSET, (int) newComplexOrderInstrumentAcknowledgementOccurrenceCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("strategyGroup=").append(strategyGroup());
        builder.append(", strategyInstrumentId=").append(strategyInstrumentId());
        builder.append(", creationStatus=").append(creationStatus());
        builder.append(", numberOfLegs=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_LEGS_OFFSET, 2);
        builder.append(", newComplexOrderInstrumentAcknowledgementOccurrence=[");
        NewComplexOrderInstrumentAcknowledgementOccurrenceList entries = newComplexOrderInstrumentAcknowledgementOccurrence();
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
