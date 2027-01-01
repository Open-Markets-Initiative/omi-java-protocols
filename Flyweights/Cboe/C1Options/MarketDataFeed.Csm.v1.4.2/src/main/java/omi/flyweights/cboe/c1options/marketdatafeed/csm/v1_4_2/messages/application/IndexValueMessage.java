package omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.messages.application;

import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.groups.IndexValueMdEntryEntry;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.groups.IndexValueMdEntryList;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.DecodeException;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.Flyweight;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.Message;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.TextView;

/**
 * Represents the IndexValueMessage message from the MarketDataFeed protocol.
 *
 * <p>
 * Index value messages contain the values associated with a calculated index. They are transmitted when an index is calculated.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndexValueMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Index Value Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 2;

    /**
     * Where {@link #symbolSymbolLength()} starts, from the message's start.
     */
    public static final int SYMBOL_SYMBOL_LENGTH_OFFSET = 0;

    /**
     * Where {@link #symbolText()} starts, from the message's start.
     */
    public static final int SYMBOL_TEXT_OFFSET = 1;

    private final TextView symbolTextView = new TextView(0, (byte) ' ', false, false);

    private final IndexValueMdEntryList indexValueMdEntryList = new IndexValueMdEntryList();

    private int symbolTextStart;

    private int symbolTextEnd;

    private int indexValueMdEntryStart;

    private int indexValueMdEntryCount;

    private int indexValueMdEntryStride;

    private int indexValueMdEntryEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndexValueMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = SYMBOL_TEXT_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = symbolSymbolLength();
        if (count < 0) {
            throw new DecodeException("Index Value Message states a Symbol Text of " + count + " bytes");
        }
        symbolTextStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        symbolTextEnd = (int) at;

        at = symbolTextEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = noEntries();
        stride = IndexValueMdEntryEntry.BYTE_LENGTH;
        indexValueMdEntryStart = (int) at;
        indexValueMdEntryCount = (int) count;
        indexValueMdEntryStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        indexValueMdEntryEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Symbol of the class
     *
     * @return the value
     */
    public short symbolSymbolLength() {
        return (short) (buffer.getByte(offset + SYMBOL_SYMBOL_LENGTH_OFFSET) & 0xFF);
    }

    /**
     * Symbol of the class
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView symbolText() {
        return symbolTextView.wrap(buffer, offset + SYMBOL_TEXT_OFFSET, symbolTextEnd - symbolTextStart);
    }

    /**
     * Number of MDEntries in this message. Will not exceed 255
     *
     * @return the value
     */
    public short noEntries() {
        return (short) (buffer.getByte(offset + offsetOfNoEntries()) & 0xFF);
    }

    private int offsetOfNoEntries() {
        return symbolTextEnd;
    }

    /**
     * Market data associated with the index
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noEntries()} counts
     */
    public IndexValueMdEntryList indexValueMdEntry() {
        return indexValueMdEntryList.wrap(buffer, offset + indexValueMdEntryStart, indexValueMdEntryCount);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolSymbolLength=").append(symbolSymbolLength());
        builder.append(", symbolText=").append(symbolText());
        builder.append(", noEntries=").append(noEntries());
        builder.append(", indexValueMdEntry=[");
        IndexValueMdEntryList entries = indexValueMdEntry();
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
