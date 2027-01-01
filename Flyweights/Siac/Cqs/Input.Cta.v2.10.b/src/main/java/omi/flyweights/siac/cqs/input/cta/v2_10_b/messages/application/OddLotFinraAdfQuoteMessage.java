package omi.flyweights.siac.cqs.input.cta.v2_10_b.messages.application;

import omi.flyweights.siac.cqs.input.cta.v2_10_b.enums.ClearPriorOddLotQuotes;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.groups.OddLotBidExtendedQuoteAppendageEntry;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.groups.OddLotBidExtendedQuoteAppendageList;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.groups.OddLotOfferExtendedQuoteAppendageEntry;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.groups.OddLotOfferExtendedQuoteAppendageList;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.Flyweight;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.Message;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.TextView;

/**
 * Represents the OddLotFinraAdfQuoteMessage message from the Input protocol.
 *
 * <p>
 * Used only by FINRA ADF to report odd lot bids and offers via optional repeatable Odd Lot Extended Quote Appendages.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OddLotFinraAdfQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Odd Lot Finra Adf Quote Message";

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
     * Where {@link #oddLotBidExtendedQuoteAppendage()} starts, from the message's start.
     */
    public static final int ODD_LOT_BID_EXTENDED_QUOTE_APPENDAGE_OFFSET = 14;

    private final TextView securitySymbolView = new TextView(11, (byte) ' ', false, true);

    private final OddLotBidExtendedQuoteAppendageList oddLotBidExtendedQuoteAppendageList = new OddLotBidExtendedQuoteAppendageList();

    private final OddLotOfferExtendedQuoteAppendageList oddLotOfferExtendedQuoteAppendageList = new OddLotOfferExtendedQuoteAppendageList();

    private int oddLotBidExtendedQuoteAppendageStart;

    private int oddLotBidExtendedQuoteAppendageCount;

    private int oddLotBidExtendedQuoteAppendageStride;

    private int oddLotBidExtendedQuoteAppendageEnd;

    private int oddLotOfferExtendedQuoteAppendageStart;

    private int oddLotOfferExtendedQuoteAppendageCount;

    private int oddLotOfferExtendedQuoteAppendageStride;

    private int oddLotOfferExtendedQuoteAppendageEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OddLotFinraAdfQuoteMessage() {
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

        at = ODD_LOT_BID_EXTENDED_QUOTE_APPENDAGE_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = countOfOddLotBidAppendages();
        stride = OddLotBidExtendedQuoteAppendageEntry.BYTE_LENGTH;
        oddLotBidExtendedQuoteAppendageStart = (int) at;
        oddLotBidExtendedQuoteAppendageCount = (int) count;
        oddLotBidExtendedQuoteAppendageStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        oddLotBidExtendedQuoteAppendageEnd = (int) at;

        at = oddLotBidExtendedQuoteAppendageEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = countOfOddLotOfferAppendages();
        stride = OddLotOfferExtendedQuoteAppendageEntry.BYTE_LENGTH;
        oddLotOfferExtendedQuoteAppendageStart = (int) at;
        oddLotOfferExtendedQuoteAppendageCount = (int) count;
        oddLotOfferExtendedQuoteAppendageStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        oddLotOfferExtendedQuoteAppendageEnd = (int) at;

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
     * Repeating Odd Lot Extended Quote Appendage for the bid side, including FINRA Market Maker ID
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #countOfOddLotBidAppendages()} counts
     */
    public OddLotBidExtendedQuoteAppendageList oddLotBidExtendedQuoteAppendage() {
        return oddLotBidExtendedQuoteAppendageList.wrap(buffer, offset + oddLotBidExtendedQuoteAppendageStart, oddLotBidExtendedQuoteAppendageCount);
    }

    /**
     * Repeating Odd Lot Extended Quote Appendage for the offer side, including FINRA Market Maker ID
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #countOfOddLotOfferAppendages()} counts
     */
    public OddLotOfferExtendedQuoteAppendageList oddLotOfferExtendedQuoteAppendage() {
        return oddLotOfferExtendedQuoteAppendageList.wrap(buffer, offset + oddLotOfferExtendedQuoteAppendageStart, oddLotOfferExtendedQuoteAppendageCount);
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
        builder.append(", oddLotBidExtendedQuoteAppendage=[");
        OddLotBidExtendedQuoteAppendageList entries = oddLotBidExtendedQuoteAppendage();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", oddLotOfferExtendedQuoteAppendage=[");
        OddLotOfferExtendedQuoteAppendageList entries1 = oddLotOfferExtendedQuoteAppendage();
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
