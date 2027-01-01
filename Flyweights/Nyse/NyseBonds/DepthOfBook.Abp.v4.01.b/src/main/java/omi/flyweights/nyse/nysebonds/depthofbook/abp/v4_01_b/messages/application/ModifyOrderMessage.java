package omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.messages.application;

import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.enums.BuySellIndicator;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.enums.ExchangeCode;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.enums.FlatPricing;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.enums.OrderType;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.enums.PriceScaleCode;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.enums.SecurityType;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.enums.SystemCode;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.enums.TradingAction;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.Codec;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.Flyweight;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.Message;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.TextView;

/**
 * Represents the ModifyOrderMessage message from the DepthOfBook protocol.
 *
 * <p>
 * Sent when an order in a Nyse Bonds book is modified: its price or size changes, it is partially filled, or it is routed away with shares remaining. The Order Reference Number refers to the original Add Order.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ModifyOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Modify Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 76;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 0;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 4;

    /**
     * Where {@link #orderReferenceNumber()} starts, from the message's start.
     */
    public static final int ORDER_REFERENCE_NUMBER_OFFSET = 8;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 12;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 16;

    /**
     * Where {@link #priceScaleCode()} starts, from the message's start.
     */
    public static final int PRICE_SCALE_CODE_OFFSET = 20;

    /**
     * Where {@link #exchangeCode()} starts, from the message's start.
     */
    public static final int EXCHANGE_CODE_OFFSET = 21;

    /**
     * Where {@link #systemCode()} starts, from the message's start.
     */
    public static final int SYSTEM_CODE_OFFSET = 22;

    /**
     * Where {@link #buySellIndicator()} starts, from the message's start.
     */
    public static final int BUY_SELL_INDICATOR_OFFSET = 23;

    /**
     * Where {@link #flatPricing()} starts, from the message's start.
     */
    public static final int FLAT_PRICING_OFFSET = 24;

    /**
     * Where {@link #tradingAction()} starts, from the message's start.
     */
    public static final int TRADING_ACTION_OFFSET = 25;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 26;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 27;

    /**
     * Where {@link #nyseBondSymbol()} starts, from the message's start.
     */
    public static final int NYSE_BOND_SYMBOL_OFFSET = 28;

    /**
     * Where {@link #cusipIsin()} starts, from the message's start.
     */
    public static final int CUSIP_ISIN_OFFSET = 50;

    /**
     * Where {@link #quoteId()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OFFSET = 64;

    /**
     * Where {@link #paddingAscii()} starts, from the message's start.
     */
    public static final int PADDING_ASCII_OFFSET = 69;

    /**
     * Where {@link #minimumQuantity()} starts, from the message's start.
     */
    public static final int MINIMUM_QUANTITY_OFFSET = 72;

    private final TextView nyseBondSymbolView = new TextView(22, (byte) '\u0000', false, true);

    private final TextView cusipIsinView = new TextView(14, (byte) '\u0000', false, true);

    private final TextView quoteIdView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView paddingAsciiView = new TextView(3, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ModifyOrderMessage() {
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
     * Message creation timestamp in milliseconds since midnight.
     *
     * @return the value
     */
    public long time() {
        return Codec.getIntBE(buffer, offset + TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Message sequence number, 1 to 2147483647.
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntBE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique reference number per order book (system code) assigned to this order.
     *
     * @return the value
     */
    public long orderReferenceNumber() {
        return Codec.getIntBE(buffer, offset + ORDER_REFERENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The size of the order.
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntBE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The limit price of the bond order. See Bond Price Types.
     *
     * @return the value
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The power of ten dividing the price fields in this message.
     *
     * @return the value, or null when the protocol declares none for {@link #priceScaleCodeRaw()}
     */
    public PriceScaleCode priceScaleCode() {
        return PriceScaleCode.get(priceScaleCodeRaw());
    }

    /**
     * The power of ten dividing the price fields in this message.
     *
     * @return the value as it was sent
     */
    public char priceScaleCodeRaw() {
        return (char) (buffer.getByte(offset + PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Whether this is a Nyse listed bond.
     *
     * @return the value, or null when the protocol declares none for {@link #exchangeCodeRaw()}
     */
    public ExchangeCode exchangeCode() {
        return ExchangeCode.get(exchangeCodeRaw());
    }

    /**
     * Whether this is a Nyse listed bond.
     *
     * @return the value as it was sent
     */
    public char exchangeCodeRaw() {
        return (char) (buffer.getByte(offset + EXCHANGE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Which order book this order belongs to.
     *
     * @return the value, or null when the protocol declares none for {@link #systemCodeRaw()}
     */
    public SystemCode systemCode() {
        return SystemCode.get(systemCodeRaw());
    }

    /**
     * Which order book this order belongs to.
     *
     * @return the value as it was sent
     */
    public char systemCodeRaw() {
        return (char) (buffer.getByte(offset + SYSTEM_CODE_OFFSET) & 0xFF);
    }

    /**
     * Whether this is a buy or a sell order.
     *
     * @return the value, or null when the protocol declares none for {@link #buySellIndicatorRaw()}
     */
    public BuySellIndicator buySellIndicator() {
        return BuySellIndicator.get(buySellIndicatorRaw());
    }

    /**
     * Whether this is a buy or a sell order.
     *
     * @return the value as it was sent
     */
    public char buySellIndicatorRaw() {
        return (char) (buffer.getByte(offset + BUY_SELL_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Whether flat pricing or interest pricing is in effect.
     *
     * @return the value, or null when the protocol declares none for {@link #flatPricingRaw()}
     */
    public FlatPricing flatPricing() {
        return FlatPricing.get(flatPricingRaw());
    }

    /**
     * Whether flat pricing or interest pricing is in effect.
     *
     * @return the value as it was sent
     */
    public char flatPricingRaw() {
        return (char) (buffer.getByte(offset + FLAT_PRICING_OFFSET) & 0xFF);
    }

    /**
     * The current state of trading for this bond.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingActionRaw()}
     */
    public TradingAction tradingAction() {
        return TradingAction.get(tradingActionRaw());
    }

    /**
     * The current state of trading for this bond.
     *
     * @return the value as it was sent
     */
    public short tradingActionRaw() {
        return (short) (buffer.getByte(offset + TRADING_ACTION_OFFSET) & 0xFF);
    }

    /**
     * The type of bond. Additional types will be supported in future releases.
     *
     * @return the value, or null when the protocol declares none for {@link #securityTypeRaw()}
     */
    public SecurityType securityType() {
        return SecurityType.get(securityTypeRaw());
    }

    /**
     * The type of bond. Additional types will be supported in future releases.
     *
     * @return the value as it was sent
     */
    public short securityTypeRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Whether the order is All or None, Minimum Quantity, or unspecified.
     *
     * @return the value, or null when the protocol declares none for {@link #orderTypeRaw()}
     */
    public OrderType orderType() {
        return OrderType.get(orderTypeRaw());
    }

    /**
     * Whether the order is All or None, Minimum Quantity, or unspecified.
     *
     * @return the value as it was sent
     */
    public short orderTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * A Nyse Bonds specific identity for this bond.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nyseBondSymbol() {
        return nyseBondSymbolView.wrap(buffer, offset + NYSE_BOND_SYMBOL_OFFSET);
    }

    /**
     * Cusip or Isin for the bond. Null unless the client requested the data and holds a licence.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cusipIsin() {
        return cusipIsinView.wrap(buffer, offset + CUSIP_ISIN_OFFSET);
    }

    /**
     * 'A' plus the Mmid when attributed, otherwise 'ARCAX'.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteId() {
        return quoteIdView.wrap(buffer, offset + QUOTE_ID_OFFSET);
    }

    /**
     * 'A' plus the Mmid when attributed, otherwise 'ARCAX'.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long quoteIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + QUOTE_ID_OFFSET);
    }

    /**
     * Not used.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView paddingAscii() {
        return paddingAsciiView.wrap(buffer, offset + PADDING_ASCII_OFFSET);
    }

    /**
     * Not used.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long paddingAsciiRaw() {
        return Codec.getUnsigned3BE(buffer, offset + PADDING_ASCII_OFFSET);
    }

    /**
     * For an All or None order the size of the order, for a Minimum Quantity order the minimum size of the order, and 0 for other order types.
     *
     * @return the value
     */
    public long minimumQuantity() {
        return Codec.getIntBE(buffer, offset + MINIMUM_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("time=").append(time());
        builder.append(", sequenceNumber=").append(sequenceNumber());
        builder.append(", orderReferenceNumber=").append(orderReferenceNumber());
        builder.append(", quantity=").append(quantity());
        builder.append(", price=").append(price());
        PriceScaleCode priceScaleCode = priceScaleCode();
        if (priceScaleCode == null) {
            builder.append(", priceScaleCode=").append(priceScaleCodeRaw());
        }
        else {
            builder.append(", priceScaleCode=").append(priceScaleCode.name());
        }
        ExchangeCode exchangeCode = exchangeCode();
        if (exchangeCode == null) {
            builder.append(", exchangeCode=").append(exchangeCodeRaw());
        }
        else {
            builder.append(", exchangeCode=").append(exchangeCode.name());
        }
        SystemCode systemCode = systemCode();
        if (systemCode == null) {
            builder.append(", systemCode=").append(systemCodeRaw());
        }
        else {
            builder.append(", systemCode=").append(systemCode.name());
        }
        BuySellIndicator buySellIndicator = buySellIndicator();
        if (buySellIndicator == null) {
            builder.append(", buySellIndicator=").append(buySellIndicatorRaw());
        }
        else {
            builder.append(", buySellIndicator=").append(buySellIndicator.name());
        }
        FlatPricing flatPricing = flatPricing();
        if (flatPricing == null) {
            builder.append(", flatPricing=").append(flatPricingRaw());
        }
        else {
            builder.append(", flatPricing=").append(flatPricing.name());
        }
        TradingAction tradingAction = tradingAction();
        if (tradingAction == null) {
            builder.append(", tradingAction=").append(tradingActionRaw());
        }
        else {
            builder.append(", tradingAction=").append(tradingAction.name());
        }
        SecurityType securityType = securityType();
        if (securityType == null) {
            builder.append(", securityType=").append(securityTypeRaw());
        }
        else {
            builder.append(", securityType=").append(securityType.name());
        }
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        builder.append(", nyseBondSymbol=").append(nyseBondSymbol());
        builder.append(", cusipIsin=").append(cusipIsin());
        builder.append(", quoteId=").append(quoteId());
        builder.append(", paddingAscii=").append(paddingAscii());
        builder.append(", minimumQuantity=").append(minimumQuantity());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
