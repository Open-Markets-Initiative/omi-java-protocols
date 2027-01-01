package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.messages.application;

import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.enums.AuctionType;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.enums.LiquidityInd;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.enums.OrdExecType;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.enums.Side;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.enums.StockLegShortSale;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.types.Codec;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.types.Flyweight;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.types.Message;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.types.TextView;

/**
 * Represents the OrderExecutedMessage message from the Otto protocol.
 *
 * <p>
 * Order Executed message reports an execution of an order for a simple instrument, a complex instrument, or an option or stock leg of a complex order.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Executed Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 72;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 8;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 12;

    /**
     * Where {@link #ordExecType()} starts, from the message's start.
     */
    public static final int ORD_EXEC_TYPE_OFFSET = 14;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 15;

    /**
     * Where {@link #legInstrumentId()} starts, from the message's start.
     */
    public static final int LEG_INSTRUMENT_ID_OFFSET = 19;

    /**
     * Where {@link #legId()} starts, from the message's start.
     */
    public static final int LEG_ID_OFFSET = 23;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 24;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 25;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 33;

    /**
     * Where {@link #crossId()} starts, from the message's start.
     */
    public static final int CROSS_ID_OFFSET = 49;

    /**
     * Where {@link #matchId()} starts, from the message's start.
     */
    public static final int MATCH_ID_OFFSET = 53;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 57;

    /**
     * Where {@link #stockLegShortSale()} starts, from the message's start.
     */
    public static final int STOCK_LEG_SHORT_SALE_OFFSET = 58;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 59;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 67;

    /**
     * Where {@link #liquidityInd()} starts, from the message's start.
     */
    public static final int LIQUIDITY_IND_OFFSET = 71;

    private final TextView firmIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView clOrdIdView = new TextView(16, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutedMessage() {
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
     * Nanoseconds since midnight
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Firm ID (e.g. ABCD, 123A)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * Firm ID (e.g. ABCD, 123A)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return (Codec.getIntBE(buffer, offset + FIRM_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Product (Underlying) ID, as specified by Option Directory notifications. Must be populated if Scope=P and UnderlyingSymbol not populated.
     *
     * @return the value
     */
    public int productId() {
        return Codec.getShortBE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Type of the execution being reported: A=Execution of an order for a simple instrument (option), B=Execution of an order for a complex instrument, C=Execution of an option leg of a complex order, D=Execution of a stock leg of a complex order
     *
     * @return the value, or null when the protocol declares none for {@link #ordExecTypeRaw()}
     */
    public OrdExecType ordExecType() {
        return OrdExecType.get(ordExecTypeRaw());
    }

    /**
     * Type of the execution being reported: A=Execution of an order for a simple instrument (option), B=Execution of an order for a complex instrument, C=Execution of an option leg of a complex order, D=Execution of a stock leg of a complex order
     *
     * @return the value as it was sent
     */
    public char ordExecTypeRaw() {
        return (char) (buffer.getByte(offset + ORD_EXEC_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Instrument ID, as specified by Option Directory notifications
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Leg Instrument ID. Only populated for OrdExecType=C. Zero otherwise.
     *
     * @return the value
     */
    public long legInstrumentId() {
        return Codec.getIntBE(buffer, offset + LEG_INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * 0-based LegId within complex instrument identified by the InstrumentId field. Only meaningful for OrdExecType C or D.
     *
     * @return the value
     */
    public short legId() {
        return (short) (buffer.getByte(offset + LEG_ID_OFFSET) & 0xFF);
    }

    /**
     * See Auction Type Field
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * See Auction Type Field
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Day-unique Order identifier assigned by exchange
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * See Client Order Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * CrossId of the trade being modified
     *
     * @return the value
     */
    public long crossId() {
        return Codec.getIntBE(buffer, offset + CROSS_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * MatchId of the trade to be modified
     *
     * @return the value
     */
    public long matchId() {
        return Codec.getIntBE(buffer, offset + MATCH_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * B=Buy, S=Sell
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * B=Buy, S=Sell
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * N=Not Applicable, H=Sell Short, E=Sell Short Exempt. If this is a multi-leg order for a stock combo where stock leg is on the Sell side StockLegShortSale may be set to H or E. In all other cases value N should be used.
     *
     * @return the value, or null when the protocol declares none for {@link #stockLegShortSaleRaw()}
     */
    public StockLegShortSale stockLegShortSale() {
        return StockLegShortSale.get(stockLegShortSaleRaw());
    }

    /**
     * N=Not Applicable, H=Sell Short, E=Sell Short Exempt. If this is a multi-leg order for a stock combo where stock leg is on the Sell side StockLegShortSale may be set to H or E. In all other cases value N should be used.
     *
     * @return the value as it was sent
     */
    public char stockLegShortSaleRaw() {
        return (char) (buffer.getByte(offset + STOCK_LEG_SHORT_SALE_OFFSET) & 0xFF);
    }

    /**
     * Limit price. Should be set to 0 if Order Type = M.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Number of contracts
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntBE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * See Liquidity (Maker/Taker) Field Codes
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityIndRaw()}
     */
    public LiquidityInd liquidityInd() {
        return LiquidityInd.get(liquidityIndRaw());
    }

    /**
     * See Liquidity (Maker/Taker) Field Codes
     *
     * @return the value as it was sent
     */
    public short liquidityIndRaw() {
        return (short) (buffer.getByte(offset + LIQUIDITY_IND_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", firmId=").append(firmId());
        builder.append(", productId=").append(productId());
        OrdExecType ordExecType = ordExecType();
        if (ordExecType == null) {
            builder.append(", ordExecType=").append(ordExecTypeRaw());
        }
        else {
            builder.append(", ordExecType=").append(ordExecType.name());
        }
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", legInstrumentId=").append(legInstrumentId());
        builder.append(", legId=").append(legId());
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", crossId=").append(crossId());
        builder.append(", matchId=").append(matchId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        StockLegShortSale stockLegShortSale = stockLegShortSale();
        if (stockLegShortSale == null) {
            builder.append(", stockLegShortSale=").append(stockLegShortSaleRaw());
        }
        else {
            builder.append(", stockLegShortSale=").append(stockLegShortSale.name());
        }
        builder.append(", price=").append(price());
        builder.append(", quantity=").append(quantity());
        LiquidityInd liquidityInd = liquidityInd();
        if (liquidityInd == null) {
            builder.append(", liquidityInd=").append(liquidityIndRaw());
        }
        else {
            builder.append(", liquidityInd=").append(liquidityInd.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
