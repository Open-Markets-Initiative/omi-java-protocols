package omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.types.Message;

/**
 * Represents the MutualFundTradesMessage message from the Product15 protocol.
 *
 * <p>
 * Contains any mutual funds operation realized.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MutualFundTradesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mutual Fund Trades Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 4;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 12;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #bookValue()} starts, from the message's start.
     */
    public static final int BOOK_VALUE_OFFSET = 20;

    /**
     * The decimal places of {@link #bookValue()}: its raw integer is the value times ten to this power.
     */
    public static final int BOOK_VALUE_DECIMALS = 8;

    /**
     * Where {@link #numberOfSalesTransactions()} starts, from the message's start.
     */
    public static final int NUMBER_OF_SALES_TRANSACTIONS_OFFSET = 28;

    /**
     * Where {@link #salesVolume()} starts, from the message's start.
     */
    public static final int SALES_VOLUME_OFFSET = 32;

    /**
     * Where {@link #numberOfBuyTransactions()} starts, from the message's start.
     */
    public static final int NUMBER_OF_BUY_TRANSACTIONS_OFFSET = 40;

    /**
     * Where {@link #buyVolume()} starts, from the message's start.
     */
    public static final int BUY_VOLUME_OFFSET = 44;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MutualFundTradesMessage() {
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
     * Always zero
     *
     * @return the value
     */
    public int instrumentNumber() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_NUMBER_OFFSET);
    }

    /**
     * Date operation was carried out
     *
     * @return the value
     */
    public long tradeDate() {
        return Codec.getLongBE(buffer, offset + TRADE_DATE_OFFSET);
    }

    /**
     * Operation price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Book value by stock
     *
     * @return the raw integer, the value times ten to the power of BOOK_VALUE_DECIMALS
     */
    public long bookValue() {
        return Codec.getLongBE(buffer, offset + BOOK_VALUE_OFFSET);
    }

    /**
     * Number of sales transactions
     *
     * @return the value
     */
    public int numberOfSalesTransactions() {
        return Codec.getIntBE(buffer, offset + NUMBER_OF_SALES_TRANSACTIONS_OFFSET);
    }

    /**
     * Sales volume
     *
     * @return the value
     */
    public long salesVolume() {
        return Codec.getLongBE(buffer, offset + SALES_VOLUME_OFFSET);
    }

    /**
     * Number of buy transactions
     *
     * @return the value
     */
    public int numberOfBuyTransactions() {
        return Codec.getIntBE(buffer, offset + NUMBER_OF_BUY_TRANSACTIONS_OFFSET);
    }

    /**
     * Buy volume
     *
     * @return the value
     */
    public long buyVolume() {
        return Codec.getLongBE(buffer, offset + BUY_VOLUME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", price=").append(price());
        builder.append(", bookValue=").append(bookValue());
        builder.append(", numberOfSalesTransactions=").append(numberOfSalesTransactions());
        builder.append(", salesVolume=").append(salesVolume());
        builder.append(", numberOfBuyTransactions=").append(numberOfBuyTransactions());
        builder.append(", buyVolume=").append(buyVolume());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
