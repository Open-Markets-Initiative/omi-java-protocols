package omi.flyweights.eurex.t7.eti.fbe.v9_0.groups;

import omi.flyweights.eurex.t7.eti.fbe.v9_0.enums.EffectOnBasket;
import omi.flyweights.eurex.t7.eti.fbe.v9_0.enums.ProductComplex;
import omi.flyweights.eurex.t7.eti.fbe.v9_0.enums.SideTrdSubTyp;
import omi.flyweights.eurex.t7.eti.fbe.v9_0.enums.TradePublishIndicator;
import omi.flyweights.eurex.t7.eti.fbe.v9_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v9_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v9_0.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Instrmt Match Side Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class InstrmtMatchSideGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 80;

    /**
     * Where {@link #securityId()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #lastPx()} starts, from the entry's start.
     */
    public static final int LAST_PX_OFFSET = 8;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 8;

    /**
     * Where {@link #transBkdTime()} starts, from the entry's start.
     */
    public static final int TRANS_BKD_TIME_OFFSET = 16;

    /**
     * Where {@link #relatedClosePrice()} starts, from the entry's start.
     */
    public static final int RELATED_CLOSE_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #relatedClosePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int RELATED_CLOSE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #packageId()} starts, from the entry's start.
     */
    public static final int PACKAGE_ID_OFFSET = 32;

    /**
     * Where {@link #sideMarketSegmentId()} starts, from the entry's start.
     */
    public static final int SIDE_MARKET_SEGMENT_ID_OFFSET = 36;

    /**
     * Where {@link #negotiationId()} starts, from the entry's start.
     */
    public static final int NEGOTIATION_ID_OFFSET = 40;

    /**
     * Where {@link #srqsRelatedTradeId()} starts, from the entry's start.
     */
    public static final int SRQS_RELATED_TRADE_ID_OFFSET = 44;

    /**
     * Where {@link #sideTrdSubTyp()} starts, from the entry's start.
     */
    public static final int SIDE_TRD_SUB_TYP_OFFSET = 48;

    /**
     * Where {@link #productComplex()} starts, from the entry's start.
     */
    public static final int PRODUCT_COMPLEX_OFFSET = 50;

    /**
     * Where {@link #tradePublishIndicator()} starts, from the entry's start.
     */
    public static final int TRADE_PUBLISH_INDICATOR_OFFSET = 51;

    /**
     * Where {@link #instrmtMatchSideId()} starts, from the entry's start.
     */
    public static final int INSTRMT_MATCH_SIDE_ID_OFFSET = 52;

    /**
     * Where {@link #effectOnBasket()} starts, from the entry's start.
     */
    public static final int EFFECT_ON_BASKET_OFFSET = 53;

    /**
     * Where {@link #tradeReportText()} starts, from the entry's start.
     */
    public static final int TRADE_REPORT_TEXT_OFFSET = 54;

    private final TextView tradeReportTextView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public InstrmtMatchSideGrpCompEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * Security Id
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Last Px
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * Trans Bkd Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transBkdTime() {
        return Codec.getLongLE(buffer, offset + TRANS_BKD_TIME_OFFSET);
    }

    /**
     * Related Close Price
     *
     * @return the raw integer, the value times ten to the power of RELATED_CLOSE_PRICE_DECIMALS
     */
    public long relatedClosePrice() {
        return Codec.getLongLE(buffer, offset + RELATED_CLOSE_PRICE_OFFSET);
    }

    /**
     * Package Id
     *
     * @return the value
     */
    public long packageId() {
        return Codec.getIntLE(buffer, offset + PACKAGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side Market Segment Id
     *
     * @return the value
     */
    public int sideMarketSegmentId() {
        return Codec.getIntLE(buffer, offset + SIDE_MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Negotiation Id
     *
     * @return the value
     */
    public long negotiationId() {
        return Codec.getIntLE(buffer, offset + NEGOTIATION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Srqs Related Trade Id
     *
     * @return the value
     */
    public long srqsRelatedTradeId() {
        return Codec.getIntLE(buffer, offset + SRQS_RELATED_TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side Trd Sub Typ
     *
     * @return the value, or null when the protocol declares none for {@link #sideTrdSubTypRaw()}
     */
    public SideTrdSubTyp sideTrdSubTyp() {
        return SideTrdSubTyp.get(sideTrdSubTypRaw());
    }

    /**
     * Side Trd Sub Typ
     *
     * @return the value as it was sent
     */
    public int sideTrdSubTypRaw() {
        return Codec.getShortLE(buffer, offset + SIDE_TRD_SUB_TYP_OFFSET) & 0xFFFF;
    }

    /**
     * Product Complex
     *
     * @return the value, or null when the protocol declares none for {@link #productComplexRaw()}
     */
    public ProductComplex productComplex() {
        return ProductComplex.get(productComplexRaw());
    }

    /**
     * Product Complex
     *
     * @return the value as it was sent
     */
    public short productComplexRaw() {
        return (short) (buffer.getByte(offset + PRODUCT_COMPLEX_OFFSET) & 0xFF);
    }

    /**
     * Trade Publish Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #tradePublishIndicatorRaw()}
     */
    public TradePublishIndicator tradePublishIndicator() {
        return TradePublishIndicator.get(tradePublishIndicatorRaw());
    }

    /**
     * Trade Publish Indicator
     *
     * @return the value as it was sent
     */
    public short tradePublishIndicatorRaw() {
        return (short) (buffer.getByte(offset + TRADE_PUBLISH_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Instrmt Match Side Id
     *
     * @return the value
     */
    public short instrmtMatchSideId() {
        return (short) (buffer.getByte(offset + INSTRMT_MATCH_SIDE_ID_OFFSET) & 0xFF);
    }

    /**
     * Effect On Basket
     *
     * @return the value, or null when the protocol declares none for {@link #effectOnBasketRaw()}
     */
    public EffectOnBasket effectOnBasket() {
        return EffectOnBasket.get(effectOnBasketRaw());
    }

    /**
     * Effect On Basket
     *
     * @return the value as it was sent
     */
    public short effectOnBasketRaw() {
        return (short) (buffer.getByte(offset + EFFECT_ON_BASKET_OFFSET) & 0xFF);
    }

    /**
     * Trade Report Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeReportText() {
        return tradeReportTextView.wrap(buffer, offset + TRADE_REPORT_TEXT_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("securityId=").append(securityId());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", transBkdTime=").append(transBkdTime());
        builder.append(", relatedClosePrice=").append(relatedClosePrice());
        builder.append(", packageId=").append(packageId());
        builder.append(", sideMarketSegmentId=").append(sideMarketSegmentId());
        builder.append(", negotiationId=").append(negotiationId());
        builder.append(", srqsRelatedTradeId=").append(srqsRelatedTradeId());
        SideTrdSubTyp sideTrdSubTyp = sideTrdSubTyp();
        if (sideTrdSubTyp == null) {
            builder.append(", sideTrdSubTyp=").append(sideTrdSubTypRaw());
        }
        else {
            builder.append(", sideTrdSubTyp=").append(sideTrdSubTyp.name());
        }
        ProductComplex productComplex = productComplex();
        if (productComplex == null) {
            builder.append(", productComplex=").append(productComplexRaw());
        }
        else {
            builder.append(", productComplex=").append(productComplex.name());
        }
        TradePublishIndicator tradePublishIndicator = tradePublishIndicator();
        if (tradePublishIndicator == null) {
            builder.append(", tradePublishIndicator=").append(tradePublishIndicatorRaw());
        }
        else {
            builder.append(", tradePublishIndicator=").append(tradePublishIndicator.name());
        }
        builder.append(", instrmtMatchSideId=").append(instrmtMatchSideId());
        EffectOnBasket effectOnBasket = effectOnBasket();
        if (effectOnBasket == null) {
            builder.append(", effectOnBasket=").append(effectOnBasketRaw());
        }
        else {
            builder.append(", effectOnBasket=").append(effectOnBasket.name());
        }
        builder.append(", tradeReportText=").append(tradeReportText());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
