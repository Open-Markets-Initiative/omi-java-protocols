package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application;

import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.enums.MktType;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Codec;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Flyweight;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Message;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.TextView;

/**
 * Represents the TradeInquiryMessage message from the OrderEntry protocol.
 *
 * <p>
 * Trade modification and cancellation requests in the shared trade structure, which the exchange also answers in (TRADE_CANCEL_OUT 5441, TRADE_ERROR 2223). Transaction Code in the header names the operation
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeInquiryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Inquiry Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 194;

    /**
     * Where {@link #tokenNo()} starts, from the message's start.
     */
    public static final int TOKEN_NO_OFFSET = 0;

    /**
     * Where {@link #instrumentName()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NAME_OFFSET = 4;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 10;

    /**
     * Where {@link #expiryDate()} starts, from the message's start.
     */
    public static final int EXPIRY_DATE_OFFSET = 20;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 2;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 28;

    /**
     * Where {@link #caLevel()} starts, from the message's start.
     */
    public static final int CA_LEVEL_OFFSET = 30;

    /**
     * Where {@link #fillNumber()} starts, from the message's start.
     */
    public static final int FILL_NUMBER_OFFSET = 32;

    /**
     * Where {@link #fillQuantity()} starts, from the message's start.
     */
    public static final int FILL_QUANTITY_OFFSET = 36;

    /**
     * Where {@link #fillPrice()} starts, from the message's start.
     */
    public static final int FILL_PRICE_OFFSET = 40;

    /**
     * The decimal places of {@link #fillPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FILL_PRICE_DECIMALS = 2;

    /**
     * Where {@link #mktType()} starts, from the message's start.
     */
    public static final int MKT_TYPE_OFFSET = 44;

    /**
     * Where {@link #buyOpenClose()} starts, from the message's start.
     */
    public static final int BUY_OPEN_CLOSE_OFFSET = 45;

    /**
     * Where {@link #buyBrokerId()} starts, from the message's start.
     */
    public static final int BUY_BROKER_ID_OFFSET = 50;

    /**
     * Where {@link #sellBrokerId()} starts, from the message's start.
     */
    public static final int SELL_BROKER_ID_OFFSET = 55;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 60;

    /**
     * Where {@link #requestedBy()} starts, from the message's start.
     */
    public static final int REQUESTED_BY_OFFSET = 64;

    /**
     * Where {@link #sellOpenClose()} starts, from the message's start.
     */
    public static final int SELL_OPEN_CLOSE_OFFSET = 65;

    /**
     * Where {@link #buyAccountNumber()} starts, from the message's start.
     */
    public static final int BUY_ACCOUNT_NUMBER_OFFSET = 66;

    /**
     * Where {@link #sellAccountNumber()} starts, from the message's start.
     */
    public static final int SELL_ACCOUNT_NUMBER_OFFSET = 76;

    /**
     * Where {@link #buyPan()} starts, from the message's start.
     */
    public static final int BUY_PAN_OFFSET = 114;

    /**
     * Where {@link #sellPan()} starts, from the message's start.
     */
    public static final int SELL_PAN_OFFSET = 124;

    private final TextView instrumentNameView = new TextView(6, (byte) ' ', false, true);

    private final TextView symbolView = new TextView(10, (byte) ' ', false, true);

    private final TextView optionTypeView = new TextView(2, (byte) ' ', false, true);

    private final TextView buyBrokerIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView sellBrokerIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView buyAccountNumberView = new TextView(10, (byte) ' ', false, true);

    private final TextView sellAccountNumberView = new TextView(10, (byte) ' ', false, true);

    private final TextView buyPanView = new TextView(10, (byte) ' ', false, true);

    private final TextView sellPanView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeInquiryMessage() {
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
     * Token number of the contract the order was placed for
     *
     * @return the value
     */
    public int tokenNo() {
        return Codec.getIntBE(buffer, offset + TOKEN_NO_OFFSET);
    }

    /**
     * Instrument the contract belongs to
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentName() {
        return instrumentNameView.wrap(buffer, offset + INSTRUMENT_NAME_OFFSET);
    }

    /**
     * Instrument the contract belongs to
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentNameRaw() {
        return Codec.getUnsigned6BE(buffer, offset + INSTRUMENT_NAME_OFFSET);
    }

    /**
     * Symbol of the underlying security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Date the contract expires
     *
     * @return the value
     */
    public int expiryDate() {
        return Codec.getIntBE(buffer, offset + EXPIRY_DATE_OFFSET);
    }

    /**
     * Strike price of an option contract
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public int strikePrice() {
        return Codec.getIntBE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Whether the option is a call or a put
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView optionType() {
        return optionTypeView.wrap(buffer, offset + OPTION_TYPE_OFFSET);
    }

    /**
     * Whether the option is a call or a put
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long optionTypeRaw() {
        return (Codec.getShortBE(buffer, offset + OPTION_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Corporate action level
     *
     * @return the value
     */
    public short caLevel() {
        return Codec.getShortBE(buffer, offset + CA_LEVEL_OFFSET);
    }

    /**
     * Number of the trade
     *
     * @return the value
     */
    public int fillNumber() {
        return Codec.getIntBE(buffer, offset + FILL_NUMBER_OFFSET);
    }

    /**
     * Quantity traded
     *
     * @return the value
     */
    public int fillQuantity() {
        return Codec.getIntBE(buffer, offset + FILL_QUANTITY_OFFSET);
    }

    /**
     * Price the trade occurred at
     *
     * @return the raw integer, the value times ten to the power of FILL_PRICE_DECIMALS
     */
    public int fillPrice() {
        return Codec.getIntBE(buffer, offset + FILL_PRICE_OFFSET);
    }

    /**
     * Market the trade belongs to
     *
     * @return the value, or null when the protocol declares none for {@link #mktTypeRaw()}
     */
    public MktType mktType() {
        return MktType.get(mktTypeRaw());
    }

    /**
     * Market the trade belongs to
     *
     * @return the value as it was sent
     */
    public char mktTypeRaw() {
        return (char) (buffer.getByte(offset + MKT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Whether the buy opens or closes a position
     *
     * @return the character
     */
    public char buyOpenClose() {
        return (char) (buffer.getByte(offset + BUY_OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * Trading member Id on the buy side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyBrokerId() {
        return buyBrokerIdView.wrap(buffer, offset + BUY_BROKER_ID_OFFSET);
    }

    /**
     * Trading member Id on the buy side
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
     * Trading member Id on the sell side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellBrokerId() {
        return sellBrokerIdView.wrap(buffer, offset + SELL_BROKER_ID_OFFSET);
    }

    /**
     * Trading member Id on the sell side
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
     * Trader Id of the connected user
     *
     * @return the value
     */
    public int traderId() {
        return Codec.getIntBE(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Which side requested the change
     *
     * @return the character
     */
    public char requestedBy() {
        return (char) (buffer.getByte(offset + REQUESTED_BY_OFFSET) & 0xFF);
    }

    /**
     * Whether the sell opens or closes a position
     *
     * @return the character
     */
    public char sellOpenClose() {
        return (char) (buffer.getByte(offset + SELL_OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * Account number on the buy side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyAccountNumber() {
        return buyAccountNumberView.wrap(buffer, offset + BUY_ACCOUNT_NUMBER_OFFSET);
    }

    /**
     * Account number on the sell side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellAccountNumber() {
        return sellAccountNumberView.wrap(buffer, offset + SELL_ACCOUNT_NUMBER_OFFSET);
    }

    /**
     * Permanent account number on the buy side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyPan() {
        return buyPanView.wrap(buffer, offset + BUY_PAN_OFFSET);
    }

    /**
     * Permanent account number on the sell side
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
        builder.append("tokenNo=").append(tokenNo());
        builder.append(", instrumentName=").append(instrumentName());
        builder.append(", symbol=").append(symbol());
        builder.append(", expiryDate=").append(expiryDate());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", optionType=").append(optionType());
        builder.append(", caLevel=").append(caLevel());
        builder.append(", fillNumber=").append(fillNumber());
        builder.append(", fillQuantity=").append(fillQuantity());
        builder.append(", fillPrice=").append(fillPrice());
        MktType mktType = mktType();
        if (mktType == null) {
            builder.append(", mktType=").append(mktTypeRaw());
        }
        else {
            builder.append(", mktType=").append(mktType.name());
        }
        builder.append(", buyOpenClose=").append(buyOpenClose());
        builder.append(", buyBrokerId=").append(buyBrokerId());
        builder.append(", sellBrokerId=").append(sellBrokerId());
        builder.append(", traderId=").append(traderId());
        builder.append(", requestedBy=").append(requestedBy());
        builder.append(", sellOpenClose=").append(sellOpenClose());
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
