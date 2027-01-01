package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_0.messages.application;

import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_0.enums.MultilegReportingType;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_0.enums.Side;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_0.types.Codec;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_0.types.Flyweight;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_0.types.Message;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_0.types.TextView;

/**
 * Represents the VarianceRestatement message from the BinaryOrderEntry protocol.
 *
 * <p>
 * A Variance Restatement is sent post-settlement time for each VA and VAO execution during the associated business day to communicate updated Price, Size and Symbol associated with the cleared execution
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class VarianceRestatement extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Variance Restatement";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 108;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 8;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 28;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 32;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 40;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 41;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 49;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 57;

    /**
     * Where {@link #lastShares()} starts, from the message's start.
     */
    public static final int LAST_SHARES_OFFSET = 61;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 65;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 4;

    /**
     * Where {@link #feeCode()} starts, from the message's start.
     */
    public static final int FEE_CODE_OFFSET = 73;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 75;

    /**
     * Where {@link #clearingPrice()} starts, from the message's start.
     */
    public static final int CLEARING_PRICE_OFFSET = 79;

    /**
     * The decimal places of {@link #clearingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CLEARING_PRICE_DECIMALS = 4;

    /**
     * Where {@link #clearingSize()} starts, from the message's start.
     */
    public static final int CLEARING_SIZE_OFFSET = 87;

    /**
     * Where {@link #clearingSymbol()} starts, from the message's start.
     */
    public static final int CLEARING_SYMBOL_OFFSET = 91;

    /**
     * Where {@link #multilegReportingType()} starts, from the message's start.
     */
    public static final int MULTILEG_REPORTING_TYPE_OFFSET = 99;

    /**
     * Where {@link #secondaryExecId()} starts, from the message's start.
     */
    public static final int SECONDARY_EXEC_ID_OFFSET = 100;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView feeCodeView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView clearingSymbolView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public VarianceRestatement() {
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
     * The time the event occurred in the CFE Matching Engine (not the time the message was sent)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Unique Id chosen by the client
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * EFID that will clear the trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * EFID that will clear the trade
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
     * Sent to the OCC in the Trade Id field
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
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
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Limit price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Simple Instruments can be specified by providing the mapped symbol format in the Symbol field or by providing the product name (e
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Simple Instruments can be specified by providing the mapped symbol format in the Symbol field or by providing the product name (e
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
     * used to specify the expiration date of the symbol within the specified product class
     *
     * @return the value
     */
    public long maturityDate() {
        return Codec.getIntLE(buffer, offset + MATURITY_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Executed contracts quantity
     *
     * @return the value
     */
    public long lastShares() {
        return Codec.getIntLE(buffer, offset + LAST_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price of this fill
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * Indicates fee associated with an execution
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView feeCode() {
        return feeCodeView.wrap(buffer, offset + FEE_CODE_OFFSET);
    }

    /**
     * Indicates fee associated with an execution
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
     * Business date of the execution
     *
     * @return the value
     */
    public long tradeDate() {
        return Codec.getIntLE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price as sent to clearing after applying post-close conversions to the original LastPx value
     *
     * @return the raw integer, the value times ten to the power of CLEARING_PRICE_DECIMALS
     */
    public long clearingPrice() {
        return Codec.getLongLE(buffer, offset + CLEARING_PRICE_OFFSET);
    }

    /**
     * Size to clear with OCC
     *
     * @return the value
     */
    public long clearingSize() {
        return Codec.getIntLE(buffer, offset + CLEARING_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol as sent to clearing; after applying post-close conversions to the original Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingSymbol() {
        return clearingSymbolView.wrap(buffer, offset + CLEARING_SYMBOL_OFFSET);
    }

    /**
     * Symbol as sent to clearing; after applying post-close conversions to the original Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingSymbolRaw() {
        return Codec.getLongBE(buffer, offset + CLEARING_SYMBOL_OFFSET);
    }

    /**
     * Present on Order Execution and TAS Restatement messages representing either Spread orders or Simple orders that are part Spread execution
     *
     * @return the value, or null when the protocol declares none for {@link #multilegReportingTypeRaw()}
     */
    public MultilegReportingType multilegReportingType() {
        return MultilegReportingType.get(multilegReportingTypeRaw());
    }

    /**
     * Present on Order Execution and TAS Restatement messages representing either Spread orders or Simple orders that are part Spread execution
     *
     * @return the value as it was sent
     */
    public char multilegReportingTypeRaw() {
        return (char) (buffer.getByte(offset + MULTILEG_REPORTING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether an execution is a spread or a simple instrument execution that is part of a spread trade
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long secondaryExecId() {
        return Codec.getLongLE(buffer, offset + SECONDARY_EXEC_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", execId=").append(Long.toUnsignedString(execId()));
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", price=").append(price());
        builder.append(", symbol=").append(symbol());
        builder.append(", maturityDate=").append(maturityDate());
        builder.append(", lastShares=").append(lastShares());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", feeCode=").append(feeCode());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", clearingPrice=").append(clearingPrice());
        builder.append(", clearingSize=").append(clearingSize());
        builder.append(", clearingSymbol=").append(clearingSymbol());
        MultilegReportingType multilegReportingType = multilegReportingType();
        if (multilegReportingType == null) {
            builder.append(", multilegReportingType=").append(multilegReportingTypeRaw());
        }
        else {
            builder.append(", multilegReportingType=").append(multilegReportingType.name());
        }
        builder.append(", secondaryExecId=").append(Long.toUnsignedString(secondaryExecId()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
