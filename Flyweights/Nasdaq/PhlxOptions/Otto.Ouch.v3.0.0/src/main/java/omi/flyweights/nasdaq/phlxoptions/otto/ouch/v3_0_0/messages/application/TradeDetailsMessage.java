package omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.messages.application;

import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.enums.AuctionType;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.enums.Capacity;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.enums.EventSource;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.enums.LiquidityInd;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.enums.OpenClose;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.enums.OrdExecType;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.enums.Side;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.enums.StockLegShortSale;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.enums.StockVenue;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.enums.TransType;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.types.Message;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.types.TextView;

/**
 * Represents the TradeDetailsMessage message from the Otto protocol.
 *
 * <p>
 * A Trade Details message contains additional details, specifically clearing information. This message is sent out with a nominal delay after Order Executed message. Trade Busts and Adjustments are made against individual MatchIds; Modify Trade results are reported with TransType B for the original trade and C for the new trades.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeDetailsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Details Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 107;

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
     * Where {@link #transType()} starts, from the message's start.
     */
    public static final int TRANS_TYPE_OFFSET = 24;

    /**
     * Where {@link #eventSource()} starts, from the message's start.
     */
    public static final int EVENT_SOURCE_OFFSET = 25;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 26;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 27;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 35;

    /**
     * Where {@link #crossId()} starts, from the message's start.
     */
    public static final int CROSS_ID_OFFSET = 51;

    /**
     * Where {@link #matchId()} starts, from the message's start.
     */
    public static final int MATCH_ID_OFFSET = 55;

    /**
     * Where {@link #refMatchId()} starts, from the message's start.
     */
    public static final int REF_MATCH_ID_OFFSET = 59;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 63;

    /**
     * Where {@link #stockLegShortSale()} starts, from the message's start.
     */
    public static final int STOCK_LEG_SHORT_SALE_OFFSET = 64;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 65;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 73;

    /**
     * Where {@link #liquidityInd()} starts, from the message's start.
     */
    public static final int LIQUIDITY_IND_OFFSET = 77;

    /**
     * Where {@link #cmta()} starts, from the message's start.
     */
    public static final int CMTA_OFFSET = 78;

    /**
     * Where {@link #clearingAccount()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 82;

    /**
     * Where {@link #occAccount()} starts, from the message's start.
     */
    public static final int OCC_ACCOUNT_OFFSET = 86;

    /**
     * Where {@link #custAcct()} starts, from the message's start.
     */
    public static final int CUST_ACCT_OFFSET = 90;

    /**
     * Where {@link #stockVenue()} starts, from the message's start.
     */
    public static final int STOCK_VENUE_OFFSET = 100;

    /**
     * Where {@link #stockLegMpid()} starts, from the message's start.
     */
    public static final int STOCK_LEG_MPID_OFFSET = 101;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 105;

    /**
     * Where {@link #openClose()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 106;

    private final TextView firmIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView clOrdIdView = new TextView(16, (byte) ' ', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) ' ', false, true);

    private final TextView custAcctView = new TextView(10, (byte) ' ', false, true);

    private final TextView stockLegMpidView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeDetailsMessage() {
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
     * A=New Trade, B=Trade Busted, C=Modified Trade
     *
     * @return the value, or null when the protocol declares none for {@link #transTypeRaw()}
     */
    public TransType transType() {
        return TransType.get(transTypeRaw());
    }

    /**
     * A=New Trade, B=Trade Busted, C=Modified Trade
     *
     * @return the value as it was sent
     */
    public char transTypeRaw() {
        return (char) (buffer.getByte(offset + TRANS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * A=Matching Engine, M=Manual Trade Entry, U=Trade Modification (user), C=Trade Modification (contra-side user), E=Trade Modification (exchange), B=Trade Bust (exchange)
     *
     * @return the value, or null when the protocol declares none for {@link #eventSourceRaw()}
     */
    public EventSource eventSource() {
        return EventSource.get(eventSourceRaw());
    }

    /**
     * A=Matching Engine, M=Manual Trade Entry, U=Trade Modification (user), C=Trade Modification (contra-side user), E=Trade Modification (exchange), B=Trade Bust (exchange)
     *
     * @return the value as it was sent
     */
    public char eventSourceRaw() {
        return (char) (buffer.getByte(offset + EVENT_SOURCE_OFFSET) & 0xFF);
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
     * For TransType=C indicates MatchId of the original trade. 0 (zero) for TransType=A, B
     *
     * @return the value
     */
    public long refMatchId() {
        return Codec.getIntBE(buffer, offset + REF_MATCH_ID_OFFSET) & 0xFFFFFFFFL;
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

    /**
     * CMTA
     *
     * @return the value
     */
    public long cmta() {
        return Codec.getIntBE(buffer, offset + CMTA_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sub-account/MM Identifier at the registered exchange; all four characters will be provided to OCC
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccount() {
        return clearingAccountView.wrap(buffer, offset + CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * Sub-account/MM Identifier at the registered exchange; all four characters will be provided to OCC
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingAccountRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_ACCOUNT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * OCC # to use for clearing (give up)
     *
     * @return the value
     */
    public long occAccount() {
        return Codec.getIntBE(buffer, offset + OCC_ACCOUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Account on the customer system (pass-through)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView custAcct() {
        return custAcctView.wrap(buffer, offset + CUST_ACCT_OFFSET);
    }

    /**
     * See Stock Execution Venues
     *
     * @return the value, or null when the protocol declares none for {@link #stockVenueRaw()}
     */
    public StockVenue stockVenue() {
        return StockVenue.get(stockVenueRaw());
    }

    /**
     * See Stock Execution Venues
     *
     * @return the value as it was sent
     */
    public char stockVenueRaw() {
        return (char) (buffer.getByte(offset + STOCK_VENUE_OFFSET) & 0xFF);
    }

    /**
     * Give-up for the stock leg
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stockLegMpid() {
        return stockLegMpidView.wrap(buffer, offset + STOCK_LEG_MPID_OFFSET);
    }

    /**
     * Give-up for the stock leg
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long stockLegMpidRaw() {
        return (Codec.getIntBE(buffer, offset + STOCK_LEG_MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * See Order Capacity Field
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * See Order Capacity Field
     *
     * @return the value as it was sent
     */
    public char capacityRaw() {
        return (char) (buffer.getByte(offset + CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * O=Open, C=Closed, space=Carry Forward
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * O=Open, C=Closed, space=Carry Forward
     *
     * @return the value as it was sent
     */
    public char openCloseRaw() {
        return (char) (buffer.getByte(offset + OPEN_CLOSE_OFFSET) & 0xFF);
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
        TransType transType = transType();
        if (transType == null) {
            builder.append(", transType=").append(transTypeRaw());
        }
        else {
            builder.append(", transType=").append(transType.name());
        }
        EventSource eventSource = eventSource();
        if (eventSource == null) {
            builder.append(", eventSource=").append(eventSourceRaw());
        }
        else {
            builder.append(", eventSource=").append(eventSource.name());
        }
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
        builder.append(", refMatchId=").append(refMatchId());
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
        builder.append(", cmta=").append(cmta());
        builder.append(", clearingAccount=").append(clearingAccount());
        builder.append(", occAccount=").append(occAccount());
        builder.append(", custAcct=").append(custAcct());
        StockVenue stockVenue = stockVenue();
        if (stockVenue == null) {
            builder.append(", stockVenue=").append(stockVenueRaw());
        }
        else {
            builder.append(", stockVenue=").append(stockVenue.name());
        }
        builder.append(", stockLegMpid=").append(stockLegMpid());
        Capacity capacity = capacity();
        if (capacity == null) {
            builder.append(", capacity=").append(capacityRaw());
        }
        else {
            builder.append(", capacity=").append(capacity.name());
        }
        OpenClose openClose = openClose();
        if (openClose == null) {
            builder.append(", openClose=").append(openCloseRaw());
        }
        else {
            builder.append(", openClose=").append(openClose.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
