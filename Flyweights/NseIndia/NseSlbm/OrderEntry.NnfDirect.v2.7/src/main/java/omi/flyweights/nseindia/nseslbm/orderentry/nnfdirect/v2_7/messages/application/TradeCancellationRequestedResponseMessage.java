package omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application;

import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Codec;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Flyweight;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Message;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.TextView;

/**
 * Represents the TradeCancellationRequestedResponseMessage message from the OrderEntry protocol.
 *
 * <p>
 * Sent as TRADE_CANCEL_OUT to acknowledge that the request reached the trading system
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCancellationRequestedResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Cancellation Requested Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 74;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #series()} starts, from the message's start.
     */
    public static final int SERIES_OFFSET = 10;

    /**
     * Where {@link #reverseLegSettlDate()} starts, from the message's start.
     */
    public static final int REVERSE_LEG_SETTL_DATE_OFFSET = 12;

    /**
     * Where {@link #lFillNumber()} starts, from the message's start.
     */
    public static final int L_FILL_NUMBER_OFFSET = 16;

    /**
     * Where {@link #lFillQty()} starts, from the message's start.
     */
    public static final int L_FILL_QTY_OFFSET = 20;

    /**
     * Where {@link #lFillPrice()} starts, from the message's start.
     */
    public static final int L_FILL_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #lFillPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int L_FILL_PRICE_DECIMALS = 2;

    /**
     * Where {@link #iMktType()} starts, from the message's start.
     */
    public static final int I_MKT_TYPE_OFFSET = 28;

    /**
     * Where {@link #lNewVolume()} starts, from the message's start.
     */
    public static final int L_NEW_VOLUME_OFFSET = 30;

    /**
     * Where {@link #buyParticipantId()} starts, from the message's start.
     */
    public static final int BUY_PARTICIPANT_ID_OFFSET = 34;

    /**
     * Where {@link #sellParticipantId()} starts, from the message's start.
     */
    public static final int SELL_PARTICIPANT_ID_OFFSET = 46;

    /**
     * Where {@link #buyBrokerId()} starts, from the message's start.
     */
    public static final int BUY_BROKER_ID_OFFSET = 58;

    /**
     * Where {@link #sellBrokerId()} starts, from the message's start.
     */
    public static final int SELL_BROKER_ID_OFFSET = 63;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 68;

    /**
     * Where {@link #requestedBy()} starts, from the message's start.
     */
    public static final int REQUESTED_BY_OFFSET = 72;

    private final TextView symbolView = new TextView(10, (byte) ' ', false, true);

    private final TextView seriesView = new TextView(2, (byte) ' ', false, true);

    private final TextView buyParticipantIdView = new TextView(12, (byte) ' ', false, true);

    private final TextView sellParticipantIdView = new TextView(12, (byte) ' ', false, true);

    private final TextView buyBrokerIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView sellBrokerIdView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCancellationRequestedResponseMessage() {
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
     * Reverse leg settlement date of the contract
     *
     * @return the value
     */
    public int reverseLegSettlDate() {
        return Codec.getIntBE(buffer, offset + REVERSE_LEG_SETTL_DATE_OFFSET);
    }

    /**
     * Trade number of the trade
     *
     * @return the value
     */
    public int lFillNumber() {
        return Codec.getIntBE(buffer, offset + L_FILL_NUMBER_OFFSET);
    }

    /**
     * Quantity of the trade
     *
     * @return the value
     */
    public int lFillQty() {
        return Codec.getIntBE(buffer, offset + L_FILL_QTY_OFFSET);
    }

    /**
     * Price of the trade
     *
     * @return the raw integer, the value times ten to the power of L_FILL_PRICE_DECIMALS
     */
    public int lFillPrice() {
        return Codec.getIntBE(buffer, offset + L_FILL_PRICE_OFFSET);
    }

    /**
     * Market type of the trade
     *
     * @return the value
     */
    public short iMktType() {
        return Codec.getShortBE(buffer, offset + I_MKT_TYPE_OFFSET);
    }

    /**
     * New volume of the trade
     *
     * @return the value
     */
    public int lNewVolume() {
        return Codec.getIntBE(buffer, offset + L_NEW_VOLUME_OFFSET);
    }

    /**
     * Participant of the buy side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyParticipantId() {
        return buyParticipantIdView.wrap(buffer, offset + BUY_PARTICIPANT_ID_OFFSET);
    }

    /**
     * Participant of the sell side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellParticipantId() {
        return sellParticipantIdView.wrap(buffer, offset + SELL_PARTICIPANT_ID_OFFSET);
    }

    /**
     * Broker of the buy side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyBrokerId() {
        return buyBrokerIdView.wrap(buffer, offset + BUY_BROKER_ID_OFFSET);
    }

    /**
     * Broker of the buy side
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
     * Broker of the sell side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellBrokerId() {
        return sellBrokerIdView.wrap(buffer, offset + SELL_BROKER_ID_OFFSET);
    }

    /**
     * Broker of the sell side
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
     * User ID
     *
     * @return the value
     */
    public int traderId() {
        return Codec.getIntBE(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Side requesting the trade cancellation
     *
     * @return the value
     */
    public short requestedBy() {
        return Codec.getShortBE(buffer, offset + REQUESTED_BY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", series=").append(series());
        builder.append(", reverseLegSettlDate=").append(reverseLegSettlDate());
        builder.append(", lFillNumber=").append(lFillNumber());
        builder.append(", lFillQty=").append(lFillQty());
        builder.append(", lFillPrice=").append(lFillPrice());
        builder.append(", iMktType=").append(iMktType());
        builder.append(", lNewVolume=").append(lNewVolume());
        builder.append(", buyParticipantId=").append(buyParticipantId());
        builder.append(", sellParticipantId=").append(sellParticipantId());
        builder.append(", buyBrokerId=").append(buyBrokerId());
        builder.append(", sellBrokerId=").append(sellBrokerId());
        builder.append(", traderId=").append(traderId());
        builder.append(", requestedBy=").append(requestedBy());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
