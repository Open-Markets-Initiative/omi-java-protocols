package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.ClosingPriceTypeCode;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.PriceChangeAgainstPreviousDay;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.TradingHalt;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.TextView;

/**
 * Represents the EquityDerivativesUnderlyingSnapshotKospiMmLpIncludedMessage message from the EquityDerivatives protocol.
 *
 * <p>
 * Equity Derivatives Underlying Asset Snapshot for KOSPI underlying with MM/LP included. Identical wire shape.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EquityDerivativesUnderlyingSnapshotKospiMmLpIncludedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Equity Derivatives Underlying Snapshot Kospi Mm Lp Included Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 131;

    /**
     * Where {@link #boardId()} starts, from the message's start.
     */
    public static final int BOARD_ID_OFFSET = 0;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 2;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 4;

    /**
     * Where {@link #priceChangeAgainstPreviousDay()} starts, from the message's start.
     */
    public static final int PRICE_CHANGE_AGAINST_PREVIOUS_DAY_OFFSET = 16;

    /**
     * Where {@link #aPriceChangeAgainstThePreviousDay()} starts, from the message's start.
     */
    public static final int A_PRICE_CHANGE_AGAINST_THE_PREVIOUS_DAY_OFFSET = 17;

    /**
     * Where {@link #tradingPrice()} starts, from the message's start.
     */
    public static final int TRADING_PRICE_OFFSET = 28;

    /**
     * Where {@link #openingPrice()} starts, from the message's start.
     */
    public static final int OPENING_PRICE_OFFSET = 39;

    /**
     * Where {@link #todaysHigh()} starts, from the message's start.
     */
    public static final int TODAYS_HIGH_OFFSET = 50;

    /**
     * Where {@link #todaysLow()} starts, from the message's start.
     */
    public static final int TODAYS_LOW_OFFSET = 61;

    /**
     * Where {@link #closingPriceTypeCode()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_TYPE_CODE_OFFSET = 72;

    /**
     * Where {@link #accumulatedTradingVolume()} starts, from the message's start.
     */
    public static final int ACCUMULATED_TRADING_VOLUME_OFFSET = 73;

    /**
     * Where {@link #accumulatedTradingValue()} starts, from the message's start.
     */
    public static final int ACCUMULATED_TRADING_VALUE_OFFSET = 85;

    /**
     * The decimal places of {@link #accumulatedTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ACCUMULATED_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #tradingHalt()} starts, from the message's start.
     */
    public static final int TRADING_HALT_OFFSET = 107;

    /**
     * Where {@link #theBestAsk()} starts, from the message's start.
     */
    public static final int THE_BEST_ASK_OFFSET = 108;

    /**
     * Where {@link #theBestBid()} starts, from the message's start.
     */
    public static final int THE_BEST_BID_OFFSET = 119;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 130;

    private final TextView boardIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView sessionIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView aPriceChangeAgainstThePreviousDayView = new TextView(11, (byte) '0', true, false);

    private final TextView tradingPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView openingPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView todaysHighView = new TextView(11, (byte) '0', true, false);

    private final TextView todaysLowView = new TextView(11, (byte) '0', true, false);

    private final TextView theBestAskView = new TextView(11, (byte) '0', true, false);

    private final TextView theBestBidView = new TextView(11, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EquityDerivativesUnderlyingSnapshotKospiMmLpIncludedMessage() {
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
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView boardId() {
        return boardIdView.wrap(buffer, offset + BOARD_ID_OFFSET);
    }

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d.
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
     * A Session is a subordinate concept of a Board and each session follows different trading methods and rules.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sessionId() {
        return sessionIdView.wrap(buffer, offset + SESSION_ID_OFFSET);
    }

    /**
     * A Session is a subordinate concept of a Board and each session follows different trading methods and rules.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sessionIdRaw() {
        return (Codec.getShortBE(buffer, offset + SESSION_ID_OFFSET) & 0xFFFFL);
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
     * 0: Mark Impossible 1:high limit 2:ascended 3:unchanged 4:low limit 5:declined.
     *
     * @return the value, or null when the protocol declares none for {@link #priceChangeAgainstPreviousDayRaw()}
     */
    public PriceChangeAgainstPreviousDay priceChangeAgainstPreviousDay() {
        return PriceChangeAgainstPreviousDay.get(priceChangeAgainstPreviousDayRaw());
    }

    /**
     * 0: Mark Impossible 1:high limit 2:ascended 3:unchanged 4:low limit 5:declined.
     *
     * @return the value as it was sent
     */
    public char priceChangeAgainstPreviousDayRaw() {
        return (char) (buffer.getByte(offset + PRICE_CHANGE_AGAINST_PREVIOUS_DAY_OFFSET) & 0xFF);
    }

    /**
     * A Price change against the previous day.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView aPriceChangeAgainstThePreviousDay() {
        return aPriceChangeAgainstThePreviousDayView.wrap(buffer, offset + A_PRICE_CHANGE_AGAINST_THE_PREVIOUS_DAY_OFFSET);
    }

    /**
     * The price at which a security is currently selling in the market.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingPrice() {
        return tradingPriceView.wrap(buffer, offset + TRADING_PRICE_OFFSET);
    }

    /**
     * The first price that a security traded upon the opening of the regular session.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView openingPrice() {
        return openingPriceView.wrap(buffer, offset + OPENING_PRICE_OFFSET);
    }

    /**
     * The highest price at which an issue traded during the course of the trading day. Also, the record high of a year refers to the highest price of a year.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView todaysHigh() {
        return todaysHighView.wrap(buffer, offset + TODAYS_HIGH_OFFSET);
    }

    /**
     * The lowest price or index at which an issue traded during the course of a day, week, month or year.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView todaysLow() {
        return todaysLowView.wrap(buffer, offset + TODAYS_LOW_OFFSET);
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
     * Accumulated Trading Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long accumulatedTradingVolume() {
        return Codec.getDigits(buffer, offset + ACCUMULATED_TRADING_VOLUME_OFFSET, 12);
    }

    /**
     * Accumulated trading value of treasury stock.
     *
     * @return the raw integer, the value times ten to the power of ACCUMULATED_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long accumulatedTradingValue() {
        return Codec.getTextDecimal(buffer, offset + ACCUMULATED_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * Y/N to Trading Halt.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingHaltRaw()}
     */
    public TradingHalt tradingHalt() {
        return TradingHalt.get(tradingHaltRaw());
    }

    /**
     * Y/N to Trading Halt.
     *
     * @return the value as it was sent
     */
    public char tradingHaltRaw() {
        return (char) (buffer.getByte(offset + TRADING_HALT_OFFSET) & 0xFF);
    }

    /**
     * The lowest offer price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView theBestAsk() {
        return theBestAskView.wrap(buffer, offset + THE_BEST_ASK_OFFSET);
    }

    /**
     * The highest quoted bid.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView theBestBid() {
        return theBestBidView.wrap(buffer, offset + THE_BEST_BID_OFFSET);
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
        builder.append("boardId=").append(boardId());
        builder.append(", sessionId=").append(sessionId());
        builder.append(", isinCode=").append(isinCode());
        PriceChangeAgainstPreviousDay priceChangeAgainstPreviousDay = priceChangeAgainstPreviousDay();
        if (priceChangeAgainstPreviousDay == null) {
            builder.append(", priceChangeAgainstPreviousDay=").append(priceChangeAgainstPreviousDayRaw());
        }
        else {
            builder.append(", priceChangeAgainstPreviousDay=").append(priceChangeAgainstPreviousDay.name());
        }
        builder.append(", aPriceChangeAgainstThePreviousDay=").append(aPriceChangeAgainstThePreviousDay());
        builder.append(", tradingPrice=").append(tradingPrice());
        builder.append(", openingPrice=").append(openingPrice());
        builder.append(", todaysHigh=").append(todaysHigh());
        builder.append(", todaysLow=").append(todaysLow());
        ClosingPriceTypeCode closingPriceTypeCode = closingPriceTypeCode();
        if (closingPriceTypeCode == null) {
            builder.append(", closingPriceTypeCode=").append(closingPriceTypeCodeRaw());
        }
        else {
            builder.append(", closingPriceTypeCode=").append(closingPriceTypeCode.name());
        }
        builder.append(", accumulatedTradingVolume=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_TRADING_VOLUME_OFFSET, 12);
        builder.append(", accumulatedTradingValue=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_TRADING_VALUE_OFFSET, 22);
        TradingHalt tradingHalt = tradingHalt();
        if (tradingHalt == null) {
            builder.append(", tradingHalt=").append(tradingHaltRaw());
        }
        else {
            builder.append(", tradingHalt=").append(tradingHalt.name());
        }
        builder.append(", theBestAsk=").append(theBestAsk());
        builder.append(", theBestBid=").append(theBestBid());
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
