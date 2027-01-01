package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.messages.application;

import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.groups.QuoteLevelEntry;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.groups.QuoteLevelList;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Codec;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.DecodeException;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Flyweight;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Message;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.TextView;

/**
 * Represents the QuoteMessage message from the RealTime protocol.
 *
 * <p>
 * Transmitted when at least one side of the supported Quote levels for the given instrument becomes changed. The Ids will not send a Quote level that contains no data
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Message";

    /**
     * The least length of the message in bytes, with no Quote Level entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 18;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #quoteLevels()} starts, from the message's start.
     */
    public static final int QUOTE_LEVELS_OFFSET = 15;

    /**
     * Where {@link #quoteLevel()} starts, from the message's start.
     */
    public static final int QUOTE_LEVEL_OFFSET = 18;

    private final TextView symbolView = new TextView(15, (byte) ' ', false, true);

    private final QuoteLevelList quoteLevelList = new QuoteLevelList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Quote Level entries as {@link #quoteLevels()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     * @throws DecodeException when the count is not digits
     */
    @Override
    public int byteLength() {
        long length = QUOTE_LEVEL_OFFSET + quoteLevelCount() * QuoteLevelEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    private long quoteLevelCount() {
        long count = quoteLevels();
        if (count < 0) {
            throw new DecodeException("Quote Message counts its Quote Level entries in characters that are not digits");
        }
        return count;
    }

    /**
     * The Instrument's fifteen character symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * The number of Bid and Ask levels contained in this message for the given instrument
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long quoteLevels() {
        return Codec.getDigits(buffer, offset + QUOTE_LEVELS_OFFSET, 3);
    }

    /**
     * One Bid and Ask level of the given instrument, repeated as many times as the Quote Levels field states
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #quoteLevels()} counts
     */
    public QuoteLevelList quoteLevel() {
        return quoteLevelList.wrap(buffer, offset + QUOTE_LEVEL_OFFSET, (int) quoteLevelCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", quoteLevels=");
        Codec.appendText(builder, buffer, offset + QUOTE_LEVELS_OFFSET, 3);
        builder.append(", quoteLevel=[");
        QuoteLevelList entries = quoteLevel();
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
