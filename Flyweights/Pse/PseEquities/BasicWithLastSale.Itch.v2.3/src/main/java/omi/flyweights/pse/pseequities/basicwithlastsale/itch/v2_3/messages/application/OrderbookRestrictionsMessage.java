package omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.messages.application;

import omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.enums.CbLimitDecimals;
import omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.enums.ShortSellEligible;
import omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.types.Codec;
import omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.types.Flyweight;
import omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.types.Message;

/**
 * Represents the OrderbookRestrictionsMessage message from the BasicWithLastSale protocol.
 *
 * <p>
 * Orderbook Restrictions Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderbookRestrictionsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Orderbook Restrictions Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 29;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderbook()} starts, from the message's start.
     */
    public static final int ORDERBOOK_OFFSET = 4;

    /**
     * Where {@link #shortSellEligible()} starts, from the message's start.
     */
    public static final int SHORT_SELL_ELIGIBLE_OFFSET = 8;

    /**
     * Where {@link #highCollar()} starts, from the message's start.
     */
    public static final int HIGH_COLLAR_OFFSET = 9;

    /**
     * Where {@link #lowCollar()} starts, from the message's start.
     */
    public static final int LOW_COLLAR_OFFSET = 13;

    /**
     * Where {@link #cbLimitUp()} starts, from the message's start.
     */
    public static final int CB_LIMIT_UP_OFFSET = 17;

    /**
     * Where {@link #cbLimitDown()} starts, from the message's start.
     */
    public static final int CB_LIMIT_DOWN_OFFSET = 21;

    /**
     * Where {@link #cbLimitDecimals()} starts, from the message's start.
     */
    public static final int CB_LIMIT_DECIMALS_OFFSET = 25;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderbookRestrictionsMessage() {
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
     * Nanoseconds since last Time Stamp seconds message.
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Used to identify if the event applies to a single orderbook within the Group.
     *
     * @return the value
     */
    public long orderbook() {
        return Codec.getIntBE(buffer, offset + ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Short Sell Eligible.
     *
     * @return the value, or null when the protocol declares none for {@link #shortSellEligibleRaw()}
     */
    public ShortSellEligible shortSellEligible() {
        return ShortSellEligible.get(shortSellEligibleRaw());
    }

    /**
     * Short Sell Eligible.
     *
     * @return the value as it was sent
     */
    public char shortSellEligibleRaw() {
        return (char) (buffer.getByte(offset + SHORT_SELL_ELIGIBLE_OFFSET) & 0xFF);
    }

    /**
     * Maximum allowed price via static limit.
     *
     * @return the value
     */
    public long highCollar() {
        return Codec.getIntBE(buffer, offset + HIGH_COLLAR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Minimum allowed price via static limit.
     *
     * @return the value
     */
    public long lowCollar() {
        return Codec.getIntBE(buffer, offset + LOW_COLLAR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Circuit breaker maximum movement allowed up as a percentage from the Last Traded Price (dynamic limit).
     *
     * @return the value
     */
    public long cbLimitUp() {
        return Codec.getIntBE(buffer, offset + CB_LIMIT_UP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Circuit breaker maximum movement allowed down as a percentage from the Last Traded Price (dynamic limit).
     *
     * @return the value
     */
    public long cbLimitDown() {
        return Codec.getIntBE(buffer, offset + CB_LIMIT_DOWN_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Decimals to apply to the CB Limit Up % and CB Limit Down % values.
     *
     * @return the value, or null when the protocol declares none for {@link #cbLimitDecimalsRaw()}
     */
    public CbLimitDecimals cbLimitDecimals() {
        return CbLimitDecimals.get(cbLimitDecimalsRaw());
    }

    /**
     * Decimals to apply to the CB Limit Up % and CB Limit Down % values.
     *
     * @return the value as it was sent
     */
    public long cbLimitDecimalsRaw() {
        return Codec.getIntBE(buffer, offset + CB_LIMIT_DECIMALS_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", orderbook=").append(orderbook());
        ShortSellEligible shortSellEligible = shortSellEligible();
        if (shortSellEligible == null) {
            builder.append(", shortSellEligible=").append(shortSellEligibleRaw());
        }
        else {
            builder.append(", shortSellEligible=").append(shortSellEligible.name());
        }
        builder.append(", highCollar=").append(highCollar());
        builder.append(", lowCollar=").append(lowCollar());
        builder.append(", cbLimitUp=").append(cbLimitUp());
        builder.append(", cbLimitDown=").append(cbLimitDown());
        CbLimitDecimals cbLimitDecimals = cbLimitDecimals();
        if (cbLimitDecimals == null) {
            builder.append(", cbLimitDecimals=").append(cbLimitDecimalsRaw());
        }
        else {
            builder.append(", cbLimitDecimals=").append(cbLimitDecimals.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
