package omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_17.messages.application;

import omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_17.enums.IndexStatus;
import omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_17.enums.TradingSessionId;
import omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_17.groups.MdEntriesEntry;
import omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_17.groups.MdEntriesList;
import omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_17.types.Codec;
import omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_17.types.DecodeException;
import omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_17.types.Flyweight;
import omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_17.types.Message;
import omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_17.types.TextView;

/**
 * Represents the IndexValueWithSessionMessage message from the Indices protocol.
 *
 * <p>
 * Index Value With Session message contains the values associated with a calculated index, the trading session in which the value was produced and the business date to which the value applies (effective TBD).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndexValueWithSessionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Index Value With Session Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 13;

    /**
     * Where {@link #indexStatus()} starts, from the message's start.
     */
    public static final int INDEX_STATUS_OFFSET = 0;

    /**
     * Where {@link #symbolSymbolLength()} starts, from the message's start.
     */
    public static final int SYMBOL_SYMBOL_LENGTH_OFFSET = 1;

    /**
     * Where {@link #symbolChars()} starts, from the message's start.
     */
    public static final int SYMBOL_CHARS_OFFSET = 2;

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
    public IndexValueWithSessionMessage() {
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
            throw new DecodeException("Index Value With Session Message states a Symbol Chars of " + count + " bytes");
        }
        symbolCharsStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        symbolCharsEnd = (int) at;

        at = symbolCharsEnd + 11;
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
     * Status of the index value. N = Normal, I = Indicative.
     *
     * @return the value, or null when the protocol declares none for {@link #indexStatusRaw()}
     */
    public IndexStatus indexStatus() {
        return IndexStatus.get(indexStatusRaw());
    }

    /**
     * Status of the index value. N = Normal, I = Indicative.
     *
     * @return the value as it was sent
     */
    public char indexStatusRaw() {
        return (char) (buffer.getByte(offset + INDEX_STATUS_OFFSET) & 0xFF);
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
     * Trading session in which the value was produced. R = Regular, E = Extended.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionIdRaw()}
     */
    public TradingSessionId tradingSessionId() {
        return TradingSessionId.get(tradingSessionIdRaw());
    }

    /**
     * Trading session in which the value was produced. R = Regular, E = Extended.
     *
     * @return the value as it was sent
     */
    public char tradingSessionIdRaw() {
        return (char) (buffer.getByte(offset + offsetOfTradingSessionId()) & 0xFF);
    }

    private int offsetOfTradingSessionId() {
        return symbolCharsEnd;
    }

    /**
     * Byte Length
     *
     * @return the value
     */
    public byte byteLengthField() {
        return buffer.getByte(offset + offsetOfByteLengthField());
    }

    private int offsetOfByteLengthField() {
        return symbolCharsEnd + 1;
    }

    /**
     * EffectiveBusinessDate Chars
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long effectiveBusinessDateChars() {
        return Codec.getClock(buffer, offset + offsetOfEffectiveBusinessDateChars(), 8, "yyyyoodd");
    }

    private int offsetOfEffectiveBusinessDateChars() {
        return symbolCharsEnd + 2;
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
        return symbolCharsEnd + 10;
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
        IndexStatus indexStatus = indexStatus();
        if (indexStatus == null) {
            builder.append("indexStatus=").append(indexStatusRaw());
        }
        else {
            builder.append("indexStatus=").append(indexStatus.name());
        }
        builder.append(", symbolSymbolLength=").append(symbolSymbolLength());
        builder.append(", symbolChars=").append(symbolChars());
        TradingSessionId tradingSessionId = tradingSessionId();
        if (tradingSessionId == null) {
            builder.append(", tradingSessionId=").append(tradingSessionIdRaw());
        }
        else {
            builder.append(", tradingSessionId=").append(tradingSessionId.name());
        }
        builder.append(", byteLengthField=").append(byteLengthField());
        builder.append(", effectiveBusinessDateChars=");
        Codec.appendText(builder, buffer, offset + offsetOfEffectiveBusinessDateChars(), 8);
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
