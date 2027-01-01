package omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.messages.application;

import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.Codec;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.Message;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.TextView;

/**
 * Represents the LimitSettingsResponseMessage message from the RiskControl protocol.
 *
 * <p>
 * Indicates that the Limit settings for a given PRM Account and Currency have been updated
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LimitSettingsResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Limit Settings Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 109;

    /**
     * Where {@link #userRefNum()} starts, from the message's start.
     */
    public static final int USER_REF_NUM_OFFSET = 0;

    /**
     * Where {@link #prmAccount()} starts, from the message's start.
     */
    public static final int PRM_ACCOUNT_OFFSET = 4;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 10;

    /**
     * Where {@link #maxQuantity()} starts, from the message's start.
     */
    public static final int MAX_QUANTITY_OFFSET = 13;

    /**
     * Where {@link #maxValue()} starts, from the message's start.
     */
    public static final int MAX_VALUE_OFFSET = 21;

    /**
     * The decimal places of {@link #maxValue()}: its raw integer is the value times ten to this power.
     */
    public static final int MAX_VALUE_DECIMALS = 4;

    /**
     * Where {@link #unused()} starts, from the message's start.
     */
    public static final int UNUSED_OFFSET = 29;

    /**
     * Where {@link #totalRiskValue()} starts, from the message's start.
     */
    public static final int TOTAL_RISK_VALUE_OFFSET = 37;

    /**
     * The decimal places of {@link #totalRiskValue()}: its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_RISK_VALUE_DECIMALS = 4;

    /**
     * Where {@link #tradeBuyValue()} starts, from the message's start.
     */
    public static final int TRADE_BUY_VALUE_OFFSET = 45;

    /**
     * The decimal places of {@link #tradeBuyValue()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_BUY_VALUE_DECIMALS = 4;

    /**
     * Where {@link #tradeSellValue()} starts, from the message's start.
     */
    public static final int TRADE_SELL_VALUE_OFFSET = 53;

    /**
     * The decimal places of {@link #tradeSellValue()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_SELL_VALUE_DECIMALS = 4;

    /**
     * Where {@link #tradeNetValue()} starts, from the message's start.
     */
    public static final int TRADE_NET_VALUE_OFFSET = 61;

    /**
     * The decimal places of {@link #tradeNetValue()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_NET_VALUE_DECIMALS = 4;

    /**
     * Where {@link #openOrderBuyValue()} starts, from the message's start.
     */
    public static final int OPEN_ORDER_BUY_VALUE_OFFSET = 69;

    /**
     * The decimal places of {@link #openOrderBuyValue()}: its raw integer is the value times ten to this power.
     */
    public static final int OPEN_ORDER_BUY_VALUE_DECIMALS = 4;

    /**
     * Where {@link #openOrderSellValue()} starts, from the message's start.
     */
    public static final int OPEN_ORDER_SELL_VALUE_OFFSET = 77;

    /**
     * The decimal places of {@link #openOrderSellValue()}: its raw integer is the value times ten to this power.
     */
    public static final int OPEN_ORDER_SELL_VALUE_DECIMALS = 4;

    /**
     * Where {@link #openOrderNetValue()} starts, from the message's start.
     */
    public static final int OPEN_ORDER_NET_VALUE_OFFSET = 85;

    /**
     * The decimal places of {@link #openOrderNetValue()}: its raw integer is the value times ten to this power.
     */
    public static final int OPEN_ORDER_NET_VALUE_DECIMALS = 4;

    /**
     * Where {@link #maxQuantityAuction()} starts, from the message's start.
     */
    public static final int MAX_QUANTITY_AUCTION_OFFSET = 93;

    /**
     * Where {@link #maxValueAuction()} starts, from the message's start.
     */
    public static final int MAX_VALUE_AUCTION_OFFSET = 101;

    /**
     * The decimal places of {@link #maxValueAuction()}: its raw integer is the value times ten to this power.
     */
    public static final int MAX_VALUE_AUCTION_DECIMALS = 4;

    private final TextView prmAccountView = new TextView(6, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LimitSettingsResponseMessage() {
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
     * A unique sequential number starting from 1 at start of day
     *
     * @return the value
     */
    public long userRefNum() {
        return Codec.getIntBE(buffer, offset + USER_REF_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * PRM Account in which the settings apply
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView prmAccount() {
        return prmAccountView.wrap(buffer, offset + PRM_ACCOUNT_OFFSET);
    }

    /**
     * PRM Account in which the settings apply
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long prmAccountRaw() {
        return Codec.getUnsigned6BE(buffer, offset + PRM_ACCOUNT_OFFSET);
    }

    /**
     * Currency in which the settings apply
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Currency in which the settings apply
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Maximum number of shares allowed on a per order basis, previous value kept if -1
     *
     * @return the value
     */
    public long maxQuantity() {
        return Codec.getLongBE(buffer, offset + MAX_QUANTITY_OFFSET);
    }

    /**
     * Maximum order value (price * quantity) allowed on a per order basis, previous value kept if -1
     *
     * @return the raw integer, the value times ten to the power of MAX_VALUE_DECIMALS
     */
    public long maxValue() {
        return Codec.getLongBE(buffer, offset + MAX_VALUE_OFFSET);
    }

    /**
     * Field reserved for future use
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long unused() {
        return Codec.getLongBE(buffer, offset + UNUSED_OFFSET);
    }

    /**
     * Total risk value (open orders plus trades), previous value kept if -1
     *
     * @return the raw integer, the value times ten to the power of TOTAL_RISK_VALUE_DECIMALS
     */
    public long totalRiskValue() {
        return Codec.getLongBE(buffer, offset + TOTAL_RISK_VALUE_OFFSET);
    }

    /**
     * Trades buy value, previous value kept if -1
     *
     * @return the raw integer, the value times ten to the power of TRADE_BUY_VALUE_DECIMALS
     */
    public long tradeBuyValue() {
        return Codec.getLongBE(buffer, offset + TRADE_BUY_VALUE_OFFSET);
    }

    /**
     * Trades sell value, previous value kept if -1
     *
     * @return the raw integer, the value times ten to the power of TRADE_SELL_VALUE_DECIMALS
     */
    public long tradeSellValue() {
        return Codec.getLongBE(buffer, offset + TRADE_SELL_VALUE_OFFSET);
    }

    /**
     * Trades net value, previous value kept if -1
     *
     * @return the raw integer, the value times ten to the power of TRADE_NET_VALUE_DECIMALS
     */
    public long tradeNetValue() {
        return Codec.getLongBE(buffer, offset + TRADE_NET_VALUE_OFFSET);
    }

    /**
     * Open orders buy value, previous value kept if -1
     *
     * @return the raw integer, the value times ten to the power of OPEN_ORDER_BUY_VALUE_DECIMALS
     */
    public long openOrderBuyValue() {
        return Codec.getLongBE(buffer, offset + OPEN_ORDER_BUY_VALUE_OFFSET);
    }

    /**
     * Open orders sell value, previous value kept if -1
     *
     * @return the raw integer, the value times ten to the power of OPEN_ORDER_SELL_VALUE_DECIMALS
     */
    public long openOrderSellValue() {
        return Codec.getLongBE(buffer, offset + OPEN_ORDER_SELL_VALUE_OFFSET);
    }

    /**
     * Open orders net value, previous value kept if -1
     *
     * @return the raw integer, the value times ten to the power of OPEN_ORDER_NET_VALUE_DECIMALS
     */
    public long openOrderNetValue() {
        return Codec.getLongBE(buffer, offset + OPEN_ORDER_NET_VALUE_OFFSET);
    }

    /**
     * Maximum number of shares allowed on a per order basis specific to auctions, previous value kept if -1
     *
     * @return the value
     */
    public long maxQuantityAuction() {
        return Codec.getLongBE(buffer, offset + MAX_QUANTITY_AUCTION_OFFSET);
    }

    /**
     * Maximum order value (price * quantity) allowed on a per order basis specific to auctions, previous value kept if -1
     *
     * @return the raw integer, the value times ten to the power of MAX_VALUE_AUCTION_DECIMALS
     */
    public long maxValueAuction() {
        return Codec.getLongBE(buffer, offset + MAX_VALUE_AUCTION_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("userRefNum=").append(userRefNum());
        builder.append(", prmAccount=").append(prmAccount());
        builder.append(", currency=").append(currency());
        builder.append(", maxQuantity=").append(maxQuantity());
        builder.append(", maxValue=").append(maxValue());
        builder.append(", unused=").append(Long.toUnsignedString(unused()));
        builder.append(", totalRiskValue=").append(totalRiskValue());
        builder.append(", tradeBuyValue=").append(tradeBuyValue());
        builder.append(", tradeSellValue=").append(tradeSellValue());
        builder.append(", tradeNetValue=").append(tradeNetValue());
        builder.append(", openOrderBuyValue=").append(openOrderBuyValue());
        builder.append(", openOrderSellValue=").append(openOrderSellValue());
        builder.append(", openOrderNetValue=").append(openOrderNetValue());
        builder.append(", maxQuantityAuction=").append(maxQuantityAuction());
        builder.append(", maxValueAuction=").append(maxValueAuction());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
