package omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_018.messages.application;

import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_018.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_018.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_018.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_018.types.Message;

/**
 * Represents the SecuritiesProgramTradingInformationOfTotalAggregatedMessage message from the SecuritiesA protocol.
 *
 * <p>
 * Program Trading Information of Total Aggregated Information (IFMSSTD0010). Market-wide arbitrage / non-arbitrage remaining and traded quantities, plus ask/bid trust and principal trading volumes and values.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecuritiesProgramTradingInformationOfTotalAggregatedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Securities Program Trading Information Of Total Aggregated Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 377;

    /**
     * Where {@link #sellSideArbitrageTradingRemainingQuantity()} starts, from the message's start.
     */
    public static final int SELL_SIDE_ARBITRAGE_TRADING_REMAINING_QUANTITY_OFFSET = 0;

    /**
     * Where {@link #buySideArbitrageTradingRemainingQuantity()} starts, from the message's start.
     */
    public static final int BUY_SIDE_ARBITRAGE_TRADING_REMAINING_QUANTITY_OFFSET = 15;

    /**
     * Where {@link #sellSideNonArbitrageRemainingQuantity()} starts, from the message's start.
     */
    public static final int SELL_SIDE_NON_ARBITRAGE_REMAINING_QUANTITY_OFFSET = 30;

    /**
     * Where {@link #buySideNonArbitrageRemainingQuantity()} starts, from the message's start.
     */
    public static final int BUY_SIDE_NON_ARBITRAGE_REMAINING_QUANTITY_OFFSET = 45;

    /**
     * Where {@link #sellSideArbitrageQuantity()} starts, from the message's start.
     */
    public static final int SELL_SIDE_ARBITRAGE_QUANTITY_OFFSET = 60;

    /**
     * Where {@link #buySideArbitrageQuantity()} starts, from the message's start.
     */
    public static final int BUY_SIDE_ARBITRAGE_QUANTITY_OFFSET = 75;

    /**
     * Where {@link #sellSideNonArbitrageQuantity()} starts, from the message's start.
     */
    public static final int SELL_SIDE_NON_ARBITRAGE_QUANTITY_OFFSET = 90;

    /**
     * Where {@link #buySideNonArbitrageQuantity()} starts, from the message's start.
     */
    public static final int BUY_SIDE_NON_ARBITRAGE_QUANTITY_OFFSET = 105;

    /**
     * Where {@link #arbitrageAskTrustTradingVolume()} starts, from the message's start.
     */
    public static final int ARBITRAGE_ASK_TRUST_TRADING_VOLUME_OFFSET = 120;

    /**
     * Where {@link #arbitrageAskPrincipalTradingVolume()} starts, from the message's start.
     */
    public static final int ARBITRAGE_ASK_PRINCIPAL_TRADING_VOLUME_OFFSET = 130;

    /**
     * Where {@link #arbitrageBidTrustTradingVolume()} starts, from the message's start.
     */
    public static final int ARBITRAGE_BID_TRUST_TRADING_VOLUME_OFFSET = 140;

    /**
     * Where {@link #arbitrageBidPrincipalTradingVolume()} starts, from the message's start.
     */
    public static final int ARBITRAGE_BID_PRINCIPAL_TRADING_VOLUME_OFFSET = 150;

    /**
     * Where {@link #nonArbitrageAskTrustTradingVolume()} starts, from the message's start.
     */
    public static final int NON_ARBITRAGE_ASK_TRUST_TRADING_VOLUME_OFFSET = 160;

    /**
     * Where {@link #nonArbitrageAskPrincipalTradingVolume()} starts, from the message's start.
     */
    public static final int NON_ARBITRAGE_ASK_PRINCIPAL_TRADING_VOLUME_OFFSET = 170;

    /**
     * Where {@link #nonArbitrageBidTrustTradingVolume()} starts, from the message's start.
     */
    public static final int NON_ARBITRAGE_BID_TRUST_TRADING_VOLUME_OFFSET = 180;

    /**
     * Where {@link #nonArbitrageBidPrincipalTradingVolume()} starts, from the message's start.
     */
    public static final int NON_ARBITRAGE_BID_PRINCIPAL_TRADING_VOLUME_OFFSET = 190;

    /**
     * Where {@link #arbitrageAskTrustTradingValue()} starts, from the message's start.
     */
    public static final int ARBITRAGE_ASK_TRUST_TRADING_VALUE_OFFSET = 200;

    /**
     * The decimal places of {@link #arbitrageAskTrustTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ARBITRAGE_ASK_TRUST_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #arbitrageAskPrincipalTradingValue()} starts, from the message's start.
     */
    public static final int ARBITRAGE_ASK_PRINCIPAL_TRADING_VALUE_OFFSET = 222;

    /**
     * The decimal places of {@link #arbitrageAskPrincipalTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ARBITRAGE_ASK_PRINCIPAL_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #arbitrageBidTrustTradingValue()} starts, from the message's start.
     */
    public static final int ARBITRAGE_BID_TRUST_TRADING_VALUE_OFFSET = 244;

    /**
     * The decimal places of {@link #arbitrageBidTrustTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ARBITRAGE_BID_TRUST_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #arbitrageBidPrincipalTradingValue()} starts, from the message's start.
     */
    public static final int ARBITRAGE_BID_PRINCIPAL_TRADING_VALUE_OFFSET = 266;

    /**
     * The decimal places of {@link #arbitrageBidPrincipalTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ARBITRAGE_BID_PRINCIPAL_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #nonArbitrageAskTrustTradingValue()} starts, from the message's start.
     */
    public static final int NON_ARBITRAGE_ASK_TRUST_TRADING_VALUE_OFFSET = 288;

    /**
     * The decimal places of {@link #nonArbitrageAskTrustTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int NON_ARBITRAGE_ASK_TRUST_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #nonArbitrageAskPrincipalTradingValue()} starts, from the message's start.
     */
    public static final int NON_ARBITRAGE_ASK_PRINCIPAL_TRADING_VALUE_OFFSET = 310;

    /**
     * The decimal places of {@link #nonArbitrageAskPrincipalTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int NON_ARBITRAGE_ASK_PRINCIPAL_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #nonArbitrageBidTrustTradingValue()} starts, from the message's start.
     */
    public static final int NON_ARBITRAGE_BID_TRUST_TRADING_VALUE_OFFSET = 332;

    /**
     * The decimal places of {@link #nonArbitrageBidTrustTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int NON_ARBITRAGE_BID_TRUST_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #nonArbitrageBidPrincipalTradingValue()} starts, from the message's start.
     */
    public static final int NON_ARBITRAGE_BID_PRINCIPAL_TRADING_VALUE_OFFSET = 354;

    /**
     * The decimal places of {@link #nonArbitrageBidPrincipalTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int NON_ARBITRAGE_BID_PRINCIPAL_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 376;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecuritiesProgramTradingInformationOfTotalAggregatedMessage() {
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
     * Sell-side Arbitrage Trading Remaining Quantity.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long sellSideArbitrageTradingRemainingQuantity() {
        return Codec.getDigits(buffer, offset + SELL_SIDE_ARBITRAGE_TRADING_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Buy-side Arbitrage Trading Remaining Quantity.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long buySideArbitrageTradingRemainingQuantity() {
        return Codec.getDigits(buffer, offset + BUY_SIDE_ARBITRAGE_TRADING_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Sell-side Non-arbitrage Remaining Quantity.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long sellSideNonArbitrageRemainingQuantity() {
        return Codec.getDigits(buffer, offset + SELL_SIDE_NON_ARBITRAGE_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Buy-side Non-arbitrage Remaining Quantity.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long buySideNonArbitrageRemainingQuantity() {
        return Codec.getDigits(buffer, offset + BUY_SIDE_NON_ARBITRAGE_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Sell-side Arbitrage Quantity.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long sellSideArbitrageQuantity() {
        return Codec.getDigits(buffer, offset + SELL_SIDE_ARBITRAGE_QUANTITY_OFFSET, 15);
    }

    /**
     * Buy-side Arbitrage Quantity.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long buySideArbitrageQuantity() {
        return Codec.getDigits(buffer, offset + BUY_SIDE_ARBITRAGE_QUANTITY_OFFSET, 15);
    }

    /**
     * Sell-side Non-arbitrage Quantity.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long sellSideNonArbitrageQuantity() {
        return Codec.getDigits(buffer, offset + SELL_SIDE_NON_ARBITRAGE_QUANTITY_OFFSET, 15);
    }

    /**
     * Buy-side Non-arbitrage Quantity.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long buySideNonArbitrageQuantity() {
        return Codec.getDigits(buffer, offset + BUY_SIDE_NON_ARBITRAGE_QUANTITY_OFFSET, 15);
    }

    /**
     * Arbitrage Ask Trust Trading Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long arbitrageAskTrustTradingVolume() {
        return Codec.getDigits(buffer, offset + ARBITRAGE_ASK_TRUST_TRADING_VOLUME_OFFSET, 10);
    }

    /**
     * Arbitrage Ask Principal Trading Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long arbitrageAskPrincipalTradingVolume() {
        return Codec.getDigits(buffer, offset + ARBITRAGE_ASK_PRINCIPAL_TRADING_VOLUME_OFFSET, 10);
    }

    /**
     * Arbitrage Bid Trust Trading Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long arbitrageBidTrustTradingVolume() {
        return Codec.getDigits(buffer, offset + ARBITRAGE_BID_TRUST_TRADING_VOLUME_OFFSET, 10);
    }

    /**
     * Arbitrage Bid Principal Trading Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long arbitrageBidPrincipalTradingVolume() {
        return Codec.getDigits(buffer, offset + ARBITRAGE_BID_PRINCIPAL_TRADING_VOLUME_OFFSET, 10);
    }

    /**
     * Non-Arbitrage Ask Trust Trading Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long nonArbitrageAskTrustTradingVolume() {
        return Codec.getDigits(buffer, offset + NON_ARBITRAGE_ASK_TRUST_TRADING_VOLUME_OFFSET, 10);
    }

    /**
     * Non-Arbitrage Ask Principal Trading Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long nonArbitrageAskPrincipalTradingVolume() {
        return Codec.getDigits(buffer, offset + NON_ARBITRAGE_ASK_PRINCIPAL_TRADING_VOLUME_OFFSET, 10);
    }

    /**
     * Non-Arbitrage Bid Trust Trading Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long nonArbitrageBidTrustTradingVolume() {
        return Codec.getDigits(buffer, offset + NON_ARBITRAGE_BID_TRUST_TRADING_VOLUME_OFFSET, 10);
    }

    /**
     * Non-Arbitrage Bid Principal Trading Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long nonArbitrageBidPrincipalTradingVolume() {
        return Codec.getDigits(buffer, offset + NON_ARBITRAGE_BID_PRINCIPAL_TRADING_VOLUME_OFFSET, 10);
    }

    /**
     * Arbitrage Ask Trust Trading Value.
     *
     * @return the raw integer, the value times ten to the power of ARBITRAGE_ASK_TRUST_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long arbitrageAskTrustTradingValue() {
        return Codec.getTextDecimal(buffer, offset + ARBITRAGE_ASK_TRUST_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * Arbitrage Ask Principal Trading Value.
     *
     * @return the raw integer, the value times ten to the power of ARBITRAGE_ASK_PRINCIPAL_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long arbitrageAskPrincipalTradingValue() {
        return Codec.getTextDecimal(buffer, offset + ARBITRAGE_ASK_PRINCIPAL_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * Arbitrage Bid Trust Trading Value.
     *
     * @return the raw integer, the value times ten to the power of ARBITRAGE_BID_TRUST_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long arbitrageBidTrustTradingValue() {
        return Codec.getTextDecimal(buffer, offset + ARBITRAGE_BID_TRUST_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * Arbitrage Bid Principal Trading Value.
     *
     * @return the raw integer, the value times ten to the power of ARBITRAGE_BID_PRINCIPAL_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long arbitrageBidPrincipalTradingValue() {
        return Codec.getTextDecimal(buffer, offset + ARBITRAGE_BID_PRINCIPAL_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * Non-Arbitrage Ask Trust Trading Value.
     *
     * @return the raw integer, the value times ten to the power of NON_ARBITRAGE_ASK_TRUST_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long nonArbitrageAskTrustTradingValue() {
        return Codec.getTextDecimal(buffer, offset + NON_ARBITRAGE_ASK_TRUST_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * Non-Arbitrage Ask Principal Trading Value.
     *
     * @return the raw integer, the value times ten to the power of NON_ARBITRAGE_ASK_PRINCIPAL_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long nonArbitrageAskPrincipalTradingValue() {
        return Codec.getTextDecimal(buffer, offset + NON_ARBITRAGE_ASK_PRINCIPAL_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * Non-Arbitrage Bid Trust Trading Value.
     *
     * @return the raw integer, the value times ten to the power of NON_ARBITRAGE_BID_TRUST_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long nonArbitrageBidTrustTradingValue() {
        return Codec.getTextDecimal(buffer, offset + NON_ARBITRAGE_BID_TRUST_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * Non-Arbitrage Bid Principal Trading Value.
     *
     * @return the raw integer, the value times ten to the power of NON_ARBITRAGE_BID_PRINCIPAL_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long nonArbitrageBidPrincipalTradingValue() {
        return Codec.getTextDecimal(buffer, offset + NON_ARBITRAGE_BID_PRINCIPAL_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sellSideArbitrageTradingRemainingQuantity=");
        Codec.appendText(builder, buffer, offset + SELL_SIDE_ARBITRAGE_TRADING_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", buySideArbitrageTradingRemainingQuantity=");
        Codec.appendText(builder, buffer, offset + BUY_SIDE_ARBITRAGE_TRADING_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", sellSideNonArbitrageRemainingQuantity=");
        Codec.appendText(builder, buffer, offset + SELL_SIDE_NON_ARBITRAGE_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", buySideNonArbitrageRemainingQuantity=");
        Codec.appendText(builder, buffer, offset + BUY_SIDE_NON_ARBITRAGE_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", sellSideArbitrageQuantity=");
        Codec.appendText(builder, buffer, offset + SELL_SIDE_ARBITRAGE_QUANTITY_OFFSET, 15);
        builder.append(", buySideArbitrageQuantity=");
        Codec.appendText(builder, buffer, offset + BUY_SIDE_ARBITRAGE_QUANTITY_OFFSET, 15);
        builder.append(", sellSideNonArbitrageQuantity=");
        Codec.appendText(builder, buffer, offset + SELL_SIDE_NON_ARBITRAGE_QUANTITY_OFFSET, 15);
        builder.append(", buySideNonArbitrageQuantity=");
        Codec.appendText(builder, buffer, offset + BUY_SIDE_NON_ARBITRAGE_QUANTITY_OFFSET, 15);
        builder.append(", arbitrageAskTrustTradingVolume=");
        Codec.appendText(builder, buffer, offset + ARBITRAGE_ASK_TRUST_TRADING_VOLUME_OFFSET, 10);
        builder.append(", arbitrageAskPrincipalTradingVolume=");
        Codec.appendText(builder, buffer, offset + ARBITRAGE_ASK_PRINCIPAL_TRADING_VOLUME_OFFSET, 10);
        builder.append(", arbitrageBidTrustTradingVolume=");
        Codec.appendText(builder, buffer, offset + ARBITRAGE_BID_TRUST_TRADING_VOLUME_OFFSET, 10);
        builder.append(", arbitrageBidPrincipalTradingVolume=");
        Codec.appendText(builder, buffer, offset + ARBITRAGE_BID_PRINCIPAL_TRADING_VOLUME_OFFSET, 10);
        builder.append(", nonArbitrageAskTrustTradingVolume=");
        Codec.appendText(builder, buffer, offset + NON_ARBITRAGE_ASK_TRUST_TRADING_VOLUME_OFFSET, 10);
        builder.append(", nonArbitrageAskPrincipalTradingVolume=");
        Codec.appendText(builder, buffer, offset + NON_ARBITRAGE_ASK_PRINCIPAL_TRADING_VOLUME_OFFSET, 10);
        builder.append(", nonArbitrageBidTrustTradingVolume=");
        Codec.appendText(builder, buffer, offset + NON_ARBITRAGE_BID_TRUST_TRADING_VOLUME_OFFSET, 10);
        builder.append(", nonArbitrageBidPrincipalTradingVolume=");
        Codec.appendText(builder, buffer, offset + NON_ARBITRAGE_BID_PRINCIPAL_TRADING_VOLUME_OFFSET, 10);
        builder.append(", arbitrageAskTrustTradingValue=");
        Codec.appendText(builder, buffer, offset + ARBITRAGE_ASK_TRUST_TRADING_VALUE_OFFSET, 22);
        builder.append(", arbitrageAskPrincipalTradingValue=");
        Codec.appendText(builder, buffer, offset + ARBITRAGE_ASK_PRINCIPAL_TRADING_VALUE_OFFSET, 22);
        builder.append(", arbitrageBidTrustTradingValue=");
        Codec.appendText(builder, buffer, offset + ARBITRAGE_BID_TRUST_TRADING_VALUE_OFFSET, 22);
        builder.append(", arbitrageBidPrincipalTradingValue=");
        Codec.appendText(builder, buffer, offset + ARBITRAGE_BID_PRINCIPAL_TRADING_VALUE_OFFSET, 22);
        builder.append(", nonArbitrageAskTrustTradingValue=");
        Codec.appendText(builder, buffer, offset + NON_ARBITRAGE_ASK_TRUST_TRADING_VALUE_OFFSET, 22);
        builder.append(", nonArbitrageAskPrincipalTradingValue=");
        Codec.appendText(builder, buffer, offset + NON_ARBITRAGE_ASK_PRINCIPAL_TRADING_VALUE_OFFSET, 22);
        builder.append(", nonArbitrageBidTrustTradingValue=");
        Codec.appendText(builder, buffer, offset + NON_ARBITRAGE_BID_TRUST_TRADING_VALUE_OFFSET, 22);
        builder.append(", nonArbitrageBidPrincipalTradingValue=");
        Codec.appendText(builder, buffer, offset + NON_ARBITRAGE_BID_PRINCIPAL_TRADING_VALUE_OFFSET, 22);
        EndKeyword endKeyword = endKeyword();
        if (endKeyword == null) {
            builder.append(", endKeyword=").append(endKeywordRaw());
        }
        else {
            builder.append(", endKeyword=").append(endKeyword.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
