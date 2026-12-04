package omi.flyweights.nasdaq.nomoptions.itto.itch.v3_2.messages.application;

import omi.flyweights.nasdaq.nomoptions.itto.itch.v3_2.groups.ReferenceNumberDeltasEntry;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v3_2.groups.ReferenceNumberDeltasList;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v3_2.types.Codec;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v3_2.types.Flyweight;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v3_2.types.Message;

/**
 * Represents the BlockSingleSideDeleteMessage message from the Itto protocol.
 *
 * <p>
 * Contains a block of Single Side Deletes. Each reference number inside the block represents an order or a side of a quote that is being cancelled; all remaining contracts are no longer accessible so the side should be removed from the book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BlockSingleSideDeleteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Block Single Side Delete Message";

    /**
     * The least length of the message in bytes, with no Reference Number Deltas entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 6;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #totalNumberOfReferenceNumberDeltas()} starts, from the message's start.
     */
    public static final int TOTAL_NUMBER_OF_REFERENCE_NUMBER_DELTAS_OFFSET = 4;

    /**
     * Where {@link #referenceNumberDeltas()} starts, from the message's start.
     */
    public static final int REFERENCE_NUMBER_DELTAS_OFFSET = 6;

    private final ReferenceNumberDeltasList referenceNumberDeltasList = new ReferenceNumberDeltasList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BlockSingleSideDeleteMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Reference Number Deltas entries as {@link #totalNumberOfReferenceNumberDeltas()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = REFERENCE_NUMBER_DELTAS_OFFSET + (long) totalNumberOfReferenceNumberDeltas() * ReferenceNumberDeltasEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Nanoseconds portion of timestamp
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The number of single side deletes in this block. Max possible value = 360
     *
     * @return the value
     */
    public int totalNumberOfReferenceNumberDeltas() {
        return Codec.getShortBE(buffer, offset + TOTAL_NUMBER_OF_REFERENCE_NUMBER_DELTAS_OFFSET) & 0xFFFF;
    }

    /**
     * The block of single side deletes, one four byte reference number delta per entry at offset 4n + 7, repeated Total Number of Reference Number Deltas times.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #totalNumberOfReferenceNumberDeltas()} counts
     */
    public ReferenceNumberDeltasList referenceNumberDeltas() {
        return referenceNumberDeltasList.wrap(buffer, offset + REFERENCE_NUMBER_DELTAS_OFFSET, totalNumberOfReferenceNumberDeltas());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", totalNumberOfReferenceNumberDeltas=").append(totalNumberOfReferenceNumberDeltas());
        builder.append(", referenceNumberDeltas=[");
        ReferenceNumberDeltasList entries = referenceNumberDeltas();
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
