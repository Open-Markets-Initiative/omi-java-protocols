package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.ClosingPriceTypeCode;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.TextView;

/**
 * Represents the IssueClosingMessage message from the BondA protocol.
 *
 * <p>
 * Bonds Issue Closing. Reports per-issue closing event with closing price.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IssueClosingMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Issue Closing Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #boardId()} starts, from the message's start.
     */
    public static final int BOARD_ID_OFFSET = 8;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 10;

    /**
     * Where {@link #durationOfTermRepo()} starts, from the message's start.
     */
    public static final int DURATION_OF_TERM_REPO_OFFSET = 22;

    /**
     * Where {@link #closingPrice()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_OFFSET = 26;

    /**
     * Where {@link #closingPriceYield()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_YIELD_OFFSET = 37;

    /**
     * The decimal places of {@link #closingPriceYield()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int CLOSING_PRICE_YIELD_DECIMALS = 6;

    /**
     * Where {@link #closingPriceTypeCode()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_TYPE_CODE_OFFSET = 50;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 51;

    private final TextView boardIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView closingPriceView = new TextView(11, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IssueClosingMessage() {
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
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long messageSequenceNumber() {
        return Codec.getDigits(buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
    }

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView boardId() {
        return boardIdView.wrap(buffer, offset + BOARD_ID_OFFSET);
    }

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long boardIdRaw() {
        return (Codec.getShortBE(buffer, offset + BOARD_ID_OFFSET) & 0xFFFFL);
    }

    /**
     * ISIN Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days)
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long durationOfTermRepo() {
        return Codec.getDigits(buffer, offset + DURATION_OF_TERM_REPO_OFFSET, 4);
    }

    /**
     * Closing price on the day's regular session.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView closingPrice() {
        return closingPriceView.wrap(buffer, offset + CLOSING_PRICE_OFFSET);
    }

    /**
     * Closing Price_Yield.
     *
     * @return the raw integer, the value times ten to the power of CLOSING_PRICE_YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long closingPriceYield() {
        return Codec.getTextDecimal(buffer, offset + CLOSING_PRICE_YIELD_OFFSET, 13, 6, true);
    }

    /**
     * 1: Closing price 2: Quotation 3: No Trades 4: Quotation of an Issue of which base price is settled with a today's single price.
     *
     * @return the value, or null when the protocol declares none for {@link #closingPriceTypeCodeRaw()}
     */
    public ClosingPriceTypeCode closingPriceTypeCode() {
        return ClosingPriceTypeCode.get(closingPriceTypeCodeRaw());
    }

    /**
     * 1: Closing price 2: Quotation 3: No Trades 4: Quotation of an Issue of which base price is settled with a today's single price.
     *
     * @return the value as it was sent
     */
    public char closingPriceTypeCodeRaw() {
        return (char) (buffer.getByte(offset + CLOSING_PRICE_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * A keyword indicating the end of a message. (%HFF)
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * A keyword indicating the end of a message. (%HFF)
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageSequenceNumber=");
        Codec.appendText(builder, buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
        builder.append(", boardId=").append(boardId());
        builder.append(", isinCode=").append(isinCode());
        builder.append(", durationOfTermRepo=");
        Codec.appendText(builder, buffer, offset + DURATION_OF_TERM_REPO_OFFSET, 4);
        builder.append(", closingPrice=").append(closingPrice());
        builder.append(", closingPriceYield=");
        Codec.appendText(builder, buffer, offset + CLOSING_PRICE_YIELD_OFFSET, 13);
        ClosingPriceTypeCode closingPriceTypeCode = closingPriceTypeCode();
        if (closingPriceTypeCode == null) {
            builder.append(", closingPriceTypeCode=").append(closingPriceTypeCodeRaw());
        }
        else {
            builder.append(", closingPriceTypeCode=").append(closingPriceTypeCode.name());
        }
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
