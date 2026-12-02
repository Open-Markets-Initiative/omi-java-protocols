package omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.messages.application;

import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.enums.LiquidityFlag;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.enums.Reason;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.types.Codec;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.types.Message;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.types.TextView;

/**
 * Represents the TradeCorrectionMessage message from the Orders protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCorrectionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Correction Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderToken()} starts, from the message's start.
     */
    public static final int ORDER_TOKEN_OFFSET = 8;

    /**
     * Where {@link #executedShares()} starts, from the message's start.
     */
    public static final int EXECUTED_SHARES_OFFSET = 22;

    /**
     * Where {@link #executionPrice()} starts, from the message's start.
     */
    public static final int EXECUTION_PRICE_OFFSET = 26;

    /**
     * The decimal places of {@link #executionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXECUTION_PRICE_DECIMALS = 4;

    /**
     * Where {@link #liquidityFlag()} starts, from the message's start.
     */
    public static final int LIQUIDITY_FLAG_OFFSET = 30;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 31;

    /**
     * Where {@link #reason()} starts, from the message's start.
     */
    public static final int REASON_OFFSET = 39;

    private final TextView orderTokenView = new TextView(14, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCorrectionMessage() {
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
     * Timestamp – reflected as the number of nanoseconds past midnight.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * As described above in Data Types. You can put any information you like. Token must be day-unique for each OUCH account.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderToken() {
        return orderTokenView.wrap(buffer, offset + ORDER_TOKEN_OFFSET);
    }

    /**
     * Incremental number of shares executed
     *
     * @return the value
     */
    public long executedShares() {
        return Codec.getIntBE(buffer, offset + EXECUTED_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price at which the trade would have occurred
     *
     * @return the raw integer, the value times ten to the power of EXECUTION_PRICE_DECIMALS
     */
    public long executionPrice() {
        return Codec.getIntBE(buffer, offset + EXECUTION_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Liquidity flag the order would have received
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityFlagRaw()}
     */
    public LiquidityFlag liquidityFlag() {
        return LiquidityFlag.get(liquidityFlagRaw());
    }

    /**
     * Liquidity flag the order would have received
     *
     * @return the value as it was sent
     */
    public char liquidityFlagRaw() {
        return (char) (buffer.getByte(offset + LIQUIDITY_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Assigned by NASDAQ to each match executed. Each match consists of one buy and one sell. The matching buy and sell executions share the same match number.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long matchNumber() {
        return Codec.getLongBE(buffer, offset + MATCH_NUMBER_OFFSET);
    }

    /**
     * Only value currently allowed is: N = Adjusted to NAV
     *
     * @return the value, or null when the protocol declares none for {@link #reasonRaw()}
     */
    public Reason reason() {
        return Reason.get(reasonRaw());
    }

    /**
     * Only value currently allowed is: N = Adjusted to NAV
     *
     * @return the value as it was sent
     */
    public char reasonRaw() {
        return (char) (buffer.getByte(offset + REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", orderToken=").append(orderToken());
        builder.append(", executedShares=").append(executedShares());
        builder.append(", executionPrice=").append(executionPrice());
        LiquidityFlag liquidityFlag = liquidityFlag();
        if (liquidityFlag == null) {
            builder.append(", liquidityFlag=").append(liquidityFlagRaw());
        }
        else {
            builder.append(", liquidityFlag=").append(liquidityFlag.name());
        }
        builder.append(", matchNumber=").append(Long.toUnsignedString(matchNumber()));
        Reason reason = reason();
        if (reason == null) {
            builder.append(", reason=").append(reasonRaw());
        }
        else {
            builder.append(", reason=").append(reason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
