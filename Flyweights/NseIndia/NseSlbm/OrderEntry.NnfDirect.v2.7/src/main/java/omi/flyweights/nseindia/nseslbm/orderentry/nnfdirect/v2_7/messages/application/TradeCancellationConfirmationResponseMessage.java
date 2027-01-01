package omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application;

import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums.BookType;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums.BuySell;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums.ProClient;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Codec;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Flyweight;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Message;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.TextView;

/**
 * Represents the TradeCancellationConfirmationResponseMessage message from the OrderEntry protocol.
 *
 * <p>
 * Sent as TRADE_CANCEL_CONFIRM when the exchange approves a trade cancellation
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCancellationConfirmationResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Cancellation Confirmation Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 114;

    /**
     * Where {@link #responseOrderNumber()} starts, from the message's start.
     */
    public static final int RESPONSE_ORDER_NUMBER_OFFSET = 0;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 8;

    /**
     * Where {@link #brokerId()} starts, from the message's start.
     */
    public static final int BROKER_ID_OFFSET = 10;

    /**
     * Where {@link #traderNum()} starts, from the message's start.
     */
    public static final int TRADER_NUM_OFFSET = 16;

    /**
     * Where {@link #accountNum()} starts, from the message's start.
     */
    public static final int ACCOUNT_NUM_OFFSET = 20;

    /**
     * Where {@link #buySell()} starts, from the message's start.
     */
    public static final int BUY_SELL_OFFSET = 30;

    /**
     * Where {@link #originalVol()} starts, from the message's start.
     */
    public static final int ORIGINAL_VOL_OFFSET = 32;

    /**
     * Where {@link #disclosedVol()} starts, from the message's start.
     */
    public static final int DISCLOSED_VOL_OFFSET = 36;

    /**
     * Where {@link #remainingVol()} starts, from the message's start.
     */
    public static final int REMAINING_VOL_OFFSET = 40;

    /**
     * Where {@link #disclosedVolRemaining()} starts, from the message's start.
     */
    public static final int DISCLOSED_VOL_REMAINING_OFFSET = 44;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 48;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 2;

    /**
     * Where {@link #stOrderFlags()} starts, from the message's start.
     */
    public static final int ST_ORDER_FLAGS_OFFSET = 52;

    /**
     * Where {@link #gtd()} starts, from the message's start.
     */
    public static final int GTD_OFFSET = 54;

    /**
     * Where {@link #fillNumber()} starts, from the message's start.
     */
    public static final int FILL_NUMBER_OFFSET = 58;

    /**
     * Where {@link #fillQty()} starts, from the message's start.
     */
    public static final int FILL_QTY_OFFSET = 62;

    /**
     * Where {@link #fillPrice()} starts, from the message's start.
     */
    public static final int FILL_PRICE_OFFSET = 66;

    /**
     * The decimal places of {@link #fillPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FILL_PRICE_DECIMALS = 2;

    /**
     * Where {@link #volFilledToday()} starts, from the message's start.
     */
    public static final int VOL_FILLED_TODAY_OFFSET = 70;

    /**
     * Where {@link #activityType()} starts, from the message's start.
     */
    public static final int ACTIVITY_TYPE_OFFSET = 74;

    /**
     * Where {@link #activityTime()} starts, from the message's start.
     */
    public static final int ACTIVITY_TIME_OFFSET = 76;

    /**
     * Where {@link #opOrderNumber()} starts, from the message's start.
     */
    public static final int OP_ORDER_NUMBER_OFFSET = 80;

    /**
     * Where {@link #opBrokerId()} starts, from the message's start.
     */
    public static final int OP_BROKER_ID_OFFSET = 88;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 93;

    /**
     * Where {@link #series()} starts, from the message's start.
     */
    public static final int SERIES_OFFSET = 103;

    /**
     * Where {@link #bookType()} starts, from the message's start.
     */
    public static final int BOOK_TYPE_OFFSET = 106;

    /**
     * Where {@link #newVolume()} starts, from the message's start.
     */
    public static final int NEW_VOLUME_OFFSET = 108;

    /**
     * Where {@link #proClient()} starts, from the message's start.
     */
    public static final int PRO_CLIENT_OFFSET = 112;

    private final TextView orderTypeView = new TextView(2, (byte) ' ', false, true);

    private final TextView brokerIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView accountNumView = new TextView(10, (byte) ' ', false, true);

    private final TextView activityTypeView = new TextView(2, (byte) ' ', false, true);

    private final TextView opBrokerIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView symbolView = new TextView(10, (byte) ' ', false, true);

    private final TextView seriesView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCancellationConfirmationResponseMessage() {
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
     * Order number of the trader's order taking part in the trade
     *
     * @return the whole number the double carries, or -1 when {@link #responseOrderNumberRaw()} is no whole number from 0 to 2^53
     */
    public long responseOrderNumber() {
        double carried = responseOrderNumberRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Order number of the trader's order taking part in the trade
     *
     * @return the double as it was sent
     */
    public double responseOrderNumberRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + RESPONSE_ORDER_NUMBER_OFFSET));
    }

    /**
     * Blank for a normal order, RC for a recall order and RP for a repay order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderType() {
        return orderTypeView.wrap(buffer, offset + ORDER_TYPE_OFFSET);
    }

    /**
     * Blank for a normal order, RC for a recall order and RP for a repay order
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long orderTypeRaw() {
        return (Codec.getShortBE(buffer, offset + ORDER_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Trading member ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView brokerId() {
        return brokerIdView.wrap(buffer, offset + BROKER_ID_OFFSET);
    }

    /**
     * Trading member ID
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
     * Trader's or user ID
     *
     * @return the value
     */
    public int traderNum() {
        return Codec.getIntBE(buffer, offset + TRADER_NUM_OFFSET);
    }

    /**
     * Account number or client code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accountNum() {
        return accountNumView.wrap(buffer, offset + ACCOUNT_NUM_OFFSET);
    }

    /**
     * Whether the order is a buy or a sell; for SLBM buy is borrow and sell is lend
     *
     * @return the value, or null when the protocol declares none for {@link #buySellRaw()}
     */
    public BuySell buySell() {
        return BuySell.get(buySellRaw());
    }

    /**
     * Whether the order is a buy or a sell; for SLBM buy is borrow and sell is lend
     *
     * @return the value as it was sent
     */
    public short buySellRaw() {
        return Codec.getShortBE(buffer, offset + BUY_SELL_OFFSET);
    }

    /**
     * Original traded volume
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
     * Volume remaining after trades
     *
     * @return the value
     */
    public int remainingVol() {
        return Codec.getIntBE(buffer, offset + REMAINING_VOL_OFFSET);
    }

    /**
     * Disclosed volume remaining after trades
     *
     * @return the value
     */
    public int disclosedVolRemaining() {
        return Codec.getIntBE(buffer, offset + DISCLOSED_VOL_REMAINING_OFFSET);
    }

    /**
     * Price of the order, multiplied by 100; zero for a market order
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Attributes of an order, packed into 2 bytes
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
     * Filler
     *
     * @return bit 3 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsFiller() {
        return ((stOrderFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * The order has gone for a freeze
     *
     * @return bit 4 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsFrozen() {
        return ((stOrderFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * The order is modified
     *
     * @return bit 5 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsModified() {
        return ((stOrderFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * The order is traded partially or fully
     *
     * @return bit 6 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsTraded() {
        return ((stOrderFlags() >>> 6) & 1L) != 0L;
    }

    /**
     * The negotiated order found a matching order
     *
     * @return bit 7 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsMatchedInd() {
        return ((stOrderFlags() >>> 7) & 1L) != 0L;
    }

    /**
     * Minimum fill attribute
     *
     * @return bit 8 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsMf() {
        return ((stOrderFlags() >>> 8) & 1L) != 0L;
    }

    /**
     * Orders have the all or none attribute set
     *
     * @return bit 9 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsAon() {
        return ((stOrderFlags() >>> 9) & 1L) != 0L;
    }

    /**
     * Immediate or cancel attribute
     *
     * @return bit 10 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsFok() {
        return ((stOrderFlags() >>> 10) & 1L) != 0L;
    }

    /**
     * Good till cancel attribute
     *
     * @return bit 11 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsGtc() {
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
     * Stop loss attribute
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
     * Market order in preopen
     *
     * @return bit 15 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsAto() {
        return ((stOrderFlags() >>> 15) & 1L) != 0L;
    }

    /**
     * Reverse leg settlement date of the contract
     *
     * @return the value
     */
    public int gtd() {
        return Codec.getIntBE(buffer, offset + GTD_OFFSET);
    }

    /**
     * Trade number
     *
     * @return the value
     */
    public int fillNumber() {
        return Codec.getIntBE(buffer, offset + FILL_NUMBER_OFFSET);
    }

    /**
     * Traded volume
     *
     * @return the value
     */
    public int fillQty() {
        return Codec.getIntBE(buffer, offset + FILL_QTY_OFFSET);
    }

    /**
     * Price at which the order traded
     *
     * @return the raw integer, the value times ten to the power of FILL_PRICE_DECIMALS
     */
    public int fillPrice() {
        return Codec.getIntBE(buffer, offset + FILL_PRICE_OFFSET);
    }

    /**
     * Quantity traded today
     *
     * @return the value
     */
    public int volFilledToday() {
        return Codec.getIntBE(buffer, offset + VOL_FILLED_TODAY_OFFSET);
    }

    /**
     * Activity type
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView activityType() {
        return activityTypeView.wrap(buffer, offset + ACTIVITY_TYPE_OFFSET);
    }

    /**
     * Activity type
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
     * Time the activity took place
     *
     * @return the value
     */
    public int activityTime() {
        return Codec.getIntBE(buffer, offset + ACTIVITY_TIME_OFFSET);
    }

    /**
     * Order number of the counter order taking part in the trade
     *
     * @return the whole number the double carries, or -1 when {@link #opOrderNumberRaw()} is no whole number from 0 to 2^53
     */
    public long opOrderNumber() {
        double carried = opOrderNumberRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Order number of the counter order taking part in the trade
     *
     * @return the double as it was sent
     */
    public double opOrderNumberRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + OP_ORDER_NUMBER_OFFSET));
    }

    /**
     * Counter party broker code of a negotiated trade order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView opBrokerId() {
        return opBrokerIdView.wrap(buffer, offset + OP_BROKER_ID_OFFSET);
    }

    /**
     * Counter party broker code of a negotiated trade order
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long opBrokerIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + OP_BROKER_ID_OFFSET);
    }

    /**
     * Symbol of a security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Series of a security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView series() {
        return seriesView.wrap(buffer, offset + SERIES_OFFSET);
    }

    /**
     * Series of a security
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
     * Type of order
     *
     * @return the value, or null when the protocol declares none for {@link #bookTypeRaw()}
     */
    public BookType bookType() {
        return BookType.get(bookTypeRaw());
    }

    /**
     * Type of order
     *
     * @return the value as it was sent
     */
    public short bookTypeRaw() {
        return Codec.getShortBE(buffer, offset + BOOK_TYPE_OFFSET);
    }

    /**
     * Always zero for a trade confirmation
     *
     * @return the value
     */
    public int newVolume() {
        return Codec.getIntBE(buffer, offset + NEW_VOLUME_OFFSET);
    }

    /**
     * Whether the order is a client's, a broker's or a warehousing order
     *
     * @return the value, or null when the protocol declares none for {@link #proClientRaw()}
     */
    public ProClient proClient() {
        return ProClient.get(proClientRaw());
    }

    /**
     * Whether the order is a client's, a broker's or a warehousing order
     *
     * @return the value as it was sent
     */
    public short proClientRaw() {
        return Codec.getShortBE(buffer, offset + PRO_CLIENT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        long responseOrderNumber = responseOrderNumber();
        if (responseOrderNumber < 0) {
            builder.append("responseOrderNumber=").append(responseOrderNumberRaw());
        }
        else {
            builder.append("responseOrderNumber=").append(responseOrderNumber);
        }
        builder.append(", orderType=").append(orderType());
        builder.append(", brokerId=").append(brokerId());
        builder.append(", traderNum=").append(traderNum());
        builder.append(", accountNum=").append(accountNum());
        BuySell buySell = buySell();
        if (buySell == null) {
            builder.append(", buySell=").append(buySellRaw());
        }
        else {
            builder.append(", buySell=").append(buySell.name());
        }
        builder.append(", originalVol=").append(originalVol());
        builder.append(", disclosedVol=").append(disclosedVol());
        builder.append(", remainingVol=").append(remainingVol());
        builder.append(", disclosedVolRemaining=").append(disclosedVolRemaining());
        builder.append(", price=").append(price());
        builder.append(", stOrderFlags=").append(stOrderFlags());
        builder.append(", gtd=").append(gtd());
        builder.append(", fillNumber=").append(fillNumber());
        builder.append(", fillQty=").append(fillQty());
        builder.append(", fillPrice=").append(fillPrice());
        builder.append(", volFilledToday=").append(volFilledToday());
        builder.append(", activityType=").append(activityType());
        builder.append(", activityTime=").append(activityTime());
        long opOrderNumber = opOrderNumber();
        if (opOrderNumber < 0) {
            builder.append(", opOrderNumber=").append(opOrderNumberRaw());
        }
        else {
            builder.append(", opOrderNumber=").append(opOrderNumber);
        }
        builder.append(", opBrokerId=").append(opBrokerId());
        builder.append(", symbol=").append(symbol());
        builder.append(", series=").append(series());
        BookType bookType = bookType();
        if (bookType == null) {
            builder.append(", bookType=").append(bookTypeRaw());
        }
        else {
            builder.append(", bookType=").append(bookType.name());
        }
        builder.append(", newVolume=").append(newVolume());
        ProClient proClient = proClient();
        if (proClient == null) {
            builder.append(", proClient=").append(proClientRaw());
        }
        else {
            builder.append(", proClient=").append(proClient.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
