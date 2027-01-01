package omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application;

import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.enums.MarketOrderImbalanceSide;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.enums.MocAndLocOnlyImbalanceSide;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.types.Codec;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.types.Flyweight;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.types.Message;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.types.TextView;

/**
 * Represents the MocImbalanceNotificationMessage message from the Retransmission protocol.
 *
 * <p>
 * The market-on-close imbalance for a symbol, disseminated at regular intervals from the beginning of the MOC Imbalance state until 10 seconds before the close.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MocImbalanceNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Moc Imbalance Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 67;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #mocAndLocOnlyImbalanceSide()} starts, from the message's start.
     */
    public static final int MOC_AND_LOC_ONLY_IMBALANCE_SIDE_OFFSET = 16;

    /**
     * Where {@link #mocImbalanceReferencePrice()} starts, from the message's start.
     */
    public static final int MOC_IMBALANCE_REFERENCE_PRICE_OFFSET = 17;

    /**
     * The decimal places of {@link #mocImbalanceReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MOC_IMBALANCE_REFERENCE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #mocAndLocOnlyImbalanceVolume()} starts, from the message's start.
     */
    public static final int MOC_AND_LOC_ONLY_IMBALANCE_VOLUME_OFFSET = 21;

    /**
     * Where {@link #mocAndLocOnlyPairedVolume()} starts, from the message's start.
     */
    public static final int MOC_AND_LOC_ONLY_PAIRED_VOLUME_OFFSET = 29;

    /**
     * Where {@link #marketOrderImbalanceSide()} starts, from the message's start.
     */
    public static final int MARKET_ORDER_IMBALANCE_SIDE_OFFSET = 37;

    /**
     * Where {@link #marketOrderImbalanceVolume()} starts, from the message's start.
     */
    public static final int MARKET_ORDER_IMBALANCE_VOLUME_OFFSET = 38;

    /**
     * Where {@link #mocIndicativeClosingPrice()} starts, from the message's start.
     */
    public static final int MOC_INDICATIVE_CLOSING_PRICE_OFFSET = 46;

    /**
     * The decimal places of {@link #mocIndicativeClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MOC_INDICATIVE_CLOSING_PRICE_DECIMALS = 4;

    /**
     * Where {@link #mocAndLocOnlyClosingPrice()} starts, from the message's start.
     */
    public static final int MOC_AND_LOC_ONLY_CLOSING_PRICE_OFFSET = 50;

    /**
     * The decimal places of {@link #mocAndLocOnlyClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MOC_AND_LOC_ONLY_CLOSING_PRICE_DECIMALS = 4;

    /**
     * Where {@link #priceVariation()} starts, from the message's start.
     */
    public static final int PRICE_VARIATION_OFFSET = 54;

    /**
     * The decimal places of {@link #priceVariation()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_VARIATION_DECIMALS = 2;

    /**
     * Where {@link #exchangeTimestamp()} starts, from the message's start.
     */
    public static final int EXCHANGE_TIMESTAMP_OFFSET = 59;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MocImbalanceNotificationMessage() {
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
     * Nanoseconds since last Timestamp-Seconds message.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntBE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Marker to indicate which side has a Volume Imbalance for Market-on-Close (MOC).
     *
     * @return the value, or null when the protocol declares none for {@link #mocAndLocOnlyImbalanceSideRaw()}
     */
    public MocAndLocOnlyImbalanceSide mocAndLocOnlyImbalanceSide() {
        return MocAndLocOnlyImbalanceSide.get(mocAndLocOnlyImbalanceSideRaw());
    }

    /**
     * Marker to indicate which side has a Volume Imbalance for Market-on-Close (MOC).
     *
     * @return the value as it was sent
     */
    public char mocAndLocOnlyImbalanceSideRaw() {
        return (char) (buffer.getByte(offset + MOC_AND_LOC_ONLY_IMBALANCE_SIDE_OFFSET) & 0xFF);
    }

    /**
     * The MOC Reference Price (MRP).
     *
     * @return the raw integer, the value times ten to the power of MOC_IMBALANCE_REFERENCE_PRICE_DECIMALS
     */
    public long mocImbalanceReferencePrice() {
        return Codec.getIntBE(buffer, offset + MOC_IMBALANCE_REFERENCE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies the volume of shares of the Imbalance side of MOC.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mocAndLocOnlyImbalanceVolume() {
        return Codec.getLongBE(buffer, offset + MOC_AND_LOC_ONLY_IMBALANCE_VOLUME_OFFSET);
    }

    /**
     * The number of MOC and LOC shares that can be matched at the MRP.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mocAndLocOnlyPairedVolume() {
        return Codec.getLongBE(buffer, offset + MOC_AND_LOC_ONLY_PAIRED_VOLUME_OFFSET);
    }

    /**
     * The buy or sell side of the Market Order Only Imbalance Volume.
     *
     * @return the value, or null when the protocol declares none for {@link #marketOrderImbalanceSideRaw()}
     */
    public MarketOrderImbalanceSide marketOrderImbalanceSide() {
        return MarketOrderImbalanceSide.get(marketOrderImbalanceSideRaw());
    }

    /**
     * The buy or sell side of the Market Order Only Imbalance Volume.
     *
     * @return the value as it was sent
     */
    public char marketOrderImbalanceSideRaw() {
        return (char) (buffer.getByte(offset + MARKET_ORDER_IMBALANCE_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Indicates the volume of shares on the Imbalance based on MOC orders only.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long marketOrderImbalanceVolume() {
        return Codec.getLongBE(buffer, offset + MARKET_ORDER_IMBALANCE_VOLUME_OFFSET);
    }

    /**
     * This price is what the closing price would be if it occurred at that moment in time.
     *
     * @return the raw integer, the value times ten to the power of MOC_INDICATIVE_CLOSING_PRICE_DECIMALS
     */
    public long mocIndicativeClosingPrice() {
        return Codec.getIntBE(buffer, offset + MOC_INDICATIVE_CLOSING_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The closing price based on MOC and LOC orders only.
     *
     * @return the raw integer, the value times ten to the power of MOC_AND_LOC_ONLY_CLOSING_PRICE_DECIMALS
     */
    public long mocAndLocOnlyClosingPrice() {
        return Codec.getIntBE(buffer, offset + MOC_AND_LOC_ONLY_CLOSING_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the absolute value of the percent deviation of the MOC Indicative Closing Price to the MRP. Format NNNDD, three digits before and two after the decimal place. Disseminated as 999.99 if the calculated value exceeds 999.99.
     *
     * @return the raw integer, the value times ten to the power of PRICE_VARIATION_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long priceVariation() {
        return Codec.getTextDecimal(buffer, offset + PRICE_VARIATION_OFFSET, 5, 2, false);
    }

    /**
     * Official exchange time. Milliseconds since EPOCH (Jan 1, 0:0:0, 1970).
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long exchangeTimestamp() {
        return Codec.getLongBE(buffer, offset + EXCHANGE_TIMESTAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", symbol=").append(symbol());
        MocAndLocOnlyImbalanceSide mocAndLocOnlyImbalanceSide = mocAndLocOnlyImbalanceSide();
        if (mocAndLocOnlyImbalanceSide == null) {
            builder.append(", mocAndLocOnlyImbalanceSide=").append(mocAndLocOnlyImbalanceSideRaw());
        }
        else {
            builder.append(", mocAndLocOnlyImbalanceSide=").append(mocAndLocOnlyImbalanceSide.name());
        }
        builder.append(", mocImbalanceReferencePrice=").append(mocImbalanceReferencePrice());
        builder.append(", mocAndLocOnlyImbalanceVolume=").append(Long.toUnsignedString(mocAndLocOnlyImbalanceVolume()));
        builder.append(", mocAndLocOnlyPairedVolume=").append(Long.toUnsignedString(mocAndLocOnlyPairedVolume()));
        MarketOrderImbalanceSide marketOrderImbalanceSide = marketOrderImbalanceSide();
        if (marketOrderImbalanceSide == null) {
            builder.append(", marketOrderImbalanceSide=").append(marketOrderImbalanceSideRaw());
        }
        else {
            builder.append(", marketOrderImbalanceSide=").append(marketOrderImbalanceSide.name());
        }
        builder.append(", marketOrderImbalanceVolume=").append(Long.toUnsignedString(marketOrderImbalanceVolume()));
        builder.append(", mocIndicativeClosingPrice=").append(mocIndicativeClosingPrice());
        builder.append(", mocAndLocOnlyClosingPrice=").append(mocAndLocOnlyClosingPrice());
        builder.append(", priceVariation=");
        Codec.appendText(builder, buffer, offset + PRICE_VARIATION_OFFSET, 5);
        builder.append(", exchangeTimestamp=").append(Long.toUnsignedString(exchangeTimestamp()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
