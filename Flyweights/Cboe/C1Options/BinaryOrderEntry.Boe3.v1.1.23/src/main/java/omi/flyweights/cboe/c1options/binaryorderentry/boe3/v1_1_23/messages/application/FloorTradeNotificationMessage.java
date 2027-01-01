package omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_23.messages.application;

import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_23.enums.PriceType;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_23.enums.PutOrCall;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_23.enums.Side;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_23.enums.TradeThroughAlertType;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_23.types.Codec;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_23.types.Flyweight;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_23.types.Message;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_23.types.TextView;

/**
 * Represents the FloorTradeNotificationMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * TPHs with Market Makers on the Cboe trading floor may optionally receive Floor Trade Notification messages
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FloorTradeNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Floor Trade Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 69;

    /**
     * Where {@link #inFlight()} starts, from the message's start.
     */
    public static final int IN_FLIGHT_OFFSET = 0;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 2;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 10;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 18;

    /**
     * Where {@link #putOrCall()} starts, from the message's start.
     */
    public static final int PUT_OR_CALL_OFFSET = 26;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 27;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 35;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 39;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 43;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 51;

    /**
     * Where {@link #contraTrader()} starts, from the message's start.
     */
    public static final int CONTRA_TRADER_OFFSET = 52;

    /**
     * Where {@link #floorTraderAcronym()} starts, from the message's start.
     */
    public static final int FLOOR_TRADER_ACRONYM_OFFSET = 56;

    /**
     * Where {@link #floorTradeTime()} starts, from the message's start.
     */
    public static final int FLOOR_TRADE_TIME_OFFSET = 59;

    /**
     * Where {@link #tradeThroughAlertType()} starts, from the message's start.
     */
    public static final int TRADE_THROUGH_ALERT_TYPE_OFFSET = 67;

    /**
     * Where {@link #priceType()} starts, from the message's start.
     */
    public static final int PRICE_TYPE_OFFSET = 68;

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView contraTraderView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView floorTraderAcronymView = new TextView(3, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FloorTradeNotificationMessage() {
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
     * Total number of messages "in-flight" from the port
     *
     * @return the value
     */
    public int inFlight() {
        return Codec.getShortLE(buffer, offset + IN_FLIGHT_OFFSET) & 0xFFFF;
    }

    /**
     * The exchange timestamp of the transaction
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Execution ID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * Entire Cboe format symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Entire Cboe format symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * When sending Cboe native symbology, set PutOrCall to ASCII NUL (0x00)
     *
     * @return the value, or null when the protocol declares none for {@link #putOrCallRaw()}
     */
    public PutOrCall putOrCall() {
        return PutOrCall.get(putOrCallRaw());
    }

    /**
     * When sending Cboe native symbology, set PutOrCall to ASCII NUL (0x00)
     *
     * @return the value as it was sent
     */
    public char putOrCallRaw() {
        return (char) (buffer.getByte(offset + PUT_OR_CALL_OFFSET) & 0xFF);
    }

    /**
     * Strike Price for option
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * When sending Cboe native symbology, set MaturityDate to zero
     *
     * @return the value
     */
    public long maturityDate() {
        return Codec.getIntLE(buffer, offset + MATURITY_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order quantity
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Limit price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Only present on local book trades, not present on routed trades
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contraTrader() {
        return contraTraderView.wrap(buffer, offset + CONTRA_TRADER_OFFSET);
    }

    /**
     * Only present on local book trades, not present on routed trades
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long contraTraderRaw() {
        return (Codec.getIntBE(buffer, offset + CONTRA_TRADER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Floor Acronym of member submitting trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView floorTraderAcronym() {
        return floorTraderAcronymView.wrap(buffer, offset + FLOOR_TRADER_ACRONYM_OFFSET);
    }

    /**
     * Floor Acronym of member submitting trade
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long floorTraderAcronymRaw() {
        return Codec.getUnsigned3BE(buffer, offset + FLOOR_TRADER_ACRONYM_OFFSET);
    }

    /**
     * Trade time reported by the trading floor
     *
     * @return nanoseconds since the Unix epoch
     */
    public long floorTradeTime() {
        return Codec.getLongLE(buffer, offset + FLOOR_TRADE_TIME_OFFSET);
    }

    /**
     * Indication of a type of trade through
     *
     * @return the value, or null when the protocol declares none for {@link #tradeThroughAlertTypeRaw()}
     */
    public TradeThroughAlertType tradeThroughAlertType() {
        return TradeThroughAlertType.get(tradeThroughAlertTypeRaw());
    }

    /**
     * Indication of a type of trade through
     *
     * @return the value as it was sent
     */
    public char tradeThroughAlertTypeRaw() {
        return (char) (buffer.getByte(offset + TRADE_THROUGH_ALERT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * PriceType
     *
     * @return the value, or null when the protocol declares none for {@link #priceTypeRaw()}
     */
    public PriceType priceType() {
        return PriceType.get(priceTypeRaw());
    }

    /**
     * PriceType
     *
     * @return the value as it was sent
     */
    public char priceTypeRaw() {
        return (char) (buffer.getByte(offset + PRICE_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("inFlight=").append(inFlight());
        builder.append(", transactionTime=").append(transactionTime());
        builder.append(", execId=").append(Long.toUnsignedString(execId()));
        builder.append(", symbol=").append(symbol());
        PutOrCall putOrCall = putOrCall();
        if (putOrCall == null) {
            builder.append(", putOrCall=").append(putOrCallRaw());
        }
        else {
            builder.append(", putOrCall=").append(putOrCall.name());
        }
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", maturityDate=").append(maturityDate());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", price=").append(price());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", contraTrader=").append(contraTrader());
        builder.append(", floorTraderAcronym=").append(floorTraderAcronym());
        builder.append(", floorTradeTime=").append(floorTradeTime());
        TradeThroughAlertType tradeThroughAlertType = tradeThroughAlertType();
        if (tradeThroughAlertType == null) {
            builder.append(", tradeThroughAlertType=").append(tradeThroughAlertTypeRaw());
        }
        else {
            builder.append(", tradeThroughAlertType=").append(tradeThroughAlertType.name());
        }
        PriceType priceType = priceType();
        if (priceType == null) {
            builder.append(", priceType=").append(priceTypeRaw());
        }
        else {
            builder.append(", priceType=").append(priceType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
