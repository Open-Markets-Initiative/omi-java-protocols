package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application;

import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.Action;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.Aggressor;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.DealSource;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.ExchangeOrderType;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.Printable;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.TradeCondition;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Codec;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Flyweight;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Message;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.TextView;

/**
 * Represents the TradeTickerMessage message from the Mdf protocol.
 *
 * <p>
 * Publishes Trade Ticker.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeTickerMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Ticker Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 91;

    /**
     * Where {@link #timestampNanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 4;

    /**
     * Where {@link #dealId()} starts, from the message's start.
     */
    public static final int DEAL_ID_OFFSET = 8;

    /**
     * Where {@link #dealSource()} starts, from the message's start.
     */
    public static final int DEAL_SOURCE_OFFSET = 16;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 17;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 25;

    /**
     * Where {@link #dealTime()} starts, from the message's start.
     */
    public static final int DEAL_TIME_OFFSET = 33;

    /**
     * Where {@link #action()} starts, from the message's start.
     */
    public static final int ACTION_OFFSET = 41;

    /**
     * Where {@link #aggressor()} starts, from the message's start.
     */
    public static final int AGGRESSOR_OFFSET = 42;

    /**
     * Where {@link #tradeReportType()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_TYPE_OFFSET = 43;

    /**
     * Where {@link #printable()} starts, from the message's start.
     */
    public static final int PRINTABLE_OFFSET = 45;

    /**
     * Where {@link #asOfDate()} starts, from the message's start.
     */
    public static final int AS_OF_DATE_OFFSET = 46;

    /**
     * Where {@link #boqList()} starts, from the message's start.
     */
    public static final int BOQ_LIST_OFFSET = 50;

    /**
     * Where {@link #participantIdBuy()} starts, from the message's start.
     */
    public static final int PARTICIPANT_ID_BUY_OFFSET = 56;

    /**
     * Where {@link #orderIdBuy()} starts, from the message's start.
     */
    public static final int ORDER_ID_BUY_OFFSET = 61;

    /**
     * Where {@link #participantIdSell()} starts, from the message's start.
     */
    public static final int PARTICIPANT_ID_SELL_OFFSET = 69;

    /**
     * Where {@link #orderIdSell()} starts, from the message's start.
     */
    public static final int ORDER_ID_SELL_OFFSET = 74;

    /**
     * Where {@link #tradeSlipNumber()} starts, from the message's start.
     */
    public static final int TRADE_SLIP_NUMBER_OFFSET = 82;

    /**
     * Where {@link #exchangeOrderType()} starts, from the message's start.
     */
    public static final int EXCHANGE_ORDER_TYPE_OFFSET = 86;

    /**
     * Where {@link #tradeCondition()} starts, from the message's start.
     */
    public static final int TRADE_CONDITION_OFFSET = 90;

    private final TextView boqListView = new TextView(6, (byte) ' ', false, true);

    private final TextView participantIdBuyView = new TextView(5, (byte) ' ', false, true);

    private final TextView participantIdSellView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeTickerMessage() {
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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long timestampNanoseconds() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the primary identifier of an order book.
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Deal identifier
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long dealId() {
        return Codec.getLongBE(buffer, offset + DEAL_ID_OFFSET);
    }

    /**
     * Deal source
     *
     * @return the value, or null when the protocol declares none for {@link #dealSourceRaw()}
     */
    public DealSource dealSource() {
        return DealSource.get(dealSourceRaw());
    }

    /**
     * Deal source
     *
     * @return the value as it was sent
     */
    public short dealSourceRaw() {
        return (short) (buffer.getByte(offset + DEAL_SOURCE_OFFSET) & 0xFF);
    }

    /**
     * Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Quantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * Nano seconds since Epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long dealTime() {
        return Codec.getLongBE(buffer, offset + DEAL_TIME_OFFSET);
    }

    /**
     * Currently set to 0. This field will be used in future releases
     *
     * @return the value, or null when the protocol declares none for {@link #actionRaw()}
     */
    public Action action() {
        return Action.get(actionRaw());
    }

    /**
     * Currently set to 0. This field will be used in future releases
     *
     * @return the value as it was sent
     */
    public short actionRaw() {
        return (short) (buffer.getByte(offset + ACTION_OFFSET) & 0xFF);
    }

    /**
     * Aggressor side
     *
     * @return the value, or null when the protocol declares none for {@link #aggressorRaw()}
     */
    public Aggressor aggressor() {
        return Aggressor.get(aggressorRaw());
    }

    /**
     * Aggressor side
     *
     * @return the value as it was sent
     */
    public char aggressorRaw() {
        return (char) (buffer.getByte(offset + AGGRESSOR_OFFSET) & 0xFF);
    }

    /**
     * 0 (zero) indicates not a trade report.
     *
     * @return the value
     */
    public int tradeReportType() {
        return Codec.getShortBE(buffer, offset + TRADE_REPORT_TYPE_OFFSET) & 0xFFFF;
    }

    /**
     * Printable
     *
     * @return the value, or null when the protocol declares none for {@link #printableRaw()}
     */
    public Printable printable() {
        return Printable.get(printableRaw());
    }

    /**
     * Printable
     *
     * @return the value as it was sent
     */
    public short printableRaw() {
        return (short) (buffer.getByte(offset + PRINTABLE_OFFSET) & 0xFF);
    }

    /**
     * As of Date if populated, else zero
     *
     * @return the value
     */
    public long asOfDate() {
        return Codec.getIntBE(buffer, offset + AS_OF_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Corporate action codes. May be null filled.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView boqList() {
        return boqListView.wrap(buffer, offset + BOQ_LIST_OFFSET);
    }

    /**
     * Corporate action codes. May be null filled.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long boqListRaw() {
        return Codec.getUnsigned6BE(buffer, offset + BOQ_LIST_OFFSET);
    }

    /**
     * Participant ID of participant on Buy side if public. Null otherwise.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participantIdBuy() {
        return participantIdBuyView.wrap(buffer, offset + PARTICIPANT_ID_BUY_OFFSET);
    }

    /**
     * Participant ID of participant on Buy side if public. Null otherwise.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long participantIdBuyRaw() {
        return Codec.getUnsigned5BE(buffer, offset + PARTICIPANT_ID_BUY_OFFSET);
    }

    /**
     * ID of order on buy side if public. Zero otherwise.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderIdBuy() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_BUY_OFFSET);
    }

    /**
     * Participant ID of participant on Sell side if public. Null otherwise.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participantIdSell() {
        return participantIdSellView.wrap(buffer, offset + PARTICIPANT_ID_SELL_OFFSET);
    }

    /**
     * Participant ID of participant on Sell side if public. Null otherwise.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long participantIdSellRaw() {
        return Codec.getUnsigned5BE(buffer, offset + PARTICIPANT_ID_SELL_OFFSET);
    }

    /**
     * ID of order on sell side if public. Zero otherwise.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderIdSell() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_SELL_OFFSET);
    }

    /**
     * TSN.
     *
     * @return the value
     */
    public long tradeSlipNumber() {
        return Codec.getIntBE(buffer, offset + TRADE_SLIP_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Exchange Order Type.
     *
     * @return the value, or null when the protocol declares none for {@link #exchangeOrderTypeRaw()}
     */
    public ExchangeOrderType exchangeOrderType() {
        return ExchangeOrderType.get(exchangeOrderTypeRaw());
    }

    /**
     * Exchange Order Type.
     *
     * @return the value as it was sent
     */
    public long exchangeOrderTypeRaw() {
        return Codec.getIntBE(buffer, offset + EXCHANGE_ORDER_TYPE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Condition.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeConditionRaw()}
     */
    public TradeCondition tradeCondition() {
        return TradeCondition.get(tradeConditionRaw());
    }

    /**
     * Trade Condition.
     *
     * @return the value as it was sent
     */
    public short tradeConditionRaw() {
        return (short) (buffer.getByte(offset + TRADE_CONDITION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
        builder.append(", orderBookId=").append(orderBookId());
        builder.append(", dealId=").append(Long.toUnsignedString(dealId()));
        DealSource dealSource = dealSource();
        if (dealSource == null) {
            builder.append(", dealSource=").append(dealSourceRaw());
        }
        else {
            builder.append(", dealSource=").append(dealSource.name());
        }
        builder.append(", price=").append(price());
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", dealTime=").append(dealTime());
        Action action = action();
        if (action == null) {
            builder.append(", action=").append(actionRaw());
        }
        else {
            builder.append(", action=").append(action.name());
        }
        Aggressor aggressor = aggressor();
        if (aggressor == null) {
            builder.append(", aggressor=").append(aggressorRaw());
        }
        else {
            builder.append(", aggressor=").append(aggressor.name());
        }
        builder.append(", tradeReportType=").append(tradeReportType());
        Printable printable = printable();
        if (printable == null) {
            builder.append(", printable=").append(printableRaw());
        }
        else {
            builder.append(", printable=").append(printable.name());
        }
        builder.append(", asOfDate=").append(asOfDate());
        builder.append(", boqList=").append(boqList());
        builder.append(", participantIdBuy=").append(participantIdBuy());
        builder.append(", orderIdBuy=").append(Long.toUnsignedString(orderIdBuy()));
        builder.append(", participantIdSell=").append(participantIdSell());
        builder.append(", orderIdSell=").append(Long.toUnsignedString(orderIdSell()));
        builder.append(", tradeSlipNumber=").append(tradeSlipNumber());
        ExchangeOrderType exchangeOrderType = exchangeOrderType();
        if (exchangeOrderType == null) {
            builder.append(", exchangeOrderType=").append(exchangeOrderTypeRaw());
        }
        else {
            builder.append(", exchangeOrderType=").append(exchangeOrderType.name());
        }
        TradeCondition tradeCondition = tradeCondition();
        if (tradeCondition == null) {
            builder.append(", tradeCondition=").append(tradeConditionRaw());
        }
        else {
            builder.append(", tradeCondition=").append(tradeCondition.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
