package omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.messages.application;

import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.enums.MarketType;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.Codec;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.Flyweight;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.Message;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.TextView;

/**
 * Represents the TradeInquiryOutMessage message from the OrderEntry protocol.
 *
 * <p>
 * Sent as TRADE_ERROR, TRADE_CANCEL_OUT
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeInquiryOutMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Inquiry Out Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 170;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #series()} starts, from the message's start.
     */
    public static final int SERIES_OFFSET = 10;

    /**
     * Where {@link #fillNumber()} starts, from the message's start.
     */
    public static final int FILL_NUMBER_OFFSET = 12;

    /**
     * Where {@link #fillQty()} starts, from the message's start.
     */
    public static final int FILL_QTY_OFFSET = 16;

    /**
     * Where {@link #fillPrice()} starts, from the message's start.
     */
    public static final int FILL_PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #fillPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FILL_PRICE_DECIMALS = 2;

    /**
     * Where {@link #marketType()} starts, from the message's start.
     */
    public static final int MARKET_TYPE_OFFSET = 24;

    /**
     * Where {@link #newVolume()} starts, from the message's start.
     */
    public static final int NEW_VOLUME_OFFSET = 26;

    /**
     * Where {@link #buyBrokerId()} starts, from the message's start.
     */
    public static final int BUY_BROKER_ID_OFFSET = 54;

    /**
     * Where {@link #sellBrokerId()} starts, from the message's start.
     */
    public static final int SELL_BROKER_ID_OFFSET = 59;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 64;

    /**
     * Where {@link #requestedBy()} starts, from the message's start.
     */
    public static final int REQUESTED_BY_OFFSET = 68;

    /**
     * Where {@link #buyAccountNumber()} starts, from the message's start.
     */
    public static final int BUY_ACCOUNT_NUMBER_OFFSET = 70;

    /**
     * Where {@link #sellAccountNumber()} starts, from the message's start.
     */
    public static final int SELL_ACCOUNT_NUMBER_OFFSET = 80;

    /**
     * Where {@link #buyPan()} starts, from the message's start.
     */
    public static final int BUY_PAN_OFFSET = 90;

    /**
     * Where {@link #sellPan()} starts, from the message's start.
     */
    public static final int SELL_PAN_OFFSET = 100;

    private final TextView symbolView = new TextView(10, (byte) ' ', false, true);

    private final TextView seriesView = new TextView(2, (byte) ' ', false, true);

    private final TextView buyBrokerIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView sellBrokerIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView buyAccountNumberView = new TextView(10, (byte) ' ', false, true);

    private final TextView sellAccountNumberView = new TextView(10, (byte) ' ', false, true);

    private final TextView buyPanView = new TextView(10, (byte) ' ', false, true);

    private final TextView sellPanView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeInquiryOutMessage() {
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
     * This field should contain the value to denote the type of market, • ‘1’ for Normal Market
     *
     * @return the value, or null when the protocol declares none for {@link #marketTypeRaw()}
     */
    public MarketType marketType() {
        return MarketType.get(marketTypeRaw());
    }

    /**
     * This field should contain the value to denote the type of market, • ‘1’ for Normal Market
     *
     * @return the value as it was sent
     */
    public short marketTypeRaw() {
        return Codec.getShortBE(buffer, offset + MARKET_TYPE_OFFSET);
    }

    /**
     * This field value should be same as that of FillQuantity
     *
     * @return the value
     */
    public int newVolume() {
        return Codec.getIntBE(buffer, offset + NEW_VOLUME_OFFSET);
    }

    /**
     * Buy Broker Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyBrokerId() {
        return buyBrokerIdView.wrap(buffer, offset + BUY_BROKER_ID_OFFSET);
    }

    /**
     * Buy Broker Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long buyBrokerIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + BUY_BROKER_ID_OFFSET);
    }

    /**
     * Sell Broker Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellBrokerId() {
        return sellBrokerIdView.wrap(buffer, offset + SELL_BROKER_ID_OFFSET);
    }

    /**
     * Sell Broker Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sellBrokerIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + SELL_BROKER_ID_OFFSET);
    }

    /**
     * This field should contain the user ID
     *
     * @return the value
     */
    public int traderId() {
        return Codec.getIntBE(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * This field indicates which side (Buy/Sell) of the trade is to be modified/cancelled
     *
     * @return the value
     */
    public short requestedBy() {
        return Codec.getShortBE(buffer, offset + REQUESTED_BY_OFFSET);
    }

    /**
     * This field should contain the Account Number of the trade on Buy side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyAccountNumber() {
        return buyAccountNumberView.wrap(buffer, offset + BUY_ACCOUNT_NUMBER_OFFSET);
    }

    /**
     * This field should contain the Account Number of the trade on Sell side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellAccountNumber() {
        return sellAccountNumberView.wrap(buffer, offset + SELL_ACCOUNT_NUMBER_OFFSET);
    }

    /**
     * This field shall contain the PAN (Permanent Account Number/PAN_EXEMPT)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyPan() {
        return buyPanView.wrap(buffer, offset + BUY_PAN_OFFSET);
    }

    /**
     * This field shall contain the PAN (Permanent Account Number/PAN_EXEMPT)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellPan() {
        return sellPanView.wrap(buffer, offset + SELL_PAN_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", series=").append(series());
        builder.append(", fillNumber=").append(fillNumber());
        builder.append(", fillQty=").append(fillQty());
        builder.append(", fillPrice=").append(fillPrice());
        MarketType marketType = marketType();
        if (marketType == null) {
            builder.append(", marketType=").append(marketTypeRaw());
        }
        else {
            builder.append(", marketType=").append(marketType.name());
        }
        builder.append(", newVolume=").append(newVolume());
        builder.append(", buyBrokerId=").append(buyBrokerId());
        builder.append(", sellBrokerId=").append(sellBrokerId());
        builder.append(", traderId=").append(traderId());
        builder.append(", requestedBy=").append(requestedBy());
        builder.append(", buyAccountNumber=").append(buyAccountNumber());
        builder.append(", sellAccountNumber=").append(sellAccountNumber());
        builder.append(", buyPan=").append(buyPan());
        builder.append(", sellPan=").append(sellPan());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
