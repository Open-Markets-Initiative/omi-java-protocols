package omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.messages.application;

import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums.CcpSessionTrade;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums.CrossType;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums.MocTradeMarker;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums.OddLotFlag;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums.OpeningTrade;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums.SetsTheLastPrice;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums.TradeAttribute;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Codec;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Flyweight;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Message;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.TextView;

/**
 * Represents the TradeMessage message from the Retransmission protocol.
 *
 * <p>
 * A trade that does not change the displayed book, carrying the full attribution and classification of the execution.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 71;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 4;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 8;

    /**
     * Where {@link #executionPrice()} starts, from the message's start.
     */
    public static final int EXECUTION_PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #executionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXECUTION_PRICE_DECIMALS = 4;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 24;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 42;

    /**
     * Where {@link #contraFirmId()} starts, from the message's start.
     */
    public static final int CONTRA_FIRM_ID_OFFSET = 45;

    /**
     * Where {@link #settlementTerm()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TERM_OFFSET = 48;

    /**
     * Where {@link #tradeAttribute()} starts, from the message's start.
     */
    public static final int TRADE_ATTRIBUTE_OFFSET = 56;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 57;

    /**
     * Where {@link #oddLotFlag()} starts, from the message's start.
     */
    public static final int ODD_LOT_FLAG_OFFSET = 58;

    /**
     * Where {@link #setsTheLastPrice()} starts, from the message's start.
     */
    public static final int SETS_THE_LAST_PRICE_OFFSET = 59;

    /**
     * Where {@link #exchangeTimestamp()} starts, from the message's start.
     */
    public static final int EXCHANGE_TIMESTAMP_OFFSET = 60;

    /**
     * Where {@link #openingTrade()} starts, from the message's start.
     */
    public static final int OPENING_TRADE_OFFSET = 68;

    /**
     * Where {@link #ccpSessionTrade()} starts, from the message's start.
     */
    public static final int CCP_SESSION_TRADE_OFFSET = 69;

    /**
     * Where {@link #mocTradeMarker()} starts, from the message's start.
     */
    public static final int MOC_TRADE_MARKER_OFFSET = 70;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    private final TextView matchNumberView = new TextView(18, (byte) ' ', false, true);

    private final TextView firmIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView contraFirmIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView settlementTermView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeMessage() {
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
     * Nanoseconds since last Timestamp-Seconds message.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntBE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of shares executed.
     *
     * @return the value
     */
    public long executedQuantity() {
        return Codec.getIntBE(buffer, offset + EXECUTED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Price at which the execution occurred.
     *
     * @return the raw integer, the value times ten to the power of EXECUTION_PRICE_DECIMALS
     */
    public long executionPrice() {
        return Codec.getIntBE(buffer, offset + EXECUTION_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique match identifier.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView matchNumber() {
        return matchNumberView.wrap(buffer, offset + MATCH_NUMBER_OFFSET);
    }

    /**
     * 3 digit integer FirmId. "001" means anonymous.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * 3 digit integer FirmId. "001" means anonymous.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * 3 digit integer FirmId. "001" means anonymous.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contraFirmId() {
        return contraFirmIdView.wrap(buffer, offset + CONTRA_FIRM_ID_OFFSET);
    }

    /**
     * 3 digit integer FirmId. "001" means anonymous.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long contraFirmIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CONTRA_FIRM_ID_OFFSET);
    }

    /**
     * Override Settlement Term. "T" = Cash Today (T+0), "N" = Non-Net, "R" = Non-Resident, or a Special Settlement Date in YYYYMMDD format. Left blank " " if default settlement.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlementTerm() {
        return settlementTermView.wrap(buffer, offset + SETTLEMENT_TERM_OFFSET);
    }

    /**
     * Override Settlement Term. "T" = Cash Today (T+0), "N" = Non-Net, "R" = Non-Resident, or a Special Settlement Date in YYYYMMDD format. Left blank " " if default settlement.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long settlementTermRaw() {
        return Codec.getLongBE(buffer, offset + SETTLEMENT_TERM_OFFSET);
    }

    /**
     * "B" for ByPass order, " " default.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeAttributeRaw()}
     */
    public TradeAttribute tradeAttribute() {
        return TradeAttribute.get(tradeAttributeRaw());
    }

    /**
     * "B" for ByPass order, " " default.
     *
     * @return the value as it was sent
     */
    public char tradeAttributeRaw() {
        return (char) (buffer.getByte(offset + TRADE_ATTRIBUTE_OFFSET) & 0xFF);
    }

    /**
     * Type of cross the trade resulted from.
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * Type of cross the trade resulted from.
     *
     * @return the value as it was sent
     */
    public char crossTypeRaw() {
        return (char) (buffer.getByte(offset + CROSS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * "Y" = Odd lot order, "N" = Not an odd lot.
     *
     * @return the value, or null when the protocol declares none for {@link #oddLotFlagRaw()}
     */
    public OddLotFlag oddLotFlag() {
        return OddLotFlag.get(oddLotFlagRaw());
    }

    /**
     * "Y" = Odd lot order, "N" = Not an odd lot.
     *
     * @return the value as it was sent
     */
    public char oddLotFlagRaw() {
        return (char) (buffer.getByte(offset + ODD_LOT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * "Y" = Last sale, "N" = Not last sale.
     *
     * @return the value, or null when the protocol declares none for {@link #setsTheLastPriceRaw()}
     */
    public SetsTheLastPrice setsTheLastPrice() {
        return SetsTheLastPrice.get(setsTheLastPriceRaw());
    }

    /**
     * "Y" = Last sale, "N" = Not last sale.
     *
     * @return the value as it was sent
     */
    public char setsTheLastPriceRaw() {
        return (char) (buffer.getByte(offset + SETS_THE_LAST_PRICE_OFFSET) & 0xFF);
    }

    /**
     * Official exchange time. Milliseconds since EPOCH (Jan 1, 0:0:0, 1970).
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long exchangeTimestamp() {
        return Codec.getLongBE(buffer, offset + EXCHANGE_TIMESTAMP_OFFSET);
    }

    /**
     * "Y" = Opening Trade, "N" = Not Opening Trade.
     *
     * @return the value, or null when the protocol declares none for {@link #openingTradeRaw()}
     */
    public OpeningTrade openingTrade() {
        return OpeningTrade.get(openingTradeRaw());
    }

    /**
     * "Y" = Opening Trade, "N" = Not Opening Trade.
     *
     * @return the value as it was sent
     */
    public char openingTradeRaw() {
        return (char) (buffer.getByte(offset + OPENING_TRADE_OFFSET) & 0xFF);
    }

    /**
     * "Y" = CCP Session Trade, "N" = Not CCP Session Trade.
     *
     * @return the value, or null when the protocol declares none for {@link #ccpSessionTradeRaw()}
     */
    public CcpSessionTrade ccpSessionTrade() {
        return CcpSessionTrade.get(ccpSessionTradeRaw());
    }

    /**
     * "Y" = CCP Session Trade, "N" = Not CCP Session Trade.
     *
     * @return the value as it was sent
     */
    public char ccpSessionTradeRaw() {
        return (char) (buffer.getByte(offset + CCP_SESSION_TRADE_OFFSET) & 0xFF);
    }

    /**
     * To indicate which trades are MOC or LOC trades. "Y" = MOC or LOC trade, "N" = Not MOC or LOC trade.
     *
     * @return the value, or null when the protocol declares none for {@link #mocTradeMarkerRaw()}
     */
    public MocTradeMarker mocTradeMarker() {
        return MocTradeMarker.get(mocTradeMarkerRaw());
    }

    /**
     * To indicate which trades are MOC or LOC trades. "Y" = MOC or LOC trade, "N" = Not MOC or LOC trade.
     *
     * @return the value as it was sent
     */
    public char mocTradeMarkerRaw() {
        return (char) (buffer.getByte(offset + MOC_TRADE_MARKER_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", executedQuantity=").append(executedQuantity());
        builder.append(", symbol=").append(symbol());
        builder.append(", executionPrice=").append(executionPrice());
        builder.append(", matchNumber=").append(matchNumber());
        builder.append(", firmId=").append(firmId());
        builder.append(", contraFirmId=").append(contraFirmId());
        builder.append(", settlementTerm=").append(settlementTerm());
        TradeAttribute tradeAttribute = tradeAttribute();
        if (tradeAttribute == null) {
            builder.append(", tradeAttribute=").append(tradeAttributeRaw());
        }
        else {
            builder.append(", tradeAttribute=").append(tradeAttribute.name());
        }
        CrossType crossType = crossType();
        if (crossType == null) {
            builder.append(", crossType=").append(crossTypeRaw());
        }
        else {
            builder.append(", crossType=").append(crossType.name());
        }
        OddLotFlag oddLotFlag = oddLotFlag();
        if (oddLotFlag == null) {
            builder.append(", oddLotFlag=").append(oddLotFlagRaw());
        }
        else {
            builder.append(", oddLotFlag=").append(oddLotFlag.name());
        }
        SetsTheLastPrice setsTheLastPrice = setsTheLastPrice();
        if (setsTheLastPrice == null) {
            builder.append(", setsTheLastPrice=").append(setsTheLastPriceRaw());
        }
        else {
            builder.append(", setsTheLastPrice=").append(setsTheLastPrice.name());
        }
        builder.append(", exchangeTimestamp=").append(Long.toUnsignedString(exchangeTimestamp()));
        OpeningTrade openingTrade = openingTrade();
        if (openingTrade == null) {
            builder.append(", openingTrade=").append(openingTradeRaw());
        }
        else {
            builder.append(", openingTrade=").append(openingTrade.name());
        }
        CcpSessionTrade ccpSessionTrade = ccpSessionTrade();
        if (ccpSessionTrade == null) {
            builder.append(", ccpSessionTrade=").append(ccpSessionTradeRaw());
        }
        else {
            builder.append(", ccpSessionTrade=").append(ccpSessionTrade.name());
        }
        MocTradeMarker mocTradeMarker = mocTradeMarker();
        if (mocTradeMarker == null) {
            builder.append(", mocTradeMarker=").append(mocTradeMarkerRaw());
        }
        else {
            builder.append(", mocTradeMarker=").append(mocTradeMarker.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
