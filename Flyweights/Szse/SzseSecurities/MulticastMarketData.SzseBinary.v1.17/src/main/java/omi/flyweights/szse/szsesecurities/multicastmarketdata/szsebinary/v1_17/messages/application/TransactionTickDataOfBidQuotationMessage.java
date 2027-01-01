package omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.messages.application;

import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.enums.BidExecInstType;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.enums.ExecType;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.enums.SettlType;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Codec;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Flyweight;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Message;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.TextView;

/**
 * Represents the TransactionTickDataOfBidQuotationMessage message from the MulticastMarketData protocol.
 *
 * <p>
 * Transaction tick carrying market data category 416, spot bond trading bidding deal.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TransactionTickDataOfBidQuotationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Transaction Tick Data Of Bid Quotation Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 95;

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
     * Where {@link #bidApplSeqNum()} starts, from the message's start.
     */
    public static final int BID_APPL_SEQ_NUM_OFFSET = 13;

    /**
     * Where {@link #offerApplSeqNum()} starts, from the message's start.
     */
    public static final int OFFER_APPL_SEQ_NUM_OFFSET = 21;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 29;

    /**
     * Where {@link #securityIdSource()} starts, from the message's start.
     */
    public static final int SECURITY_ID_SOURCE_OFFSET = 37;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 41;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 4;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 49;

    /**
     * The decimal places of {@link #lastQty()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_QTY_DECIMALS = 2;

    /**
     * Where {@link #execType()} starts, from the message's start.
     */
    public static final int EXEC_TYPE_OFFSET = 57;

    /**
     * Where {@link #transacTime()} starts, from the message's start.
     */
    public static final int TRANSAC_TIME_OFFSET = 58;

    /**
     * Where {@link #settlPeriod()} starts, from the message's start.
     */
    public static final int SETTL_PERIOD_OFFSET = 66;

    /**
     * Where {@link #settlType()} starts, from the message's start.
     */
    public static final int SETTL_TYPE_OFFSET = 67;

    /**
     * Where {@link #secondaryOrderId()} starts, from the message's start.
     */
    public static final int SECONDARY_ORDER_ID_OFFSET = 69;

    /**
     * Where {@link #bidExecInstType()} starts, from the message's start.
     */
    public static final int BID_EXEC_INST_TYPE_OFFSET = 85;

    /**
     * Where {@link #marginPrice()} starts, from the message's start.
     */
    public static final int MARGIN_PRICE_OFFSET = 87;

    /**
     * The decimal places of {@link #marginPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MARGIN_PRICE_DECIMALS = 4;

    private final TextView mdStreamIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView securityIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView securityIdSourceView = new TextView(4, (byte) ' ', false, true);

    private final TextView secondaryOrderIdView = new TextView(16, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TransactionTickDataOfBidQuotationMessage() {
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
     * Index of buy order, starting from 1, 0 stands for no related orders
     *
     * @return the value
     */
    public long bidApplSeqNum() {
        return Codec.getLongBE(buffer, offset + BID_APPL_SEQ_NUM_OFFSET);
    }

    /**
     * Index of sell order, starting from 1, 0 stands for no related orders
     *
     * @return the value
     */
    public long offerApplSeqNum() {
        return Codec.getLongBE(buffer, offset + OFFER_APPL_SEQ_NUM_OFFSET);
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
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongBE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * Order volume
     *
     * @return the raw integer, the value times ten to the power of LAST_QTY_DECIMALS
     */
    public long lastQty() {
        return Codec.getLongBE(buffer, offset + LAST_QTY_OFFSET);
    }

    /**
     * Type of Execution
     *
     * @return the value, or null when the protocol declares none for {@link #execTypeRaw()}
     */
    public ExecType execType() {
        return ExecType.get(execTypeRaw());
    }

    /**
     * Type of Execution
     *
     * @return the value as it was sent
     */
    public char execTypeRaw() {
        return (char) (buffer.getByte(offset + EXEC_TYPE_OFFSET) & 0xFF);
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
     * Marginal price. Reveals the marginal price of a bidding transaction won by multiple entities at a single price or at multiple prices; meaningless for other bidding transaction methods, fixed fill -999999999.9999
     *
     * @return the raw integer, the value times ten to the power of MARGIN_PRICE_DECIMALS
     */
    public long marginPrice() {
        return Codec.getLongBE(buffer, offset + MARGIN_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("channelNo=").append(channelNo());
        builder.append(", applSeqNum=").append(applSeqNum());
        builder.append(", mdStreamId=").append(mdStreamId());
        builder.append(", bidApplSeqNum=").append(bidApplSeqNum());
        builder.append(", offerApplSeqNum=").append(offerApplSeqNum());
        builder.append(", securityId=").append(securityId());
        builder.append(", securityIdSource=").append(securityIdSource());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", lastQty=").append(lastQty());
        ExecType execType = execType();
        if (execType == null) {
            builder.append(", execType=").append(execTypeRaw());
        }
        else {
            builder.append(", execType=").append(execType.name());
        }
        builder.append(", transacTime=").append(transacTime());
        builder.append(", settlPeriod=").append(settlPeriod());
        SettlType settlType = settlType();
        if (settlType == null) {
            builder.append(", settlType=").append(settlTypeRaw());
        }
        else {
            builder.append(", settlType=").append(settlType.name());
        }
        builder.append(", secondaryOrderId=").append(secondaryOrderId());
        BidExecInstType bidExecInstType = bidExecInstType();
        if (bidExecInstType == null) {
            builder.append(", bidExecInstType=").append(bidExecInstTypeRaw());
        }
        else {
            builder.append(", bidExecInstType=").append(bidExecInstType.name());
        }
        builder.append(", marginPrice=").append(marginPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
