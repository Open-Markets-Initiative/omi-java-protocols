package omi.flyweights.eurex.t7.eti.fbe.v9_0.groups;

import omi.flyweights.eurex.t7.eti.fbe.v9_0.enums.CustOrderHandlingInst;
import omi.flyweights.eurex.t7.eti.fbe.v9_0.enums.EffectOnBasket;
import omi.flyweights.eurex.t7.eti.fbe.v9_0.enums.PartySubIdType;
import omi.flyweights.eurex.t7.eti.fbe.v9_0.enums.PositionEffect;
import omi.flyweights.eurex.t7.eti.fbe.v9_0.enums.ProductComplex;
import omi.flyweights.eurex.t7.eti.fbe.v9_0.enums.Side;
import omi.flyweights.eurex.t7.eti.fbe.v9_0.enums.SideTrdSubTyp;
import omi.flyweights.eurex.t7.eti.fbe.v9_0.enums.TradeAllocStatus;
import omi.flyweights.eurex.t7.eti.fbe.v9_0.enums.TradePublishIndicator;
import omi.flyweights.eurex.t7.eti.fbe.v9_0.enums.TradingCapacity;
import omi.flyweights.eurex.t7.eti.fbe.v9_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v9_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v9_0.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Basket Side Alloc Ext Bc Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class BasketSideAllocExtBcGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 200;

    /**
     * Where {@link #allocQty()} starts, from the entry's start.
     */
    public static final int ALLOC_QTY_OFFSET = 0;

    /**
     * The decimal places of {@link #allocQty()}: its raw integer is the value times ten to this power.
     */
    public static final int ALLOC_QTY_DECIMALS = 4;

    /**
     * Where {@link #securityId()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OFFSET = 8;

    /**
     * Where {@link #lastPx()} starts, from the entry's start.
     */
    public static final int LAST_PX_OFFSET = 16;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 8;

    /**
     * Where {@link #transBkdTime()} starts, from the entry's start.
     */
    public static final int TRANS_BKD_TIME_OFFSET = 24;

    /**
     * Where {@link #relatedClosePrice()} starts, from the entry's start.
     */
    public static final int RELATED_CLOSE_PRICE_OFFSET = 32;

    /**
     * The decimal places of {@link #relatedClosePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int RELATED_CLOSE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #packageId()} starts, from the entry's start.
     */
    public static final int PACKAGE_ID_OFFSET = 40;

    /**
     * Where {@link #sideMarketSegmentId()} starts, from the entry's start.
     */
    public static final int SIDE_MARKET_SEGMENT_ID_OFFSET = 44;

    /**
     * Where {@link #allocId()} starts, from the entry's start.
     */
    public static final int ALLOC_ID_OFFSET = 48;

    /**
     * Where {@link #negotiationId()} starts, from the entry's start.
     */
    public static final int NEGOTIATION_ID_OFFSET = 52;

    /**
     * Where {@link #srqsRelatedTradeId()} starts, from the entry's start.
     */
    public static final int SRQS_RELATED_TRADE_ID_OFFSET = 56;

    /**
     * Where {@link #sideTrdSubTyp()} starts, from the entry's start.
     */
    public static final int SIDE_TRD_SUB_TYP_OFFSET = 60;

    /**
     * Where {@link #partySubIdType()} starts, from the entry's start.
     */
    public static final int PARTY_SUB_ID_TYPE_OFFSET = 62;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 64;

    /**
     * Where {@link #positionEffect()} starts, from the entry's start.
     */
    public static final int POSITION_EFFECT_OFFSET = 65;

    /**
     * Where {@link #effectOnBasket()} starts, from the entry's start.
     */
    public static final int EFFECT_ON_BASKET_OFFSET = 66;

    /**
     * Where {@link #tradingCapacity()} starts, from the entry's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 67;

    /**
     * Where {@link #tradeAllocStatus()} starts, from the entry's start.
     */
    public static final int TRADE_ALLOC_STATUS_OFFSET = 68;

    /**
     * Where {@link #productComplex()} starts, from the entry's start.
     */
    public static final int PRODUCT_COMPLEX_OFFSET = 69;

    /**
     * Where {@link #tradePublishIndicator()} starts, from the entry's start.
     */
    public static final int TRADE_PUBLISH_INDICATOR_OFFSET = 70;

    /**
     * Where {@link #partyExecutingFirm()} starts, from the entry's start.
     */
    public static final int PARTY_EXECUTING_FIRM_OFFSET = 71;

    /**
     * Where {@link #partyExecutingTrader()} starts, from the entry's start.
     */
    public static final int PARTY_EXECUTING_TRADER_OFFSET = 76;

    /**
     * Where {@link #account()} starts, from the entry's start.
     */
    public static final int ACCOUNT_OFFSET = 82;

    /**
     * Where {@link #freeText1()} starts, from the entry's start.
     */
    public static final int FREE_TEXT_1_OFFSET = 84;

    /**
     * Where {@link #freeText2()} starts, from the entry's start.
     */
    public static final int FREE_TEXT_2_OFFSET = 96;

    /**
     * Where {@link #freeText3()} starts, from the entry's start.
     */
    public static final int FREE_TEXT_3_OFFSET = 108;

    /**
     * Where {@link #partyIdTakeUpTradingFirm()} starts, from the entry's start.
     */
    public static final int PARTY_ID_TAKE_UP_TRADING_FIRM_OFFSET = 120;

    /**
     * Where {@link #partyIdOrderOriginationFirm()} starts, from the entry's start.
     */
    public static final int PARTY_ID_ORDER_ORIGINATION_FIRM_OFFSET = 125;

    /**
     * Where {@link #partyIdBeneficiary()} starts, from the entry's start.
     */
    public static final int PARTY_ID_BENEFICIARY_OFFSET = 132;

    /**
     * Where {@link #partyIdPositionAccount()} starts, from the entry's start.
     */
    public static final int PARTY_ID_POSITION_ACCOUNT_OFFSET = 141;

    /**
     * Where {@link #partyIdLocationId()} starts, from the entry's start.
     */
    public static final int PARTY_ID_LOCATION_ID_OFFSET = 173;

    /**
     * Where {@link #custOrderHandlingInst()} starts, from the entry's start.
     */
    public static final int CUST_ORDER_HANDLING_INST_OFFSET = 175;

    /**
     * Where {@link #complianceText()} starts, from the entry's start.
     */
    public static final int COMPLIANCE_TEXT_OFFSET = 176;

    private final TextView partyExecutingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView partyExecutingTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView accountView = new TextView(2, (byte) ' ', false, true);

    private final TextView freeText1View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText2View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText3View = new TextView(12, (byte) ' ', false, true);

    private final TextView partyIdTakeUpTradingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView partyIdOrderOriginationFirmView = new TextView(7, (byte) ' ', false, true);

    private final TextView partyIdBeneficiaryView = new TextView(9, (byte) ' ', false, true);

    private final TextView partyIdPositionAccountView = new TextView(32, (byte) ' ', false, true);

    private final TextView partyIdLocationIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView complianceTextView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public BasketSideAllocExtBcGrpCompEntry() {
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
     * Alloc Qty
     *
     * @return the raw integer, the value times ten to the power of ALLOC_QTY_DECIMALS
     */
    public long allocQty() {
        return Codec.getLongLE(buffer, offset + ALLOC_QTY_OFFSET);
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
     * Alloc Id
     *
     * @return the value
     */
    public long allocId() {
        return Codec.getIntLE(buffer, offset + ALLOC_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Party Sub Id Type
     *
     * @return the value, or null when the protocol declares none for {@link #partySubIdTypeRaw()}
     */
    public PartySubIdType partySubIdType() {
        return PartySubIdType.get(partySubIdTypeRaw());
    }

    /**
     * Party Sub Id Type
     *
     * @return the value as it was sent
     */
    public int partySubIdTypeRaw() {
        return Codec.getShortLE(buffer, offset + PARTY_SUB_ID_TYPE_OFFSET) & 0xFFFF;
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
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Position Effect
     *
     * @return the value, or null when the protocol declares none for {@link #positionEffectRaw()}
     */
    public PositionEffect positionEffect() {
        return PositionEffect.get(positionEffectRaw());
    }

    /**
     * Position Effect
     *
     * @return the value as it was sent
     */
    public char positionEffectRaw() {
        return (char) (buffer.getByte(offset + POSITION_EFFECT_OFFSET) & 0xFF);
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
     * Trading Capacity
     *
     * @return the value, or null when the protocol declares none for {@link #tradingCapacityRaw()}
     */
    public TradingCapacity tradingCapacity() {
        return TradingCapacity.get(tradingCapacityRaw());
    }

    /**
     * Trading Capacity
     *
     * @return the value as it was sent
     */
    public short tradingCapacityRaw() {
        return (short) (buffer.getByte(offset + TRADING_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Trade Alloc Status
     *
     * @return the value, or null when the protocol declares none for {@link #tradeAllocStatusRaw()}
     */
    public TradeAllocStatus tradeAllocStatus() {
        return TradeAllocStatus.get(tradeAllocStatusRaw());
    }

    /**
     * Trade Alloc Status
     *
     * @return the value as it was sent
     */
    public short tradeAllocStatusRaw() {
        return (short) (buffer.getByte(offset + TRADE_ALLOC_STATUS_OFFSET) & 0xFF);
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
     * Party Executing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyExecutingFirm() {
        return partyExecutingFirmView.wrap(buffer, offset + PARTY_EXECUTING_FIRM_OFFSET);
    }

    /**
     * Party Executing Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyExecutingFirmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + PARTY_EXECUTING_FIRM_OFFSET);
    }

    /**
     * Party Executing Trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyExecutingTrader() {
        return partyExecutingTraderView.wrap(buffer, offset + PARTY_EXECUTING_TRADER_OFFSET);
    }

    /**
     * Party Executing Trader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyExecutingTraderRaw() {
        return Codec.getUnsigned6BE(buffer, offset + PARTY_EXECUTING_TRADER_OFFSET);
    }

    /**
     * Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Account
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long accountRaw() {
        return (Codec.getShortBE(buffer, offset + ACCOUNT_OFFSET) & 0xFFFFL);
    }

    /**
     * Free Text 1
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText1() {
        return freeText1View.wrap(buffer, offset + FREE_TEXT_1_OFFSET);
    }

    /**
     * Free Text 2
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText2() {
        return freeText2View.wrap(buffer, offset + FREE_TEXT_2_OFFSET);
    }

    /**
     * Free Text 3
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText3() {
        return freeText3View.wrap(buffer, offset + FREE_TEXT_3_OFFSET);
    }

    /**
     * Party Id Take Up Trading Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyIdTakeUpTradingFirm() {
        return partyIdTakeUpTradingFirmView.wrap(buffer, offset + PARTY_ID_TAKE_UP_TRADING_FIRM_OFFSET);
    }

    /**
     * Party Id Take Up Trading Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyIdTakeUpTradingFirmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + PARTY_ID_TAKE_UP_TRADING_FIRM_OFFSET);
    }

    /**
     * Party Id Order Origination Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyIdOrderOriginationFirm() {
        return partyIdOrderOriginationFirmView.wrap(buffer, offset + PARTY_ID_ORDER_ORIGINATION_FIRM_OFFSET);
    }

    /**
     * Party Id Order Origination Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyIdOrderOriginationFirmRaw() {
        return Codec.getUnsigned7BE(buffer, offset + PARTY_ID_ORDER_ORIGINATION_FIRM_OFFSET);
    }

    /**
     * Party Id Beneficiary
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyIdBeneficiary() {
        return partyIdBeneficiaryView.wrap(buffer, offset + PARTY_ID_BENEFICIARY_OFFSET);
    }

    /**
     * Party Id Position Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyIdPositionAccount() {
        return partyIdPositionAccountView.wrap(buffer, offset + PARTY_ID_POSITION_ACCOUNT_OFFSET);
    }

    /**
     * Party Id Location Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyIdLocationId() {
        return partyIdLocationIdView.wrap(buffer, offset + PARTY_ID_LOCATION_ID_OFFSET);
    }

    /**
     * Party Id Location Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyIdLocationIdRaw() {
        return (Codec.getShortBE(buffer, offset + PARTY_ID_LOCATION_ID_OFFSET) & 0xFFFFL);
    }

    /**
     * Cust Order Handling Inst
     *
     * @return the value, or null when the protocol declares none for {@link #custOrderHandlingInstRaw()}
     */
    public CustOrderHandlingInst custOrderHandlingInst() {
        return CustOrderHandlingInst.get(custOrderHandlingInstRaw());
    }

    /**
     * Cust Order Handling Inst
     *
     * @return the value as it was sent
     */
    public char custOrderHandlingInstRaw() {
        return (char) (buffer.getByte(offset + CUST_ORDER_HANDLING_INST_OFFSET) & 0xFF);
    }

    /**
     * Compliance Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView complianceText() {
        return complianceTextView.wrap(buffer, offset + COMPLIANCE_TEXT_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("allocQty=").append(allocQty());
        builder.append(", securityId=").append(securityId());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", transBkdTime=").append(transBkdTime());
        builder.append(", relatedClosePrice=").append(relatedClosePrice());
        builder.append(", packageId=").append(packageId());
        builder.append(", sideMarketSegmentId=").append(sideMarketSegmentId());
        builder.append(", allocId=").append(allocId());
        builder.append(", negotiationId=").append(negotiationId());
        builder.append(", srqsRelatedTradeId=").append(srqsRelatedTradeId());
        SideTrdSubTyp sideTrdSubTyp = sideTrdSubTyp();
        if (sideTrdSubTyp == null) {
            builder.append(", sideTrdSubTyp=").append(sideTrdSubTypRaw());
        }
        else {
            builder.append(", sideTrdSubTyp=").append(sideTrdSubTyp.name());
        }
        PartySubIdType partySubIdType = partySubIdType();
        if (partySubIdType == null) {
            builder.append(", partySubIdType=").append(partySubIdTypeRaw());
        }
        else {
            builder.append(", partySubIdType=").append(partySubIdType.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        PositionEffect positionEffect = positionEffect();
        if (positionEffect == null) {
            builder.append(", positionEffect=").append(positionEffectRaw());
        }
        else {
            builder.append(", positionEffect=").append(positionEffect.name());
        }
        EffectOnBasket effectOnBasket = effectOnBasket();
        if (effectOnBasket == null) {
            builder.append(", effectOnBasket=").append(effectOnBasketRaw());
        }
        else {
            builder.append(", effectOnBasket=").append(effectOnBasket.name());
        }
        TradingCapacity tradingCapacity = tradingCapacity();
        if (tradingCapacity == null) {
            builder.append(", tradingCapacity=").append(tradingCapacityRaw());
        }
        else {
            builder.append(", tradingCapacity=").append(tradingCapacity.name());
        }
        TradeAllocStatus tradeAllocStatus = tradeAllocStatus();
        if (tradeAllocStatus == null) {
            builder.append(", tradeAllocStatus=").append(tradeAllocStatusRaw());
        }
        else {
            builder.append(", tradeAllocStatus=").append(tradeAllocStatus.name());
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
        builder.append(", partyExecutingFirm=").append(partyExecutingFirm());
        builder.append(", partyExecutingTrader=").append(partyExecutingTrader());
        builder.append(", account=").append(account());
        builder.append(", freeText1=").append(freeText1());
        builder.append(", freeText2=").append(freeText2());
        builder.append(", freeText3=").append(freeText3());
        builder.append(", partyIdTakeUpTradingFirm=").append(partyIdTakeUpTradingFirm());
        builder.append(", partyIdOrderOriginationFirm=").append(partyIdOrderOriginationFirm());
        builder.append(", partyIdBeneficiary=").append(partyIdBeneficiary());
        builder.append(", partyIdPositionAccount=").append(partyIdPositionAccount());
        builder.append(", partyIdLocationId=").append(partyIdLocationId());
        CustOrderHandlingInst custOrderHandlingInst = custOrderHandlingInst();
        if (custOrderHandlingInst == null) {
            builder.append(", custOrderHandlingInst=").append(custOrderHandlingInstRaw());
        }
        else {
            builder.append(", custOrderHandlingInst=").append(custOrderHandlingInst.name());
        }
        builder.append(", complianceText=").append(complianceText());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
