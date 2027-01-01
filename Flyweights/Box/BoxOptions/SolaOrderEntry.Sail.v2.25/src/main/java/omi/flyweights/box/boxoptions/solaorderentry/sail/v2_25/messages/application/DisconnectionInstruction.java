package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.groups.DisconnectionInstructionOccurrenceEntry;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.groups.DisconnectionInstructionOccurrenceList;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Codec;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.DecodeException;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Flyweight;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Message;

/**
 * Represents the DisconnectionInstruction message from the SolaOrderEntry protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DisconnectionInstruction extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Disconnection Instruction";

    /**
     * The least length of the message in bytes, with no Disconnection Instruction Occurrence entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 2;

    /**
     * Where {@link #numberOfInstructionsPresentInTheMessage()} starts, from the message's start.
     */
    public static final int NUMBER_OF_INSTRUCTIONS_PRESENT_IN_THE_MESSAGE_OFFSET = 0;

    /**
     * Where {@link #disconnectionInstructionOccurrence()} starts, from the message's start.
     */
    public static final int DISCONNECTION_INSTRUCTION_OCCURRENCE_OFFSET = 2;

    private final DisconnectionInstructionOccurrenceList disconnectionInstructionOccurrenceList = new DisconnectionInstructionOccurrenceList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DisconnectionInstruction() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Disconnection Instruction Occurrence entries as {@link #numberOfInstructionsPresentInTheMessage()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     * @throws DecodeException when the count is not digits
     */
    @Override
    public int byteLength() {
        long length = DISCONNECTION_INSTRUCTION_OCCURRENCE_OFFSET + disconnectionInstructionOccurrenceCount() * DisconnectionInstructionOccurrenceEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    private long disconnectionInstructionOccurrenceCount() {
        long count = numberOfInstructionsPresentInTheMessage();
        if (count < 0) {
            throw new DecodeException("Disconnection Instruction counts its Disconnection Instruction Occurrence entries in characters that are not digits");
        }
        return count;
    }

    /**
     * Stated inline as Numeric (2)
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfInstructionsPresentInTheMessage() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_INSTRUCTIONS_PRESENT_IN_THE_MESSAGE_OFFSET, 2);
    }

    /**
     * The guide states this block as 1 to 99 occurrences.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfInstructionsPresentInTheMessage()} counts
     */
    public DisconnectionInstructionOccurrenceList disconnectionInstructionOccurrence() {
        return disconnectionInstructionOccurrenceList.wrap(buffer, offset + DISCONNECTION_INSTRUCTION_OCCURRENCE_OFFSET, (int) disconnectionInstructionOccurrenceCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("numberOfInstructionsPresentInTheMessage=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_INSTRUCTIONS_PRESENT_IN_THE_MESSAGE_OFFSET, 2);
        builder.append(", disconnectionInstructionOccurrence=[");
        DisconnectionInstructionOccurrenceList entries = disconnectionInstructionOccurrence();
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
