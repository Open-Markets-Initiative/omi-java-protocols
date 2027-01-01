package omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.messages.application;

import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums.BidaskType;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums.ProcessType;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Message;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.TextView;

/**
 * Represents the KOtcQuoteMessage message from the Koscom protocol.
 *
 * <p>
 * K-OTC Quote. Bid/ask quote with remaining quantity at the best price.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class KOtcQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "K Otc Quote Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 195;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 0;

    /**
     * Where {@link #dataSeqNumber()} starts, from the message's start.
     */
    public static final int DATA_SEQ_NUMBER_OFFSET = 12;

    /**
     * Where {@link #processType()} starts, from the message's start.
     */
    public static final int PROCESS_TYPE_OFFSET = 20;

    /**
     * Where {@link #quoteNumber()} starts, from the message's start.
     */
    public static final int QUOTE_NUMBER_OFFSET = 21;

    /**
     * Where {@link #originalQuoteNumber()} starts, from the message's start.
     */
    public static final int ORIGINAL_QUOTE_NUMBER_OFFSET = 27;

    /**
     * Where {@link #originalQuotePrice()} starts, from the message's start.
     */
    public static final int ORIGINAL_QUOTE_PRICE_OFFSET = 33;

    /**
     * Where {@link #bidaskType()} starts, from the message's start.
     */
    public static final int BIDASK_TYPE_OFFSET = 42;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 43;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 52;

    /**
     * Where {@link #subscriptionTime()} starts, from the message's start.
     */
    public static final int SUBSCRIPTION_TIME_OFFSET = 62;

    /**
     * Where {@link #totalRemainingQuantityOfAsk()} starts, from the message's start.
     */
    public static final int TOTAL_REMAINING_QUANTITY_OF_ASK_OFFSET = 68;

    /**
     * Where {@link #totalRemainingQuantityOfBid()} starts, from the message's start.
     */
    public static final int TOTAL_REMAINING_QUANTITY_OF_BID_OFFSET = 78;

    /**
     * Where {@link #askBestOrder()} starts, from the message's start.
     */
    public static final int ASK_BEST_ORDER_OFFSET = 88;

    /**
     * Where {@link #remainingQuantityOfAskBestOrder()} starts, from the message's start.
     */
    public static final int REMAINING_QUANTITY_OF_ASK_BEST_ORDER_OFFSET = 97;

    /**
     * Where {@link #bidBestOrder()} starts, from the message's start.
     */
    public static final int BID_BEST_ORDER_OFFSET = 107;

    /**
     * Where {@link #remainingQuantityOfBidBestOrder()} starts, from the message's start.
     */
    public static final int REMAINING_QUANTITY_OF_BID_BEST_ORDER_OFFSET = 116;

    /**
     * Where {@link #priceCompareRemainingQuantityOfOrder()} starts, from the message's start.
     */
    public static final int PRICE_COMPARE_REMAINING_QUANTITY_OF_ORDER_OFFSET = 126;

    /**
     * Where {@link #originalPriceCompareRemainingQuantityOfOrder()} starts, from the message's start.
     */
    public static final int ORIGINAL_PRICE_COMPARE_REMAINING_QUANTITY_OF_ORDER_OFFSET = 136;

    /**
     * Where {@link #securitiesCompanyNumber()} starts, from the message's start.
     */
    public static final int SECURITIES_COMPANY_NUMBER_OFFSET = 146;

    /**
     * Where {@link #branchName()} starts, from the message's start.
     */
    public static final int BRANCH_NAME_OFFSET = 149;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 194;

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView quoteNumberView = new TextView(6, (byte) ' ', false, true);

    private final TextView originalQuoteNumberView = new TextView(6, (byte) ' ', false, true);

    private final TextView originalQuotePriceView = new TextView(9, (byte) ' ', false, true);

    private final TextView subscriptionTimeView = new TextView(6, (byte) ' ', false, true);

    private final TextView branchNameView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public KOtcQuoteMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Standard Code(ISIN) ISIN ← ETN Symbol Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * Transmission seq. number.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long dataSeqNumber() {
        return Codec.getDigits(buffer, offset + DATA_SEQ_NUMBER_OFFSET, 8);
    }

    /**
     * 1: normal 2: correction 3: cancellation.
     *
     * @return the value, or null when the protocol declares none for {@link #processTypeRaw()}
     */
    public ProcessType processType() {
        return ProcessType.get(processTypeRaw());
    }

    /**
     * 1: normal 2: correction 3: cancellation.
     *
     * @return the value as it was sent
     */
    public char processTypeRaw() {
        return (char) (buffer.getByte(offset + PROCESS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Quote number in case of normal process.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteNumber() {
        return quoteNumberView.wrap(buffer, offset + QUOTE_NUMBER_OFFSET);
    }

    /**
     * Quote number in case of normal process.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long quoteNumberRaw() {
        return Codec.getUnsigned6BE(buffer, offset + QUOTE_NUMBER_OFFSET);
    }

    /**
     * Normal: 0, in case of correction/cancellation, relevant original quote is number.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originalQuoteNumber() {
        return originalQuoteNumberView.wrap(buffer, offset + ORIGINAL_QUOTE_NUMBER_OFFSET);
    }

    /**
     * Normal: 0, in case of correction/cancellation, relevant original quote is number.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long originalQuoteNumberRaw() {
        return Codec.getUnsigned6BE(buffer, offset + ORIGINAL_QUOTE_NUMBER_OFFSET);
    }

    /**
     * Normal: 0, in case of correction/cancellation, original price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originalQuotePrice() {
        return originalQuotePriceView.wrap(buffer, offset + ORIGINAL_QUOTE_PRICE_OFFSET);
    }

    /**
     * 1: ask, 2:bid.
     *
     * @return the value, or null when the protocol declares none for {@link #bidaskTypeRaw()}
     */
    public BidaskType bidaskType() {
        return BidaskType.get(bidaskTypeRaw());
    }

    /**
     * 1: ask, 2:bid.
     *
     * @return the value as it was sent
     */
    public char bidaskTypeRaw() {
        return (char) (buffer.getByte(offset + BIDASK_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Normal: order price Correction: correction price.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long price() {
        return Codec.getDigits(buffer, offset + PRICE_OFFSET, 9);
    }

    /**
     * Normal: order quantity Correction/cancellation: actual correction/cancellation quantity.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long quantity() {
        return Codec.getDigits(buffer, offset + QUANTITY_OFFSET, 10);
    }

    /**
     * Subscription time.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView subscriptionTime() {
        return subscriptionTimeView.wrap(buffer, offset + SUBSCRIPTION_TIME_OFFSET);
    }

    /**
     * Subscription time.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long subscriptionTimeRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SUBSCRIPTION_TIME_OFFSET);
    }

    /**
     * Total remaining quantity of ask.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalRemainingQuantityOfAsk() {
        return Codec.getDigits(buffer, offset + TOTAL_REMAINING_QUANTITY_OF_ASK_OFFSET, 10);
    }

    /**
     * Total remaining quantity of bid.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalRemainingQuantityOfBid() {
        return Codec.getDigits(buffer, offset + TOTAL_REMAINING_QUANTITY_OF_BID_OFFSET, 10);
    }

    /**
     * Ask best order.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askBestOrder() {
        return Codec.getDigits(buffer, offset + ASK_BEST_ORDER_OFFSET, 9);
    }

    /**
     * Remaining quantity of ask best order.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long remainingQuantityOfAskBestOrder() {
        return Codec.getDigits(buffer, offset + REMAINING_QUANTITY_OF_ASK_BEST_ORDER_OFFSET, 10);
    }

    /**
     * Bid best order.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidBestOrder() {
        return Codec.getDigits(buffer, offset + BID_BEST_ORDER_OFFSET, 9);
    }

    /**
     * Remaining quantity of bid best order.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long remainingQuantityOfBidBestOrder() {
        return Codec.getDigits(buffer, offset + REMAINING_QUANTITY_OF_BID_BEST_ORDER_OFFSET, 10);
    }

    /**
     * Normal: remaining quantity of order Correction: remaining quantity of correction.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long priceCompareRemainingQuantityOfOrder() {
        return Codec.getDigits(buffer, offset + PRICE_COMPARE_REMAINING_QUANTITY_OF_ORDER_OFFSET, 10);
    }

    /**
     * Normal: 0, in case of correction/cancellation, original remaining quantity.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long originalPriceCompareRemainingQuantityOfOrder() {
        return Codec.getDigits(buffer, offset + ORIGINAL_PRICE_COMPARE_REMAINING_QUANTITY_OF_ORDER_OFFSET, 10);
    }

    /**
     * Refer to trading original type code.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long securitiesCompanyNumber() {
        return Codec.getDigits(buffer, offset + SECURITIES_COMPANY_NUMBER_OFFSET, 3);
    }

    /**
     * SPACE.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView branchName() {
        return branchNameView.wrap(buffer, offset + BRANCH_NAME_OFFSET);
    }

    /**
     * End of text sentinel (0xFF). Workbook field name: 정보분배메세지종료키워드.
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * End of text sentinel (0xFF). Workbook field name: 정보분배메세지종료키워드.
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("isin=").append(isin());
        builder.append(", dataSeqNumber=");
        Codec.appendText(builder, buffer, offset + DATA_SEQ_NUMBER_OFFSET, 8);
        ProcessType processType = processType();
        if (processType == null) {
            builder.append(", processType=").append(processTypeRaw());
        }
        else {
            builder.append(", processType=").append(processType.name());
        }
        builder.append(", quoteNumber=").append(quoteNumber());
        builder.append(", originalQuoteNumber=").append(originalQuoteNumber());
        builder.append(", originalQuotePrice=").append(originalQuotePrice());
        BidaskType bidaskType = bidaskType();
        if (bidaskType == null) {
            builder.append(", bidaskType=").append(bidaskTypeRaw());
        }
        else {
            builder.append(", bidaskType=").append(bidaskType.name());
        }
        builder.append(", price=");
        Codec.appendText(builder, buffer, offset + PRICE_OFFSET, 9);
        builder.append(", quantity=");
        Codec.appendText(builder, buffer, offset + QUANTITY_OFFSET, 10);
        builder.append(", subscriptionTime=").append(subscriptionTime());
        builder.append(", totalRemainingQuantityOfAsk=");
        Codec.appendText(builder, buffer, offset + TOTAL_REMAINING_QUANTITY_OF_ASK_OFFSET, 10);
        builder.append(", totalRemainingQuantityOfBid=");
        Codec.appendText(builder, buffer, offset + TOTAL_REMAINING_QUANTITY_OF_BID_OFFSET, 10);
        builder.append(", askBestOrder=");
        Codec.appendText(builder, buffer, offset + ASK_BEST_ORDER_OFFSET, 9);
        builder.append(", remainingQuantityOfAskBestOrder=");
        Codec.appendText(builder, buffer, offset + REMAINING_QUANTITY_OF_ASK_BEST_ORDER_OFFSET, 10);
        builder.append(", bidBestOrder=");
        Codec.appendText(builder, buffer, offset + BID_BEST_ORDER_OFFSET, 9);
        builder.append(", remainingQuantityOfBidBestOrder=");
        Codec.appendText(builder, buffer, offset + REMAINING_QUANTITY_OF_BID_BEST_ORDER_OFFSET, 10);
        builder.append(", priceCompareRemainingQuantityOfOrder=");
        Codec.appendText(builder, buffer, offset + PRICE_COMPARE_REMAINING_QUANTITY_OF_ORDER_OFFSET, 10);
        builder.append(", originalPriceCompareRemainingQuantityOfOrder=");
        Codec.appendText(builder, buffer, offset + ORIGINAL_PRICE_COMPARE_REMAINING_QUANTITY_OF_ORDER_OFFSET, 10);
        builder.append(", securitiesCompanyNumber=");
        Codec.appendText(builder, buffer, offset + SECURITIES_COMPANY_NUMBER_OFFSET, 3);
        builder.append(", branchName=").append(branchName());
        EndKeyword endKeyword = endKeyword();
        if (endKeyword == null) {
            builder.append(", endKeyword=").append(endKeywordRaw());
        }
        else {
            builder.append(", endKeyword=").append(endKeyword.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
