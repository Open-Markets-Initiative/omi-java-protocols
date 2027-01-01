package omi.flyweights.nseindia.nseegr.orderentry.nnftrimmed.v1_3.messages.application;

import omi.flyweights.nseindia.nseegr.orderentry.nnftrimmed.v1_3.types.Codec;
import omi.flyweights.nseindia.nseegr.orderentry.nnftrimmed.v1_3.types.Flyweight;
import omi.flyweights.nseindia.nseegr.orderentry.nnftrimmed.v1_3.types.Message;
import omi.flyweights.nseindia.nseegr.orderentry.nnftrimmed.v1_3.types.TextView;

/**
 * Represents the OrderModifyCancelResponseTrimmedMessage message from the OrderEntry protocol.
 *
 * <p>
 * Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderModifyCancelResponseTrimmedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Modify Cancel Response Trimmed Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 214;

    /**
     * Where {@link #logTime()} starts, from the message's start.
     */
    public static final int LOG_TIME_OFFSET = 0;

    /**
     * Where {@link #userId()} starts, from the message's start.
     */
    public static final int USER_ID_OFFSET = 4;

    /**
     * Where {@link #errorCode()} starts, from the message's start.
     */
    public static final int ERROR_CODE_OFFSET = 8;

    /**
     * Where {@link #timeStamp1()} starts, from the message's start.
     */
    public static final int TIME_STAMP_1_OFFSET = 10;

    /**
     * Where {@link #timeStamp2()} starts, from the message's start.
     */
    public static final int TIME_STAMP_2_OFFSET = 18;

    /**
     * Where {@link #modifiedCancelledBy()} starts, from the message's start.
     */
    public static final int MODIFIED_CANCELLED_BY_OFFSET = 19;

    /**
     * Where {@link #reasonCode()} starts, from the message's start.
     */
    public static final int REASON_CODE_OFFSET = 20;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 22;

    /**
     * Where {@link #series()} starts, from the message's start.
     */
    public static final int SERIES_OFFSET = 32;

    /**
     * Where {@link #orderNumber()} starts, from the message's start.
     */
    public static final int ORDER_NUMBER_OFFSET = 34;

    /**
     * Where {@link #accountNumber()} starts, from the message's start.
     */
    public static final int ACCOUNT_NUMBER_OFFSET = 42;

    /**
     * Where {@link #bookType()} starts, from the message's start.
     */
    public static final int BOOK_TYPE_OFFSET = 52;

    /**
     * Where {@link #buySell()} starts, from the message's start.
     */
    public static final int BUY_SELL_OFFSET = 54;

    /**
     * Where {@link #disclosedVol()} starts, from the message's start.
     */
    public static final int DISCLOSED_VOL_OFFSET = 56;

    /**
     * Where {@link #disclosedVolRemaining()} starts, from the message's start.
     */
    public static final int DISCLOSED_VOL_REMAINING_OFFSET = 60;

    /**
     * Where {@link #totalVolRemaining()} starts, from the message's start.
     */
    public static final int TOTAL_VOL_REMAINING_OFFSET = 64;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 68;

    /**
     * Where {@link #volumeFilledToday()} starts, from the message's start.
     */
    public static final int VOLUME_FILLED_TODAY_OFFSET = 72;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 76;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 2;

    /**
     * Where {@link #entryDateTime()} starts, from the message's start.
     */
    public static final int ENTRY_DATE_TIME_OFFSET = 80;

    /**
     * Where {@link #lastModified()} starts, from the message's start.
     */
    public static final int LAST_MODIFIED_OFFSET = 84;

    /**
     * Where {@link #stOrderFlags()} starts, from the message's start.
     */
    public static final int ST_ORDER_FLAGS_OFFSET = 88;

    /**
     * Where {@link #branchId()} starts, from the message's start.
     */
    public static final int BRANCH_ID_OFFSET = 90;

    /**
     * Where {@link #secondUserId()} starts, from the message's start.
     */
    public static final int SECOND_USER_ID_OFFSET = 92;

    /**
     * Where {@link #brokerId()} starts, from the message's start.
     */
    public static final int BROKER_ID_OFFSET = 96;

    /**
     * Where {@link #suspended()} starts, from the message's start.
     */
    public static final int SUSPENDED_OFFSET = 101;

    /**
     * Where {@link #settlor()} starts, from the message's start.
     */
    public static final int SETTLOR_OFFSET = 102;

    /**
     * Where {@link #proClient()} starts, from the message's start.
     */
    public static final int PRO_CLIENT_OFFSET = 114;

    /**
     * Where {@link #settlementType()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TYPE_OFFSET = 116;

    /**
     * Where {@link #nnfField()} starts, from the message's start.
     */
    public static final int NNF_FIELD_OFFSET = 118;

    /**
     * Where {@link #transactionId()} starts, from the message's start.
     */
    public static final int TRANSACTION_ID_OFFSET = 126;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 130;

    /**
     * Where {@link #pan()} starts, from the message's start.
     */
    public static final int PAN_OFFSET = 138;

    /**
     * Where {@link #algoId()} starts, from the message's start.
     */
    public static final int ALGO_ID_OFFSET = 148;

    /**
     * Where {@link #lastActivityReference()} starts, from the message's start.
     */
    public static final int LAST_ACTIVITY_REFERENCE_OFFSET = 154;

    private final TextView symbolView = new TextView(10, (byte) ' ', false, true);

    private final TextView seriesView = new TextView(2, (byte) ' ', false, true);

    private final TextView accountNumberView = new TextView(10, (byte) ' ', false, true);

    private final TextView brokerIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView settlorView = new TextView(12, (byte) ' ', false, true);

    private final TextView panView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderModifyCancelResponseTrimmedMessage() {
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
     * Type of error, zero while sending to the host
     *
     * @return the value
     */
    public short errorCode() {
        return Codec.getShortBE(buffer, offset + ERROR_CODE_OFFSET);
    }

    /**
     * Time the message arrives at the trading system host
     *
     * @return the value
     */
    public long timeStamp1() {
        return Codec.getLongBE(buffer, offset + TIME_STAMP_1_OFFSET);
    }

    /**
     * Number of the machine the packet is coming from
     *
     * @return the character
     */
    public char timeStamp2() {
        return (char) (buffer.getByte(offset + TIME_STAMP_2_OFFSET) & 0xFF);
    }

    /**
     * Who modified or cancelled the order: 'T' Trader, 'B' Branch Manager, 'M' Corporate Manager or 'C' Exchange
     *
     * @return the character
     */
    public char modifiedCancelledBy() {
        return (char) (buffer.getByte(offset + MODIFIED_CANCELLED_BY_OFFSET) & 0xFF);
    }

    /**
     * Reason an order request was rejected or an order frozen, zero when sent to the host
     *
     * @return the value
     */
    public short reasonCode() {
        return Codec.getShortBE(buffer, offset + REASON_CODE_OFFSET);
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
     * Order number the trading system assigned
     *
     * @return the whole number the double carries, or -1 when {@link #orderNumberRaw()} is no whole number from 0 to 2^53
     */
    public long orderNumber() {
        double carried = orderNumberRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Order number the trading system assigned
     *
     * @return the double as it was sent
     */
    public double orderNumberRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + ORDER_NUMBER_OFFSET));
    }

    /**
     * Trader account number for an order on behalf of a trader, or the broker code for a broker's own order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accountNumber() {
        return accountNumberView.wrap(buffer, offset + ACCOUNT_NUMBER_OFFSET);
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
     * Whether the order is a buy or a sell
     *
     * @return the value
     */
    public short buySell() {
        return Codec.getShortBE(buffer, offset + BUY_SELL_OFFSET);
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
     * Disclosed volume remaining from the original disclosed volume after trades, zero when sent to the host
     *
     * @return the value
     */
    public int disclosedVolRemaining() {
        return Codec.getIntBE(buffer, offset + DISCLOSED_VOL_REMAINING_OFFSET);
    }

    /**
     * Quantity remaining from the original quantity after trades
     *
     * @return the value
     */
    public int totalVolRemaining() {
        return Codec.getIntBE(buffer, offset + TOTAL_VOL_REMAINING_OFFSET);
    }

    /**
     * Quantity of the order
     *
     * @return the value
     */
    public int volume() {
        return Codec.getIntBE(buffer, offset + VOLUME_OFFSET);
    }

    /**
     * Quantity filled today
     *
     * @return the value
     */
    public int volumeFilledToday() {
        return Codec.getIntBE(buffer, offset + VOLUME_FILLED_TODAY_OFFSET);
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
     * Time the order entered the system, seconds from midnight January 1 1980; zero in an order entry request
     *
     * @return the value
     */
    public int entryDateTime() {
        return Codec.getIntBE(buffer, offset + ENTRY_DATE_TIME_OFFSET);
    }

    /**
     * Time the order was last modified, seconds from midnight January 1 1980; zero in an order entry request
     *
     * @return the value
     */
    public int lastModified() {
        return Codec.getIntBE(buffer, offset + LAST_MODIFIED_OFFSET);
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
     * Branch Id of the trading member
     *
     * @return the value
     */
    public short branchId() {
        return Codec.getShortBE(buffer, offset + BRANCH_ID_OFFSET);
    }

    /**
     * Id of the user. Accepts only numbers; zero for a close out order
     *
     * @return the value
     */
    public int secondUserId() {
        return Codec.getIntBE(buffer, offset + SECOND_USER_ID_OFFSET);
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
     * Whether the security is suspended; blank in an order entry request
     *
     * @return the character
     */
    public char suspended() {
        return (char) (buffer.getByte(offset + SUSPENDED_OFFSET) & 0xFF);
    }

    /**
     * Id of the participant responsible for settling the trades through the custodians; defaults to the broker code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlor() {
        return settlorView.wrap(buffer, offset + SETTLOR_OFFSET);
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
     * Settlement type: '0' T+0 or '1' T+1. Zero when sent to the host
     *
     * @return the value
     */
    public short settlementType() {
        return Codec.getShortBE(buffer, offset + SETTLEMENT_TYPE_OFFSET);
    }

    /**
     * Fifteen digit unique identifier for the products deployed, as Exchange circular 16519 of December 14, 2010 prescribes
     *
     * @return the whole number the double carries, or -1 when {@link #nnfFieldRaw()} is no whole number from 0 to 2^53
     */
    public long nnfField() {
        double carried = nnfFieldRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Fifteen digit unique identifier for the products deployed, as Exchange circular 16519 of December 14, 2010 prescribes
     *
     * @return the double as it was sent
     */
    public double nnfFieldRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + NNF_FIELD_OFFSET));
    }

    /**
     * Transaction Id of the order
     *
     * @return the value
     */
    public int transactionId() {
        return Codec.getIntBE(buffer, offset + TRANSACTION_ID_OFFSET);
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
        builder.append(", errorCode=").append(errorCode());
        builder.append(", timeStamp1=").append(timeStamp1());
        builder.append(", timeStamp2=").append(timeStamp2());
        builder.append(", modifiedCancelledBy=").append(modifiedCancelledBy());
        builder.append(", reasonCode=").append(reasonCode());
        builder.append(", symbol=").append(symbol());
        builder.append(", series=").append(series());
        long orderNumber = orderNumber();
        if (orderNumber < 0) {
            builder.append(", orderNumber=").append(orderNumberRaw());
        }
        else {
            builder.append(", orderNumber=").append(orderNumber);
        }
        builder.append(", accountNumber=").append(accountNumber());
        builder.append(", bookType=").append(bookType());
        builder.append(", buySell=").append(buySell());
        builder.append(", disclosedVol=").append(disclosedVol());
        builder.append(", disclosedVolRemaining=").append(disclosedVolRemaining());
        builder.append(", totalVolRemaining=").append(totalVolRemaining());
        builder.append(", volume=").append(volume());
        builder.append(", volumeFilledToday=").append(volumeFilledToday());
        builder.append(", price=").append(price());
        builder.append(", entryDateTime=").append(entryDateTime());
        builder.append(", lastModified=").append(lastModified());
        builder.append(", stOrderFlags=").append(stOrderFlags());
        builder.append(", branchId=").append(branchId());
        builder.append(", secondUserId=").append(secondUserId());
        builder.append(", brokerId=").append(brokerId());
        builder.append(", suspended=").append(suspended());
        builder.append(", settlor=").append(settlor());
        builder.append(", proClient=").append(proClient());
        builder.append(", settlementType=").append(settlementType());
        long nnfField = nnfField();
        if (nnfField < 0) {
            builder.append(", nnfField=").append(nnfFieldRaw());
        }
        else {
            builder.append(", nnfField=").append(nnfField);
        }
        builder.append(", transactionId=").append(transactionId());
        builder.append(", timestamp=").append(timestamp());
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
