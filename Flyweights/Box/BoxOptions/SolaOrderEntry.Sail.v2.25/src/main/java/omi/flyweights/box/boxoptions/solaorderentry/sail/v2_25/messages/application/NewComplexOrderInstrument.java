package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.EnabledYYesNNo;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.groups.NewComplexOrderInstrumentOccurrenceEntry;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.groups.NewComplexOrderInstrumentOccurrenceList;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Codec;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.DecodeException;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Flyweight;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Message;

/**
 * Represents the NewComplexOrderInstrument message from the SolaOrderEntry protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewComplexOrderInstrument extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Complex Order Instrument";

    /**
     * The least length of the message in bytes, with no New Complex Order Instrument Occurrence entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 3;

    /**
     * Where {@link #enabledYYesNNo()} starts, from the message's start.
     */
    public static final int ENABLED_Y_YES_N_NO_OFFSET = 0;

    /**
     * Where {@link #numberOfLegs()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LEGS_OFFSET = 1;

    /**
     * Where {@link #newComplexOrderInstrumentOccurrence()} starts, from the message's start.
     */
    public static final int NEW_COMPLEX_ORDER_INSTRUMENT_OCCURRENCE_OFFSET = 3;

    private final NewComplexOrderInstrumentOccurrenceList newComplexOrderInstrumentOccurrenceList = new NewComplexOrderInstrumentOccurrenceList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewComplexOrderInstrument() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many New Complex Order Instrument Occurrence entries as {@link #numberOfLegs()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     * @throws DecodeException when the count is not digits
     */
    @Override
    public int byteLength() {
        long length = NEW_COMPLEX_ORDER_INSTRUMENT_OCCURRENCE_OFFSET + newComplexOrderInstrumentOccurrenceCount() * NewComplexOrderInstrumentOccurrenceEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    private long newComplexOrderInstrumentOccurrenceCount() {
        long count = numberOfLegs();
        if (count < 0) {
            throw new DecodeException("New Complex Order Instrument counts its New Complex Order Instrument Occurrence entries in characters that are not digits");
        }
        return count;
    }

    /**
     * Y: Yes N: No
     *
     * @return the value, or null when the protocol declares none for {@link #enabledYYesNNoRaw()}
     */
    public EnabledYYesNNo enabledYYesNNo() {
        return EnabledYYesNNo.get(enabledYYesNNoRaw());
    }

    /**
     * Y: Yes N: No
     *
     * @return the value as it was sent
     */
    public char enabledYYesNNoRaw() {
        return (char) (buffer.getByte(offset + ENABLED_Y_YES_N_NO_OFFSET) & 0xFF);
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
    public NewComplexOrderInstrumentOccurrenceList newComplexOrderInstrumentOccurrence() {
        return newComplexOrderInstrumentOccurrenceList.wrap(buffer, offset + NEW_COMPLEX_ORDER_INSTRUMENT_OCCURRENCE_OFFSET, (int) newComplexOrderInstrumentOccurrenceCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        EnabledYYesNNo enabledYYesNNo = enabledYYesNNo();
        if (enabledYYesNNo == null) {
            builder.append("enabledYYesNNo=").append(enabledYYesNNoRaw());
        }
        else {
            builder.append("enabledYYesNNo=").append(enabledYYesNNo.name());
        }
        builder.append(", numberOfLegs=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_LEGS_OFFSET, 2);
        builder.append(", newComplexOrderInstrumentOccurrence=[");
        NewComplexOrderInstrumentOccurrenceList entries = newComplexOrderInstrumentOccurrence();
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
