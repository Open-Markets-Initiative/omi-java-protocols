package omi.flyweights.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.messages.application;

import omi.flyweights.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.enums.ExecType;
import omi.flyweights.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.enums.SettlPeriod;
import omi.flyweights.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.enums.SettlType;
import omi.flyweights.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.types.Codec;
import omi.flyweights.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.types.Flyweight;
import omi.flyweights.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.types.Message;
import omi.flyweights.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.types.TextView;

/**
 * Represents the BondSpotMatchingLargeTradeTickMessage message from the MulticastMarketData protocol.
 *
 * <p>
 * Trade tick of large lot matching in spot bond trading, market data category 011, published in real time.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BondSpotMatchingLargeTradeTickMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bond Spot Matching Large Trade Tick Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 76;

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
     * Where {@link #bidApplSeqNum()} starts, from the message's start.
     */
    public static final int BID_APPL_SEQ_NUM_OFFSET = 25;

    /**
     * Where {@link #askApplSeqNum()} starts, from the message's start.
     */
    public static final int ASK_APPL_SEQ_NUM_OFFSET = 33;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 41;

    /**
     * The decimal places of {@link #tradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_PRICE_DECIMALS = 5;

    /**
     * Where {@link #tradeQty()} starts, from the message's start.
     */
    public static final int TRADE_QTY_OFFSET = 49;

    /**
     * The decimal places of {@link #tradeQty()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_QTY_DECIMALS = 3;

    /**
     * Where {@link #tradeMoney()} starts, from the message's start.
     */
    public static final int TRADE_MONEY_OFFSET = 57;

    /**
     * The decimal places of {@link #tradeMoney()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_MONEY_DECIMALS = 3;

    /**
     * Where {@link #execType()} starts, from the message's start.
     */
    public static final int EXEC_TYPE_OFFSET = 65;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 66;

    /**
     * Where {@link #settlPeriod()} starts, from the message's start.
     */
    public static final int SETTL_PERIOD_OFFSET = 74;

    /**
     * Where {@link #settlType()} starts, from the message's start.
     */
    public static final int SETTL_TYPE_OFFSET = 75;

    private final TextView mdStreamIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView securityIdView = new TextView(8, (byte) ' ', true, true);

    private final TextView securityIdSourceView = new TextView(4, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BondSpotMatchingLargeTradeTickMessage() {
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
     * Message sequence number, counting from 1
     *
     * @return the value
     */
    public long applSeqNum() {
        return Codec.getLongBE(buffer, offset + APPL_SEQ_NUM_OFFSET);
    }

    /**
     * Market data category
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mdStreamId() {
        return mdStreamIdView.wrap(buffer, offset + MD_STREAM_ID_OFFSET);
    }

    /**
     * Market data category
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
     * Security code, six digits behind two leading spaces
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityId() {
        return securityIdView.wrap(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Security code, six digits behind two leading spaces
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
     * Security code source, behind one leading space
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityIdSource() {
        return securityIdSourceView.wrap(buffer, offset + SECURITY_ID_SOURCE_OFFSET);
    }

    /**
     * Security code source, behind one leading space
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
     * Buy order index, counting from 1; 0 means no corresponding order
     *
     * @return the value
     */
    public long bidApplSeqNum() {
        return Codec.getLongBE(buffer, offset + BID_APPL_SEQ_NUM_OFFSET);
    }

    /**
     * Sell order index, counting from 1; 0 means no corresponding order
     *
     * @return the value
     */
    public long askApplSeqNum() {
        return Codec.getLongBE(buffer, offset + ASK_APPL_SEQ_NUM_OFFSET);
    }

    /**
     * Trade price
     *
     * @return the raw integer, the value times ten to the power of TRADE_PRICE_DECIMALS
     */
    public long tradePrice() {
        return Codec.getLongBE(buffer, offset + TRADE_PRICE_OFFSET);
    }

    /**
     * Trade quantity
     *
     * @return the raw integer, the value times ten to the power of TRADE_QTY_DECIMALS
     */
    public long tradeQty() {
        return Codec.getLongBE(buffer, offset + TRADE_QTY_OFFSET);
    }

    /**
     * Trade value in yuan
     *
     * @return the raw integer, the value times ten to the power of TRADE_MONEY_DECIMALS
     */
    public long tradeMoney() {
        return Codec.getLongBE(buffer, offset + TRADE_MONEY_OFFSET);
    }

    /**
     * Execution type
     *
     * @return the value, or null when the protocol declares none for {@link #execTypeRaw()}
     */
    public ExecType execType() {
        return ExecType.get(execTypeRaw());
    }

    /**
     * Execution type
     *
     * @return the value as it was sent
     */
    public char execTypeRaw() {
        return (char) (buffer.getByte(offset + EXEC_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Order time
     *
     * @return the value
     */
    public long transactTime() {
        return Codec.getLongBE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Settlement period
     *
     * @return the value, or null when the protocol declares none for {@link #settlPeriodRaw()}
     */
    public SettlPeriod settlPeriod() {
        return SettlPeriod.get(settlPeriodRaw());
    }

    /**
     * Settlement period
     *
     * @return the value as it was sent
     */
    public char settlPeriodRaw() {
        return (char) (buffer.getByte(offset + SETTL_PERIOD_OFFSET) & 0xFF);
    }

    /**
     * Settlement method
     *
     * @return the value, or null when the protocol declares none for {@link #settlTypeRaw()}
     */
    public SettlType settlType() {
        return SettlType.get(settlTypeRaw());
    }

    /**
     * Settlement method
     *
     * @return the value as it was sent
     */
    public char settlTypeRaw() {
        return (char) (buffer.getByte(offset + SETTL_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("channelNo=").append(channelNo());
        builder.append(", applSeqNum=").append(applSeqNum());
        builder.append(", mdStreamId=").append(mdStreamId());
        builder.append(", securityId=").append(securityId());
        builder.append(", securityIdSource=").append(securityIdSource());
        builder.append(", bidApplSeqNum=").append(bidApplSeqNum());
        builder.append(", askApplSeqNum=").append(askApplSeqNum());
        builder.append(", tradePrice=").append(tradePrice());
        builder.append(", tradeQty=").append(tradeQty());
        builder.append(", tradeMoney=").append(tradeMoney());
        ExecType execType = execType();
        if (execType == null) {
            builder.append(", execType=").append(execTypeRaw());
        }
        else {
            builder.append(", execType=").append(execType.name());
        }
        builder.append(", transactTime=").append(transactTime());
        SettlPeriod settlPeriod = settlPeriod();
        if (settlPeriod == null) {
            builder.append(", settlPeriod=").append(settlPeriodRaw());
        }
        else {
            builder.append(", settlPeriod=").append(settlPeriod.name());
        }
        SettlType settlType = settlType();
        if (settlType == null) {
            builder.append(", settlType=").append(settlTypeRaw());
        }
        else {
            builder.append(", settlType=").append(settlType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
