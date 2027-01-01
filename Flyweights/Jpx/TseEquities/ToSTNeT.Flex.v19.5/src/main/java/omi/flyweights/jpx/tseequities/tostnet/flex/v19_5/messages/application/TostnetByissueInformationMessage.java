package omi.flyweights.jpx.tseequities.tostnet.flex.v19_5.messages.application;

import omi.flyweights.jpx.tseequities.tostnet.flex.v19_5.enums.LotSizeUnitFlag;
import omi.flyweights.jpx.tseequities.tostnet.flex.v19_5.enums.MarketIdentificationFlag;
import omi.flyweights.jpx.tseequities.tostnet.flex.v19_5.enums.Sign;
import omi.flyweights.jpx.tseequities.tostnet.flex.v19_5.enums.TradingVolumeTurnoverUnitFlag;
import omi.flyweights.jpx.tseequities.tostnet.flex.v19_5.enums.TransactionIdentificationFlag;
import omi.flyweights.jpx.tseequities.tostnet.flex.v19_5.types.Codec;
import omi.flyweights.jpx.tseequities.tostnet.flex.v19_5.types.Flyweight;
import omi.flyweights.jpx.tseequities.tostnet.flex.v19_5.types.Message;
import omi.flyweights.jpx.tseequities.tostnet.flex.v19_5.types.TextView;

/**
 * Represents the TostnetByissueInformationMessage message from the ToSTNeT protocol.
 *
 * <p>
 * In this tag, information concerning trade and trading halt for an issue (single-issue transaction, basket transaction, or closing price transaction) on the ToSTNeT is set. This data appears as part of realtime data.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TostnetByissueInformationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "ToSTNeT By-Issue Information Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 72;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 0;

    /**
     * Where {@link #marketIdentificationFlag()} starts, from the message's start.
     */
    public static final int MARKET_IDENTIFICATION_FLAG_OFFSET = 2;

    /**
     * Where {@link #stateFlag()} starts, from the message's start.
     */
    public static final int STATE_FLAG_OFFSET = 3;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 5;

    /**
     * Where {@link #transactionIdentificationFlag()} starts, from the message's start.
     */
    public static final int TRANSACTION_IDENTIFICATION_FLAG_OFFSET = 11;

    /**
     * Where {@link #priceCode()} starts, from the message's start.
     */
    public static final int PRICE_CODE_OFFSET = 12;

    /**
     * Where {@link #lotSizeUnitFlag()} starts, from the message's start.
     */
    public static final int LOT_SIZE_UNIT_FLAG_OFFSET = 14;

    /**
     * Where {@link #priceValue()} starts, from the message's start.
     */
    public static final int PRICE_VALUE_OFFSET = 15;

    /**
     * The decimal places of {@link #priceValue()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_VALUE_DECIMALS = 4;

    /**
     * Where {@link #sign()} starts, from the message's start.
     */
    public static final int SIGN_OFFSET = 29;

    /**
     * Where {@link #preciseTime()} starts, from the message's start.
     */
    public static final int PRECISE_TIME_OFFSET = 30;

    /**
     * Where {@link #tradingVolumeTradingVolumeTurnoverUnitFlag()} starts, from the message's start.
     */
    public static final int TRADING_VOLUME_TRADING_VOLUME_TURNOVER_UNIT_FLAG_OFFSET = 42;

    /**
     * Where {@link #tradingVolumeValue()} starts, from the message's start.
     */
    public static final int TRADING_VOLUME_VALUE_OFFSET = 43;

    /**
     * Where {@link #turnoverTradingVolumeTurnoverUnitFlag()} starts, from the message's start.
     */
    public static final int TURNOVER_TRADING_VOLUME_TURNOVER_UNIT_FLAG_OFFSET = 57;

    /**
     * Where {@link #turnoverValue()} starts, from the message's start.
     */
    public static final int TURNOVER_VALUE_OFFSET = 58;

    private final TextView reservedView = new TextView(2, (byte) ' ', true, true);

    private final TextView stateFlagView = new TextView(2, (byte) ' ', true, true);

    private final TextView priceCodeView = new TextView(2, (byte) ' ', true, true);

    private final TextView tradingVolumeValueView = new TextView(14, (byte) ' ', true, true);

    private final TextView turnoverValueView = new TextView(14, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TostnetByissueInformationMessage() {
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
     * This item is reserved.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reserved() {
        return reservedView.wrap(buffer, offset + RESERVED_OFFSET);
    }

    /**
     * This item is reserved.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reservedRaw() {
        return (Codec.getShortBE(buffer, offset + RESERVED_OFFSET) & 0xFFFFL);
    }

    /**
     * Indicates the flag for identifying ToSTNeT market.
     *
     * @return the value, or null when the protocol declares none for {@link #marketIdentificationFlagRaw()}
     */
    public MarketIdentificationFlag marketIdentificationFlag() {
        return MarketIdentificationFlag.get(marketIdentificationFlagRaw());
    }

    /**
     * Indicates the flag for identifying ToSTNeT market.
     *
     * @return the value as it was sent
     */
    public char marketIdentificationFlagRaw() {
        return (char) (buffer.getByte(offset + MARKET_IDENTIFICATION_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the state of trading halt for the issue on the ToSTNeT.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stateFlag() {
        return stateFlagView.wrap(buffer, offset + STATE_FLAG_OFFSET);
    }

    /**
     * Indicates the state of trading halt for the issue on the ToSTNeT.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long stateFlagRaw() {
        return (Codec.getShortBE(buffer, offset + STATE_FLAG_OFFSET) & 0xFFFFL);
    }

    /**
     * Indicates time.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long time() {
        return Codec.getClock(buffer, offset + TIME_OFFSET, 6, "hhii");
    }

    /**
     * Indicates the identification of the transaction.
     *
     * @return the value, or null when the protocol declares none for {@link #transactionIdentificationFlagRaw()}
     */
    public TransactionIdentificationFlag transactionIdentificationFlag() {
        return TransactionIdentificationFlag.get(transactionIdentificationFlagRaw());
    }

    /**
     * Indicates the identification of the transaction.
     *
     * @return the value as it was sent
     */
    public char transactionIdentificationFlagRaw() {
        return (char) (buffer.getByte(offset + TRANSACTION_IDENTIFICATION_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the price code for the transaction.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceCode() {
        return priceCodeView.wrap(buffer, offset + PRICE_CODE_OFFSET);
    }

    /**
     * Indicates the price code for the transaction.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long priceCodeRaw() {
        return (Codec.getShortBE(buffer, offset + PRICE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Indicates that this is the lot size unit flag.
     *
     * @return the value, or null when the protocol declares none for {@link #lotSizeUnitFlagRaw()}
     */
    public LotSizeUnitFlag lotSizeUnitFlag() {
        return LotSizeUnitFlag.get(lotSizeUnitFlagRaw());
    }

    /**
     * Indicates that this is the lot size unit flag.
     *
     * @return the value as it was sent
     */
    public char lotSizeUnitFlagRaw() {
        return (char) (buffer.getByte(offset + LOT_SIZE_UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates that this is the trade price.
     *
     * @return the raw integer, the value times ten to the power of PRICE_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long priceValue() {
        return Codec.getTextDecimal(buffer, offset + PRICE_VALUE_OFFSET, 14, 4, false);
    }

    /**
     * Indicates Sign of Price.
     *
     * @return the value, or null when the protocol declares none for {@link #signRaw()}
     */
    public Sign sign() {
        return Sign.get(signRaw());
    }

    /**
     * Indicates Sign of Price.
     *
     * @return the value as it was sent
     */
    public char signRaw() {
        return (char) (buffer.getByte(offset + SIGN_OFFSET) & 0xFF);
    }

    /**
     * Indicates the time at which the trade was established.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long preciseTime() {
        return Codec.getClock(buffer, offset + PRECISE_TIME_OFFSET, 12, "hhiissff");
    }

    /**
     * Indicates the trading volume/turnover unit flag.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingVolumeTradingVolumeTurnoverUnitFlagRaw()}
     */
    public TradingVolumeTurnoverUnitFlag tradingVolumeTradingVolumeTurnoverUnitFlag() {
        return TradingVolumeTurnoverUnitFlag.get(tradingVolumeTradingVolumeTurnoverUnitFlagRaw());
    }

    /**
     * Indicates the trading volume/turnover unit flag.
     *
     * @return the value as it was sent
     */
    public char tradingVolumeTradingVolumeTurnoverUnitFlagRaw() {
        return (char) (buffer.getByte(offset + TRADING_VOLUME_TRADING_VOLUME_TURNOVER_UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicatds the trading volume.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingVolumeValue() {
        return tradingVolumeValueView.wrap(buffer, offset + TRADING_VOLUME_VALUE_OFFSET);
    }

    /**
     * Indicates the trading volume/turnover unit flag.
     *
     * @return the value, or null when the protocol declares none for {@link #turnoverTradingVolumeTurnoverUnitFlagRaw()}
     */
    public TradingVolumeTurnoverUnitFlag turnoverTradingVolumeTurnoverUnitFlag() {
        return TradingVolumeTurnoverUnitFlag.get(turnoverTradingVolumeTurnoverUnitFlagRaw());
    }

    /**
     * Indicates the trading volume/turnover unit flag.
     *
     * @return the value as it was sent
     */
    public char turnoverTradingVolumeTurnoverUnitFlagRaw() {
        return (char) (buffer.getByte(offset + TURNOVER_TRADING_VOLUME_TURNOVER_UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indiactes the turnover.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView turnoverValue() {
        return turnoverValueView.wrap(buffer, offset + TURNOVER_VALUE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reserved=").append(reserved());
        MarketIdentificationFlag marketIdentificationFlag = marketIdentificationFlag();
        if (marketIdentificationFlag == null) {
            builder.append(", marketIdentificationFlag=").append(marketIdentificationFlagRaw());
        }
        else {
            builder.append(", marketIdentificationFlag=").append(marketIdentificationFlag.name());
        }
        builder.append(", stateFlag=").append(stateFlag());
        builder.append(", time=");
        Codec.appendText(builder, buffer, offset + TIME_OFFSET, 6);
        TransactionIdentificationFlag transactionIdentificationFlag = transactionIdentificationFlag();
        if (transactionIdentificationFlag == null) {
            builder.append(", transactionIdentificationFlag=").append(transactionIdentificationFlagRaw());
        }
        else {
            builder.append(", transactionIdentificationFlag=").append(transactionIdentificationFlag.name());
        }
        builder.append(", priceCode=").append(priceCode());
        LotSizeUnitFlag lotSizeUnitFlag = lotSizeUnitFlag();
        if (lotSizeUnitFlag == null) {
            builder.append(", lotSizeUnitFlag=").append(lotSizeUnitFlagRaw());
        }
        else {
            builder.append(", lotSizeUnitFlag=").append(lotSizeUnitFlag.name());
        }
        builder.append(", priceValue=");
        Codec.appendText(builder, buffer, offset + PRICE_VALUE_OFFSET, 14);
        Sign sign = sign();
        if (sign == null) {
            builder.append(", sign=").append(signRaw());
        }
        else {
            builder.append(", sign=").append(sign.name());
        }
        builder.append(", preciseTime=");
        Codec.appendText(builder, buffer, offset + PRECISE_TIME_OFFSET, 12);
        TradingVolumeTurnoverUnitFlag tradingVolumeTradingVolumeTurnoverUnitFlag = tradingVolumeTradingVolumeTurnoverUnitFlag();
        if (tradingVolumeTradingVolumeTurnoverUnitFlag == null) {
            builder.append(", tradingVolumeTradingVolumeTurnoverUnitFlag=").append(tradingVolumeTradingVolumeTurnoverUnitFlagRaw());
        }
        else {
            builder.append(", tradingVolumeTradingVolumeTurnoverUnitFlag=").append(tradingVolumeTradingVolumeTurnoverUnitFlag.name());
        }
        builder.append(", tradingVolumeValue=").append(tradingVolumeValue());
        TradingVolumeTurnoverUnitFlag turnoverTradingVolumeTurnoverUnitFlag = turnoverTradingVolumeTurnoverUnitFlag();
        if (turnoverTradingVolumeTurnoverUnitFlag == null) {
            builder.append(", turnoverTradingVolumeTurnoverUnitFlag=").append(turnoverTradingVolumeTurnoverUnitFlagRaw());
        }
        else {
            builder.append(", turnoverTradingVolumeTurnoverUnitFlag=").append(turnoverTradingVolumeTurnoverUnitFlag.name());
        }
        builder.append(", turnoverValue=").append(turnoverValue());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
