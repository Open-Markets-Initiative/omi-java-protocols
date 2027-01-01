package omi.flyweights.eurex.t7.eti.fbe.v8_0.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v8_0.enums.HedgeType;
import omi.flyweights.eurex.t7.eti.fbe.v8_0.enums.PartyIdSettlementLocation;
import omi.flyweights.eurex.t7.eti.fbe.v8_0.enums.ProductComplex;
import omi.flyweights.eurex.t7.eti.fbe.v8_0.enums.SkipValidations;
import omi.flyweights.eurex.t7.eti.fbe.v8_0.enums.TradePlatform;
import omi.flyweights.eurex.t7.eti.fbe.v8_0.enums.TradePublishIndicator;
import omi.flyweights.eurex.t7.eti.fbe.v8_0.enums.TradeReportType;
import omi.flyweights.eurex.t7.eti.fbe.v8_0.enums.TrdRptStatus;
import omi.flyweights.eurex.t7.eti.fbe.v8_0.enums.TrdType;
import omi.flyweights.eurex.t7.eti.fbe.v8_0.enums.ValueCheckTypeMinLotSize;
import omi.flyweights.eurex.t7.eti.fbe.v8_0.groups.InstrumentAttributeGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v8_0.groups.InstrumentAttributeGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v8_0.groups.InstrumentEventGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v8_0.groups.InstrumentEventGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v8_0.groups.SideAllocExtGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v8_0.groups.SideAllocExtGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v8_0.groups.SrqsRelatedTradeIdGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v8_0.groups.SrqsRelatedTradeIdGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v8_0.groups.TrdInstrmntLegGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v8_0.groups.TrdInstrmntLegGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v8_0.groups.UnderlyingStipGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v8_0.groups.UnderlyingStipGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v8_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v8_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v8_0.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v8_0.types.TextView;

/**
 * Represents the UploadTesTradeRequest message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UploadTesTradeRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Upload Tes Trade Request";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 234;

    /**
     * Where {@link #networkMsgId()} starts, from the message's start.
     */
    public static final int NETWORK_MSG_ID_OFFSET = 0;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 10;

    /**
     * Where {@link #senderSubId()} starts, from the message's start.
     */
    public static final int SENDER_SUB_ID_OFFSET = 14;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 18;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 26;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 8;

    /**
     * Where {@link #transBkdTime()} starts, from the message's start.
     */
    public static final int TRANS_BKD_TIME_OFFSET = 34;

    /**
     * Where {@link #underlyingPx()} starts, from the message's start.
     */
    public static final int UNDERLYING_PX_OFFSET = 42;

    /**
     * The decimal places of {@link #underlyingPx()}: its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_PX_DECIMALS = 8;

    /**
     * Where {@link #relatedClosePrice()} starts, from the message's start.
     */
    public static final int RELATED_CLOSE_PRICE_OFFSET = 50;

    /**
     * The decimal places of {@link #relatedClosePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int RELATED_CLOSE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #relatedTradeQuantity()} starts, from the message's start.
     */
    public static final int RELATED_TRADE_QUANTITY_OFFSET = 58;

    /**
     * The decimal places of {@link #relatedTradeQuantity()}: its raw integer is the value times ten to this power.
     */
    public static final int RELATED_TRADE_QUANTITY_DECIMALS = 4;

    /**
     * Where {@link #underlyingQty()} starts, from the message's start.
     */
    public static final int UNDERLYING_QTY_OFFSET = 66;

    /**
     * The decimal places of {@link #underlyingQty()}: its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_QTY_DECIMALS = 4;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 74;

    /**
     * Where {@link #underlyingSettlementDate()} starts, from the message's start.
     */
    public static final int UNDERLYING_SETTLEMENT_DATE_OFFSET = 78;

    /**
     * Where {@link #underlyingMaturityDate()} starts, from the message's start.
     */
    public static final int UNDERLYING_MATURITY_DATE_OFFSET = 82;

    /**
     * Where {@link #relatedTradeId()} starts, from the message's start.
     */
    public static final int RELATED_TRADE_ID_OFFSET = 86;

    /**
     * Where {@link #relatedMarketSegmentId()} starts, from the message's start.
     */
    public static final int RELATED_MARKET_SEGMENT_ID_OFFSET = 90;

    /**
     * Where {@link #negotiationId()} starts, from the message's start.
     */
    public static final int NEGOTIATION_ID_OFFSET = 94;

    /**
     * Where {@link #noSrqsRelatedTradeIDs()} starts, from the message's start.
     */
    public static final int NO_SRQS_RELATED_TRADE_I_DS_OFFSET = 98;

    /**
     * Where {@link #trdType()} starts, from the message's start.
     */
    public static final int TRD_TYPE_OFFSET = 100;

    /**
     * Where {@link #productComplex()} starts, from the message's start.
     */
    public static final int PRODUCT_COMPLEX_OFFSET = 102;

    /**
     * Where {@link #tradeReportType()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_TYPE_OFFSET = 103;

    /**
     * Where {@link #tradePublishIndicator()} starts, from the message's start.
     */
    public static final int TRADE_PUBLISH_INDICATOR_OFFSET = 104;

    /**
     * Where {@link #noSideAllocs()} starts, from the message's start.
     */
    public static final int NO_SIDE_ALLOCS_OFFSET = 105;

    /**
     * Where {@link #noLegs()} starts, from the message's start.
     */
    public static final int NO_LEGS_OFFSET = 106;

    /**
     * Where {@link #noEvents()} starts, from the message's start.
     */
    public static final int NO_EVENTS_OFFSET = 107;

    /**
     * Where {@link #noInstrAttrib()} starts, from the message's start.
     */
    public static final int NO_INSTR_ATTRIB_OFFSET = 108;

    /**
     * Where {@link #noUnderlyingStips()} starts, from the message's start.
     */
    public static final int NO_UNDERLYING_STIPS_OFFSET = 109;

    /**
     * Where {@link #skipValidations()} starts, from the message's start.
     */
    public static final int SKIP_VALIDATIONS_OFFSET = 110;

    /**
     * Where {@link #trdRptStatus()} starts, from the message's start.
     */
    public static final int TRD_RPT_STATUS_OFFSET = 111;

    /**
     * Where {@link #tradePlatform()} starts, from the message's start.
     */
    public static final int TRADE_PLATFORM_OFFSET = 112;

    /**
     * Where {@link #hedgeType()} starts, from the message's start.
     */
    public static final int HEDGE_TYPE_OFFSET = 113;

    /**
     * Where {@link #partyIdSettlementLocation()} starts, from the message's start.
     */
    public static final int PARTY_ID_SETTLEMENT_LOCATION_OFFSET = 114;

    /**
     * Where {@link #valueCheckTypeMinLotSize()} starts, from the message's start.
     */
    public static final int VALUE_CHECK_TYPE_MIN_LOT_SIZE_OFFSET = 115;

    /**
     * Where {@link #tradeReportId()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_ID_OFFSET = 116;

    /**
     * Where {@link #tradeReportText()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_TEXT_OFFSET = 136;

    /**
     * Where {@link #underlyingSecurityId()} starts, from the message's start.
     */
    public static final int UNDERLYING_SECURITY_ID_OFFSET = 156;

    /**
     * Where {@link #underlyingSecurityDesc()} starts, from the message's start.
     */
    public static final int UNDERLYING_SECURITY_DESC_OFFSET = 168;

    /**
     * Where {@link #underlyingCurrency()} starts, from the message's start.
     */
    public static final int UNDERLYING_CURRENCY_OFFSET = 198;

    /**
     * Where {@link #underlyingIssuer()} starts, from the message's start.
     */
    public static final int UNDERLYING_ISSUER_OFFSET = 201;

    /**
     * Where {@link #sideAllocExtGrpComp()} starts, from the message's start.
     */
    public static final int SIDE_ALLOC_EXT_GRP_COMP_OFFSET = 234;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView tradeReportIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView tradeReportTextView = new TextView(20, (byte) ' ', false, true);

    private final TextView underlyingSecurityIdView = new TextView(12, (byte) ' ', false, true);

    private final TextView underlyingSecurityDescView = new TextView(30, (byte) ' ', false, true);

    private final TextView underlyingCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView underlyingIssuerView = new TextView(30, (byte) ' ', false, true);

    private final SideAllocExtGrpCompList sideAllocExtGrpCompList = new SideAllocExtGrpCompList();

    private final TrdInstrmntLegGrpCompList trdInstrmntLegGrpCompList = new TrdInstrmntLegGrpCompList();

    private final InstrumentEventGrpCompList instrumentEventGrpCompList = new InstrumentEventGrpCompList();

    private final InstrumentAttributeGrpCompList instrumentAttributeGrpCompList = new InstrumentAttributeGrpCompList();

    private final UnderlyingStipGrpCompList underlyingStipGrpCompList = new UnderlyingStipGrpCompList();

    private final SrqsRelatedTradeIdGrpCompList srqsRelatedTradeIdGrpCompList = new SrqsRelatedTradeIdGrpCompList();

    private int sideAllocExtGrpCompStart;

    private int sideAllocExtGrpCompCount;

    private int sideAllocExtGrpCompStride;

    private int sideAllocExtGrpCompEnd;

    private int trdInstrmntLegGrpCompStart;

    private int trdInstrmntLegGrpCompCount;

    private int trdInstrmntLegGrpCompStride;

    private int trdInstrmntLegGrpCompEnd;

    private int instrumentEventGrpCompStart;

    private int instrumentEventGrpCompCount;

    private int instrumentEventGrpCompStride;

    private int instrumentEventGrpCompEnd;

    private int instrumentAttributeGrpCompStart;

    private int instrumentAttributeGrpCompCount;

    private int instrumentAttributeGrpCompStride;

    private int instrumentAttributeGrpCompEnd;

    private int underlyingStipGrpCompStart;

    private int underlyingStipGrpCompCount;

    private int underlyingStipGrpCompStride;

    private int underlyingStipGrpCompEnd;

    private int srqsRelatedTradeIdGrpCompStart;

    private int srqsRelatedTradeIdGrpCompCount;

    private int srqsRelatedTradeIdGrpCompStride;

    private int srqsRelatedTradeIdGrpCompEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UploadTesTradeRequest() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = SIDE_ALLOC_EXT_GRP_COMP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = noSideAllocs();
        stride = SideAllocExtGrpCompEntry.BYTE_LENGTH;
        sideAllocExtGrpCompStart = (int) at;
        sideAllocExtGrpCompCount = (int) count;
        sideAllocExtGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        sideAllocExtGrpCompEnd = (int) at;

        at = sideAllocExtGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noLegs();
        stride = TrdInstrmntLegGrpCompEntry.BYTE_LENGTH;
        trdInstrmntLegGrpCompStart = (int) at;
        trdInstrmntLegGrpCompCount = (int) count;
        trdInstrmntLegGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        trdInstrmntLegGrpCompEnd = (int) at;

        at = trdInstrmntLegGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noEvents();
        stride = InstrumentEventGrpCompEntry.BYTE_LENGTH;
        instrumentEventGrpCompStart = (int) at;
        instrumentEventGrpCompCount = (int) count;
        instrumentEventGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        instrumentEventGrpCompEnd = (int) at;

        at = instrumentEventGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noInstrAttrib();
        stride = InstrumentAttributeGrpCompEntry.BYTE_LENGTH;
        instrumentAttributeGrpCompStart = (int) at;
        instrumentAttributeGrpCompCount = (int) count;
        instrumentAttributeGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        instrumentAttributeGrpCompEnd = (int) at;

        at = instrumentAttributeGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noUnderlyingStips();
        stride = UnderlyingStipGrpCompEntry.BYTE_LENGTH;
        underlyingStipGrpCompStart = (int) at;
        underlyingStipGrpCompCount = (int) count;
        underlyingStipGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        underlyingStipGrpCompEnd = (int) at;

        at = underlyingStipGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noSrqsRelatedTradeIDs();
        stride = SrqsRelatedTradeIdGrpCompEntry.BYTE_LENGTH;
        srqsRelatedTradeIdGrpCompStart = (int) at;
        srqsRelatedTradeIdGrpCompCount = (int) count;
        srqsRelatedTradeIdGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        srqsRelatedTradeIdGrpCompEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Network Msg Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView networkMsgId() {
        return networkMsgIdView.wrap(buffer, offset + NETWORK_MSG_ID_OFFSET);
    }

    /**
     * Network Msg Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long networkMsgIdRaw() {
        return Codec.getLongBE(buffer, offset + NETWORK_MSG_ID_OFFSET);
    }

    /**
     * Msg Seq Num
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sender Sub Id
     *
     * @return the value
     */
    public long senderSubId() {
        return Codec.getIntLE(buffer, offset + SENDER_SUB_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Underlying Px
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_PX_DECIMALS
     */
    public long underlyingPx() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_PX_OFFSET);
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
     * Related Trade Quantity
     *
     * @return the raw integer, the value times ten to the power of RELATED_TRADE_QUANTITY_DECIMALS
     */
    public long relatedTradeQuantity() {
        return Codec.getLongLE(buffer, offset + RELATED_TRADE_QUANTITY_OFFSET);
    }

    /**
     * Underlying Qty
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_QTY_DECIMALS
     */
    public long underlyingQty() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_QTY_OFFSET);
    }

    /**
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Underlying Settlement Date
     *
     * @return the value
     */
    public long underlyingSettlementDate() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_SETTLEMENT_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Underlying Maturity Date
     *
     * @return the value
     */
    public long underlyingMaturityDate() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_MATURITY_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Related Trade Id
     *
     * @return the value
     */
    public long relatedTradeId() {
        return Codec.getIntLE(buffer, offset + RELATED_TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Related Market Segment Id
     *
     * @return the value
     */
    public int relatedMarketSegmentId() {
        return Codec.getIntLE(buffer, offset + RELATED_MARKET_SEGMENT_ID_OFFSET);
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
     * No Srqs Related Trade I Ds
     *
     * @return the value
     */
    public short noSrqsRelatedTradeIDs() {
        return (short) (buffer.getByte(offset + NO_SRQS_RELATED_TRADE_I_DS_OFFSET) & 0xFF);
    }

    /**
     * Trd Type
     *
     * @return the value, or null when the protocol declares none for {@link #trdTypeRaw()}
     */
    public TrdType trdType() {
        return TrdType.get(trdTypeRaw());
    }

    /**
     * Trd Type
     *
     * @return the value as it was sent
     */
    public int trdTypeRaw() {
        return Codec.getShortLE(buffer, offset + TRD_TYPE_OFFSET) & 0xFFFF;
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
     * Trade Report Type
     *
     * @return the value, or null when the protocol declares none for {@link #tradeReportTypeRaw()}
     */
    public TradeReportType tradeReportType() {
        return TradeReportType.get(tradeReportTypeRaw());
    }

    /**
     * Trade Report Type
     *
     * @return the value as it was sent
     */
    public short tradeReportTypeRaw() {
        return (short) (buffer.getByte(offset + TRADE_REPORT_TYPE_OFFSET) & 0xFF);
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
     * No Side Allocs
     *
     * @return the value
     */
    public short noSideAllocs() {
        return (short) (buffer.getByte(offset + NO_SIDE_ALLOCS_OFFSET) & 0xFF);
    }

    /**
     * No Legs
     *
     * @return the value
     */
    public short noLegs() {
        return (short) (buffer.getByte(offset + NO_LEGS_OFFSET) & 0xFF);
    }

    /**
     * No Events
     *
     * @return the value
     */
    public short noEvents() {
        return (short) (buffer.getByte(offset + NO_EVENTS_OFFSET) & 0xFF);
    }

    /**
     * No Instr Attrib
     *
     * @return the value
     */
    public short noInstrAttrib() {
        return (short) (buffer.getByte(offset + NO_INSTR_ATTRIB_OFFSET) & 0xFF);
    }

    /**
     * No Underlying Stips
     *
     * @return the value
     */
    public short noUnderlyingStips() {
        return (short) (buffer.getByte(offset + NO_UNDERLYING_STIPS_OFFSET) & 0xFF);
    }

    /**
     * Skip Validations
     *
     * @return the value, or null when the protocol declares none for {@link #skipValidationsRaw()}
     */
    public SkipValidations skipValidations() {
        return SkipValidations.get(skipValidationsRaw());
    }

    /**
     * Skip Validations
     *
     * @return the value as it was sent
     */
    public short skipValidationsRaw() {
        return (short) (buffer.getByte(offset + SKIP_VALIDATIONS_OFFSET) & 0xFF);
    }

    /**
     * Trd Rpt Status
     *
     * @return the value, or null when the protocol declares none for {@link #trdRptStatusRaw()}
     */
    public TrdRptStatus trdRptStatus() {
        return TrdRptStatus.get(trdRptStatusRaw());
    }

    /**
     * Trd Rpt Status
     *
     * @return the value as it was sent
     */
    public short trdRptStatusRaw() {
        return (short) (buffer.getByte(offset + TRD_RPT_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Trade Platform
     *
     * @return the value, or null when the protocol declares none for {@link #tradePlatformRaw()}
     */
    public TradePlatform tradePlatform() {
        return TradePlatform.get(tradePlatformRaw());
    }

    /**
     * Trade Platform
     *
     * @return the value as it was sent
     */
    public short tradePlatformRaw() {
        return (short) (buffer.getByte(offset + TRADE_PLATFORM_OFFSET) & 0xFF);
    }

    /**
     * Hedge Type
     *
     * @return the value, or null when the protocol declares none for {@link #hedgeTypeRaw()}
     */
    public HedgeType hedgeType() {
        return HedgeType.get(hedgeTypeRaw());
    }

    /**
     * Hedge Type
     *
     * @return the value as it was sent
     */
    public short hedgeTypeRaw() {
        return (short) (buffer.getByte(offset + HEDGE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Party Id Settlement Location
     *
     * @return the value, or null when the protocol declares none for {@link #partyIdSettlementLocationRaw()}
     */
    public PartyIdSettlementLocation partyIdSettlementLocation() {
        return PartyIdSettlementLocation.get(partyIdSettlementLocationRaw());
    }

    /**
     * Party Id Settlement Location
     *
     * @return the value as it was sent
     */
    public short partyIdSettlementLocationRaw() {
        return (short) (buffer.getByte(offset + PARTY_ID_SETTLEMENT_LOCATION_OFFSET) & 0xFF);
    }

    /**
     * Value Check Type Min Lot Size
     *
     * @return the value, or null when the protocol declares none for {@link #valueCheckTypeMinLotSizeRaw()}
     */
    public ValueCheckTypeMinLotSize valueCheckTypeMinLotSize() {
        return ValueCheckTypeMinLotSize.get(valueCheckTypeMinLotSizeRaw());
    }

    /**
     * Value Check Type Min Lot Size
     *
     * @return the value as it was sent
     */
    public short valueCheckTypeMinLotSizeRaw() {
        return (short) (buffer.getByte(offset + VALUE_CHECK_TYPE_MIN_LOT_SIZE_OFFSET) & 0xFF);
    }

    /**
     * Trade Report Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeReportId() {
        return tradeReportIdView.wrap(buffer, offset + TRADE_REPORT_ID_OFFSET);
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
     * Underlying Security Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSecurityId() {
        return underlyingSecurityIdView.wrap(buffer, offset + UNDERLYING_SECURITY_ID_OFFSET);
    }

    /**
     * Underlying Security Desc
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSecurityDesc() {
        return underlyingSecurityDescView.wrap(buffer, offset + UNDERLYING_SECURITY_DESC_OFFSET);
    }

    /**
     * Underlying Currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingCurrency() {
        return underlyingCurrencyView.wrap(buffer, offset + UNDERLYING_CURRENCY_OFFSET);
    }

    /**
     * Underlying Currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + UNDERLYING_CURRENCY_OFFSET);
    }

    /**
     * Underlying Issuer
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingIssuer() {
        return underlyingIssuerView.wrap(buffer, offset + UNDERLYING_ISSUER_OFFSET);
    }

    /**
     * Side Alloc Ext Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noSideAllocs()} counts
     */
    public SideAllocExtGrpCompList sideAllocExtGrpComp() {
        return sideAllocExtGrpCompList.wrap(buffer, offset + sideAllocExtGrpCompStart, sideAllocExtGrpCompCount);
    }

    /**
     * Trd Instrmnt Leg Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noLegs()} counts
     */
    public TrdInstrmntLegGrpCompList trdInstrmntLegGrpComp() {
        return trdInstrmntLegGrpCompList.wrap(buffer, offset + trdInstrmntLegGrpCompStart, trdInstrmntLegGrpCompCount);
    }

    /**
     * Instrument Event Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noEvents()} counts
     */
    public InstrumentEventGrpCompList instrumentEventGrpComp() {
        return instrumentEventGrpCompList.wrap(buffer, offset + instrumentEventGrpCompStart, instrumentEventGrpCompCount);
    }

    /**
     * Instrument Attribute Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noInstrAttrib()} counts
     */
    public InstrumentAttributeGrpCompList instrumentAttributeGrpComp() {
        return instrumentAttributeGrpCompList.wrap(buffer, offset + instrumentAttributeGrpCompStart, instrumentAttributeGrpCompCount);
    }

    /**
     * Underlying Stip Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noUnderlyingStips()} counts
     */
    public UnderlyingStipGrpCompList underlyingStipGrpComp() {
        return underlyingStipGrpCompList.wrap(buffer, offset + underlyingStipGrpCompStart, underlyingStipGrpCompCount);
    }

    /**
     * Srqs Related Trade Id Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noSrqsRelatedTradeIDs()} counts
     */
    public SrqsRelatedTradeIdGrpCompList srqsRelatedTradeIdGrpComp() {
        return srqsRelatedTradeIdGrpCompList.wrap(buffer, offset + srqsRelatedTradeIdGrpCompStart, srqsRelatedTradeIdGrpCompCount);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("networkMsgId=").append(networkMsgId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        builder.append(", securityId=").append(securityId());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", transBkdTime=").append(transBkdTime());
        builder.append(", underlyingPx=").append(underlyingPx());
        builder.append(", relatedClosePrice=").append(relatedClosePrice());
        builder.append(", relatedTradeQuantity=").append(relatedTradeQuantity());
        builder.append(", underlyingQty=").append(underlyingQty());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", underlyingSettlementDate=").append(underlyingSettlementDate());
        builder.append(", underlyingMaturityDate=").append(underlyingMaturityDate());
        builder.append(", relatedTradeId=").append(relatedTradeId());
        builder.append(", relatedMarketSegmentId=").append(relatedMarketSegmentId());
        builder.append(", negotiationId=").append(negotiationId());
        builder.append(", noSrqsRelatedTradeIDs=").append(noSrqsRelatedTradeIDs());
        TrdType trdType = trdType();
        if (trdType == null) {
            builder.append(", trdType=").append(trdTypeRaw());
        }
        else {
            builder.append(", trdType=").append(trdType.name());
        }
        ProductComplex productComplex = productComplex();
        if (productComplex == null) {
            builder.append(", productComplex=").append(productComplexRaw());
        }
        else {
            builder.append(", productComplex=").append(productComplex.name());
        }
        TradeReportType tradeReportType = tradeReportType();
        if (tradeReportType == null) {
            builder.append(", tradeReportType=").append(tradeReportTypeRaw());
        }
        else {
            builder.append(", tradeReportType=").append(tradeReportType.name());
        }
        TradePublishIndicator tradePublishIndicator = tradePublishIndicator();
        if (tradePublishIndicator == null) {
            builder.append(", tradePublishIndicator=").append(tradePublishIndicatorRaw());
        }
        else {
            builder.append(", tradePublishIndicator=").append(tradePublishIndicator.name());
        }
        builder.append(", noSideAllocs=").append(noSideAllocs());
        builder.append(", noLegs=").append(noLegs());
        builder.append(", noEvents=").append(noEvents());
        builder.append(", noInstrAttrib=").append(noInstrAttrib());
        builder.append(", noUnderlyingStips=").append(noUnderlyingStips());
        SkipValidations skipValidations = skipValidations();
        if (skipValidations == null) {
            builder.append(", skipValidations=").append(skipValidationsRaw());
        }
        else {
            builder.append(", skipValidations=").append(skipValidations.name());
        }
        TrdRptStatus trdRptStatus = trdRptStatus();
        if (trdRptStatus == null) {
            builder.append(", trdRptStatus=").append(trdRptStatusRaw());
        }
        else {
            builder.append(", trdRptStatus=").append(trdRptStatus.name());
        }
        TradePlatform tradePlatform = tradePlatform();
        if (tradePlatform == null) {
            builder.append(", tradePlatform=").append(tradePlatformRaw());
        }
        else {
            builder.append(", tradePlatform=").append(tradePlatform.name());
        }
        HedgeType hedgeType = hedgeType();
        if (hedgeType == null) {
            builder.append(", hedgeType=").append(hedgeTypeRaw());
        }
        else {
            builder.append(", hedgeType=").append(hedgeType.name());
        }
        PartyIdSettlementLocation partyIdSettlementLocation = partyIdSettlementLocation();
        if (partyIdSettlementLocation == null) {
            builder.append(", partyIdSettlementLocation=").append(partyIdSettlementLocationRaw());
        }
        else {
            builder.append(", partyIdSettlementLocation=").append(partyIdSettlementLocation.name());
        }
        ValueCheckTypeMinLotSize valueCheckTypeMinLotSize = valueCheckTypeMinLotSize();
        if (valueCheckTypeMinLotSize == null) {
            builder.append(", valueCheckTypeMinLotSize=").append(valueCheckTypeMinLotSizeRaw());
        }
        else {
            builder.append(", valueCheckTypeMinLotSize=").append(valueCheckTypeMinLotSize.name());
        }
        builder.append(", tradeReportId=").append(tradeReportId());
        builder.append(", tradeReportText=").append(tradeReportText());
        builder.append(", underlyingSecurityId=").append(underlyingSecurityId());
        builder.append(", underlyingSecurityDesc=").append(underlyingSecurityDesc());
        builder.append(", underlyingCurrency=").append(underlyingCurrency());
        builder.append(", underlyingIssuer=").append(underlyingIssuer());
        builder.append(", sideAllocExtGrpComp=[");
        SideAllocExtGrpCompList entries = sideAllocExtGrpComp();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", trdInstrmntLegGrpComp=[");
        TrdInstrmntLegGrpCompList entries1 = trdInstrmntLegGrpComp();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", instrumentEventGrpComp=[");
        InstrumentEventGrpCompList entries2 = instrumentEventGrpComp();
        for (int index = 0; index < entries2.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries2.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", instrumentAttributeGrpComp=[");
        InstrumentAttributeGrpCompList entries3 = instrumentAttributeGrpComp();
        for (int index = 0; index < entries3.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries3.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", underlyingStipGrpComp=[");
        UnderlyingStipGrpCompList entries4 = underlyingStipGrpComp();
        for (int index = 0; index < entries4.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries4.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", srqsRelatedTradeIdGrpComp=[");
        SrqsRelatedTradeIdGrpCompList entries5 = srqsRelatedTradeIdGrpComp();
        for (int index = 0; index < entries5.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries5.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
