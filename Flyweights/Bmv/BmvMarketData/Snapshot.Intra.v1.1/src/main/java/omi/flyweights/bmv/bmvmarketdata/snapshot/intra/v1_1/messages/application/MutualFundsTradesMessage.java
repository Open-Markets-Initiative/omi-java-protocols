package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.Origin;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;

/**
 * Represents the MutualFundsTradesMessage message from the Snapshot protocol.
 *
 * <p>
 * Any transaction made in mutual funds is reported.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MutualFundsTradesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mutual Funds Trades Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 53;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #origin()} starts, from the message's start.
     */
    public static final int ORIGIN_OFFSET = 4;

    /**
     * Where {@link #dateOfTheTrade()} starts, from the message's start.
     */
    public static final int DATE_OF_THE_TRADE_OFFSET = 5;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 13;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #bookValue()} starts, from the message's start.
     */
    public static final int BOOK_VALUE_OFFSET = 21;

    /**
     * The decimal places of {@link #bookValue()}: its raw integer is the value times ten to this power.
     */
    public static final int BOOK_VALUE_DECIMALS = 8;

    /**
     * Where {@link #numberOfSalesTrades()} starts, from the message's start.
     */
    public static final int NUMBER_OF_SALES_TRADES_OFFSET = 29;

    /**
     * Where {@link #salesVolume()} starts, from the message's start.
     */
    public static final int SALES_VOLUME_OFFSET = 33;

    /**
     * Where {@link #numberOfPurchaseTrades()} starts, from the message's start.
     */
    public static final int NUMBER_OF_PURCHASE_TRADES_OFFSET = 41;

    /**
     * Where {@link #purchaseVolume()} starts, from the message's start.
     */
    public static final int PURCHASE_VOLUME_OFFSET = 45;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MutualFundsTradesMessage() {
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
     * Origin of the message: M (BMV), I (BIVA), A (Both)
     *
     * @return the value, or null when the protocol declares none for {@link #originRaw()}
     */
    public Origin origin() {
        return Origin.get(originRaw());
    }

    /**
     * Origin of the message: M (BMV), I (BIVA), A (Both)
     *
     * @return the value as it was sent
     */
    public char originRaw() {
        return (char) (buffer.getByte(offset + ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * Date when the trade was made
     *
     * @return the value
     */
    public long dateOfTheTrade() {
        return Codec.getLongBE(buffer, offset + DATE_OF_THE_TRADE_OFFSET);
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
     * Number of sales trades
     *
     * @return the value
     */
    public int numberOfSalesTrades() {
        return Codec.getIntBE(buffer, offset + NUMBER_OF_SALES_TRADES_OFFSET);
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
     * Number of purchase trades
     *
     * @return the value
     */
    public int numberOfPurchaseTrades() {
        return Codec.getIntBE(buffer, offset + NUMBER_OF_PURCHASE_TRADES_OFFSET);
    }

    /**
     * Purchase volume
     *
     * @return the value
     */
    public long purchaseVolume() {
        return Codec.getLongBE(buffer, offset + PURCHASE_VOLUME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        Origin origin = origin();
        if (origin == null) {
            builder.append(", origin=").append(originRaw());
        }
        else {
            builder.append(", origin=").append(origin.name());
        }
        builder.append(", dateOfTheTrade=").append(dateOfTheTrade());
        builder.append(", price=").append(price());
        builder.append(", bookValue=").append(bookValue());
        builder.append(", numberOfSalesTrades=").append(numberOfSalesTrades());
        builder.append(", salesVolume=").append(salesVolume());
        builder.append(", numberOfPurchaseTrades=").append(numberOfPurchaseTrades());
        builder.append(", purchaseVolume=").append(purchaseVolume());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
