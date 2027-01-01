package omi.flyweights.nseindia.nseegr.orderentry.nnftrimmed.v1_3.messages.application;

import omi.flyweights.nseindia.nseegr.orderentry.nnftrimmed.v1_3.types.Codec;
import omi.flyweights.nseindia.nseegr.orderentry.nnftrimmed.v1_3.types.Flyweight;
import omi.flyweights.nseindia.nseegr.orderentry.nnftrimmed.v1_3.types.Message;
import omi.flyweights.nseindia.nseegr.orderentry.nnftrimmed.v1_3.types.TextView;

/**
 * Represents the TradeConfirmationTrimmedMessage message from the OrderEntry protocol.
 *
 * <p>
 * Trimmed trade confirmation, sent when an order of a trimmed book type trades
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeConfirmationTrimmedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Confirmation Trimmed Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 190;

    /**
     * Where {@link #logTime()} starts, from the message's start.
     */
    public static final int LOG_TIME_OFFSET = 0;

    /**
     * Where {@link #userId()} starts, from the message's start.
     */
    public static final int USER_ID_OFFSET = 4;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 8;

    /**
     * Where {@link #timeStamp1Char()} starts, from the message's start.
     */
    public static final int TIME_STAMP_1_CHAR_OFFSET = 16;

    /**
     * Where {@link #responseOrderNumber()} starts, from the message's start.
     */
    public static final int RESPONSE_ORDER_NUMBER_OFFSET = 24;

    /**
     * Where {@link #timeStamp()} starts, from the message's start.
     */
    public static final int TIME_STAMP_OFFSET = 32;

    /**
     * Where {@link #brokerId()} starts, from the message's start.
     */
    public static final int BROKER_ID_OFFSET = 33;

    /**
     * Where {@link #traderNum()} starts, from the message's start.
     */
    public static final int TRADER_NUM_OFFSET = 38;

    /**
     * Where {@link #buySell()} starts, from the message's start.
     */
    public static final int BUY_SELL_OFFSET = 42;

    /**
     * Where {@link #accountNum()} starts, from the message's start.
     */
    public static final int ACCOUNT_NUM_OFFSET = 44;

    /**
     * Where {@link #originalVol()} starts, from the message's start.
     */
    public static final int ORIGINAL_VOL_OFFSET = 54;

    /**
     * Where {@link #disclosedVol()} starts, from the message's start.
     */
    public static final int DISCLOSED_VOL_OFFSET = 58;

    /**
     * Where {@link #remainingVol()} starts, from the message's start.
     */
    public static final int REMAINING_VOL_OFFSET = 62;

    /**
     * Where {@link #disclosedVolRemaining()} starts, from the message's start.
     */
    public static final int DISCLOSED_VOL_REMAINING_OFFSET = 66;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 70;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 2;

    /**
     * Where {@link #stOrderFlags()} starts, from the message's start.
     */
    public static final int ST_ORDER_FLAGS_OFFSET = 74;

    /**
     * Where {@link #fillNumber()} starts, from the message's start.
     */
    public static final int FILL_NUMBER_OFFSET = 76;

    /**
     * Where {@link #fillQty()} starts, from the message's start.
     */
    public static final int FILL_QTY_OFFSET = 80;

    /**
     * Where {@link #fillPrice()} starts, from the message's start.
     */
    public static final int FILL_PRICE_OFFSET = 84;

    /**
     * The decimal places of {@link #fillPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FILL_PRICE_DECIMALS = 2;

    /**
     * Where {@link #volFilledToday()} starts, from the message's start.
     */
    public static final int VOL_FILLED_TODAY_OFFSET = 88;

    /**
     * Where {@link #activityType()} starts, from the message's start.
     */
    public static final int ACTIVITY_TYPE_OFFSET = 92;

    /**
     * Where {@link #activityTime()} starts, from the message's start.
     */
    public static final int ACTIVITY_TIME_OFFSET = 94;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 98;

    /**
     * Where {@link #series()} starts, from the message's start.
     */
    public static final int SERIES_OFFSET = 108;

    /**
     * Where {@link #bookType()} starts, from the message's start.
     */
    public static final int BOOK_TYPE_OFFSET = 110;

    /**
     * Where {@link #proClient()} starts, from the message's start.
     */
    public static final int PRO_CLIENT_OFFSET = 112;

    /**
     * Where {@link #pan()} starts, from the message's start.
     */
    public static final int PAN_OFFSET = 114;

    /**
     * Where {@link #algoId()} starts, from the message's start.
     */
    public static final int ALGO_ID_OFFSET = 124;

    /**
     * Where {@link #lastActivityReference()} starts, from the message's start.
     */
    public static final int LAST_ACTIVITY_REFERENCE_OFFSET = 130;

    private final TextView timeStamp1CharView = new TextView(8, (byte) ' ', false, true);

    private final TextView brokerIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView accountNumView = new TextView(10, (byte) ' ', false, true);

    private final TextView activityTypeView = new TextView(2, (byte) ' ', false, true);

    private final TextView symbolView = new TextView(10, (byte) ' ', false, true);

    private final TextView seriesView = new TextView(2, (byte) ' ', false, true);

    private final TextView panView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeConfirmationTrimmedMessage() {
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
     * Time the message was logged, seconds from midnight January 1 1980
     *
     * @return the value
     */
    public int logTime() {
        return Codec.getIntBE(buffer, offset + LOG_TIME_OFFSET);
    }

    /**
     * Id of the user. Accepts only numbers; zero for a close out order
     *
     * @return the value
     */
    public int userId() {
        return Codec.getIntBE(buffer, offset + USER_ID_OFFSET);
    }

    /**
     * Time stamped at the matching engine in the trading system, in nanoseconds from 01-Jan-1980 00:00:00
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Time the message arrives at the trading system host
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView timeStamp1Char() {
        return timeStamp1CharView.wrap(buffer, offset + TIME_STAMP_1_CHAR_OFFSET);
    }

    /**
     * Time the message arrives at the trading system host
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long timeStamp1CharRaw() {
        return Codec.getLongBE(buffer, offset + TIME_STAMP_1_CHAR_OFFSET);
    }

    /**
     * Order number the trading system assigned
     *
     * @return the whole number the double carries, or -1 when {@link #responseOrderNumberRaw()} is no whole number from 0 to 2^53
     */
    public long responseOrderNumber() {
        double carried = responseOrderNumberRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Order number the trading system assigned
     *
     * @return the double as it was sent
     */
    public double responseOrderNumberRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + RESPONSE_ORDER_NUMBER_OFFSET));
    }

    /**
     * Number of the machine the packet is coming from
     *
     * @return the character
     */
    public char timeStamp() {
        return (char) (buffer.getByte(offset + TIME_STAMP_OFFSET) & 0xFF);
    }

    /**
     * Trading member Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView brokerId() {
        return brokerIdView.wrap(buffer, offset + BROKER_ID_OFFSET);
    }

    /**
     * Trading member Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long brokerIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + BROKER_ID_OFFSET);
    }

    /**
     * Id of the trader
     *
     * @return the value
     */
    public int traderNum() {
        return Codec.getIntBE(buffer, offset + TRADER_NUM_OFFSET);
    }

    /**
     * Whether the order is a buy or a sell
     *
     * @return the value
     */
    public short buySell() {
        return Codec.getShortBE(buffer, offset + BUY_SELL_OFFSET);
    }

    /**
     * Trader account number for an order on behalf of a trader, or the broker code for a broker's own order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accountNum() {
        return accountNumView.wrap(buffer, offset + ACCOUNT_NUM_OFFSET);
    }

    /**
     * Quantity of the order when it was entered
     *
     * @return the value
     */
    public int originalVol() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_VOL_OFFSET);
    }

    /**
     * Quantity to be disclosed to the market
     *
     * @return the value
     */
    public int disclosedVol() {
        return Codec.getIntBE(buffer, offset + DISCLOSED_VOL_OFFSET);
    }

    /**
     * Quantity remaining
     *
     * @return the value
     */
    public int remainingVol() {
        return Codec.getIntBE(buffer, offset + REMAINING_VOL_OFFSET);
    }

    /**
     * Disclosed volume remaining from the original disclosed volume after trades, zero when sent to the host
     *
     * @return the value
     */
    public int disclosedVolRemaining() {
        return Codec.getIntBE(buffer, offset + DISCLOSED_VOL_REMAINING_OFFSET);
    }

    /**
     * Price of the order, in paise
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Attributes of the order
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short stOrderFlags() {
        return Codec.getShortBE(buffer, offset + ST_ORDER_FLAGS_OFFSET);
    }

    /**
     * Reserved
     *
     * @return bit 0 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsOrderFlagsReservedOne() {
        return (stOrderFlags() & 1L) != 0L;
    }

    /**
     * If 0, an order resulting in self trade is cancelled as the exchange's default action; if 1, the active order resulting in self trade is cancelled
     *
     * @return bit 1 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsStpc() {
        return ((stOrderFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bit 2 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsOrderFlagsReservedThree() {
        return ((stOrderFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * If 1, a Preopen session order; if 0, a Normal Market Open order
     *
     * @return bit 3 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsPreopen() {
        return ((stOrderFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * Order has gone for a freeze
     *
     * @return bit 4 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsFrozen() {
        return ((stOrderFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * Order is modified
     *
     * @return bit 5 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsModified() {
        return ((stOrderFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * Order is traded partially or fully
     *
     * @return bit 6 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsTraded() {
        return ((stOrderFlags() >>> 6) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bit 7 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsOrderFlagsReservedEight() {
        return ((stOrderFlags() >>> 7) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bit 8 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsOrderFlagsReservedNine() {
        return ((stOrderFlags() >>> 8) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bit 9 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsOrderFlagsReservedTen() {
        return ((stOrderFlags() >>> 9) & 1L) != 0L;
    }

    /**
     * Immediate or Cancel attribute
     *
     * @return bit 10 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsIoc() {
        return ((stOrderFlags() >>> 10) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bit 11 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsOrderFlagsReservedTwelve() {
        return ((stOrderFlags() >>> 11) & 1L) != 0L;
    }

    /**
     * Day attribute, the default
     *
     * @return bit 12 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsDay() {
        return ((stOrderFlags() >>> 12) & 1L) != 0L;
    }

    /**
     * Stop Loss attribute
     *
     * @return bit 13 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsOnStop() {
        return ((stOrderFlags() >>> 13) & 1L) != 0L;
    }

    /**
     * Market order, set in the response
     *
     * @return bit 14 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsMkt() {
        return ((stOrderFlags() >>> 14) & 1L) != 0L;
    }

    /**
     * Market order in the preopen, set in the response
     *
     * @return bit 15 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsAto() {
        return ((stOrderFlags() >>> 15) & 1L) != 0L;
    }

    /**
     * Number of the fill
     *
     * @return the value
     */
    public int fillNumber() {
        return Codec.getIntBE(buffer, offset + FILL_NUMBER_OFFSET);
    }

    /**
     * Quantity of the fill
     *
     * @return the value
     */
    public int fillQty() {
        return Codec.getIntBE(buffer, offset + FILL_QTY_OFFSET);
    }

    /**
     * Price of the fill, in paise
     *
     * @return the raw integer, the value times ten to the power of FILL_PRICE_DECIMALS
     */
    public int fillPrice() {
        return Codec.getIntBE(buffer, offset + FILL_PRICE_OFFSET);
    }

    /**
     * Quantity filled today
     *
     * @return the value
     */
    public int volFilledToday() {
        return Codec.getIntBE(buffer, offset + VOL_FILLED_TODAY_OFFSET);
    }

    /**
     * Type of the activity
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView activityType() {
        return activityTypeView.wrap(buffer, offset + ACTIVITY_TYPE_OFFSET);
    }

    /**
     * Type of the activity
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long activityTypeRaw() {
        return (Codec.getShortBE(buffer, offset + ACTIVITY_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Time of the activity, seconds from midnight January 1 1980
     *
     * @return the value
     */
    public int activityTime() {
        return Codec.getIntBE(buffer, offset + ACTIVITY_TIME_OFFSET);
    }

    /**
     * Symbol of the security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Series of the security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView series() {
        return seriesView.wrap(buffer, offset + SERIES_OFFSET);
    }

    /**
     * Series of the security
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long seriesRaw() {
        return (Codec.getShortBE(buffer, offset + SERIES_OFFSET) & 0xFFFFL);
    }

    /**
     * Type of order. BOARD_LOT_IN_TR (20000) must have BookType 1 or 11 or 12
     *
     * @return the value
     */
    public short bookType() {
        return Codec.getShortBE(buffer, offset + BOOK_TYPE_OFFSET);
    }

    /**
     * Whether the order is a client's (1), the broker's own (2) or a warehousing order (4)
     *
     * @return the value
     */
    public short proClient() {
        return Codec.getShortBE(buffer, offset + PRO_CLIENT_OFFSET);
    }

    /**
     * Permanent Account Number or PAN_EXEMPT, mandatory for every order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView pan() {
        return panView.wrap(buffer, offset + PAN_OFFSET);
    }

    /**
     * Algo Id the exchange issued for an algorithmic order, zero for any other
     *
     * @return the value
     */
    public int algoId() {
        return Codec.getIntBE(buffer, offset + ALGO_ID_OFFSET);
    }

    /**
     * In a modification or cancellation request, the LastActivityReference received in the response to the last activity on the order (an entry, modification or trade confirmation); currently in nanoseconds
     *
     * @return the value
     */
    public long lastActivityReference() {
        return Codec.getLongBE(buffer, offset + LAST_ACTIVITY_REFERENCE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("logTime=").append(logTime());
        builder.append(", userId=").append(userId());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", timeStamp1Char=").append(timeStamp1Char());
        long responseOrderNumber = responseOrderNumber();
        if (responseOrderNumber < 0) {
            builder.append(", responseOrderNumber=").append(responseOrderNumberRaw());
        }
        else {
            builder.append(", responseOrderNumber=").append(responseOrderNumber);
        }
        builder.append(", timeStamp=").append(timeStamp());
        builder.append(", brokerId=").append(brokerId());
        builder.append(", traderNum=").append(traderNum());
        builder.append(", buySell=").append(buySell());
        builder.append(", accountNum=").append(accountNum());
        builder.append(", originalVol=").append(originalVol());
        builder.append(", disclosedVol=").append(disclosedVol());
        builder.append(", remainingVol=").append(remainingVol());
        builder.append(", disclosedVolRemaining=").append(disclosedVolRemaining());
        builder.append(", price=").append(price());
        builder.append(", stOrderFlags=").append(stOrderFlags());
        builder.append(", fillNumber=").append(fillNumber());
        builder.append(", fillQty=").append(fillQty());
        builder.append(", fillPrice=").append(fillPrice());
        builder.append(", volFilledToday=").append(volFilledToday());
        builder.append(", activityType=").append(activityType());
        builder.append(", activityTime=").append(activityTime());
        builder.append(", symbol=").append(symbol());
        builder.append(", series=").append(series());
        builder.append(", bookType=").append(bookType());
        builder.append(", proClient=").append(proClient());
        builder.append(", pan=").append(pan());
        builder.append(", algoId=").append(algoId());
        builder.append(", lastActivityReference=").append(lastActivityReference());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
