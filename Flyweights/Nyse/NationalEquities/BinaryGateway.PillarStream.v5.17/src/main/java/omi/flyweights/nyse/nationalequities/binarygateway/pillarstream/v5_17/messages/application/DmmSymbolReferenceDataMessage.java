package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application;

import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Codec;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Flyweight;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Message;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.TextView;

/**
 * Represents the DmmSymbolReferenceDataMessage message from the BinaryGateway protocol.
 *
 * <p>
 * DMM Symbol Reference Data
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DmmSymbolReferenceDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Dmm Symbol Reference Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 125;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 8;

    /**
     * Where {@link #nyseSymbol()} starts, from the message's start.
     */
    public static final int NYSE_SYMBOL_OFFSET = 12;

    /**
     * Where {@link #book()} starts, from the message's start.
     */
    public static final int BOOK_OFFSET = 36;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 44;

    /**
     * Where {@link #dmmUnitNum()} starts, from the message's start.
     */
    public static final int DMM_UNIT_NUM_OFFSET = 48;

    /**
     * Where {@link #post()} starts, from the message's start.
     */
    public static final int POST_OFFSET = 51;

    /**
     * Where {@link #medianVolume()} starts, from the message's start.
     */
    public static final int MEDIAN_VOLUME_OFFSET = 53;

    /**
     * Where {@link #rdSeq()} starts, from the message's start.
     */
    public static final int RD_SEQ_OFFSET = 61;

    /**
     * Where {@link #ridgePrice()} starts, from the message's start.
     */
    public static final int RIDGE_PRICE_OFFSET = 69;

    /**
     * The decimal places of {@link #ridgePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int RIDGE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #ppp1()} starts, from the message's start.
     */
    public static final int PPP_1_OFFSET = 77;

    /**
     * The decimal places of {@link #ppp1()}: its raw integer is the value times ten to this power.
     */
    public static final int PPP_1_DECIMALS = 8;

    /**
     * Where {@link #ppp2()} starts, from the message's start.
     */
    public static final int PPP_2_OFFSET = 85;

    /**
     * The decimal places of {@link #ppp2()}: its raw integer is the value times ten to this power.
     */
    public static final int PPP_2_DECIMALS = 8;

    /**
     * Where {@link #ppp3()} starts, from the message's start.
     */
    public static final int PPP_3_OFFSET = 93;

    /**
     * The decimal places of {@link #ppp3()}: its raw integer is the value times ten to this power.
     */
    public static final int PPP_3_DECIMALS = 8;

    /**
     * Where {@link #openOnTradeMaxQty()} starts, from the message's start.
     */
    public static final int OPEN_ON_TRADE_MAX_QTY_OFFSET = 101;

    /**
     * Where {@link #closeOnTradeMaxQty()} starts, from the message's start.
     */
    public static final int CLOSE_ON_TRADE_MAX_QTY_OFFSET = 109;

    /**
     * Where {@link #lmocp()} starts, from the message's start.
     */
    public static final int LMOCP_OFFSET = 117;

    /**
     * The decimal places of {@link #lmocp()}: its raw integer is the value times ten to this power.
     */
    public static final int LMOCP_DECIMALS = 8;

    private final TextView nyseSymbolView = new TextView(24, (byte) ' ', false, true);

    private final TextView bookView = new TextView(8, (byte) ' ', false, true);

    private final TextView mpidView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView dmmUnitNumView = new TextView(3, (byte) ' ', false, true);

    private final TextView postView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DmmSymbolReferenceDataMessage() {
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
     * Exchange application time.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Identification number assigned to the security
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * NYSE/XDP Market Data symbology.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nyseSymbol() {
        return nyseSymbolView.wrap(buffer, offset + NYSE_SYMBOL_OFFSET);
    }

    /**
     * Book Name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView book() {
        return bookView.wrap(buffer, offset + BOOK_OFFSET);
    }

    /**
     * Book Name
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long bookRaw() {
        return Codec.getLongBE(buffer, offset + BOOK_OFFSET);
    }

    /**
     * Firm Identifier – MPID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Firm Identifier – MPID.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * DMM Unit Identification Number
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView dmmUnitNum() {
        return dmmUnitNumView.wrap(buffer, offset + DMM_UNIT_NUM_OFFSET);
    }

    /**
     * DMM Unit Identification Number
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long dmmUnitNumRaw() {
        return Codec.getUnsigned3BE(buffer, offset + DMM_UNIT_NUM_OFFSET);
    }

    /**
     * NYSE Trading Floor Location
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView post() {
        return postView.wrap(buffer, offset + POST_OFFSET);
    }

    /**
     * NYSE Trading Floor Location
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long postRaw() {
        return (Codec.getShortBE(buffer, offset + POST_OFFSET) & 0xFFFFL);
    }

    /**
     * Depth Guidelines - the symbol’s median adjusted volume for Trailing Period; minimum is 1 round lot
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long medianVolume() {
        return Codec.getLongLE(buffer, offset + MEDIAN_VOLUME_OFFSET);
    }

    /**
     * Depth Guidelines - the symbol’s Relevant Depth Sequence size for the trade date
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long rdSeq() {
        return Codec.getLongLE(buffer, offset + RD_SEQ_OFFSET);
    }

    /**
     * Depth Guidelines - the symbol’s Relevant Individual Depth Guideline for the trade date
     *
     * @return the raw integer, the value times ten to the power of RIDGE_PRICE_DECIMALS
     */
    public long ridgePrice() {
        return Codec.getLongLE(buffer, offset + RIDGE_PRICE_OFFSET);
    }

    /**
     * Depth Guidelines - the symbol’s Price Participation Point 1 for the trade date
     *
     * @return the raw integer, the value times ten to the power of PPP_1_DECIMALS
     */
    public long ppp1() {
        return Codec.getLongLE(buffer, offset + PPP_1_OFFSET);
    }

    /**
     * Depth Guidelines - the symbol’s Price Participation Point 2 for the trade date
     *
     * @return the raw integer, the value times ten to the power of PPP_2_DECIMALS
     */
    public long ppp2() {
        return Codec.getLongLE(buffer, offset + PPP_2_OFFSET);
    }

    /**
     * Depth Guidelines - the symbol’s Price Participation Point 3 for the trade date
     *
     * @return the raw integer, the value times ten to the power of PPP_3_DECIMALS
     */
    public long ppp3() {
        return Codec.getLongLE(buffer, offset + PPP_3_OFFSET);
    }

    /**
     * Maximum print quantity for electronic Opening/Re-opening Auction represented in number of shares
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long openOnTradeMaxQty() {
        return Codec.getLongLE(buffer, offset + OPEN_ON_TRADE_MAX_QTY_OFFSET);
    }

    /**
     * Maximum print quantity for electronic Closing Auction represented in number of shares
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long closeOnTradeMaxQty() {
        return Codec.getLongLE(buffer, offset + CLOSE_ON_TRADE_MAX_QTY_OFFSET);
    }

    /**
     * Listing Market Official Closing Price
     *
     * @return the raw integer, the value times ten to the power of LMOCP_DECIMALS
     */
    public long lmocp() {
        return Codec.getLongLE(buffer, offset + LMOCP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", nyseSymbol=").append(nyseSymbol());
        builder.append(", book=").append(book());
        builder.append(", mpid=").append(mpid());
        builder.append(", dmmUnitNum=").append(dmmUnitNum());
        builder.append(", post=").append(post());
        builder.append(", medianVolume=").append(Long.toUnsignedString(medianVolume()));
        builder.append(", rdSeq=").append(Long.toUnsignedString(rdSeq()));
        builder.append(", ridgePrice=").append(ridgePrice());
        builder.append(", ppp1=").append(ppp1());
        builder.append(", ppp2=").append(ppp2());
        builder.append(", ppp3=").append(ppp3());
        builder.append(", openOnTradeMaxQty=").append(Long.toUnsignedString(openOnTradeMaxQty()));
        builder.append(", closeOnTradeMaxQty=").append(Long.toUnsignedString(closeOnTradeMaxQty()));
        builder.append(", lmocp=").append(lmocp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
