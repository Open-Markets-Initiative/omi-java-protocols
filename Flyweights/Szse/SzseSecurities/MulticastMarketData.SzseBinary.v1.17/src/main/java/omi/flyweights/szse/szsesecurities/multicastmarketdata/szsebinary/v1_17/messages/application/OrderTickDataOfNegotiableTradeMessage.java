package omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.messages.application;

import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.enums.Side;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Codec;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Flyweight;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Message;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.TextView;

/**
 * Represents the OrderTickDataOfNegotiableTradeMessage message from the MulticastMarketData protocol.
 *
 * <p>
 * Order tick carrying market data categories 051 indication of interest of negotiable trade and 052 quote of negotiable trade.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderTickDataOfNegotiableTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Tick Data Of Negotiable Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 100;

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
     * Where {@link #confirmId()} starts, from the message's start.
     */
    public static final int CONFIRM_ID_OFFSET = 50;

    /**
     * Where {@link #contactor()} starts, from the message's start.
     */
    public static final int CONTACTOR_OFFSET = 58;

    /**
     * Where {@link #contactInfo()} starts, from the message's start.
     */
    public static final int CONTACT_INFO_OFFSET = 70;

    private final TextView mdStreamIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView securityIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView securityIdSourceView = new TextView(4, (byte) ' ', false, true);

    private final TextView confirmIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView contactorView = new TextView(12, (byte) ' ', false, true);

    private final TextView contactInfoView = new TextView(30, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderTickDataOfNegotiableTradeMessage() {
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
     * Confirmed ID of a quote. When ConfirmID is null this is an indication of interest, otherwise a quote
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView confirmId() {
        return confirmIdView.wrap(buffer, offset + CONFIRM_ID_OFFSET);
    }

    /**
     * Confirmed ID of a quote. When ConfirmID is null this is an indication of interest, otherwise a quote
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long confirmIdRaw() {
        return Codec.getLongBE(buffer, offset + CONFIRM_ID_OFFSET);
    }

    /**
     * Contact person, may include Chinese characters
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contactor() {
        return contactorView.wrap(buffer, offset + CONTACTOR_OFFSET);
    }

    /**
     * Contact information, may include Chinese characters
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contactInfo() {
        return contactInfoView.wrap(buffer, offset + CONTACT_INFO_OFFSET);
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
        builder.append(", confirmId=").append(confirmId());
        builder.append(", contactor=").append(contactor());
        builder.append(", contactInfo=").append(contactInfo());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
