package omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.messages.application;

import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.enums.BaseLiquidityIndicator;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.enums.Capacity;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.enums.CashMargin;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.enums.MarginTransactionType;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.enums.NoTradeFeat;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.enums.OrdType;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.enums.OrderClassification;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.enums.PostingInstruction;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.enums.Side;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.enums.TimeInForce;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.types.Codec;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.types.Flyweight;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.types.Message;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.types.TextView;

/**
 * Represents the OrderAcknowledgementJpEquitiesV message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Order Acknowledgement messages are sent in response to a New Order message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderAcknowledgementJpEquitiesV extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Acknowledgement Jp Equities V";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 104;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 8;

    /**
     * Where {@link #tradingFirm()} starts, from the message's start.
     */
    public static final int TRADING_FIRM_OFFSET = 18;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 22;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 42;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 50;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 54;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 55;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 63;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 64;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 65;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 73;

    /**
     * Where {@link #expireTime()} starts, from the message's start.
     */
    public static final int EXPIRE_TIME_OFFSET = 74;

    /**
     * Where {@link #cashMargin()} starts, from the message's start.
     */
    public static final int CASH_MARGIN_OFFSET = 82;

    /**
     * Where {@link #riskGroupId()} starts, from the message's start.
     */
    public static final int RISK_GROUP_ID_OFFSET = 83;

    /**
     * Where {@link #noTradeFeat()} starts, from the message's start.
     */
    public static final int NO_TRADE_FEAT_OFFSET = 85;

    /**
     * Where {@link #noTradeKey()} starts, from the message's start.
     */
    public static final int NO_TRADE_KEY_OFFSET = 86;

    /**
     * Where {@link #postingInstruction()} starts, from the message's start.
     */
    public static final int POSTING_INSTRUCTION_OFFSET = 96;

    /**
     * Where {@link #orderClassification()} starts, from the message's start.
     */
    public static final int ORDER_CLASSIFICATION_OFFSET = 97;

    /**
     * Where {@link #marginTransactionType()} starts, from the message's start.
     */
    public static final int MARGIN_TRANSACTION_TYPE_OFFSET = 98;

    /**
     * Where {@link #baseLiquidityIndicator()} starts, from the message's start.
     */
    public static final int BASE_LIQUIDITY_INDICATOR_OFFSET = 99;

    /**
     * Where {@link #companyId()} starts, from the message's start.
     */
    public static final int COMPANY_ID_OFFSET = 100;

    private final TextView accountView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView tradingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView noTradeKeyView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView companyIdView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderAcknowledgementJpEquitiesV() {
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
     * The time the event occurred in the Matching Engine (not the time the message was sent)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Used by a trading participant to provide a broker cross reference
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * The four-character identifier of the trading firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingFirm() {
        return tradingFirmView.wrap(buffer, offset + TRADING_FIRM_OFFSET);
    }

    /**
     * The four-character identifier of the trading firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingFirmRaw() {
        return (Codec.getIntBE(buffer, offset + TRADING_FIRM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Unique Id chosen by the participant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Order identifier supplied by Cboe Japan
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Order quantity. System limit is 999,999,999
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order type
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * Order type
     *
     * @return the value as it was sent
     */
    public char ordTypeRaw() {
        return (char) (buffer.getByte(offset + ORD_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Price must be an applicable minimum trading increment
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * The capacity for the order. Required on all orders
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * The capacity for the order. Required on all orders
     *
     * @return the value as it was sent
     */
    public char capacityRaw() {
        return (char) (buffer.getByte(offset + CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Side of the order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the order
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Instrument symbol (QUICK symbology)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Instrument symbol (QUICK symbology)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Time in force
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * Time in force
     *
     * @return the value as it was sent
     */
    public char timeInForceRaw() {
        return (char) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * Required for GTD order (TimeInForce = 6), ExpireTime specifies the date-time (in UTC) when the order expires
     *
     * @return nanoseconds since the Unix epoch
     */
    public long expireTime() {
        return Codec.getLongLE(buffer, offset + EXPIRE_TIME_OFFSET);
    }

    /**
     * Indicates the type of cash or margin order
     *
     * @return the value, or null when the protocol declares none for {@link #cashMarginRaw()}
     */
    public CashMargin cashMargin() {
        return CashMargin.get(cashMarginRaw());
    }

    /**
     * Indicates the type of cash or margin order
     *
     * @return the value as it was sent
     */
    public char cashMarginRaw() {
        return (char) (buffer.getByte(offset + CASH_MARGIN_OFFSET) & 0xFF);
    }

    /**
     * Used to group orders for use in order purges where multiple orders can be cancelled by specifying a list of RiskGroupIDs
     *
     * @return the value
     */
    public int riskGroupId() {
        return Codec.getShortLE(buffer, offset + RISK_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Ignored if NoTradeKey is not set. Declares the handling of self-trading
     *
     * @return the value, or null when the protocol declares none for {@link #noTradeFeatRaw()}
     */
    public NoTradeFeat noTradeFeat() {
        return NoTradeFeat.get(noTradeFeatRaw());
    }

    /**
     * Ignored if NoTradeKey is not set. Declares the handling of self-trading
     *
     * @return the value as it was sent
     */
    public char noTradeFeatRaw() {
        return (char) (buffer.getByte(offset + NO_TRADE_FEAT_OFFSET) & 0xFF);
    }

    /**
     * Interactions of orders from the same participant with the same NoTradeKey value will be managed by the newer order's NoTradeFeat instruction
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView noTradeKey() {
        return noTradeKeyView.wrap(buffer, offset + NO_TRADE_KEY_OFFSET);
    }

    /**
     * Posting instruction
     *
     * @return the value, or null when the protocol declares none for {@link #postingInstructionRaw()}
     */
    public PostingInstruction postingInstruction() {
        return PostingInstruction.get(postingInstructionRaw());
    }

    /**
     * Posting instruction
     *
     * @return the value as it was sent
     */
    public char postingInstructionRaw() {
        return (char) (buffer.getByte(offset + POSTING_INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * Specify the order classification
     *
     * @return the value, or null when the protocol declares none for {@link #orderClassificationRaw()}
     */
    public OrderClassification orderClassification() {
        return OrderClassification.get(orderClassificationRaw());
    }

    /**
     * Specify the order classification
     *
     * @return the value as it was sent
     */
    public char orderClassificationRaw() {
        return (char) (buffer.getByte(offset + ORDER_CLASSIFICATION_OFFSET) & 0xFF);
    }

    /**
     * Specifies if a margin order is a Negotiable or a Standardized
     *
     * @return the value, or null when the protocol declares none for {@link #marginTransactionTypeRaw()}
     */
    public MarginTransactionType marginTransactionType() {
        return MarginTransactionType.get(marginTransactionTypeRaw());
    }

    /**
     * Specifies if a margin order is a Negotiable or a Standardized
     *
     * @return the value as it was sent
     */
    public char marginTransactionTypeRaw() {
        return (char) (buffer.getByte(offset + MARGIN_TRANSACTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether the trade added or removed liquidity
     *
     * @return the value, or null when the protocol declares none for {@link #baseLiquidityIndicatorRaw()}
     */
    public BaseLiquidityIndicator baseLiquidityIndicator() {
        return BaseLiquidityIndicator.get(baseLiquidityIndicatorRaw());
    }

    /**
     * Indicates whether the trade added or removed liquidity
     *
     * @return the value as it was sent
     */
    public char baseLiquidityIndicatorRaw() {
        return (char) (buffer.getByte(offset + BASE_LIQUIDITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Up to 4 alphanumeric characters to identify the order entry firm. This field is not validated
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView companyId() {
        return companyIdView.wrap(buffer, offset + COMPANY_ID_OFFSET);
    }

    /**
     * Up to 4 alphanumeric characters to identify the order entry firm. This field is not validated
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long companyIdRaw() {
        return (Codec.getIntBE(buffer, offset + COMPANY_ID_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", account=").append(account());
        builder.append(", tradingFirm=").append(tradingFirm());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", orderQty=").append(orderQty());
        OrdType ordType = ordType();
        if (ordType == null) {
            builder.append(", ordType=").append(ordTypeRaw());
        }
        else {
            builder.append(", ordType=").append(ordType.name());
        }
        builder.append(", price=").append(price());
        Capacity capacity = capacity();
        if (capacity == null) {
            builder.append(", capacity=").append(capacityRaw());
        }
        else {
            builder.append(", capacity=").append(capacity.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", symbol=").append(symbol());
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        builder.append(", expireTime=").append(expireTime());
        CashMargin cashMargin = cashMargin();
        if (cashMargin == null) {
            builder.append(", cashMargin=").append(cashMarginRaw());
        }
        else {
            builder.append(", cashMargin=").append(cashMargin.name());
        }
        builder.append(", riskGroupId=").append(riskGroupId());
        NoTradeFeat noTradeFeat = noTradeFeat();
        if (noTradeFeat == null) {
            builder.append(", noTradeFeat=").append(noTradeFeatRaw());
        }
        else {
            builder.append(", noTradeFeat=").append(noTradeFeat.name());
        }
        builder.append(", noTradeKey=").append(noTradeKey());
        PostingInstruction postingInstruction = postingInstruction();
        if (postingInstruction == null) {
            builder.append(", postingInstruction=").append(postingInstructionRaw());
        }
        else {
            builder.append(", postingInstruction=").append(postingInstruction.name());
        }
        OrderClassification orderClassification = orderClassification();
        if (orderClassification == null) {
            builder.append(", orderClassification=").append(orderClassificationRaw());
        }
        else {
            builder.append(", orderClassification=").append(orderClassification.name());
        }
        MarginTransactionType marginTransactionType = marginTransactionType();
        if (marginTransactionType == null) {
            builder.append(", marginTransactionType=").append(marginTransactionTypeRaw());
        }
        else {
            builder.append(", marginTransactionType=").append(marginTransactionType.name());
        }
        BaseLiquidityIndicator baseLiquidityIndicator = baseLiquidityIndicator();
        if (baseLiquidityIndicator == null) {
            builder.append(", baseLiquidityIndicator=").append(baseLiquidityIndicatorRaw());
        }
        else {
            builder.append(", baseLiquidityIndicator=").append(baseLiquidityIndicator.name());
        }
        builder.append(", companyId=").append(companyId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
