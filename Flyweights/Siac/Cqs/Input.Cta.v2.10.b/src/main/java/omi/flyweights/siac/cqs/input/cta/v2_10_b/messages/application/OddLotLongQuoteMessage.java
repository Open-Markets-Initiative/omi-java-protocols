package omi.flyweights.siac.cqs.input.cta.v2_10_b.messages.application;

import omi.flyweights.siac.cqs.input.cta.v2_10_b.enums.ClearPriorOddLotQuotes;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.groups.OddLotBidLongQuoteAppendageEntry;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.groups.OddLotBidLongQuoteAppendageList;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.groups.OddLotOfferLongQuoteAppendageEntry;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.groups.OddLotOfferLongQuoteAppendageList;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.Flyweight;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.Message;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.TextView;

/**
 * Represents the OddLotLongQuoteMessage message from the Input protocol.
 *
 * <p>
 * Reports odd lot bids and offers via optional repeatable Odd Lot Long Quote Appendages. Used when there is no round lot update.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OddLotLongQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Odd Lot Long Quote Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 14;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 0;

    /**
     * Where {@link #clearPriorOddLotQuotes()} starts, from the message's start.
     */
    public static final int CLEAR_PRIOR_ODD_LOT_QUOTES_OFFSET = 11;

    /**
     * Where {@link #countOfOddLotBidAppendages()} starts, from the message's start.
     */
    public static final int COUNT_OF_ODD_LOT_BID_APPENDAGES_OFFSET = 12;

    /**
     * Where {@link #countOfOddLotOfferAppendages()} starts, from the message's start.
     */
    public static final int COUNT_OF_ODD_LOT_OFFER_APPENDAGES_OFFSET = 13;

    /**
     * Where {@link #oddLotBidLongQuoteAppendage()} starts, from the message's start.
     */
    public static final int ODD_LOT_BID_LONG_QUOTE_APPENDAGE_OFFSET = 14;

    private final TextView securitySymbolView = new TextView(11, (byte) ' ', false, true);

    private final OddLotBidLongQuoteAppendageList oddLotBidLongQuoteAppendageList = new OddLotBidLongQuoteAppendageList();

    private final OddLotOfferLongQuoteAppendageList oddLotOfferLongQuoteAppendageList = new OddLotOfferLongQuoteAppendageList();

    private int oddLotBidLongQuoteAppendageStart;

    private int oddLotBidLongQuoteAppendageCount;

    private int oddLotBidLongQuoteAppendageStride;

    private int oddLotBidLongQuoteAppendageEnd;

    private int oddLotOfferLongQuoteAppendageStart;

    private int oddLotOfferLongQuoteAppendageCount;

    private int oddLotOfferLongQuoteAppendageStride;

    private int oddLotOfferLongQuoteAppendageEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OddLotLongQuoteMessage() {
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

        at = ODD_LOT_BID_LONG_QUOTE_APPENDAGE_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = countOfOddLotBidAppendages();
        stride = OddLotBidLongQuoteAppendageEntry.BYTE_LENGTH;
        oddLotBidLongQuoteAppendageStart = (int) at;
        oddLotBidLongQuoteAppendageCount = (int) count;
        oddLotBidLongQuoteAppendageStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        oddLotBidLongQuoteAppendageEnd = (int) at;

        at = oddLotBidLongQuoteAppendageEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = countOfOddLotOfferAppendages();
        stride = OddLotOfferLongQuoteAppendageEntry.BYTE_LENGTH;
        oddLotOfferLongQuoteAppendageStart = (int) at;
        oddLotOfferLongQuoteAppendageCount = (int) count;
        oddLotOfferLongQuoteAppendageStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        oddLotOfferLongQuoteAppendageEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Left justified, space-filled. Root symbol may be 1 to 6 characters with remaining characters available for possible suffixes
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Identifies whether to clear all previously reported odd lot bids and/or offers for the Participant
     *
     * @return the value, or null when the protocol declares none for {@link #clearPriorOddLotQuotesRaw()}
     */
    public ClearPriorOddLotQuotes clearPriorOddLotQuotes() {
        return ClearPriorOddLotQuotes.get(clearPriorOddLotQuotesRaw());
    }

    /**
     * Identifies whether to clear all previously reported odd lot bids and/or offers for the Participant
     *
     * @return the value as it was sent
     */
    public char clearPriorOddLotQuotesRaw() {
        return (char) (buffer.getByte(offset + CLEAR_PRIOR_ODD_LOT_QUOTES_OFFSET) & 0xFF);
    }

    /**
     * Number of odd lot bid appendages on a quote message. Optional set to zero. Bid appendages are populated before any offer appendage
     *
     * @return the value
     */
    public short countOfOddLotBidAppendages() {
        return (short) (buffer.getByte(offset + COUNT_OF_ODD_LOT_BID_APPENDAGES_OFFSET) & 0xFF);
    }

    /**
     * Number of odd lot offer appendages on a quote message. Optional set to zero. Offer appendages are populated after any odd lot bid appendages
     *
     * @return the value
     */
    public short countOfOddLotOfferAppendages() {
        return (short) (buffer.getByte(offset + COUNT_OF_ODD_LOT_OFFER_APPENDAGES_OFFSET) & 0xFF);
    }

    /**
     * Repeating Odd Lot Long Quote Appendage for the bid side
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #countOfOddLotBidAppendages()} counts
     */
    public OddLotBidLongQuoteAppendageList oddLotBidLongQuoteAppendage() {
        return oddLotBidLongQuoteAppendageList.wrap(buffer, offset + oddLotBidLongQuoteAppendageStart, oddLotBidLongQuoteAppendageCount);
    }

    /**
     * Repeating Odd Lot Long Quote Appendage for the offer side
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #countOfOddLotOfferAppendages()} counts
     */
    public OddLotOfferLongQuoteAppendageList oddLotOfferLongQuoteAppendage() {
        return oddLotOfferLongQuoteAppendageList.wrap(buffer, offset + oddLotOfferLongQuoteAppendageStart, oddLotOfferLongQuoteAppendageCount);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securitySymbol=").append(securitySymbol());
        ClearPriorOddLotQuotes clearPriorOddLotQuotes = clearPriorOddLotQuotes();
        if (clearPriorOddLotQuotes == null) {
            builder.append(", clearPriorOddLotQuotes=").append(clearPriorOddLotQuotesRaw());
        }
        else {
            builder.append(", clearPriorOddLotQuotes=").append(clearPriorOddLotQuotes.name());
        }
        builder.append(", countOfOddLotBidAppendages=").append(countOfOddLotBidAppendages());
        builder.append(", countOfOddLotOfferAppendages=").append(countOfOddLotOfferAppendages());
        builder.append(", oddLotBidLongQuoteAppendage=[");
        OddLotBidLongQuoteAppendageList entries = oddLotBidLongQuoteAppendage();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", oddLotOfferLongQuoteAppendage=[");
        OddLotOfferLongQuoteAppendageList entries1 = oddLotOfferLongQuoteAppendage();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
