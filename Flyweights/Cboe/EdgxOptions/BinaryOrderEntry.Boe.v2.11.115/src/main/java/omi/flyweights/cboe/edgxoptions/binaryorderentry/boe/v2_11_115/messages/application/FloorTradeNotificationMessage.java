package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.PriceType;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.PutOrCall;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.Side;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.TradeThroughAlertType;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.TextView;

/**
 * Represents the FloorTradeNotificationMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Floor Trade Notification Message.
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
    public static final int BYTE_LENGTH = 74;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 0;

    /**
     * Where {@link #symbolLong()} starts, from the message's start.
     */
    public static final int SYMBOL_LONG_OFFSET = 8;

    /**
     * Where {@link #putOrCall()} starts, from the message's start.
     */
    public static final int PUT_OR_CALL_OFFSET = 16;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 17;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 25;

    /**
     * Where {@link #orderQtyLong()} starts, from the message's start.
     */
    public static final int ORDER_QTY_LONG_OFFSET = 29;

    /**
     * Where {@link #priceLong()} starts, from the message's start.
     */
    public static final int PRICE_LONG_OFFSET = 33;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 41;

    /**
     * Where {@link #contraTrader()} starts, from the message's start.
     */
    public static final int CONTRA_TRADER_OFFSET = 42;

    /**
     * Where {@link #floorTraderAcronym()} starts, from the message's start.
     */
    public static final int FLOOR_TRADER_ACRONYM_OFFSET = 46;

    /**
     * Where {@link #floorTradeTime()} starts, from the message's start.
     */
    public static final int FLOOR_TRADE_TIME_OFFSET = 49;

    /**
     * Where {@link #tradeThroughAlertType()} starts, from the message's start.
     */
    public static final int TRADE_THROUGH_ALERT_TYPE_OFFSET = 57;

    /**
     * Where {@link #priceType()} starts, from the message's start.
     */
    public static final int PRICE_TYPE_OFFSET = 58;

    private final TextView symbolLongView = new TextView(8, (byte) '\u0000', false, true);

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
     * Corresponds to ExecID (17) in Cboe FIX. Execution ID. Unique across all matching units on a given day. Note: ExecIDs will be represented on ODROP and FIXDROP ports as nine character, base 36 ASCII. Leading zeros should be added if the converted base 36 value is shorter than nine characters. Table 2. Example Conversion Decimal Base 36 28294005440239 A1234B567 76335905726621 R248BC23H 728557228187 09AP05V2Z
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * Symbol Long
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolLong() {
        return symbolLongView.wrap(buffer, offset + SYMBOL_LONG_OFFSET);
    }

    /**
     * Symbol Long
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolLongRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_LONG_OFFSET);
    }

    /**
     * Put Or Call
     *
     * @return the value, or null when the protocol declares none for {@link #putOrCallRaw()}
     */
    public PutOrCall putOrCall() {
        return PutOrCall.get(putOrCallRaw());
    }

    /**
     * Put Or Call
     *
     * @return the value as it was sent
     */
    public char putOrCallRaw() {
        return (char) (buffer.getByte(offset + PUT_OR_CALL_OFFSET) & 0xFF);
    }

    /**
     * Strike Price
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Maturity Date
     *
     * @return the value
     */
    public long maturityDate() {
        return Codec.getIntLE(buffer, offset + MATURITY_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Corresponds to OrderQty (38) in Cboe FIX. Order quantity. System limit is 999,999 contracts.
     *
     * @return the value
     */
    public long orderQtyLong() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price Long
     *
     * @return the raw integer, the value times ten to the power of PRICE_LONG_DECIMALS
     */
    public long priceLong() {
        return Codec.getLongLE(buffer, offset + PRICE_LONG_OFFSET);
    }

    /**
     * Corresponds to Side (54) in Cboe FIX. 1 = Buy 2 = Sell
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Corresponds to Side (54) in Cboe FIX. 1 = Buy 2 = Sell
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Displays the EFID (ClearingFirm) of the contra side firm on all internally matched executions.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contraTrader() {
        return contraTraderView.wrap(buffer, offset + CONTRA_TRADER_OFFSET);
    }

    /**
     * Displays the EFID (ClearingFirm) of the contra side firm on all internally matched executions.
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
     * Floor acronym of participant submitting trade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView floorTraderAcronym() {
        return floorTraderAcronymView.wrap(buffer, offset + FLOOR_TRADER_ACRONYM_OFFSET);
    }

    /**
     * Floor acronym of participant submitting trade.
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
     * Trade time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long floorTradeTime() {
        return Codec.getLongLE(buffer, offset + FLOOR_TRADE_TIME_OFFSET);
    }

    /**
     * Trade Through Alert Type
     *
     * @return the value, or null when the protocol declares none for {@link #tradeThroughAlertTypeRaw()}
     */
    public TradeThroughAlertType tradeThroughAlertType() {
        return TradeThroughAlertType.get(tradeThroughAlertTypeRaw());
    }

    /**
     * Trade Through Alert Type
     *
     * @return the value as it was sent
     */
    public char tradeThroughAlertTypeRaw() {
        return (char) (buffer.getByte(offset + TRADE_THROUGH_ALERT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Price Type
     *
     * @return the value, or null when the protocol declares none for {@link #priceTypeRaw()}
     */
    public PriceType priceType() {
        return PriceType.get(priceTypeRaw());
    }

    /**
     * Price Type
     *
     * @return the value as it was sent
     */
    public char priceTypeRaw() {
        return (char) (buffer.getByte(offset + PRICE_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("execId=").append(Long.toUnsignedString(execId()));
        builder.append(", symbolLong=").append(symbolLong());
        PutOrCall putOrCall = putOrCall();
        if (putOrCall == null) {
            builder.append(", putOrCall=").append(putOrCallRaw());
        }
        else {
            builder.append(", putOrCall=").append(putOrCall.name());
        }
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", maturityDate=").append(maturityDate());
        builder.append(", orderQtyLong=").append(orderQtyLong());
        builder.append(", priceLong=").append(priceLong());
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
