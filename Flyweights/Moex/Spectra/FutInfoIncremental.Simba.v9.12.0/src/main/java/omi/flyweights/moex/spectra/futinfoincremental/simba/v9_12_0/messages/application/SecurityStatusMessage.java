package omi.flyweights.moex.spectra.futinfoincremental.simba.v9_12_0.messages.application;

import omi.flyweights.moex.spectra.futinfoincremental.simba.v9_12_0.enums.SecurityTradingStatus;
import omi.flyweights.moex.spectra.futinfoincremental.simba.v9_12_0.types.Codec;
import omi.flyweights.moex.spectra.futinfoincremental.simba.v9_12_0.types.Flyweight;
import omi.flyweights.moex.spectra.futinfoincremental.simba.v9_12_0.types.Message;
import omi.flyweights.moex.spectra.futinfoincremental.simba.v9_12_0.types.TextView;

/**
 * Represents the SecurityStatusMessage message from the FutInfoIncremental protocol.
 *
 * <p>
 * SecurityStatusMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 86;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #securityTradingStatus()} starts, from the message's start.
     */
    public static final int SECURITY_TRADING_STATUS_OFFSET = 29;

    /**
     * Where {@link #highLimitPx()} starts, from the message's start.
     */
    public static final int HIGH_LIMIT_PX_OFFSET = 30;

    /**
     * The decimal places of {@link #highLimitPx()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_LIMIT_PX_DECIMALS = 5;

    /**
     * Where {@link #lowLimitPx()} starts, from the message's start.
     */
    public static final int LOW_LIMIT_PX_OFFSET = 38;

    /**
     * The decimal places of {@link #lowLimitPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_LIMIT_PX_DECIMALS = 5;

    /**
     * Where {@link #initialMarginOnBuy()} starts, from the message's start.
     */
    public static final int INITIAL_MARGIN_ON_BUY_OFFSET = 46;

    /**
     * The decimal places of {@link #initialMarginOnBuy()}: its raw integer is the value times ten to this power.
     */
    public static final int INITIAL_MARGIN_ON_BUY_DECIMALS = 2;

    /**
     * Where {@link #initialMarginOnSell()} starts, from the message's start.
     */
    public static final int INITIAL_MARGIN_ON_SELL_OFFSET = 54;

    /**
     * The decimal places of {@link #initialMarginOnSell()}: its raw integer is the value times ten to this power.
     */
    public static final int INITIAL_MARGIN_ON_SELL_DECIMALS = 2;

    /**
     * Where {@link #initialMarginSyntetic()} starts, from the message's start.
     */
    public static final int INITIAL_MARGIN_SYNTETIC_OFFSET = 62;

    /**
     * The decimal places of {@link #initialMarginSyntetic()}: its raw integer is the value times ten to this power.
     */
    public static final int INITIAL_MARGIN_SYNTETIC_DECIMALS = 2;

    /**
     * Where {@link #highLimitPxWeekend()} starts, from the message's start.
     */
    public static final int HIGH_LIMIT_PX_WEEKEND_OFFSET = 70;

    /**
     * The decimal places of {@link #highLimitPxWeekend()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_LIMIT_PX_WEEKEND_DECIMALS = 5;

    /**
     * Where {@link #lowLimitPxWeekend()} starts, from the message's start.
     */
    public static final int LOW_LIMIT_PX_WEEKEND_OFFSET = 78;

    /**
     * The decimal places of {@link #lowLimitPxWeekend()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_LIMIT_PX_WEEKEND_DECIMALS = 5;

    private final TextView symbolView = new TextView(25, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityStatusMessage() {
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
     * SecurityID
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * SecurityTradingStatus
     *
     * @return the value, or null when the protocol declares none for {@link #securityTradingStatusRaw()}
     */
    public SecurityTradingStatus securityTradingStatus() {
        return SecurityTradingStatus.get(securityTradingStatusRaw());
    }

    /**
     * SecurityTradingStatus
     *
     * @return the value as it was sent
     */
    public short securityTradingStatusRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * HighLimitPx
     *
     * @return the raw integer, the value times ten to the power of HIGH_LIMIT_PX_DECIMALS
     */
    public long highLimitPx() {
        return Codec.getLongLE(buffer, offset + HIGH_LIMIT_PX_OFFSET);
    }

    /**
     * LowLimitPx
     *
     * @return the raw integer, the value times ten to the power of LOW_LIMIT_PX_DECIMALS
     */
    public long lowLimitPx() {
        return Codec.getLongLE(buffer, offset + LOW_LIMIT_PX_OFFSET);
    }

    /**
     * InitialMarginOnBuy
     *
     * @return the raw integer, the value times ten to the power of INITIAL_MARGIN_ON_BUY_DECIMALS
     */
    public long initialMarginOnBuy() {
        return Codec.getLongLE(buffer, offset + INITIAL_MARGIN_ON_BUY_OFFSET);
    }

    /**
     * InitialMarginOnSell
     *
     * @return the raw integer, the value times ten to the power of INITIAL_MARGIN_ON_SELL_DECIMALS
     */
    public long initialMarginOnSell() {
        return Codec.getLongLE(buffer, offset + INITIAL_MARGIN_ON_SELL_OFFSET);
    }

    /**
     * InitialMarginSyntetic
     *
     * @return the raw integer, the value times ten to the power of INITIAL_MARGIN_SYNTETIC_DECIMALS
     */
    public long initialMarginSyntetic() {
        return Codec.getLongLE(buffer, offset + INITIAL_MARGIN_SYNTETIC_OFFSET);
    }

    /**
     * HighLimitPxWeekend
     *
     * @return the raw integer, the value times ten to the power of HIGH_LIMIT_PX_WEEKEND_DECIMALS
     */
    public long highLimitPxWeekend() {
        return Codec.getLongLE(buffer, offset + HIGH_LIMIT_PX_WEEKEND_OFFSET);
    }

    /**
     * LowLimitPxWeekend
     *
     * @return the raw integer, the value times ten to the power of LOW_LIMIT_PX_WEEKEND_DECIMALS
     */
    public long lowLimitPxWeekend() {
        return Codec.getLongLE(buffer, offset + LOW_LIMIT_PX_WEEKEND_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(securityId());
        builder.append(", symbol=").append(symbol());
        SecurityTradingStatus securityTradingStatus = securityTradingStatus();
        if (securityTradingStatus == null) {
            builder.append(", securityTradingStatus=").append(securityTradingStatusRaw());
        }
        else {
            builder.append(", securityTradingStatus=").append(securityTradingStatus.name());
        }
        builder.append(", highLimitPx=").append(highLimitPx());
        builder.append(", lowLimitPx=").append(lowLimitPx());
        builder.append(", initialMarginOnBuy=").append(initialMarginOnBuy());
        builder.append(", initialMarginOnSell=").append(initialMarginOnSell());
        builder.append(", initialMarginSyntetic=").append(initialMarginSyntetic());
        builder.append(", highLimitPxWeekend=").append(highLimitPxWeekend());
        builder.append(", lowLimitPxWeekend=").append(lowLimitPxWeekend());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
