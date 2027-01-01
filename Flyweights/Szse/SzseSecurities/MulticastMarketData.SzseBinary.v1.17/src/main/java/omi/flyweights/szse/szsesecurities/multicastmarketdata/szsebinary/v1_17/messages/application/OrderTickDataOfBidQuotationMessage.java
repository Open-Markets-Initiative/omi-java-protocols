package omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.messages.application;

import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.enums.BidExecInstType;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.enums.BidTransType;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.enums.SettlType;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.enums.Side;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Codec;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Flyweight;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Message;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.TextView;

/**
 * Represents the OrderTickDataOfBidQuotationMessage message from the MulticastMarketData protocol.
 *
 * <p>
 * Order tick carrying market data category 416, spot bond trading bidding deal, covering the bid order and bid reservation.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderTickDataOfBidQuotationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Tick Data Of Bid Quotation Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 407;

    /**
     * Where {@link #channelNo()} starts, from the message's start.
     */
    public static final int CHANNEL_NO_OFFSET = 0;

    /**
     * Where {@link #applSeqNum()} starts, from the message's start.
     */
    public static final int APPL_SEQ_NUM_OFFSET = 2;

    /**
     * Where {@link #mdStreamId()} starts, from the message's start.
     */
    public static final int MD_STREAM_ID_OFFSET = 10;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 13;

    /**
     * Where {@link #securityIdSource()} starts, from the message's start.
     */
    public static final int SECURITY_ID_SOURCE_OFFSET = 21;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 25;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 33;

    /**
     * The decimal places of {@link #orderQty()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_QTY_DECIMALS = 2;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 41;

    /**
     * Where {@link #transacTime()} starts, from the message's start.
     */
    public static final int TRANSAC_TIME_OFFSET = 42;

    /**
     * Where {@link #memberId()} starts, from the message's start.
     */
    public static final int MEMBER_ID_OFFSET = 50;

    /**
     * Where {@link #investorType()} starts, from the message's start.
     */
    public static final int INVESTOR_TYPE_OFFSET = 56;

    /**
     * Where {@link #investorId()} starts, from the message's start.
     */
    public static final int INVESTOR_ID_OFFSET = 58;

    /**
     * Where {@link #investorName()} starts, from the message's start.
     */
    public static final int INVESTOR_NAME_OFFSET = 68;

    /**
     * Where {@link #traderCode()} starts, from the message's start.
     */
    public static final int TRADER_CODE_OFFSET = 188;

    /**
     * Where {@link #settlPeriod()} starts, from the message's start.
     */
    public static final int SETTL_PERIOD_OFFSET = 196;

    /**
     * Where {@link #settlType()} starts, from the message's start.
     */
    public static final int SETTL_TYPE_OFFSET = 197;

    /**
     * Where {@link #memo()} starts, from the message's start.
     */
    public static final int MEMO_OFFSET = 199;

    /**
     * Where {@link #secondaryOrderId()} starts, from the message's start.
     */
    public static final int SECONDARY_ORDER_ID_OFFSET = 359;

    /**
     * Where {@link #bidTransType()} starts, from the message's start.
     */
    public static final int BID_TRANS_TYPE_OFFSET = 375;

    /**
     * Where {@link #bidExecInstType()} starts, from the message's start.
     */
    public static final int BID_EXEC_INST_TYPE_OFFSET = 377;

    /**
     * Where {@link #lowLimitPrice()} starts, from the message's start.
     */
    public static final int LOW_LIMIT_PRICE_OFFSET = 379;

    /**
     * The decimal places of {@link #lowLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_LIMIT_PRICE_DECIMALS = 4;

    /**
     * Where {@link #highLimitPrice()} starts, from the message's start.
     */
    public static final int HIGH_LIMIT_PRICE_OFFSET = 387;

    /**
     * The decimal places of {@link #highLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_LIMIT_PRICE_DECIMALS = 4;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 395;

    /**
     * The decimal places of {@link #minQty()}: its raw integer is the value times ten to this power.
     */
    public static final int MIN_QTY_DECIMALS = 2;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 403;

    private final TextView mdStreamIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView securityIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView securityIdSourceView = new TextView(4, (byte) ' ', false, true);

    private final TextView memberIdView = new TextView(6, (byte) ' ', false, true);

    private final TextView investorTypeView = new TextView(2, (byte) ' ', false, true);

    private final TextView investorIdView = new TextView(10, (byte) ' ', false, true);

    private final TextView investorNameView = new TextView(120, (byte) ' ', false, true);

    private final TextView traderCodeView = new TextView(8, (byte) ' ', false, true);

    private final TextView memoView = new TextView(160, (byte) ' ', false, true);

    private final TextView secondaryOrderIdView = new TextView(16, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderTickDataOfBidQuotationMessage() {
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
     * Channel code
     *
     * @return the value
     */
    public int channelNo() {
        return Codec.getShortBE(buffer, offset + CHANNEL_NO_OFFSET) & 0xFFFF;
    }

    /**
     * Message sequence number, starting from 1
     *
     * @return the value
     */
    public long applSeqNum() {
        return Codec.getLongBE(buffer, offset + APPL_SEQ_NUM_OFFSET);
    }

    /**
     * Category of market data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mdStreamId() {
        return mdStreamIdView.wrap(buffer, offset + MD_STREAM_ID_OFFSET);
    }

    /**
     * Category of market data
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mdStreamIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + MD_STREAM_ID_OFFSET);
    }

    /**
     * Security code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityId() {
        return securityIdView.wrap(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Security code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityIdRaw() {
        return Codec.getLongBE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Source of security code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityIdSource() {
        return securityIdSourceView.wrap(buffer, offset + SECURITY_ID_SOURCE_OFFSET);
    }

    /**
     * Source of security code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityIdSourceRaw() {
        return (Codec.getIntBE(buffer, offset + SECURITY_ID_SOURCE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Order price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Quantity of orders
     *
     * @return the raw integer, the value times ten to the power of ORDER_QTY_DECIMALS
     */
    public long orderQty() {
        return Codec.getLongBE(buffer, offset + ORDER_QTY_OFFSET);
    }

    /**
     * Side of buy or sell
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of buy or sell
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Time of order
     *
     * @return the value
     */
    public long transacTime() {
        return Codec.getLongBE(buffer, offset + TRANSAC_TIME_OFFSET);
    }

    /**
     * Transaction member's ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView memberId() {
        return memberIdView.wrap(buffer, offset + MEMBER_ID_OFFSET);
    }

    /**
     * Transaction member's ID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long memberIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + MEMBER_ID_OFFSET);
    }

    /**
     * Investor type
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView investorType() {
        return investorTypeView.wrap(buffer, offset + INVESTOR_TYPE_OFFSET);
    }

    /**
     * Investor type
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long investorTypeRaw() {
        return (Codec.getShortBE(buffer, offset + INVESTOR_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Investor ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView investorId() {
        return investorIdView.wrap(buffer, offset + INVESTOR_ID_OFFSET);
    }

    /**
     * Investor name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView investorName() {
        return investorNameView.wrap(buffer, offset + INVESTOR_NAME_OFFSET);
    }

    /**
     * Trader code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView traderCode() {
        return traderCodeView.wrap(buffer, offset + TRADER_CODE_OFFSET);
    }

    /**
     * Trader code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long traderCodeRaw() {
        return Codec.getLongBE(buffer, offset + TRADER_CODE_OFFSET);
    }

    /**
     * Settlement period
     *
     * @return the value
     */
    public short settlPeriod() {
        return (short) (buffer.getByte(offset + SETTL_PERIOD_OFFSET) & 0xFF);
    }

    /**
     * Settlement type
     *
     * @return the value, or null when the protocol declares none for {@link #settlTypeRaw()}
     */
    public SettlType settlType() {
        return SettlType.get(settlTypeRaw());
    }

    /**
     * Settlement type
     *
     * @return the value as it was sent
     */
    public int settlTypeRaw() {
        return Codec.getShortBE(buffer, offset + SETTL_TYPE_OFFSET) & 0xFFFF;
    }

    /**
     * Memo
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView memo() {
        return memoView.wrap(buffer, offset + MEMO_OFFSET);
    }

    /**
     * Bid session ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView secondaryOrderId() {
        return secondaryOrderIdView.wrap(buffer, offset + SECONDARY_ORDER_ID_OFFSET);
    }

    /**
     * Bid transaction type
     *
     * @return the value, or null when the protocol declares none for {@link #bidTransTypeRaw()}
     */
    public BidTransType bidTransType() {
        return BidTransType.get(bidTransTypeRaw());
    }

    /**
     * Bid transaction type
     *
     * @return the value as it was sent
     */
    public int bidTransTypeRaw() {
        return Codec.getShortBE(buffer, offset + BID_TRANS_TYPE_OFFSET) & 0xFFFF;
    }

    /**
     * Bid transaction method
     *
     * @return the value, or null when the protocol declares none for {@link #bidExecInstTypeRaw()}
     */
    public BidExecInstType bidExecInstType() {
        return BidExecInstType.get(bidExecInstTypeRaw());
    }

    /**
     * Bid transaction method
     *
     * @return the value as it was sent
     */
    public int bidExecInstTypeRaw() {
        return Codec.getShortBE(buffer, offset + BID_EXEC_INST_TYPE_OFFSET) & 0xFFFF;
    }

    /**
     * Low limit price
     *
     * @return the raw integer, the value times ten to the power of LOW_LIMIT_PRICE_DECIMALS
     */
    public long lowLimitPrice() {
        return Codec.getLongBE(buffer, offset + LOW_LIMIT_PRICE_OFFSET);
    }

    /**
     * High limit price, 0 means no high limit price
     *
     * @return the raw integer, the value times ten to the power of HIGH_LIMIT_PRICE_DECIMALS
     */
    public long highLimitPrice() {
        return Codec.getLongBE(buffer, offset + HIGH_LIMIT_PRICE_OFFSET);
    }

    /**
     * Minimum number of transactions, applicable to Click Deal market data
     *
     * @return the raw integer, the value times ten to the power of MIN_QTY_DECIMALS
     */
    public long minQty() {
        return Codec.getLongBE(buffer, offset + MIN_QTY_OFFSET);
    }

    /**
     * Trade date
     *
     * @return the value
     */
    public long tradeDate() {
        return Codec.getIntBE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("channelNo=").append(channelNo());
        builder.append(", applSeqNum=").append(applSeqNum());
        builder.append(", mdStreamId=").append(mdStreamId());
        builder.append(", securityId=").append(securityId());
        builder.append(", securityIdSource=").append(securityIdSource());
        builder.append(", price=").append(price());
        builder.append(", orderQty=").append(orderQty());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", transacTime=").append(transacTime());
        builder.append(", memberId=").append(memberId());
        builder.append(", investorType=").append(investorType());
        builder.append(", investorId=").append(investorId());
        builder.append(", investorName=").append(investorName());
        builder.append(", traderCode=").append(traderCode());
        builder.append(", settlPeriod=").append(settlPeriod());
        SettlType settlType = settlType();
        if (settlType == null) {
            builder.append(", settlType=").append(settlTypeRaw());
        }
        else {
            builder.append(", settlType=").append(settlType.name());
        }
        builder.append(", memo=").append(memo());
        builder.append(", secondaryOrderId=").append(secondaryOrderId());
        BidTransType bidTransType = bidTransType();
        if (bidTransType == null) {
            builder.append(", bidTransType=").append(bidTransTypeRaw());
        }
        else {
            builder.append(", bidTransType=").append(bidTransType.name());
        }
        BidExecInstType bidExecInstType = bidExecInstType();
        if (bidExecInstType == null) {
            builder.append(", bidExecInstType=").append(bidExecInstTypeRaw());
        }
        else {
            builder.append(", bidExecInstType=").append(bidExecInstType.name());
        }
        builder.append(", lowLimitPrice=").append(lowLimitPrice());
        builder.append(", highLimitPrice=").append(highLimitPrice());
        builder.append(", minQty=").append(minQty());
        builder.append(", tradeDate=").append(tradeDate());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
