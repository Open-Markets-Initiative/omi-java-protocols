package omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.messages.application;

import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.enums.AuctionType;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.enums.ExchangeCode;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.enums.FlatPricing;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.enums.PriceScaleCode;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.enums.SecurityType;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.enums.SystemCode;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.enums.TradingAction;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.Codec;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.Flyweight;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.Message;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.TextView;

/**
 * Represents the ImbalanceMessage message from the DepthOfBook protocol.
 *
 * <p>
 * Sent in response to orders submitted during pending auctions, at the conclusion of the Opening, Market Order and Closing Auctions, and for Halt Auctions. Total and market imbalance volumes are negative for a sell imbalance.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ImbalanceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Imbalance Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 72;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 0;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 4;

    /**
     * Where {@link #matchQuantity()} starts, from the message's start.
     */
    public static final int MATCH_QUANTITY_OFFSET = 8;

    /**
     * Where {@link #totalImbalance()} starts, from the message's start.
     */
    public static final int TOTAL_IMBALANCE_OFFSET = 12;

    /**
     * Where {@link #marketImbalance()} starts, from the message's start.
     */
    public static final int MARKET_IMBALANCE_OFFSET = 16;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 20;

    /**
     * Where {@link #priceScaleCode()} starts, from the message's start.
     */
    public static final int PRICE_SCALE_CODE_OFFSET = 24;

    /**
     * Where {@link #exchangeCode()} starts, from the message's start.
     */
    public static final int EXCHANGE_CODE_OFFSET = 25;

    /**
     * Where {@link #systemCode()} starts, from the message's start.
     */
    public static final int SYSTEM_CODE_OFFSET = 26;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 27;

    /**
     * Where {@link #flatPricing()} starts, from the message's start.
     */
    public static final int FLAT_PRICING_OFFSET = 28;

    /**
     * Where {@link #tradingAction()} starts, from the message's start.
     */
    public static final int TRADING_ACTION_OFFSET = 29;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 30;

    /**
     * Where {@link #quoteCondition()} starts, from the message's start.
     */
    public static final int QUOTE_CONDITION_OFFSET = 31;

    /**
     * Where {@link #nyseBondSymbol()} starts, from the message's start.
     */
    public static final int NYSE_BOND_SYMBOL_OFFSET = 32;

    /**
     * Where {@link #cusipIsin()} starts, from the message's start.
     */
    public static final int CUSIP_ISIN_OFFSET = 54;

    /**
     * Where {@link #auctionTime()} starts, from the message's start.
     */
    public static final int AUCTION_TIME_OFFSET = 68;

    private final TextView nyseBondSymbolView = new TextView(22, (byte) '\u0000', false, true);

    private final TextView cusipIsinView = new TextView(14, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ImbalanceMessage() {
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
     * The indicative match volume.
     *
     * @return the value
     */
    public long matchQuantity() {
        return Codec.getIntBE(buffer, offset + MATCH_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The total imbalance volume.
     *
     * @return the value
     */
    public long totalImbalance() {
        return Codec.getIntBE(buffer, offset + TOTAL_IMBALANCE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The market imbalance volume.
     *
     * @return the value
     */
    public long marketImbalance() {
        return Codec.getIntBE(buffer, offset + MARKET_IMBALANCE_OFFSET) & 0xFFFFFFFFL;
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
     * Which auction this imbalance is for.
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * Which auction this imbalance is for.
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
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
     * Reserved for future use.
     *
     * @return the value
     */
    public short quoteCondition() {
        return (short) (buffer.getByte(offset + QUOTE_CONDITION_OFFSET) & 0xFF);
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
     * Projected auction time, formatted hhmm.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long auctionTime() {
        return Codec.getClock(buffer, offset + AUCTION_TIME_OFFSET, 4, "hhii");
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("time=").append(time());
        builder.append(", sequenceNumber=").append(sequenceNumber());
        builder.append(", matchQuantity=").append(matchQuantity());
        builder.append(", totalImbalance=").append(totalImbalance());
        builder.append(", marketImbalance=").append(marketImbalance());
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
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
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
        builder.append(", quoteCondition=").append(quoteCondition());
        builder.append(", nyseBondSymbol=").append(nyseBondSymbol());
        builder.append(", cusipIsin=").append(cusipIsin());
        builder.append(", auctionTime=");
        Codec.appendText(builder, buffer, offset + AUCTION_TIME_OFFSET, 4);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
