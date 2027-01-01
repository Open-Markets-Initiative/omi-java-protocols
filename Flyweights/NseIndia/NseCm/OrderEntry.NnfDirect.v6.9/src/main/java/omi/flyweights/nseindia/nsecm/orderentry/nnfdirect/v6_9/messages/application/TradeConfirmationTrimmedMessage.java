package omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application;

import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.enums.BookType;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.types.Codec;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.types.Flyweight;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.types.Message;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.types.TextView;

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
     * Where {@link #timestamp2Char()} starts, from the message's start.
     */
    public static final int TIMESTAMP_2_CHAR_OFFSET = 32;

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

    /**
     * Where {@link #stAddtnlOrderFlags()} starts, from the message's start.
     */
    public static final int ST_ADDTNL_ORDER_FLAGS_OFFSET = 138;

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
     * This field should contain User ID of user/broker
     *
     * @return the value
     */
    public int userId() {
        return Codec.getIntBE(buffer, offset + USER_ID_OFFSET);
    }

    /**
     * Time stamped at the matching engine, in nanoseconds from January 1 1980 for the transaction codes the appendix lists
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
     * Response Order Number
     *
     * @return the whole number the double carries, or -1 when {@link #responseOrderNumberRaw()} is no whole number from 0 to 2^53
     */
    public long responseOrderNumber() {
        double carried = responseOrderNumberRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Response Order Number
     *
     * @return the double as it was sent
     */
    public double responseOrderNumberRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + RESPONSE_ORDER_NUMBER_OFFSET));
    }

    /**
     * Reserved for the host
     *
     * @return the character
     */
    public char timestamp2Char() {
        return (char) (buffer.getByte(offset + TIMESTAMP_2_CHAR_OFFSET) & 0xFF);
    }

    /**
     * This field should contain the trading member ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView brokerId() {
        return brokerIdView.wrap(buffer, offset + BROKER_ID_OFFSET);
    }

    /**
     * This field should contain the trading member ID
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
     * This field contains the trader’s or user ID
     *
     * @return the value
     */
    public int traderNum() {
        return Codec.getIntBE(buffer, offset + TRADER_NUM_OFFSET);
    }

    /**
     * This field should specify whether the order is a buy or sell
     *
     * @return the value
     */
    public short buySell() {
        return Codec.getShortBE(buffer, offset + BUY_SELL_OFFSET);
    }

    /**
     * This field contains the Account Number or Client code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accountNum() {
        return accountNumView.wrap(buffer, offset + ACCOUNT_NUM_OFFSET);
    }

    /**
     * This field contains the Original traded volume
     *
     * @return the value
     */
    public int originalVol() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_VOL_OFFSET);
    }

    /**
     * This field should specify the quantity that has to be disclosed to the market
     *
     * @return the value
     */
    public int disclosedVol() {
        return Codec.getIntBE(buffer, offset + DISCLOSED_VOL_OFFSET);
    }

    /**
     * This field contains the volume remaining after trade(s)
     *
     * @return the value
     */
    public int remainingVol() {
        return Codec.getIntBE(buffer, offset + REMAINING_VOL_OFFSET);
    }

    /**
     * This field contains the disclosed volume remaining from the original disclosed volume after trade(s)
     *
     * @return the value
     */
    public int disclosedVolRemaining() {
        return Codec.getIntBE(buffer, offset + DISCLOSED_VOL_REMAINING_OFFSET);
    }

    /**
     * This field should contain the price at which the order is placed
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Flags packed into 2 bytes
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
     * Self trade prevention check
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
     * Order belongs to the pre open session
     *
     * @return bit 3 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsPreopen() {
        return ((stOrderFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * Order has resulted in a freeze awaiting approval
     *
     * @return bit 4 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsFrozen() {
        return ((stOrderFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * Order has been modified
     *
     * @return bit 5 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsModified() {
        return ((stOrderFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * Order has traded at least partly
     *
     * @return bit 6 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsTraded() {
        return ((stOrderFlags() >>> 6) & 1L) != 0L;
    }

    /**
     * Order has been matched
     *
     * @return bit 7 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsMatchedInd() {
        return ((stOrderFlags() >>> 7) & 1L) != 0L;
    }

    /**
     * Minimum fill order
     *
     * @return bit 8 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsMf() {
        return ((stOrderFlags() >>> 8) & 1L) != 0L;
    }

    /**
     * All or none order
     *
     * @return bit 9 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsAon() {
        return ((stOrderFlags() >>> 9) & 1L) != 0L;
    }

    /**
     * Immediate or cancel order
     *
     * @return bit 10 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsIoc() {
        return ((stOrderFlags() >>> 10) & 1L) != 0L;
    }

    /**
     * Good till cancelled order
     *
     * @return bit 11 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsGtc() {
        return ((stOrderFlags() >>> 11) & 1L) != 0L;
    }

    /**
     * Day order
     *
     * @return bit 12 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsDay() {
        return ((stOrderFlags() >>> 12) & 1L) != 0L;
    }

    /**
     * Stop loss order
     *
     * @return bit 13 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsOnStop() {
        return ((stOrderFlags() >>> 13) & 1L) != 0L;
    }

    /**
     * Market order
     *
     * @return bit 14 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsMkt() {
        return ((stOrderFlags() >>> 14) & 1L) != 0L;
    }

    /**
     * At the open order
     *
     * @return bit 15 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsAto() {
        return ((stOrderFlags() >>> 15) & 1L) != 0L;
    }

    /**
     * This field should contain the trade number of the trade to be modified
     *
     * @return the value
     */
    public int fillNumber() {
        return Codec.getIntBE(buffer, offset + FILL_NUMBER_OFFSET);
    }

    /**
     * This field contains the traded volume
     *
     * @return the value
     */
    public int fillQty() {
        return Codec.getIntBE(buffer, offset + FILL_QTY_OFFSET);
    }

    /**
     * This field should contain the price at which the trade took place
     *
     * @return the raw integer, the value times ten to the power of FILL_PRICE_DECIMALS
     */
    public int fillPrice() {
        return Codec.getIntBE(buffer, offset + FILL_PRICE_OFFSET);
    }

    /**
     * This field contains the quantity traded today
     *
     * @return the value
     */
    public int volFilledToday() {
        return Codec.getIntBE(buffer, offset + VOL_FILLED_TODAY_OFFSET);
    }

    /**
     * This field contains the activity type
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView activityType() {
        return activityTypeView.wrap(buffer, offset + ACTIVITY_TYPE_OFFSET);
    }

    /**
     * This field contains the activity type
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
     * This field contains the time when the activity took place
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
     * This field should contain the type of order
     *
     * @return the value, or null when the protocol declares none for {@link #bookTypeRaw()}
     */
    public BookType bookType() {
        return BookType.get(bookTypeRaw());
    }

    /**
     * This field should contain the type of order
     *
     * @return the value as it was sent
     */
    public short bookTypeRaw() {
        return Codec.getShortBE(buffer, offset + BOOK_TYPE_OFFSET);
    }

    /**
     * This field should contain one of the following values based on the order entering is on behalf of the broker or a trader
     *
     * @return the value
     */
    public short proClient() {
        return Codec.getShortBE(buffer, offset + PRO_CLIENT_OFFSET);
    }

    /**
     * This field shall contain the PAN (Permanent Account Number / PAN_EXEMPT) - This field shall be mandatory for all orders (client / participant / PRO orders)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView pan() {
        return panView.wrap(buffer, offset + PAN_OFFSET);
    }

    /**
     * For Algo order this field shall contain the Algo ID issued by the exchange
     *
     * @return the value
     */
    public int algoId() {
        return Codec.getIntBE(buffer, offset + ALGO_ID_OFFSET);
    }

    /**
     * This field should be set to zero while sending the order entry request
     *
     * @return the value
     */
    public long lastActivityReference() {
        return Codec.getLongBE(buffer, offset + LAST_ACTIVITY_REFERENCE_OFFSET);
    }

    /**
     * Flags packed into 1 byte
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte stAddtnlOrderFlags() {
        return buffer.getByte(offset + ST_ADDTNL_ORDER_FLAGS_OFFSET);
    }

    /**
     * If set to 1, represents outstanding DQ order to be carried forward to CAS as fully disclosed limit orders during transition period
     *
     * @return bit 0 of {@link #stAddtnlOrderFlags()}
     */
    public boolean stAddtnlOrderFlagsDQtoCas() {
        return (stAddtnlOrderFlags() & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 1 through 7 of {@link #stAddtnlOrderFlags()}
     */
    public int stAddtnlOrderFlagsAddtnlOrderFlagsReserved() {
        return (int) ((stAddtnlOrderFlags() >>> 1) & 0x7FL);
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
        builder.append(", timestamp2Char=").append(timestamp2Char());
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
        BookType bookType = bookType();
        if (bookType == null) {
            builder.append(", bookType=").append(bookTypeRaw());
        }
        else {
            builder.append(", bookType=").append(bookType.name());
        }
        builder.append(", proClient=").append(proClient());
        builder.append(", pan=").append(pan());
        builder.append(", algoId=").append(algoId());
        builder.append(", lastActivityReference=").append(lastActivityReference());
        builder.append(", stAddtnlOrderFlags=").append(stAddtnlOrderFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
