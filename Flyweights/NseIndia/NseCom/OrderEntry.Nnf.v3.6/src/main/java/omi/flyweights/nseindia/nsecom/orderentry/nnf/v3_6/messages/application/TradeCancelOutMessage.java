package omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application;

import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.Codec;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.Flyweight;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.Message;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.TextView;

/**
 * Represents the TradeCancelOutMessage message from the OrderEntry protocol.
 *
 * <p>
 * 5441 MS_TRADE_INQ_DATA 234 I, carried in the MS_TRADE_INQ_DATA structure
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCancelOutMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Cancel Out Message";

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
    public static final int STRIKE_PRICE_DECIMALS = 4;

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
    public static final int FILL_PRICE_DECIMALS = 4;

    /**
     * Where {@link #mktType()} starts, from the message's start.
     */
    public static final int MKT_TYPE_OFFSET = 44;

    /**
     * Where {@link #buyOpenClose()} starts, from the message's start.
     */
    public static final int BUY_OPEN_CLOSE_OFFSET = 45;

    /**
     * Where {@link #newVolume()} starts, from the message's start.
     */
    public static final int NEW_VOLUME_OFFSET = 46;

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
     * Where {@link #buyParticipant()} starts, from the message's start.
     */
    public static final int BUY_PARTICIPANT_OFFSET = 86;

    /**
     * Where {@link #sellParticipant()} starts, from the message's start.
     */
    public static final int SELL_PARTICIPANT_OFFSET = 98;

    /**
     * Where {@link #buyGiveupFlag()} starts, from the message's start.
     */
    public static final int BUY_GIVEUP_FLAG_OFFSET = 112;

    /**
     * Where {@link #sellGiveupFlag()} starts, from the message's start.
     */
    public static final int SELL_GIVEUP_FLAG_OFFSET = 113;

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

    private final TextView buyParticipantView = new TextView(12, (byte) ' ', false, true);

    private final TextView sellParticipantView = new TextView(12, (byte) ' ', false, true);

    private final TextView buyPanView = new TextView(10, (byte) ' ', false, true);

    private final TextView sellPanView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCancelOutMessage() {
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
     * This is the Token Number of the contract for which this order was originally placed
     *
     * @return the value
     */
    public int tokenNo() {
        return Codec.getIntBE(buffer, offset + TOKEN_NO_OFFSET);
    }

    /**
     * This field contains the type of the instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentName() {
        return instrumentNameView.wrap(buffer, offset + INSTRUMENT_NAME_OFFSET);
    }

    /**
     * This field contains the type of the instrument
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
     * This field contains the Symbol of the security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * This field contains the last date of trading before any corporate action
     *
     * @return the value
     */
    public int expiryDate() {
        return Codec.getIntBE(buffer, offset + EXPIRY_DATE_OFFSET);
    }

    /**
     * This field will contain a valid strike for Options Contract and for Futures Contract it will be -1
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public int strikePrice() {
        return Codec.getIntBE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * This field contains the OptionType identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView optionType() {
        return optionTypeView.wrap(buffer, offset + OPTION_TYPE_OFFSET);
    }

    /**
     * This field contains the OptionType identifier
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
     * This field should contain the Corporate Action Level
     *
     * @return the value
     */
    public short caLevel() {
        return Codec.getShortBE(buffer, offset + CA_LEVEL_OFFSET);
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
     * This field should contain the quantity that has been traded
     *
     * @return the value
     */
    public int fillQuantity() {
        return Codec.getIntBE(buffer, offset + FILL_QUANTITY_OFFSET);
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
     * MktType
     *
     * @return the character
     */
    public char mktType() {
        return (char) (buffer.getByte(offset + MKT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * This field should be set to ‘O‘for Open or ‘C‘for Close for Buy trade
     *
     * @return the character
     */
    public char buyOpenClose() {
        return (char) (buffer.getByte(offset + BUY_OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * This field should contain a new volume which must be a multiple of the board lot and of tick size
     *
     * @return the value
     */
    public int newVolume() {
        return Codec.getIntBE(buffer, offset + NEW_VOLUME_OFFSET);
    }

    /**
     * BuyBrokerId
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyBrokerId() {
        return buyBrokerIdView.wrap(buffer, offset + BUY_BROKER_ID_OFFSET);
    }

    /**
     * BuyBrokerId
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
     * SellBrokerId
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellBrokerId() {
        return sellBrokerIdView.wrap(buffer, offset + SELL_BROKER_ID_OFFSET);
    }

    /**
     * SellBrokerId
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
     * This field should contain the trader ID
     *
     * @return the value
     */
    public int traderId() {
        return Codec.getIntBE(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * This field should indicate the trader who has requested for the trade modification (either buyer or seller)
     *
     * @return the character
     */
    public char requestedBy() {
        return (char) (buffer.getByte(offset + REQUESTED_BY_OFFSET) & 0xFF);
    }

    /**
     * This field should contain the Open / Close indicator for the Sell trade
     *
     * @return the character
     */
    public char sellOpenClose() {
        return (char) (buffer.getByte(offset + SELL_OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * BuyAccountNumber
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyAccountNumber() {
        return buyAccountNumberView.wrap(buffer, offset + BUY_ACCOUNT_NUMBER_OFFSET);
    }

    /**
     * SellAccountNumber
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellAccountNumber() {
        return sellAccountNumberView.wrap(buffer, offset + SELL_ACCOUNT_NUMBER_OFFSET);
    }

    /**
     * This field should contain the Participant ID of the trade on Buy side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyParticipant() {
        return buyParticipantView.wrap(buffer, offset + BUY_PARTICIPANT_OFFSET);
    }

    /**
     * This field should contain the Participant ID of the trade on Sell side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellParticipant() {
        return sellParticipantView.wrap(buffer, offset + SELL_PARTICIPANT_OFFSET);
    }

    /**
     * This field should contain Give up flag set for the trade on Buy side
     *
     * @return the character
     */
    public char buyGiveupFlag() {
        return (char) (buffer.getByte(offset + BUY_GIVEUP_FLAG_OFFSET) & 0xFF);
    }

    /**
     * This field should contain the Give up flag set for the trade on Sell side
     *
     * @return the character
     */
    public char sellGiveupFlag() {
        return (char) (buffer.getByte(offset + SELL_GIVEUP_FLAG_OFFSET) & 0xFF);
    }

    /**
     * This field shall contain PAN (Permanent Account Number/PAN_EXEMPT)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyPan() {
        return buyPanView.wrap(buffer, offset + BUY_PAN_OFFSET);
    }

    /**
     * This field shall contain PAN (Permanent Account Number/PAN_EXEMPT)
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
        builder.append(", mktType=").append(mktType());
        builder.append(", buyOpenClose=").append(buyOpenClose());
        builder.append(", newVolume=").append(newVolume());
        builder.append(", buyBrokerId=").append(buyBrokerId());
        builder.append(", sellBrokerId=").append(sellBrokerId());
        builder.append(", traderId=").append(traderId());
        builder.append(", requestedBy=").append(requestedBy());
        builder.append(", sellOpenClose=").append(sellOpenClose());
        builder.append(", buyAccountNumber=").append(buyAccountNumber());
        builder.append(", sellAccountNumber=").append(sellAccountNumber());
        builder.append(", buyParticipant=").append(buyParticipant());
        builder.append(", sellParticipant=").append(sellParticipant());
        builder.append(", buyGiveupFlag=").append(buyGiveupFlag());
        builder.append(", sellGiveupFlag=").append(sellGiveupFlag());
        builder.append(", buyPan=").append(buyPan());
        builder.append(", sellPan=").append(sellPan());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
