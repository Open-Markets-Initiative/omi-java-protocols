package omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3.messages.application;

import omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3.enums.BboWeightingIndicator;
import omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3.enums.BuySell;
import omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3.enums.Capacity;
import omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3.enums.ClearingCode;
import omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3.enums.IsoFlag;
import omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3.enums.LiquidityCode;
import omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3.enums.ReferencePriceType;
import omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3.types.Codec;
import omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3.types.Message;
import omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3.types.TextView;

/**
 * Represents the PreviousExecutionBrokenMessage message from the Drop protocol.
 *
 * <p>
 * Previous execution broken.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PreviousExecutionBrokenMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Previous Execution Broken Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 121;

    /**
     * Where {@link #source()} starts, from the message's start.
     */
    public static final int SOURCE_OFFSET = 1;

    /**
     * Where {@link #orderToken()} starts, from the message's start.
     */
    public static final int ORDER_TOKEN_OFFSET = 8;

    /**
     * Where {@link #replacedToken()} starts, from the message's start.
     */
    public static final int REPLACED_TOKEN_OFFSET = 24;

    /**
     * Where {@link #buySell()} starts, from the message's start.
     */
    public static final int BUY_SELL_OFFSET = 35;

    /**
     * Where {@link #shares()} starts, from the message's start.
     */
    public static final int SHARES_OFFSET = 37;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 44;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 53;

    /**
     * Where {@link #firm()} starts, from the message's start.
     */
    public static final int FIRM_OFFSET = 65;

    /**
     * Where {@link #reference()} starts, from the message's start.
     */
    public static final int REFERENCE_OFFSET = 70;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 83;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 96;

    /**
     * Where {@link #liquidityCode()} starts, from the message's start.
     */
    public static final int LIQUIDITY_CODE_OFFSET = 98;

    /**
     * Where {@link #clearingCode()} starts, from the message's start.
     */
    public static final int CLEARING_CODE_OFFSET = 100;

    /**
     * Where {@link #isoFlag()} starts, from the message's start.
     */
    public static final int ISO_FLAG_OFFSET = 102;

    /**
     * Where {@link #display()} starts, from the message's start.
     */
    public static final int DISPLAY_OFFSET = 104;

    /**
     * Where {@link #bboWeightingIndicator()} starts, from the message's start.
     */
    public static final int BBO_WEIGHTING_INDICATOR_OFFSET = 106;

    /**
     * Where {@link #referencePrice()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_OFFSET = 108;

    /**
     * Where {@link #referencePriceType()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_TYPE_OFFSET = 120;

    private final TextView sourceView = new TextView(6, (byte) ' ', false, true);

    private final TextView orderTokenView = new TextView(15, (byte) ' ', false, true);

    private final TextView replacedTokenView = new TextView(10, (byte) ' ', false, true);

    private final TextView stockView = new TextView(8, (byte) ' ', false, true);

    private final TextView priceView = new TextView(11, (byte) ' ', true, true);

    private final TextView firmView = new TextView(4, (byte) ' ', false, true);

    private final TextView referencePriceView = new TextView(11, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PreviousExecutionBrokenMessage() {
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
     * The source of the order. Typically the account of the OUCH port used to enter the order, but can also have the special value "$PHON " for orders received via the phone desk.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView source() {
        return sourceView.wrap(buffer, offset + SOURCE_OFFSET);
    }

    /**
     * The source of the order. Typically the account of the OUCH port used to enter the order, but can also have the special value "$PHON " for orders received via the phone desk.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sourceRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SOURCE_OFFSET);
    }

    /**
     * The free form Token field as specified by the order entry firm when the order was entered, defined as user(4)+comma(1)+token(10).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderToken() {
        return orderTokenView.wrap(buffer, offset + ORDER_TOKEN_OFFSET);
    }

    /**
     * The free form Token field as specified by the order entry firm when the order was entered. Only used on a replaced message.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView replacedToken() {
        return replacedTokenView.wrap(buffer, offset + REPLACED_TOKEN_OFFSET);
    }

    /**
     * The side of the trade executed.
     *
     * @return the value, or null when the protocol declares none for {@link #buySellRaw()}
     */
    public BuySell buySell() {
        return BuySell.get(buySellRaw());
    }

    /**
     * The side of the trade executed.
     *
     * @return the value as it was sent
     */
    public char buySellRaw() {
        return (char) (buffer.getByte(offset + BUY_SELL_OFFSET) & 0xFF);
    }

    /**
     * For a new order accept, the total number of shares entered; for a cancel, the incremental number of shares canceled; for an execution, the incremental number of shares executed in this trade; for a broken execution, the number of shares in the previously transmitted execution.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long shares() {
        return Codec.getDigits(buffer, offset + SHARES_OFFSET, 6);
    }

    /**
     * The stock symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stock() {
        return stockView.wrap(buffer, offset + STOCK_OFFSET);
    }

    /**
     * The stock symbol.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long stockRaw() {
        return Codec.getLongBE(buffer, offset + STOCK_OFFSET);
    }

    /**
     * For a new order accepted, the limit price of the order; for an execution, the execution price; for a cancel, the limit price of the open order.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView price() {
        return priceView.wrap(buffer, offset + PRICE_OFFSET);
    }

    /**
     * The order entry firm.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firm() {
        return firmView.wrap(buffer, offset + FIRM_OFFSET);
    }

    /**
     * The order entry firm.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmRaw() {
        return (Codec.getIntBE(buffer, offset + FIRM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * The order unique reference number assigned by Nasdaq to this order.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long reference() {
        return Codec.getDigits(buffer, offset + REFERENCE_OFFSET, 12);
    }

    /**
     * The match number assigned by Nasdaq to this trade. Each match consists of an execution between a buy order and a sell order.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long matchNumber() {
        return Codec.getDigits(buffer, offset + MATCH_NUMBER_OFFSET, 12);
    }

    /**
     * The capacity as specified by the order entry firm.
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * The capacity as specified by the order entry firm.
     *
     * @return the value as it was sent
     */
    public char capacityRaw() {
        return (char) (buffer.getByte(offset + CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * For execution messages, the liquidity code value.
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityCodeRaw()}
     */
    public LiquidityCode liquidityCode() {
        return LiquidityCode.get(liquidityCodeRaw());
    }

    /**
     * For execution messages, the liquidity code value.
     *
     * @return the value as it was sent
     */
    public char liquidityCodeRaw() {
        return (char) (buffer.getByte(offset + LIQUIDITY_CODE_OFFSET) & 0xFF);
    }

    /**
     * The clearing path this trade will take.
     *
     * @return the value, or null when the protocol declares none for {@link #clearingCodeRaw()}
     */
    public ClearingCode clearingCode() {
        return ClearingCode.get(clearingCodeRaw());
    }

    /**
     * The clearing path this trade will take.
     *
     * @return the value as it was sent
     */
    public char clearingCodeRaw() {
        return (char) (buffer.getByte(offset + CLEARING_CODE_OFFSET) & 0xFF);
    }

    /**
     * Intermarket sweep order flag.
     *
     * @return the value, or null when the protocol declares none for {@link #isoFlagRaw()}
     */
    public IsoFlag isoFlag() {
        return IsoFlag.get(isoFlagRaw());
    }

    /**
     * Intermarket sweep order flag.
     *
     * @return the value as it was sent
     */
    public char isoFlagRaw() {
        return (char) (buffer.getByte(offset + ISO_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Accepted order display indicator.
     *
     * @return the character
     */
    public char display() {
        return (char) (buffer.getByte(offset + DISPLAY_OFFSET) & 0xFF);
    }

    /**
     * BBO weighting indicator.
     *
     * @return the value, or null when the protocol declares none for {@link #bboWeightingIndicatorRaw()}
     */
    public BboWeightingIndicator bboWeightingIndicator() {
        return BboWeightingIndicator.get(bboWeightingIndicatorRaw());
    }

    /**
     * BBO weighting indicator.
     *
     * @return the value as it was sent
     */
    public char bboWeightingIndicatorRaw() {
        return (char) (buffer.getByte(offset + BBO_WEIGHTING_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * The reference price associated with the execution (may be 0 if not applicable).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView referencePrice() {
        return referencePriceView.wrap(buffer, offset + REFERENCE_PRICE_OFFSET);
    }

    /**
     * The type of the reference price.
     *
     * @return the value, or null when the protocol declares none for {@link #referencePriceTypeRaw()}
     */
    public ReferencePriceType referencePriceType() {
        return ReferencePriceType.get(referencePriceTypeRaw());
    }

    /**
     * The type of the reference price.
     *
     * @return the value as it was sent
     */
    public char referencePriceTypeRaw() {
        return (char) (buffer.getByte(offset + REFERENCE_PRICE_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("source=").append(source());
        builder.append(", orderToken=").append(orderToken());
        builder.append(", replacedToken=").append(replacedToken());
        BuySell buySell = buySell();
        if (buySell == null) {
            builder.append(", buySell=").append(buySellRaw());
        }
        else {
            builder.append(", buySell=").append(buySell.name());
        }
        builder.append(", shares=");
        Codec.appendText(builder, buffer, offset + SHARES_OFFSET, 6);
        builder.append(", stock=").append(stock());
        builder.append(", price=").append(price());
        builder.append(", firm=").append(firm());
        builder.append(", reference=");
        Codec.appendText(builder, buffer, offset + REFERENCE_OFFSET, 12);
        builder.append(", matchNumber=");
        Codec.appendText(builder, buffer, offset + MATCH_NUMBER_OFFSET, 12);
        Capacity capacity = capacity();
        if (capacity == null) {
            builder.append(", capacity=").append(capacityRaw());
        }
        else {
            builder.append(", capacity=").append(capacity.name());
        }
        LiquidityCode liquidityCode = liquidityCode();
        if (liquidityCode == null) {
            builder.append(", liquidityCode=").append(liquidityCodeRaw());
        }
        else {
            builder.append(", liquidityCode=").append(liquidityCode.name());
        }
        ClearingCode clearingCode = clearingCode();
        if (clearingCode == null) {
            builder.append(", clearingCode=").append(clearingCodeRaw());
        }
        else {
            builder.append(", clearingCode=").append(clearingCode.name());
        }
        IsoFlag isoFlag = isoFlag();
        if (isoFlag == null) {
            builder.append(", isoFlag=").append(isoFlagRaw());
        }
        else {
            builder.append(", isoFlag=").append(isoFlag.name());
        }
        builder.append(", display=").append(display());
        BboWeightingIndicator bboWeightingIndicator = bboWeightingIndicator();
        if (bboWeightingIndicator == null) {
            builder.append(", bboWeightingIndicator=").append(bboWeightingIndicatorRaw());
        }
        else {
            builder.append(", bboWeightingIndicator=").append(bboWeightingIndicator.name());
        }
        builder.append(", referencePrice=").append(referencePrice());
        ReferencePriceType referencePriceType = referencePriceType();
        if (referencePriceType == null) {
            builder.append(", referencePriceType=").append(referencePriceTypeRaw());
        }
        else {
            builder.append(", referencePriceType=").append(referencePriceType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
