package omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_13.messages.application;

import omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_13.enums.SummaryType;
import omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_13.groups.MdEntriesEntry;
import omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_13.groups.MdEntriesList;
import omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_13.types.Codec;
import omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_13.types.DecodeException;
import omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_13.types.Flyweight;
import omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_13.types.Message;
import omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_13.types.TextView;

/**
 * Represents the IndexSummaryMessage message from the Indices protocol.
 *
 * <p>
 * Index Summary message containing values associated with start or end of day. Includes an effective business date for reference.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndexSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Index Summary Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 20;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #byteLengthField()} starts, from the message's start.
     */
    public static final int BYTE_LENGTH_OFFSET = 8;

    /**
     * Where {@link #effectiveBusinessDateChars()} starts, from the message's start.
     */
    public static final int EFFECTIVE_BUSINESS_DATE_CHARS_OFFSET = 9;

    /**
     * Where {@link #summaryType()} starts, from the message's start.
     */
    public static final int SUMMARY_TYPE_OFFSET = 17;

    /**
     * Where {@link #symbolSymbolLength()} starts, from the message's start.
     */
    public static final int SYMBOL_SYMBOL_LENGTH_OFFSET = 18;

    /**
     * Where {@link #symbolChars()} starts, from the message's start.
     */
    public static final int SYMBOL_CHARS_OFFSET = 19;

    private final TextView symbolCharsView = new TextView(0, (byte) ' ', false, false);

    private final MdEntriesList mdEntriesList = new MdEntriesList();

    private int symbolCharsStart;

    private int symbolCharsEnd;

    private int mdEntriesStart;

    private int mdEntriesCount;

    private int mdEntriesStride;

    private int mdEntriesEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndexSummaryMessage() {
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

        at = SYMBOL_CHARS_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = symbolSymbolLength();
        if (count < 0) {
            throw new DecodeException("Index Summary Message states a Symbol Chars of " + count + " bytes");
        }
        symbolCharsStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        symbolCharsEnd = (int) at;

        at = symbolCharsEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = noMdEntries();
        stride = MdEntriesEntry.BYTE_LENGTH;
        mdEntriesStart = (int) at;
        mdEntriesCount = (int) count;
        mdEntriesStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        mdEntriesEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Time that data was calculated or produced from client. Applies only to this message within the packet.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long transactTime() {
        return Codec.getLongBE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Byte Length
     *
     * @return the value
     */
    public byte byteLengthField() {
        return buffer.getByte(offset + BYTE_LENGTH_OFFSET);
    }

    /**
     * EffectiveBusinessDate Chars
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long effectiveBusinessDateChars() {
        return Codec.getClock(buffer, offset + EFFECTIVE_BUSINESS_DATE_CHARS_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Type of summary message.
     *
     * @return the value, or null when the protocol declares none for {@link #summaryTypeRaw()}
     */
    public SummaryType summaryType() {
        return SummaryType.get(summaryTypeRaw());
    }

    /**
     * Type of summary message.
     *
     * @return the value as it was sent
     */
    public char summaryTypeRaw() {
        return (char) (buffer.getByte(offset + SUMMARY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Byte Length
     *
     * @return the value
     */
    public byte symbolSymbolLength() {
        return buffer.getByte(offset + SYMBOL_SYMBOL_LENGTH_OFFSET);
    }

    /**
     * Symbol Chars
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView symbolChars() {
        return symbolCharsView.wrap(buffer, offset + SYMBOL_CHARS_OFFSET, symbolCharsEnd - symbolCharsStart);
    }

    /**
     * Number of MDEntries in this message. Will not exceed 255.
     *
     * @return the value
     */
    public short noMdEntries() {
        return (short) (buffer.getByte(offset + offsetOfNoMdEntries()) & 0xFF);
    }

    private int offsetOfNoMdEntries() {
        return symbolCharsEnd;
    }

    /**
     * One entry in a repeating MDEntries group. Repeats NoMDEntries times within the containing message.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noMdEntries()} counts
     */
    public MdEntriesList mdEntries() {
        return mdEntriesList.wrap(buffer, offset + mdEntriesStart, mdEntriesCount);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(Long.toUnsignedString(transactTime()));
        builder.append(", byteLengthField=").append(byteLengthField());
        builder.append(", effectiveBusinessDateChars=");
        Codec.appendText(builder, buffer, offset + EFFECTIVE_BUSINESS_DATE_CHARS_OFFSET, 8);
        SummaryType summaryType = summaryType();
        if (summaryType == null) {
            builder.append(", summaryType=").append(summaryTypeRaw());
        }
        else {
            builder.append(", summaryType=").append(summaryType.name());
        }
        builder.append(", symbolSymbolLength=").append(symbolSymbolLength());
        builder.append(", symbolChars=").append(symbolChars());
        builder.append(", noMdEntries=").append(noMdEntries());
        builder.append(", mdEntries=[");
        MdEntriesList entries = mdEntries();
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
