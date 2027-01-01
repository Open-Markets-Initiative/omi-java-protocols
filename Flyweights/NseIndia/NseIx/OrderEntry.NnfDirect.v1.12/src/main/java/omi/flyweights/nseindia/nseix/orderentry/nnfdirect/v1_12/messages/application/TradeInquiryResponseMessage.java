package omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application;

import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums.BuyOpenClose;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums.MktType;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums.RequestedBy;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums.SellOpenClose;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Codec;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Flyweight;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Message;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.TextView;

/**
 * Represents the TradeInquiryResponseMessage message from the OrderEntry protocol.
 *
 * <p>
 * Trade cancellation response, trade error, trade modification rejection and the negotiated large trade rejections and cancellation confirmation, carried in the shared trade structure. Transaction Code in the header names the response
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeInquiryResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Inquiry Response Message";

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

    private final TextView instrumentNameView = new TextView(6, (byte) ' ', false, true);

    private final TextView symbolView = new TextView(10, (byte) ' ', false, true);

    private final TextView optionTypeView = new TextView(2, (byte) ' ', false, true);

    private final TextView buyBrokerIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView sellBrokerIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView buyAccountNumberView = new TextView(10, (byte) ' ', false, true);

    private final TextView sellAccountNumberView = new TextView(10, (byte) ' ', false, true);

    private final TextView buyParticipantView = new TextView(12, (byte) ' ', false, true);

    private final TextView sellParticipantView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeInquiryResponseMessage() {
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
     * Token number of the contract the order was placed on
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
     * Symbol of the underlying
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
     * Strike price of an option, minus one for a future
     *
     * @return the value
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
    public int fillQuantity() {
        return Codec.getIntBE(buffer, offset + FILL_QUANTITY_OFFSET);
    }

    /**
     * Price at which the order traded
     *
     * @return the value
     */
    public int fillPrice() {
        return Codec.getIntBE(buffer, offset + FILL_PRICE_OFFSET);
    }

    /**
     * Market the trade took place in
     *
     * @return the value, or null when the protocol declares none for {@link #mktTypeRaw()}
     */
    public MktType mktType() {
        return MktType.get(mktTypeRaw());
    }

    /**
     * Market the trade took place in
     *
     * @return the value as it was sent
     */
    public char mktTypeRaw() {
        return (char) (buffer.getByte(offset + MKT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Open or close indicator of the buy trade
     *
     * @return the value, or null when the protocol declares none for {@link #buyOpenCloseRaw()}
     */
    public BuyOpenClose buyOpenClose() {
        return BuyOpenClose.get(buyOpenCloseRaw());
    }

    /**
     * Open or close indicator of the buy trade
     *
     * @return the value as it was sent
     */
    public char buyOpenCloseRaw() {
        return (char) (buffer.getByte(offset + BUY_OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * Zero on a trade confirmation, the modified trade quantity on a trade modification approval
     *
     * @return the value
     */
    public int newVolume() {
        return Codec.getIntBE(buffer, offset + NEW_VOLUME_OFFSET);
    }

    /**
     * Trading member Id of the buy side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyBrokerId() {
        return buyBrokerIdView.wrap(buffer, offset + BUY_BROKER_ID_OFFSET);
    }

    /**
     * Trading member Id of the buy side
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
     * Trading member Id of the sell side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellBrokerId() {
        return sellBrokerIdView.wrap(buffer, offset + SELL_BROKER_ID_OFFSET);
    }

    /**
     * Trading member Id of the sell side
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
     * Connected user's trader Id, which the order must belong to
     *
     * @return the value
     */
    public int traderId() {
        return Codec.getIntBE(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Side requesting the trade modification
     *
     * @return the value, or null when the protocol declares none for {@link #requestedByRaw()}
     */
    public RequestedBy requestedBy() {
        return RequestedBy.get(requestedByRaw());
    }

    /**
     * Side requesting the trade modification
     *
     * @return the value as it was sent
     */
    public char requestedByRaw() {
        return (char) (buffer.getByte(offset + REQUESTED_BY_OFFSET) & 0xFF);
    }

    /**
     * Open or close indicator of the sell trade
     *
     * @return the value, or null when the protocol declares none for {@link #sellOpenCloseRaw()}
     */
    public SellOpenClose sellOpenClose() {
        return SellOpenClose.get(sellOpenCloseRaw());
    }

    /**
     * Open or close indicator of the sell trade
     *
     * @return the value as it was sent
     */
    public char sellOpenCloseRaw() {
        return (char) (buffer.getByte(offset + SELL_OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * Account number of the buy side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyAccountNumber() {
        return buyAccountNumberView.wrap(buffer, offset + BUY_ACCOUNT_NUMBER_OFFSET);
    }

    /**
     * Account number of the sell side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellAccountNumber() {
        return sellAccountNumberView.wrap(buffer, offset + SELL_ACCOUNT_NUMBER_OFFSET);
    }

    /**
     * Participant Id of the buy side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyParticipant() {
        return buyParticipantView.wrap(buffer, offset + BUY_PARTICIPANT_OFFSET);
    }

    /**
     * Participant Id of the sell side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellParticipant() {
        return sellParticipantView.wrap(buffer, offset + SELL_PARTICIPANT_OFFSET);
    }

    /**
     * Give up flag of the buy side
     *
     * @return the character
     */
    public char buyGiveupFlag() {
        return (char) (buffer.getByte(offset + BUY_GIVEUP_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Give up flag of the sell side
     *
     * @return the character
     */
    public char sellGiveupFlag() {
        return (char) (buffer.getByte(offset + SELL_GIVEUP_FLAG_OFFSET) & 0xFF);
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
        BuyOpenClose buyOpenClose = buyOpenClose();
        if (buyOpenClose == null) {
            builder.append(", buyOpenClose=").append(buyOpenCloseRaw());
        }
        else {
            builder.append(", buyOpenClose=").append(buyOpenClose.name());
        }
        builder.append(", newVolume=").append(newVolume());
        builder.append(", buyBrokerId=").append(buyBrokerId());
        builder.append(", sellBrokerId=").append(sellBrokerId());
        builder.append(", traderId=").append(traderId());
        RequestedBy requestedBy = requestedBy();
        if (requestedBy == null) {
            builder.append(", requestedBy=").append(requestedByRaw());
        }
        else {
            builder.append(", requestedBy=").append(requestedBy.name());
        }
        SellOpenClose sellOpenClose = sellOpenClose();
        if (sellOpenClose == null) {
            builder.append(", sellOpenClose=").append(sellOpenCloseRaw());
        }
        else {
            builder.append(", sellOpenClose=").append(sellOpenClose.name());
        }
        builder.append(", buyAccountNumber=").append(buyAccountNumber());
        builder.append(", sellAccountNumber=").append(sellAccountNumber());
        builder.append(", buyParticipant=").append(buyParticipant());
        builder.append(", sellParticipant=").append(sellParticipant());
        builder.append(", buyGiveupFlag=").append(buyGiveupFlag());
        builder.append(", sellGiveupFlag=").append(sellGiveupFlag());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
