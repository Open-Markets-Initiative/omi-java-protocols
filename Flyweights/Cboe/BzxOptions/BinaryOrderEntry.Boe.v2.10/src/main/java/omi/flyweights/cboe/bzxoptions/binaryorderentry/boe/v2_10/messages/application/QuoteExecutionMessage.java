package omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.messages.application;

import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.enums.BaseLiquidityIndicator;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.enums.Side;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.enums.SubLiquidityIndicator;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.types.Codec;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.types.Flyweight;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.types.Message;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.types.TextView;

/**
 * Represents the QuoteExecutionMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * A Quote Execution message is used to indicate an execution has occurred on a resting quote.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteExecutionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Execution Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 78;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #quoteUpdateId()} starts, from the message's start.
     */
    public static final int QUOTE_UPDATE_ID_OFFSET = 8;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 24;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 32;

    /**
     * Where {@link #symbolShort()} starts, from the message's start.
     */
    public static final int SYMBOL_SHORT_OFFSET = 40;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 46;

    /**
     * Where {@link #lastShares()} starts, from the message's start.
     */
    public static final int LAST_SHARES_OFFSET = 50;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 54;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 4;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 62;

    /**
     * Where {@link #contraTrader()} starts, from the message's start.
     */
    public static final int CONTRA_TRADER_OFFSET = 66;

    /**
     * Where {@link #contraCapacity()} starts, from the message's start.
     */
    public static final int CONTRA_CAPACITY_OFFSET = 70;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 71;

    /**
     * Where {@link #baseLiquidityIndicator()} starts, from the message's start.
     */
    public static final int BASE_LIQUIDITY_INDICATOR_OFFSET = 72;

    /**
     * Where {@link #subLiquidityIndicator()} starts, from the message's start.
     */
    public static final int SUB_LIQUIDITY_INDICATOR_OFFSET = 73;

    /**
     * Where {@link #feeCode()} starts, from the message's start.
     */
    public static final int FEE_CODE_OFFSET = 74;

    /**
     * Where {@link #marketingFeeCode()} starts, from the message's start.
     */
    public static final int MARKETING_FEE_CODE_OFFSET = 76;

    private final TextView quoteUpdateIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView symbolShortView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView contraTraderView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView feeCodeView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView marketingFeeCodeView = new TextView(2, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteExecutionMessage() {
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
     * The time the event occurred in the Cboe Matching Engine (not the time the message was sent).
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * ID chosen by the client. Characters in the ASCII range 33-126 are allowed, except for comma, semicolon, and pipe.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteUpdateId() {
        return quoteUpdateIdView.wrap(buffer, offset + QUOTE_UPDATE_ID_OFFSET);
    }

    /**
     * Order identifier supplied by Cboe. This Identifier corresponds to the identifiers used in Cboe market data products
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Execution ID. Unique across all matching units on a given day. Corresponds to ExecID (17) in Cboe FIX.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * Cboe native identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolShort() {
        return symbolShortView.wrap(buffer, offset + SYMBOL_SHORT_OFFSET);
    }

    /**
     * Cboe native identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolShortRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_SHORT_OFFSET);
    }

    /**
     * Clearing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * Clearing Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingFirmRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_FIRM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Last Shares
     *
     * @return the value
     */
    public long lastShares() {
        return Codec.getIntLE(buffer, offset + LAST_SHARES_OFFSET) & 0xFFFFFFFFL;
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
     * Leaves Qty
     *
     * @return the value
     */
    public long leavesQty() {
        return Codec.getIntLE(buffer, offset + LEAVES_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Displays the EFID (ClearingFirm) of the contra side firm.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contraTrader() {
        return contraTraderView.wrap(buffer, offset + CONTRA_TRADER_OFFSET);
    }

    /**
     * Displays the EFID (ClearingFirm) of the contra side firm.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long contraTraderRaw() {
        return (Codec.getIntBE(buffer, offset + CONTRA_TRADER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Contra Capacity
     *
     * @return the character
     */
    public char contraCapacity() {
        return (char) (buffer.getByte(offset + CONTRA_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Corresponds to Side (54) in Cboe FIX.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Corresponds to Side (54) in Cboe FIX.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Base Liquidity Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #baseLiquidityIndicatorRaw()}
     */
    public BaseLiquidityIndicator baseLiquidityIndicator() {
        return BaseLiquidityIndicator.get(baseLiquidityIndicatorRaw());
    }

    /**
     * Base Liquidity Indicator
     *
     * @return the value as it was sent
     */
    public char baseLiquidityIndicatorRaw() {
        return (char) (buffer.getByte(offset + BASE_LIQUIDITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Sub Liquidity Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #subLiquidityIndicatorRaw()}
     */
    public SubLiquidityIndicator subLiquidityIndicator() {
        return SubLiquidityIndicator.get(subLiquidityIndicatorRaw());
    }

    /**
     * Sub Liquidity Indicator
     *
     * @return the value as it was sent
     */
    public char subLiquidityIndicatorRaw() {
        return (char) (buffer.getByte(offset + SUB_LIQUIDITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Corresponds to FeeCode (9882) in Cboe FIX.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView feeCode() {
        return feeCodeView.wrap(buffer, offset + FEE_CODE_OFFSET);
    }

    /**
     * Corresponds to FeeCode (9882) in Cboe FIX.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long feeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + FEE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Corresponds to MarketingFeeCode (5937) in Cboe FIX.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketingFeeCode() {
        return marketingFeeCodeView.wrap(buffer, offset + MARKETING_FEE_CODE_OFFSET);
    }

    /**
     * Corresponds to MarketingFeeCode (5937) in Cboe FIX.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketingFeeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + MARKETING_FEE_CODE_OFFSET) & 0xFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", quoteUpdateId=").append(quoteUpdateId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", execId=").append(Long.toUnsignedString(execId()));
        builder.append(", symbolShort=").append(symbolShort());
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", lastShares=").append(lastShares());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", contraTrader=").append(contraTrader());
        builder.append(", contraCapacity=").append(contraCapacity());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        BaseLiquidityIndicator baseLiquidityIndicator = baseLiquidityIndicator();
        if (baseLiquidityIndicator == null) {
            builder.append(", baseLiquidityIndicator=").append(baseLiquidityIndicatorRaw());
        }
        else {
            builder.append(", baseLiquidityIndicator=").append(baseLiquidityIndicator.name());
        }
        SubLiquidityIndicator subLiquidityIndicator = subLiquidityIndicator();
        if (subLiquidityIndicator == null) {
            builder.append(", subLiquidityIndicator=").append(subLiquidityIndicatorRaw());
        }
        else {
            builder.append(", subLiquidityIndicator=").append(subLiquidityIndicator.name());
        }
        builder.append(", feeCode=").append(feeCode());
        builder.append(", marketingFeeCode=").append(marketingFeeCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
