package omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.messages.application;

import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.Codec;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.Message;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.TextView;

/**
 * Represents the AccumulatedValuesMessage message from the RiskControl protocol.
 *
 * <p>
 * Indicates the current Accumulated Values for a PRM Account and Currency, sent after order or trade updates
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AccumulatedValuesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Accumulated Values Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 73;

    /**
     * Where {@link #prmAccount()} starts, from the message's start.
     */
    public static final int PRM_ACCOUNT_OFFSET = 0;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 6;

    /**
     * Where {@link #lastUpdateTime()} starts, from the message's start.
     */
    public static final int LAST_UPDATE_TIME_OFFSET = 9;

    /**
     * Where {@link #riskTotalValue()} starts, from the message's start.
     */
    public static final int RISK_TOTAL_VALUE_OFFSET = 17;

    /**
     * Where {@link #tradesBuyValue()} starts, from the message's start.
     */
    public static final int TRADES_BUY_VALUE_OFFSET = 25;

    /**
     * Where {@link #tradesSellValue()} starts, from the message's start.
     */
    public static final int TRADES_SELL_VALUE_OFFSET = 33;

    /**
     * Where {@link #tradesTotalValue()} starts, from the message's start.
     */
    public static final int TRADES_TOTAL_VALUE_OFFSET = 41;

    /**
     * Where {@link #ordersBuyValue()} starts, from the message's start.
     */
    public static final int ORDERS_BUY_VALUE_OFFSET = 49;

    /**
     * Where {@link #ordersSellValue()} starts, from the message's start.
     */
    public static final int ORDERS_SELL_VALUE_OFFSET = 57;

    /**
     * Where {@link #ordersTotalValue()} starts, from the message's start.
     */
    public static final int ORDERS_TOTAL_VALUE_OFFSET = 65;

    private final TextView prmAccountView = new TextView(6, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AccumulatedValuesMessage() {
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
     * Last update time
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lastUpdateTime() {
        return Codec.getLongBE(buffer, offset + LAST_UPDATE_TIME_OFFSET);
    }

    /**
     * Risk total value
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long riskTotalValue() {
        return Codec.getLongBE(buffer, offset + RISK_TOTAL_VALUE_OFFSET);
    }

    /**
     * Trades buy value
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradesBuyValue() {
        return Codec.getLongBE(buffer, offset + TRADES_BUY_VALUE_OFFSET);
    }

    /**
     * Trades sell value
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradesSellValue() {
        return Codec.getLongBE(buffer, offset + TRADES_SELL_VALUE_OFFSET);
    }

    /**
     * Trades total value
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradesTotalValue() {
        return Codec.getLongBE(buffer, offset + TRADES_TOTAL_VALUE_OFFSET);
    }

    /**
     * Orders buy value
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long ordersBuyValue() {
        return Codec.getLongBE(buffer, offset + ORDERS_BUY_VALUE_OFFSET);
    }

    /**
     * Orders sell value
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long ordersSellValue() {
        return Codec.getLongBE(buffer, offset + ORDERS_SELL_VALUE_OFFSET);
    }

    /**
     * Orders total value
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long ordersTotalValue() {
        return Codec.getLongBE(buffer, offset + ORDERS_TOTAL_VALUE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("prmAccount=").append(prmAccount());
        builder.append(", currency=").append(currency());
        builder.append(", lastUpdateTime=").append(Long.toUnsignedString(lastUpdateTime()));
        builder.append(", riskTotalValue=").append(Long.toUnsignedString(riskTotalValue()));
        builder.append(", tradesBuyValue=").append(Long.toUnsignedString(tradesBuyValue()));
        builder.append(", tradesSellValue=").append(Long.toUnsignedString(tradesSellValue()));
        builder.append(", tradesTotalValue=").append(Long.toUnsignedString(tradesTotalValue()));
        builder.append(", ordersBuyValue=").append(Long.toUnsignedString(ordersBuyValue()));
        builder.append(", ordersSellValue=").append(Long.toUnsignedString(ordersSellValue()));
        builder.append(", ordersTotalValue=").append(Long.toUnsignedString(ordersTotalValue()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
