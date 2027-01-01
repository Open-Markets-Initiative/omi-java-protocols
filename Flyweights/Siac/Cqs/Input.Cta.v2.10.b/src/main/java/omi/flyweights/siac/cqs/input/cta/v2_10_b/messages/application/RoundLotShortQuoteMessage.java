package omi.flyweights.siac.cqs.input.cta.v2_10_b.messages.application;

import omi.flyweights.siac.cqs.input.cta.v2_10_b.enums.ClearPriorOddLotQuotes;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.groups.OddLotBidShortQuoteAppendageEntry;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.groups.OddLotBidShortQuoteAppendageList;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.groups.OddLotOfferShortQuoteAppendageEntry;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.groups.OddLotOfferShortQuoteAppendageList;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.Codec;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.Flyweight;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.Message;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.TextView;

/**
 * Represents the RoundLotShortQuoteMessage message from the Input protocol.
 *
 * <p>
 * Reports round lot quotes for a symbol when the quote meets Short Quote criteria. Odd lot bids and/or offers can be included via optional Odd Lot Short Quote Appendages.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RoundLotShortQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Round Lot Short Quote Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 16;

    /**
     * Where {@link #securitySymbolShort()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_SHORT_OFFSET = 0;

    /**
     * Where {@link #roundLotBidPriceShort()} starts, from the message's start.
     */
    public static final int ROUND_LOT_BID_PRICE_SHORT_OFFSET = 5;

    /**
     * The decimal places of {@link #roundLotBidPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int ROUND_LOT_BID_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #roundLotBidSizeShort()} starts, from the message's start.
     */
    public static final int ROUND_LOT_BID_SIZE_SHORT_OFFSET = 7;

    /**
     * Where {@link #roundLotOfferPriceShort()} starts, from the message's start.
     */
    public static final int ROUND_LOT_OFFER_PRICE_SHORT_OFFSET = 9;

    /**
     * The decimal places of {@link #roundLotOfferPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int ROUND_LOT_OFFER_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #roundLotOfferSizeShort()} starts, from the message's start.
     */
    public static final int ROUND_LOT_OFFER_SIZE_SHORT_OFFSET = 11;

    /**
     * Where {@link #clearPriorOddLotQuotes()} starts, from the message's start.
     */
    public static final int CLEAR_PRIOR_ODD_LOT_QUOTES_OFFSET = 13;

    /**
     * Where {@link #countOfOddLotBidAppendages()} starts, from the message's start.
     */
    public static final int COUNT_OF_ODD_LOT_BID_APPENDAGES_OFFSET = 14;

    /**
     * Where {@link #countOfOddLotOfferAppendages()} starts, from the message's start.
     */
    public static final int COUNT_OF_ODD_LOT_OFFER_APPENDAGES_OFFSET = 15;

    /**
     * Where {@link #oddLotBidShortQuoteAppendage()} starts, from the message's start.
     */
    public static final int ODD_LOT_BID_SHORT_QUOTE_APPENDAGE_OFFSET = 16;

    private final TextView securitySymbolShortView = new TextView(5, (byte) ' ', false, true);

    private final OddLotBidShortQuoteAppendageList oddLotBidShortQuoteAppendageList = new OddLotBidShortQuoteAppendageList();

    private final OddLotOfferShortQuoteAppendageList oddLotOfferShortQuoteAppendageList = new OddLotOfferShortQuoteAppendageList();

    private int oddLotBidShortQuoteAppendageStart;

    private int oddLotBidShortQuoteAppendageCount;

    private int oddLotBidShortQuoteAppendageStride;

    private int oddLotBidShortQuoteAppendageEnd;

    private int oddLotOfferShortQuoteAppendageStart;

    private int oddLotOfferShortQuoteAppendageCount;

    private int oddLotOfferShortQuoteAppendageStride;

    private int oddLotOfferShortQuoteAppendageEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RoundLotShortQuoteMessage() {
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

        at = ODD_LOT_BID_SHORT_QUOTE_APPENDAGE_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = countOfOddLotBidAppendages();
        stride = OddLotBidShortQuoteAppendageEntry.BYTE_LENGTH;
        oddLotBidShortQuoteAppendageStart = (int) at;
        oddLotBidShortQuoteAppendageCount = (int) count;
        oddLotBidShortQuoteAppendageStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        oddLotBidShortQuoteAppendageEnd = (int) at;

        at = oddLotBidShortQuoteAppendageEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = countOfOddLotOfferAppendages();
        stride = OddLotOfferShortQuoteAppendageEntry.BYTE_LENGTH;
        oddLotOfferShortQuoteAppendageStart = (int) at;
        oddLotOfferShortQuoteAppendageCount = (int) count;
        oddLotOfferShortQuoteAppendageStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        oddLotOfferShortQuoteAppendageEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Left justified, space-filled. Short form security symbol used in Short Quote messages
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbolShort() {
        return securitySymbolShortView.wrap(buffer, offset + SECURITY_SYMBOL_SHORT_OFFSET);
    }

    /**
     * Left justified, space-filled. Short form security symbol used in Short Quote messages
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securitySymbolShortRaw() {
        return Codec.getUnsigned5BE(buffer, offset + SECURITY_SYMBOL_SHORT_OFFSET);
    }

    /**
     * Round Lot bid price (Short form). Implied 2 decimal places
     *
     * @return the raw integer, the value times ten to the power of ROUND_LOT_BID_PRICE_SHORT_DECIMALS
     */
    public int roundLotBidPriceShort() {
        return Codec.getShortBE(buffer, offset + ROUND_LOT_BID_PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Round Lot bid size (Short form)
     *
     * @return the value
     */
    public int roundLotBidSizeShort() {
        return Codec.getShortBE(buffer, offset + ROUND_LOT_BID_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Round Lot offer price (Short form). Implied 2 decimal places
     *
     * @return the raw integer, the value times ten to the power of ROUND_LOT_OFFER_PRICE_SHORT_DECIMALS
     */
    public int roundLotOfferPriceShort() {
        return Codec.getShortBE(buffer, offset + ROUND_LOT_OFFER_PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Round Lot offer size (Short form)
     *
     * @return the value
     */
    public int roundLotOfferSizeShort() {
        return Codec.getShortBE(buffer, offset + ROUND_LOT_OFFER_SIZE_SHORT_OFFSET) & 0xFFFF;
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
     * Repeating Odd Lot Short Quote Appendage for the bid side
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #countOfOddLotBidAppendages()} counts
     */
    public OddLotBidShortQuoteAppendageList oddLotBidShortQuoteAppendage() {
        return oddLotBidShortQuoteAppendageList.wrap(buffer, offset + oddLotBidShortQuoteAppendageStart, oddLotBidShortQuoteAppendageCount);
    }

    /**
     * Repeating Odd Lot Short Quote Appendage for the offer side
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #countOfOddLotOfferAppendages()} counts
     */
    public OddLotOfferShortQuoteAppendageList oddLotOfferShortQuoteAppendage() {
        return oddLotOfferShortQuoteAppendageList.wrap(buffer, offset + oddLotOfferShortQuoteAppendageStart, oddLotOfferShortQuoteAppendageCount);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securitySymbolShort=").append(securitySymbolShort());
        builder.append(", roundLotBidPriceShort=").append(roundLotBidPriceShort());
        builder.append(", roundLotBidSizeShort=").append(roundLotBidSizeShort());
        builder.append(", roundLotOfferPriceShort=").append(roundLotOfferPriceShort());
        builder.append(", roundLotOfferSizeShort=").append(roundLotOfferSizeShort());
        ClearPriorOddLotQuotes clearPriorOddLotQuotes = clearPriorOddLotQuotes();
        if (clearPriorOddLotQuotes == null) {
            builder.append(", clearPriorOddLotQuotes=").append(clearPriorOddLotQuotesRaw());
        }
        else {
            builder.append(", clearPriorOddLotQuotes=").append(clearPriorOddLotQuotes.name());
        }
        builder.append(", countOfOddLotBidAppendages=").append(countOfOddLotBidAppendages());
        builder.append(", countOfOddLotOfferAppendages=").append(countOfOddLotOfferAppendages());
        builder.append(", oddLotBidShortQuoteAppendage=[");
        OddLotBidShortQuoteAppendageList entries = oddLotBidShortQuoteAppendage();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", oddLotOfferShortQuoteAppendage=[");
        OddLotOfferShortQuoteAppendageList entries1 = oddLotOfferShortQuoteAppendage();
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
