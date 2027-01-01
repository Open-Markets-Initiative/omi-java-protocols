package omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.types.TextView;

/**
 * Represents the SecuritiesTopFiveTradersActivitiesMessage message from the SecuritiesB protocol.
 *
 * <p>
 * Top Five Traders' Activities for KOSPI (Securities A). Top Five Traders' Activities (IFMSSTD0006). Ask/bid member number, traded volume and value for the top five member firms per issue.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecuritiesTopFiveTradersActivitiesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Securities Top Five Traders Activities Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 409;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 0;

    /**
     * Where {@link #aDesignatedNumberForAnIssue()} starts, from the message's start.
     */
    public static final int A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET = 12;

    /**
     * Where {@link #memberNumber1ForAsk()} starts, from the message's start.
     */
    public static final int MEMBER_NUMBER_1_FOR_ASK_OFFSET = 18;

    /**
     * Where {@link #askTradingVolume1()} starts, from the message's start.
     */
    public static final int ASK_TRADING_VOLUME_1_OFFSET = 23;

    /**
     * Where {@link #askTradingValue1()} starts, from the message's start.
     */
    public static final int ASK_TRADING_VALUE_1_OFFSET = 35;

    /**
     * The decimal places of {@link #askTradingValue1()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ASK_TRADING_VALUE_1_DECIMALS = 3;

    /**
     * Where {@link #memberNumber1ForBid()} starts, from the message's start.
     */
    public static final int MEMBER_NUMBER_1_FOR_BID_OFFSET = 57;

    /**
     * Where {@link #bidTradingVolume1()} starts, from the message's start.
     */
    public static final int BID_TRADING_VOLUME_1_OFFSET = 62;

    /**
     * Where {@link #bidTradingValue1()} starts, from the message's start.
     */
    public static final int BID_TRADING_VALUE_1_OFFSET = 74;

    /**
     * The decimal places of {@link #bidTradingValue1()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int BID_TRADING_VALUE_1_DECIMALS = 3;

    /**
     * Where {@link #memberNumber2ForAsk()} starts, from the message's start.
     */
    public static final int MEMBER_NUMBER_2_FOR_ASK_OFFSET = 96;

    /**
     * Where {@link #askTradingVolume2()} starts, from the message's start.
     */
    public static final int ASK_TRADING_VOLUME_2_OFFSET = 101;

    /**
     * Where {@link #askTradingValue2()} starts, from the message's start.
     */
    public static final int ASK_TRADING_VALUE_2_OFFSET = 113;

    /**
     * The decimal places of {@link #askTradingValue2()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ASK_TRADING_VALUE_2_DECIMALS = 3;

    /**
     * Where {@link #memberNumber2ForBid()} starts, from the message's start.
     */
    public static final int MEMBER_NUMBER_2_FOR_BID_OFFSET = 135;

    /**
     * Where {@link #bidTradingVolume2()} starts, from the message's start.
     */
    public static final int BID_TRADING_VOLUME_2_OFFSET = 140;

    /**
     * Where {@link #bidTradingValue2()} starts, from the message's start.
     */
    public static final int BID_TRADING_VALUE_2_OFFSET = 152;

    /**
     * The decimal places of {@link #bidTradingValue2()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int BID_TRADING_VALUE_2_DECIMALS = 3;

    /**
     * Where {@link #memberNumber3ForAsk()} starts, from the message's start.
     */
    public static final int MEMBER_NUMBER_3_FOR_ASK_OFFSET = 174;

    /**
     * Where {@link #askTradingVolume3()} starts, from the message's start.
     */
    public static final int ASK_TRADING_VOLUME_3_OFFSET = 179;

    /**
     * Where {@link #askTradingValue3()} starts, from the message's start.
     */
    public static final int ASK_TRADING_VALUE_3_OFFSET = 191;

    /**
     * The decimal places of {@link #askTradingValue3()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ASK_TRADING_VALUE_3_DECIMALS = 3;

    /**
     * Where {@link #memberNumber3ForBid()} starts, from the message's start.
     */
    public static final int MEMBER_NUMBER_3_FOR_BID_OFFSET = 213;

    /**
     * Where {@link #bidTradingVolume3()} starts, from the message's start.
     */
    public static final int BID_TRADING_VOLUME_3_OFFSET = 218;

    /**
     * Where {@link #bidTradingValue3()} starts, from the message's start.
     */
    public static final int BID_TRADING_VALUE_3_OFFSET = 230;

    /**
     * The decimal places of {@link #bidTradingValue3()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int BID_TRADING_VALUE_3_DECIMALS = 3;

    /**
     * Where {@link #memberNumber4ForAsk()} starts, from the message's start.
     */
    public static final int MEMBER_NUMBER_4_FOR_ASK_OFFSET = 252;

    /**
     * Where {@link #askTradingVolume4()} starts, from the message's start.
     */
    public static final int ASK_TRADING_VOLUME_4_OFFSET = 257;

    /**
     * Where {@link #askTradingValue4()} starts, from the message's start.
     */
    public static final int ASK_TRADING_VALUE_4_OFFSET = 269;

    /**
     * The decimal places of {@link #askTradingValue4()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ASK_TRADING_VALUE_4_DECIMALS = 3;

    /**
     * Where {@link #memberNumber4ForBid()} starts, from the message's start.
     */
    public static final int MEMBER_NUMBER_4_FOR_BID_OFFSET = 291;

    /**
     * Where {@link #bidTradingVolume4()} starts, from the message's start.
     */
    public static final int BID_TRADING_VOLUME_4_OFFSET = 296;

    /**
     * Where {@link #bidTradingValue4()} starts, from the message's start.
     */
    public static final int BID_TRADING_VALUE_4_OFFSET = 308;

    /**
     * The decimal places of {@link #bidTradingValue4()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int BID_TRADING_VALUE_4_DECIMALS = 3;

    /**
     * Where {@link #memberNumber5ForAsk()} starts, from the message's start.
     */
    public static final int MEMBER_NUMBER_5_FOR_ASK_OFFSET = 330;

    /**
     * Where {@link #askTradingVolume5()} starts, from the message's start.
     */
    public static final int ASK_TRADING_VOLUME_5_OFFSET = 335;

    /**
     * Where {@link #askTradingValue5()} starts, from the message's start.
     */
    public static final int ASK_TRADING_VALUE_5_OFFSET = 347;

    /**
     * The decimal places of {@link #askTradingValue5()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ASK_TRADING_VALUE_5_DECIMALS = 3;

    /**
     * Where {@link #memberNumber5ForBid()} starts, from the message's start.
     */
    public static final int MEMBER_NUMBER_5_FOR_BID_OFFSET = 369;

    /**
     * Where {@link #bidTradingVolume5()} starts, from the message's start.
     */
    public static final int BID_TRADING_VOLUME_5_OFFSET = 374;

    /**
     * Where {@link #bidTradingValue5()} starts, from the message's start.
     */
    public static final int BID_TRADING_VALUE_5_OFFSET = 386;

    /**
     * The decimal places of {@link #bidTradingValue5()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int BID_TRADING_VALUE_5_DECIMALS = 3;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 408;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView memberNumber1ForAskView = new TextView(5, (byte) ' ', false, true);

    private final TextView memberNumber1ForBidView = new TextView(5, (byte) ' ', false, true);

    private final TextView memberNumber2ForAskView = new TextView(5, (byte) ' ', false, true);

    private final TextView memberNumber2ForBidView = new TextView(5, (byte) ' ', false, true);

    private final TextView memberNumber3ForAskView = new TextView(5, (byte) ' ', false, true);

    private final TextView memberNumber3ForBidView = new TextView(5, (byte) ' ', false, true);

    private final TextView memberNumber4ForAskView = new TextView(5, (byte) ' ', false, true);

    private final TextView memberNumber4ForBidView = new TextView(5, (byte) ' ', false, true);

    private final TextView memberNumber5ForAskView = new TextView(5, (byte) ' ', false, true);

    private final TextView memberNumber5ForBidView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecuritiesTopFiveTradersActivitiesMessage() {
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
     * ISIN Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long aDesignatedNumberForAnIssue() {
        return Codec.getDigits(buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
    }

    /**
     * Member firm identifier for the #1 ask-side trader.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView memberNumber1ForAsk() {
        return memberNumber1ForAskView.wrap(buffer, offset + MEMBER_NUMBER_1_FOR_ASK_OFFSET);
    }

    /**
     * Member firm identifier for the #1 ask-side trader.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long memberNumber1ForAskRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MEMBER_NUMBER_1_FOR_ASK_OFFSET);
    }

    /**
     * Ask-side trading volume for the #1 trader.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askTradingVolume1() {
        return Codec.getDigits(buffer, offset + ASK_TRADING_VOLUME_1_OFFSET, 12);
    }

    /**
     * Ask-side trading value for the #1 trader.
     *
     * @return the raw integer, the value times ten to the power of ASK_TRADING_VALUE_1_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long askTradingValue1() {
        return Codec.getTextDecimal(buffer, offset + ASK_TRADING_VALUE_1_OFFSET, 22, 3, true);
    }

    /**
     * Member firm identifier for the #1 bid-side trader.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView memberNumber1ForBid() {
        return memberNumber1ForBidView.wrap(buffer, offset + MEMBER_NUMBER_1_FOR_BID_OFFSET);
    }

    /**
     * Member firm identifier for the #1 bid-side trader.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long memberNumber1ForBidRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MEMBER_NUMBER_1_FOR_BID_OFFSET);
    }

    /**
     * Bid-side trading volume for the #1 trader.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidTradingVolume1() {
        return Codec.getDigits(buffer, offset + BID_TRADING_VOLUME_1_OFFSET, 12);
    }

    /**
     * Bid-side trading value for the #1 trader.
     *
     * @return the raw integer, the value times ten to the power of BID_TRADING_VALUE_1_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long bidTradingValue1() {
        return Codec.getTextDecimal(buffer, offset + BID_TRADING_VALUE_1_OFFSET, 22, 3, true);
    }

    /**
     * Member firm identifier for the #2 ask-side trader.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView memberNumber2ForAsk() {
        return memberNumber2ForAskView.wrap(buffer, offset + MEMBER_NUMBER_2_FOR_ASK_OFFSET);
    }

    /**
     * Member firm identifier for the #2 ask-side trader.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long memberNumber2ForAskRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MEMBER_NUMBER_2_FOR_ASK_OFFSET);
    }

    /**
     * Ask-side trading volume for the #2 trader.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askTradingVolume2() {
        return Codec.getDigits(buffer, offset + ASK_TRADING_VOLUME_2_OFFSET, 12);
    }

    /**
     * Ask-side trading value for the #2 trader.
     *
     * @return the raw integer, the value times ten to the power of ASK_TRADING_VALUE_2_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long askTradingValue2() {
        return Codec.getTextDecimal(buffer, offset + ASK_TRADING_VALUE_2_OFFSET, 22, 3, true);
    }

    /**
     * Member firm identifier for the #2 bid-side trader.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView memberNumber2ForBid() {
        return memberNumber2ForBidView.wrap(buffer, offset + MEMBER_NUMBER_2_FOR_BID_OFFSET);
    }

    /**
     * Member firm identifier for the #2 bid-side trader.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long memberNumber2ForBidRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MEMBER_NUMBER_2_FOR_BID_OFFSET);
    }

    /**
     * Bid-side trading volume for the #2 trader.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidTradingVolume2() {
        return Codec.getDigits(buffer, offset + BID_TRADING_VOLUME_2_OFFSET, 12);
    }

    /**
     * Bid-side trading value for the #2 trader.
     *
     * @return the raw integer, the value times ten to the power of BID_TRADING_VALUE_2_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long bidTradingValue2() {
        return Codec.getTextDecimal(buffer, offset + BID_TRADING_VALUE_2_OFFSET, 22, 3, true);
    }

    /**
     * Member firm identifier for the #3 ask-side trader.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView memberNumber3ForAsk() {
        return memberNumber3ForAskView.wrap(buffer, offset + MEMBER_NUMBER_3_FOR_ASK_OFFSET);
    }

    /**
     * Member firm identifier for the #3 ask-side trader.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long memberNumber3ForAskRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MEMBER_NUMBER_3_FOR_ASK_OFFSET);
    }

    /**
     * Ask-side trading volume for the #3 trader.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askTradingVolume3() {
        return Codec.getDigits(buffer, offset + ASK_TRADING_VOLUME_3_OFFSET, 12);
    }

    /**
     * Ask-side trading value for the #3 trader.
     *
     * @return the raw integer, the value times ten to the power of ASK_TRADING_VALUE_3_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long askTradingValue3() {
        return Codec.getTextDecimal(buffer, offset + ASK_TRADING_VALUE_3_OFFSET, 22, 3, true);
    }

    /**
     * Member firm identifier for the #3 bid-side trader.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView memberNumber3ForBid() {
        return memberNumber3ForBidView.wrap(buffer, offset + MEMBER_NUMBER_3_FOR_BID_OFFSET);
    }

    /**
     * Member firm identifier for the #3 bid-side trader.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long memberNumber3ForBidRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MEMBER_NUMBER_3_FOR_BID_OFFSET);
    }

    /**
     * Bid-side trading volume for the #3 trader.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidTradingVolume3() {
        return Codec.getDigits(buffer, offset + BID_TRADING_VOLUME_3_OFFSET, 12);
    }

    /**
     * Bid-side trading value for the #3 trader.
     *
     * @return the raw integer, the value times ten to the power of BID_TRADING_VALUE_3_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long bidTradingValue3() {
        return Codec.getTextDecimal(buffer, offset + BID_TRADING_VALUE_3_OFFSET, 22, 3, true);
    }

    /**
     * Member firm identifier for the #4 ask-side trader.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView memberNumber4ForAsk() {
        return memberNumber4ForAskView.wrap(buffer, offset + MEMBER_NUMBER_4_FOR_ASK_OFFSET);
    }

    /**
     * Member firm identifier for the #4 ask-side trader.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long memberNumber4ForAskRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MEMBER_NUMBER_4_FOR_ASK_OFFSET);
    }

    /**
     * Ask-side trading volume for the #4 trader.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askTradingVolume4() {
        return Codec.getDigits(buffer, offset + ASK_TRADING_VOLUME_4_OFFSET, 12);
    }

    /**
     * Ask-side trading value for the #4 trader.
     *
     * @return the raw integer, the value times ten to the power of ASK_TRADING_VALUE_4_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long askTradingValue4() {
        return Codec.getTextDecimal(buffer, offset + ASK_TRADING_VALUE_4_OFFSET, 22, 3, true);
    }

    /**
     * Member firm identifier for the #4 bid-side trader.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView memberNumber4ForBid() {
        return memberNumber4ForBidView.wrap(buffer, offset + MEMBER_NUMBER_4_FOR_BID_OFFSET);
    }

    /**
     * Member firm identifier for the #4 bid-side trader.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long memberNumber4ForBidRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MEMBER_NUMBER_4_FOR_BID_OFFSET);
    }

    /**
     * Bid-side trading volume for the #4 trader.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidTradingVolume4() {
        return Codec.getDigits(buffer, offset + BID_TRADING_VOLUME_4_OFFSET, 12);
    }

    /**
     * Bid-side trading value for the #4 trader.
     *
     * @return the raw integer, the value times ten to the power of BID_TRADING_VALUE_4_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long bidTradingValue4() {
        return Codec.getTextDecimal(buffer, offset + BID_TRADING_VALUE_4_OFFSET, 22, 3, true);
    }

    /**
     * Member firm identifier for the #5 ask-side trader.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView memberNumber5ForAsk() {
        return memberNumber5ForAskView.wrap(buffer, offset + MEMBER_NUMBER_5_FOR_ASK_OFFSET);
    }

    /**
     * Member firm identifier for the #5 ask-side trader.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long memberNumber5ForAskRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MEMBER_NUMBER_5_FOR_ASK_OFFSET);
    }

    /**
     * Ask-side trading volume for the #5 trader.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askTradingVolume5() {
        return Codec.getDigits(buffer, offset + ASK_TRADING_VOLUME_5_OFFSET, 12);
    }

    /**
     * Ask-side trading value for the #5 trader.
     *
     * @return the raw integer, the value times ten to the power of ASK_TRADING_VALUE_5_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long askTradingValue5() {
        return Codec.getTextDecimal(buffer, offset + ASK_TRADING_VALUE_5_OFFSET, 22, 3, true);
    }

    /**
     * Member firm identifier for the #5 bid-side trader.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView memberNumber5ForBid() {
        return memberNumber5ForBidView.wrap(buffer, offset + MEMBER_NUMBER_5_FOR_BID_OFFSET);
    }

    /**
     * Member firm identifier for the #5 bid-side trader.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long memberNumber5ForBidRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MEMBER_NUMBER_5_FOR_BID_OFFSET);
    }

    /**
     * Bid-side trading volume for the #5 trader.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidTradingVolume5() {
        return Codec.getDigits(buffer, offset + BID_TRADING_VOLUME_5_OFFSET, 12);
    }

    /**
     * Bid-side trading value for the #5 trader.
     *
     * @return the raw integer, the value times ten to the power of BID_TRADING_VALUE_5_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long bidTradingValue5() {
        return Codec.getTextDecimal(buffer, offset + BID_TRADING_VALUE_5_OFFSET, 22, 3, true);
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("isinCode=").append(isinCode());
        builder.append(", aDesignatedNumberForAnIssue=");
        Codec.appendText(builder, buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
        builder.append(", memberNumber1ForAsk=").append(memberNumber1ForAsk());
        builder.append(", askTradingVolume1=");
        Codec.appendText(builder, buffer, offset + ASK_TRADING_VOLUME_1_OFFSET, 12);
        builder.append(", askTradingValue1=");
        Codec.appendText(builder, buffer, offset + ASK_TRADING_VALUE_1_OFFSET, 22);
        builder.append(", memberNumber1ForBid=").append(memberNumber1ForBid());
        builder.append(", bidTradingVolume1=");
        Codec.appendText(builder, buffer, offset + BID_TRADING_VOLUME_1_OFFSET, 12);
        builder.append(", bidTradingValue1=");
        Codec.appendText(builder, buffer, offset + BID_TRADING_VALUE_1_OFFSET, 22);
        builder.append(", memberNumber2ForAsk=").append(memberNumber2ForAsk());
        builder.append(", askTradingVolume2=");
        Codec.appendText(builder, buffer, offset + ASK_TRADING_VOLUME_2_OFFSET, 12);
        builder.append(", askTradingValue2=");
        Codec.appendText(builder, buffer, offset + ASK_TRADING_VALUE_2_OFFSET, 22);
        builder.append(", memberNumber2ForBid=").append(memberNumber2ForBid());
        builder.append(", bidTradingVolume2=");
        Codec.appendText(builder, buffer, offset + BID_TRADING_VOLUME_2_OFFSET, 12);
        builder.append(", bidTradingValue2=");
        Codec.appendText(builder, buffer, offset + BID_TRADING_VALUE_2_OFFSET, 22);
        builder.append(", memberNumber3ForAsk=").append(memberNumber3ForAsk());
        builder.append(", askTradingVolume3=");
        Codec.appendText(builder, buffer, offset + ASK_TRADING_VOLUME_3_OFFSET, 12);
        builder.append(", askTradingValue3=");
        Codec.appendText(builder, buffer, offset + ASK_TRADING_VALUE_3_OFFSET, 22);
        builder.append(", memberNumber3ForBid=").append(memberNumber3ForBid());
        builder.append(", bidTradingVolume3=");
        Codec.appendText(builder, buffer, offset + BID_TRADING_VOLUME_3_OFFSET, 12);
        builder.append(", bidTradingValue3=");
        Codec.appendText(builder, buffer, offset + BID_TRADING_VALUE_3_OFFSET, 22);
        builder.append(", memberNumber4ForAsk=").append(memberNumber4ForAsk());
        builder.append(", askTradingVolume4=");
        Codec.appendText(builder, buffer, offset + ASK_TRADING_VOLUME_4_OFFSET, 12);
        builder.append(", askTradingValue4=");
        Codec.appendText(builder, buffer, offset + ASK_TRADING_VALUE_4_OFFSET, 22);
        builder.append(", memberNumber4ForBid=").append(memberNumber4ForBid());
        builder.append(", bidTradingVolume4=");
        Codec.appendText(builder, buffer, offset + BID_TRADING_VOLUME_4_OFFSET, 12);
        builder.append(", bidTradingValue4=");
        Codec.appendText(builder, buffer, offset + BID_TRADING_VALUE_4_OFFSET, 22);
        builder.append(", memberNumber5ForAsk=").append(memberNumber5ForAsk());
        builder.append(", askTradingVolume5=");
        Codec.appendText(builder, buffer, offset + ASK_TRADING_VOLUME_5_OFFSET, 12);
        builder.append(", askTradingValue5=");
        Codec.appendText(builder, buffer, offset + ASK_TRADING_VALUE_5_OFFSET, 22);
        builder.append(", memberNumber5ForBid=").append(memberNumber5ForBid());
        builder.append(", bidTradingVolume5=");
        Codec.appendText(builder, buffer, offset + BID_TRADING_VOLUME_5_OFFSET, 12);
        builder.append(", bidTradingValue5=");
        Codec.appendText(builder, buffer, offset + BID_TRADING_VALUE_5_OFFSET, 22);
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
